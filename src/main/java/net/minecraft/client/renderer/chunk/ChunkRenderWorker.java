package net.minecraft.client.renderer.chunk;

import baritone.pathing.BaritoneCore;
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ChunkRenderWorker implements Runnable
{
    private static final Logger LOGGER = LogManager.getLogger();
    private final ChunkRenderDispatcher chunkRenderDispatcher;
    private final RegionRenderCacheBuilder regionRenderCacheBuilder;

    public ChunkRenderWorker(ChunkRenderDispatcher chunkRenderDispatcher)
    {
        this(chunkRenderDispatcher, (RegionRenderCacheBuilder)null);
    }

    public ChunkRenderWorker(ChunkRenderDispatcher chunkRenderDispatcherIn, RegionRenderCacheBuilder regionRenderCacheBuilderIn)
    {
        this.chunkRenderDispatcher = chunkRenderDispatcherIn;
        this.regionRenderCacheBuilder = regionRenderCacheBuilderIn;
    }

    public void run()
    {
        while (true)
        {
            try
            {
                this.processTask(this.chunkRenderDispatcher.getNextChunkUpdate());
            }
            catch (InterruptedException interruptedexception)
            {
                LOGGER.debug("Stopping due to interrupt");
                return;
            }
            catch (Throwable throwable)
            {
                CrashReport crashreport = CrashReport.makeCrashReport(throwable, "Batching chunks");
                Minecraft.getMinecraft().crashed(Minecraft.getMinecraft().addGraphicsAndWorldToCrashReport(crashreport));
                return;
            }
        }
    }

    private boolean checkChunkRenderWorker(ChunkRenderWorker worker, BlockPos blockPos, World world)
    {
        if (((Boolean)BaritoneCore.getBaritoneSettings().renderCachedChunks.value).booleanValue() && !Minecraft.getMinecraft().isSingleplayer())
        {
            BaritoneCore baritone = (BaritoneCore)BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore();
            IPlayerContext playerContext = baritone.getBaritoneApiUtil();

            if (playerContext.player() != null && playerContext.world() != null && baritone.blockStateInterface != null)
            {
                return baritone.blockStateInterface.canAcceptIndex(blockPos.getX(), blockPos.getZ()) || this.checkBlockPos(blockPos, world);
            }
        }

        return this.checkBlockPos(blockPos, world);
    }

    private boolean checkBlockPos(BlockPos blockPos, World world)
    {
        return blockPos != null && world != null && !world.getChunkFromChunkCoords(blockPos.getX() >> 4, blockPos.getZ() >> 4).isEmpty();
    }

    protected void processTask(final ChunkCompileTaskGenerator generator) throws InterruptedException
    {
        generator.getLock().lock();

        try
        {
            if (generator.getStatus() != ChunkCompileTaskGenerator.Status.PENDING)
            {
                if (!generator.isFinished())
                {
                    LOGGER.warn("Chunk render task was " + generator.getStatus() + " when I expected it to be pending; ignoring task");
                }

                return;
            }

            BlockPos playerPos = Minecraft.getMinecraft().thePlayer != null ? new BlockPos(Minecraft.getMinecraft().thePlayer) : new BlockPos(0, 0, 0);
            BlockPos chunkPos = generator.getRenderChunk().getPosition();

            if (chunkPos.add(8, 8, 8).distanceSq(playerPos) > 576.0D)
            {
                World world = generator.getRenderChunk().world;
                BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos(chunkPos.getX(), chunkPos.getY(), chunkPos.getZ());

                if (!this.checkChunkRenderWorker(this, mutablePos.set(chunkPos.getX() - 16, chunkPos.getY(), chunkPos.getZ()), world)
                    || !this.checkChunkRenderWorker(this, mutablePos.set(chunkPos.getX(), chunkPos.getY(), chunkPos.getZ() - 16), world)
                    || !this.checkChunkRenderWorker(this, mutablePos.set(chunkPos.getX() + 16, chunkPos.getY(), chunkPos.getZ()), world)
                    || !this.checkChunkRenderWorker(this, mutablePos.set(chunkPos.getX(), chunkPos.getY(), chunkPos.getZ() + 16), world))
                {
                    return;
                }
            }

            generator.setStatus(ChunkCompileTaskGenerator.Status.COMPILING);
        }
        finally
        {
            generator.getLock().unlock();
        }

        Entity renderViewEntity = Minecraft.getMinecraft().getRenderViewEntity();

        if (renderViewEntity == null)
        {
            generator.finish();
        }
        else
        {
            generator.setRegionRenderCacheBuilder(this.getRegionRenderCacheBuilder());
            float f = (float)renderViewEntity.posX;
            float f1 = (float)renderViewEntity.posY + renderViewEntity.getEyeHeight();
            float f2 = (float)renderViewEntity.posZ;
            ChunkCompileTaskGenerator.Type chunkcompiletaskgenerator$type = generator.getType();

            if (chunkcompiletaskgenerator$type == ChunkCompileTaskGenerator.Type.REBUILD_CHUNK)
            {
                generator.getRenderChunk().rebuildChunk(f, f1, f2, generator);
            }
            else if (chunkcompiletaskgenerator$type == ChunkCompileTaskGenerator.Type.RESORT_TRANSPARENCY)
            {
                generator.getRenderChunk().resortTransparency(f, f1, f2, generator);
            }

            generator.getLock().lock();

            try
            {
                if (generator.getStatus() != ChunkCompileTaskGenerator.Status.COMPILING)
                {
                    if (!generator.isFinished())
                    {
                        LOGGER.warn("Chunk render task was " + generator.getStatus() + " when I expected it to be compiling; aborting task");
                    }

                    this.freeRenderBuilder(generator);
                    return;
                }

                generator.setStatus(ChunkCompileTaskGenerator.Status.UPLOADING);
            }
            finally
            {
                generator.getLock().unlock();
            }

            final CompiledChunk compiledChunk = generator.getCompiledChunk();
            ArrayList newArrayList = Lists.newArrayList();

            if (chunkcompiletaskgenerator$type == ChunkCompileTaskGenerator.Type.REBUILD_CHUNK)
            {
                for (EnumWorldBlockLayer enumworldblocklayer : EnumWorldBlockLayer.values())
                {
                    if (compiledChunk.isLayerStarted(enumworldblocklayer))
                    {
                        newArrayList.add(this.chunkRenderDispatcher.uploadChunk(enumworldblocklayer, generator.getRegionRenderCacheBuilder().getWorldRendererByLayer(enumworldblocklayer), generator.getRenderChunk(), compiledChunk));
                    }
                }
            }
            else if (chunkcompiletaskgenerator$type == ChunkCompileTaskGenerator.Type.RESORT_TRANSPARENCY)
            {
                newArrayList.add(this.chunkRenderDispatcher.uploadChunk(EnumWorldBlockLayer.TRANSLUCENT, generator.getRegionRenderCacheBuilder().getWorldRendererByLayer(EnumWorldBlockLayer.TRANSLUCENT), generator.getRenderChunk(), compiledChunk));
            }

            final ListenableFuture<List<Object>> listenablefuture = Futures.allAsList(newArrayList);
            generator.addFinishRunnable(new Runnable()
            {
                public void run()
                {
                    listenablefuture.cancel(false);
                }
            });
            Futures.addCallback(listenablefuture, new FutureCallback<List<Object>>()
            {
                public void onSuccess(List<Object> p_onSuccess_1_)
                {
                    ChunkRenderWorker.this.freeRenderBuilder(generator);
                    generator.getLock().lock();
                    label21:
                    {
                        try
                        {
                            if (generator.getStatus() == ChunkCompileTaskGenerator.Status.UPLOADING)
                            {
                                generator.setStatus(ChunkCompileTaskGenerator.Status.DONE);
                                break label21;
                            }

                            if (!generator.isFinished())
                            {
                                ChunkRenderWorker.LOGGER.warn("Chunk render task was " + generator.getStatus() + " when I expected it to be uploading; aborting task");
                            }
                        }
                        finally
                        {
                            generator.getLock().unlock();
                        }

                        return;
                    }
                    generator.getRenderChunk().setCompiledChunk(compiledChunk);
                }
                public void onFailure(Throwable p_onFailure_1_)
                {
                    ChunkRenderWorker.this.freeRenderBuilder(generator);

                    if (!(p_onFailure_1_ instanceof CancellationException) && !(p_onFailure_1_ instanceof InterruptedException))
                    {
                        Minecraft.getMinecraft().crashed(CrashReport.makeCrashReport(p_onFailure_1_, "Rendering chunk"));
                    }
                }
            });
        }
    }

    private RegionRenderCacheBuilder getRegionRenderCacheBuilder() throws InterruptedException
    {
        return this.regionRenderCacheBuilder != null ? this.regionRenderCacheBuilder : this.chunkRenderDispatcher.allocateRenderBuilder();
    }

    private void freeRenderBuilder(ChunkCompileTaskGenerator taskGenerator)
    {
        if (this.regionRenderCacheBuilder == null)
        {
            this.chunkRenderDispatcher.freeRenderBuilder(taskGenerator.getRegionRenderCacheBuilder());
        }
    }
}
