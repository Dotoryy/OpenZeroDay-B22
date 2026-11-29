package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.AbstractNodeCostSearch;
import baritone.pathing.PathExecutor;
import baritone.pathing.PathingBehavior;
import baritone.pathing.BaritoneCore;
import intent.zeroday.ui.screen.GuiClientScreenBlock;
import baritone.api.utils.BaritoneApi;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.movement.BlockStateInterface;
import baritone.api.pathing.goals.GoalGetToBlock;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.pathing.goals.BlockPosApiEntry;
import baritone.api.event.PathRenderEvent;
import baritone.api.pathing.goals.GoalComposite;
import baritone.api.pathing.goals.GoalYLevelHelper;
import baritone.api.pathing.goals.GoalTwoBlocks;
import baritone.api.pathing.goals.IGoal;
import intent.zeroday.util.MathHelperExt;
import java.awt.Color;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import org.lwjgl.opengl.GL11;

public final class PathRenderer
implements BaritoneHelperCore {
    private static Tessellator tessellator = Tessellator.getInstance();
    private static WorldRenderer worldRenderer = tessellator.getWorldRenderer();

    private PathRenderer() {
    }

    public static final void renderEntity(Entity entity, Collection collection, Color color) {
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate((int)770, (int)771, (int)1, (int)0);
        GlStateManager.color((float)color.getColorComponents(null)[0], (float)color.getColorComponents(null)[1], (float)color.getColorComponents(null)[2], (float)0.4f);
        GL11.glLineWidth(((Float)BaritoneCore.getBaritoneSettings().pathRenderLineWidthPixels.value).floatValue());
        GlStateManager.disableTexture2D();
        GlStateManager.depthMask((boolean)false);
        if (((Boolean)BaritoneCore.getBaritoneSettings().renderSelectionBoxesIgnoreDepth.value).booleanValue()) {
            GlStateManager.disableDepth();
        }
        BlockStateInterface blockStateInterface = new BlockStateInterface(BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getBaritoneApiUtil());
        collection.forEach(target -> PathRenderer.handleBlockStateInterface(blockStateInterface, entity, (BlockPos)target));
        if (((Boolean)BaritoneCore.getBaritoneSettings().renderSelectionBoxesIgnoreDepth.value).booleanValue()) {
            GlStateManager.enableDepth();
        }
        GlStateManager.depthMask((boolean)true);
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    private static final void handleEntity(Entity entity, float amountF, BaritoneApi baritoneApi) {
        PathRenderer.renderBaritoneApi(baritoneApi, 0, entity, amountF, (Color)BaritoneCore.getBaritoneSettings().colorBestPathSoFar.value, (Boolean)BaritoneCore.getBaritoneSettings().fadePath.value, 10, 20);
    }

    public static final void renderEntity2(Entity entity2, IGoal goal, float amountF, Color color2) {
        double viewerPosX = PathRenderer.c_.getRenderManager().viewerPosX;
        double viewerPosY = PathRenderer.c_.getRenderManager().viewerPosY;
        double viewerPosZ = PathRenderer.c_.getRenderManager().viewerPosZ;
        double amountD = MathHelperExt.transformAngle((float)((float)((double)((float)(System.nanoTime() / 100000L % 20000L) / 20000.0f) * 3.141592653589793 * 2.0)));
        double deltaX;
        double deltaX2;
        double deltaZ;
        double deltaZ2;
        double deltaY;
        double deltaY2;
        double deltaY3;
        double amountD2;
        if (goal instanceof BlockPosApiEntry) {
            BlockPos pos2 = ((BlockPosApiEntry)goal).getBlockPos();
            deltaX = (double)pos2.getX() + 0.002 - viewerPosX;
            deltaX2 = (double)(pos2.getX() + 1) - 0.002 - viewerPosX;
            deltaZ = (double)pos2.getZ() + 0.002 - viewerPosZ;
            deltaZ2 = (double)(pos2.getZ() + 1) - 0.002 - viewerPosZ;
            if (goal instanceof GoalGetToBlock || goal instanceof GoalTwoBlocks) {
                amountD /= 2.0;
            }
            deltaY = 1.0 + amountD + (double)pos2.getY() - viewerPosY;
            deltaY2 = 1.0 - amountD + (double)pos2.getY() - viewerPosY;
            deltaY3 = (double)pos2.getY() - viewerPosY;
            amountD2 = deltaY3 + 2.0;
            if (goal instanceof GoalGetToBlock || goal instanceof GoalTwoBlocks) {
                deltaY -= 0.5;
                deltaY2 -= 0.5;
                amountD2 -= 1.0;
            }
        } else if (goal instanceof GoalXZ) {
            GoalXZ baritoneHelper8 = (GoalXZ)goal;
            if (((Boolean)BaritoneCore.getBaritoneSettings().renderGoalXZBeacon.value).booleanValue()) {
                GL11.glPushAttrib(64);
                if (((Boolean)BaritoneCore.getBaritoneSettings().renderGoalIgnoreDepth.value).booleanValue()) {
                    GlStateManager.disableDepth();
                }
                if (((Boolean)BaritoneCore.getBaritoneSettings().renderGoalIgnoreDepth.value).booleanValue()) {
                    GlStateManager.enableDepth();
                }
                GL11.glPopAttrib();
                return;
            }
            deltaX = (double)baritoneHelper8.getGoalX() + 0.002 - viewerPosX;
            deltaX2 = (double)(baritoneHelper8.getGoalX() + 1) - 0.002 - viewerPosX;
            deltaZ = (double)baritoneHelper8.getGoalZ() + 0.002 - viewerPosZ;
            deltaZ2 = (double)(baritoneHelper8.getGoalZ() + 1) - 0.002 - viewerPosZ;
            deltaY = 0.0;
            deltaY2 = 0.0;
            deltaY3 = 0.0 - viewerPosY;
            amountD2 = 256.0 - viewerPosY;
        } else if (goal instanceof GoalComposite) {
            for (IGoal goal2 : ((GoalComposite)goal).getGuiClientBlockPosArray()) {
                PathRenderer.renderEntity2(entity2, goal2, amountF, color2);
            }
            return;
        } else {
            if (!(goal instanceof GoalYLevelHelper)) {
                return;
            }
            GoalYLevelHelper goalYLevelHelper = (GoalYLevelHelper)goal;
            deltaX = entity2.posX - (Double)BaritoneCore.getBaritoneSettings().yLevelBoxSize.value - viewerPosX;
            deltaZ = entity2.posZ - (Double)BaritoneCore.getBaritoneSettings().yLevelBoxSize.value - viewerPosZ;
            deltaX2 = entity2.posX + (Double)BaritoneCore.getBaritoneSettings().yLevelBoxSize.value - viewerPosX;
            deltaZ2 = entity2.posZ + (Double)BaritoneCore.getBaritoneSettings().yLevelBoxSize.value - viewerPosZ;
            deltaY3 = (double)((GoalYLevelHelper)goal).count - viewerPosY;
            amountD2 = deltaY3 + 2.0;
            deltaY = 1.0 + amountD + (double)goalYLevelHelper.count - viewerPosY;
            deltaY2 = 1.0 - amountD + (double)goalYLevelHelper.count - viewerPosY;
        }
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate((int)770, (int)771, (int)1, (int)0);
        GlStateManager.color((float)color2.getColorComponents(null)[0], (float)color2.getColorComponents(null)[1], (float)color2.getColorComponents(null)[2], (float)0.6f);
        GL11.glLineWidth(((Float)BaritoneCore.getBaritoneSettings().pathRenderLineWidthPixels.value).floatValue());
        GlStateManager.disableTexture2D();
        GlStateManager.depthMask((boolean)false);
        if (((Boolean)BaritoneCore.getBaritoneSettings().renderGoalIgnoreDepth.value).booleanValue()) {
            GlStateManager.disableDepth();
        }
        PathRenderer.renderDistance2(deltaX, deltaX2, deltaZ, deltaZ2, deltaY);
        PathRenderer.renderDistance2(deltaX, deltaX2, deltaZ, deltaZ2, deltaY2);
        PathRenderer.worldRenderer.begin(1, DefaultVertexFormats.POSITION);
        PathRenderer.worldRenderer.pos(deltaX, deltaY3, deltaZ).endVertex();
        PathRenderer.worldRenderer.pos(deltaX, amountD2, deltaZ).endVertex();
        PathRenderer.worldRenderer.pos(deltaX2, deltaY3, deltaZ).endVertex();
        PathRenderer.worldRenderer.pos(deltaX2, amountD2, deltaZ).endVertex();
        PathRenderer.worldRenderer.pos(deltaX2, deltaY3, deltaZ2).endVertex();
        PathRenderer.worldRenderer.pos(deltaX2, amountD2, deltaZ2).endVertex();
        PathRenderer.worldRenderer.pos(deltaX, deltaY3, deltaZ2).endVertex();
        PathRenderer.worldRenderer.pos(deltaX, amountD2, deltaZ2).endVertex();
        PathRenderer.tessellator.draw();
        if (((Boolean)BaritoneCore.getBaritoneSettings().renderGoalIgnoreDepth.value).booleanValue()) {
            GlStateManager.enableDepth();
        }
        GlStateManager.depthMask((boolean)true);
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    public static final void renderDistance(double srcX, double srcY, double srcZ, double destX, double destY, double destZ) {
        double viewerPosX = PathRenderer.c_.getRenderManager().viewerPosX;
        double viewerPosY = PathRenderer.c_.getRenderManager().viewerPosY;
        double viewerPosZ = PathRenderer.c_.getRenderManager().viewerPosZ;
        worldRenderer.begin(3, DefaultVertexFormats.POSITION);
        worldRenderer.pos(srcX + 0.5 - viewerPosX, srcY + 0.5 - viewerPosY, srcZ + 0.5 - viewerPosZ).endVertex();
        worldRenderer.pos(destX + 0.5 - viewerPosX, destY + 0.5 - viewerPosY, destZ + 0.5 - viewerPosZ).endVertex();
        worldRenderer.pos(destX + 0.5 - viewerPosX, destY + 0.53 - viewerPosY, destZ + 0.5 - viewerPosZ).endVertex();
        worldRenderer.pos(srcX + 0.5 - viewerPosX, srcY + 0.53 - viewerPosY, srcZ + 0.5 - viewerPosZ).endVertex();
        worldRenderer.pos(srcX + 0.5 - viewerPosX, srcY + 0.5 - viewerPosY, srcZ + 0.5 - viewerPosZ).endVertex();
    }

    private static final void renderDistance2(double left, double top, double right, double bottom, double amountD) {
        if (amountD != 0.0) {
            worldRenderer.begin(2, DefaultVertexFormats.POSITION);
            worldRenderer.pos(left, amountD, right).endVertex();
            worldRenderer.pos(top, amountD, right).endVertex();
            worldRenderer.pos(top, amountD, bottom).endVertex();
            worldRenderer.pos(left, amountD, bottom).endVertex();
            tessellator.draw();
        }
    }

    private static final void handleBlockStateInterface(BlockStateInterface blockStateInterface, Entity entity, BlockPos blockPos) {
        IBlockState iBlockState = blockStateInterface.resolveBlockState2(blockPos);
        AxisAlignedBB axisAlignedBB = iBlockState.getBlock().equals(Blocks.air) ? Blocks.dirt.getSelectedBoundingBox(entity.worldObj, blockPos) : iBlockState.getBlock().getSelectedBoundingBox(entity.worldObj, blockPos);
        PathRenderer.renderAxisAlignedBB(axisAlignedBB);
    }

    public static final void writePathRenderEvent(PathRenderEvent pathRenderEvent, PathingBehavior pathingBehavior) {
        int dimensionId;
        int dimensionId2;
        float factor = pathRenderEvent.getFactor();
        IGoal goal = pathingBehavior.getGuiClientBlockPos();
        if (PathRenderer.c_.currentScreen instanceof GuiClientScreenBlock) {
            ((GuiClientScreenBlock)PathRenderer.c_.currentScreen).renderOverlay();
        }
        if ((dimensionId2 = pathingBehavior.baritoneCore.getBaritoneApiUtil().world().provider.getDimensionId()) != (dimensionId = BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getBaritoneApiUtil().world().provider.getDimensionId())) {
            return;
        }
        Entity entity = c_.getRenderViewEntity();
        if (entity.worldObj != BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getBaritoneApiUtil().world()) {
            System.out.println("I have no idea what's going on");
            System.out.println("The primary baritone is in a different world than the render view entity");
            System.out.println("Not rendering the path");
            return;
        }
        if (goal != null && ((Boolean)BaritoneCore.getBaritoneSettings().renderGoal.value).booleanValue()) {
            PathRenderer.renderEntity2(entity, goal, factor, (Color)BaritoneCore.getBaritoneSettings().colorGoalBox.value);
        }
        if (!((Boolean)BaritoneCore.getBaritoneSettings().renderPath.value).booleanValue()) {
            return;
        }
        PathExecutor pathExecutor = pathingBehavior.getPathExecutor();
        PathExecutor pathExecutor2 = pathingBehavior.getPathExecutor2();
        if (pathExecutor != null && ((Boolean)BaritoneCore.getBaritoneSettings().renderSelectionBoxes.value).booleanValue()) {
            PathRenderer.renderEntity(entity, pathExecutor.getSet3(), (Color)BaritoneCore.getBaritoneSettings().colorBlocksToBreak.value);
            PathRenderer.renderEntity(entity, pathExecutor.getSet(), (Color)BaritoneCore.getBaritoneSettings().colorBlocksToPlace.value);
            PathRenderer.renderEntity(entity, pathExecutor.getSet2(), (Color)BaritoneCore.getBaritoneSettings().colorBlocksToWalkInto.value);
        }
        if (pathExecutor != null && pathExecutor.getBaritoneApi() != null) {
            int maxVal = Math.max(pathExecutor.getBaritoneApi2() - 3, 0);
            PathRenderer.renderBaritoneApi(pathExecutor.getBaritoneApi(), maxVal, entity, factor, (Color)BaritoneCore.getBaritoneSettings().colorCurrentPath.value, (Boolean)BaritoneCore.getBaritoneSettings().fadePath.value, 10, 20);
        }
        if (pathExecutor2 != null && pathExecutor2.getBaritoneApi() != null) {
            PathRenderer.renderBaritoneApi(pathExecutor2.getBaritoneApi(), 0, entity, factor, (Color)BaritoneCore.getBaritoneSettings().colorNextPath.value, (Boolean)BaritoneCore.getBaritoneSettings().fadePath.value, 10, 20);
        }
        pathingBehavior.getOptional().ifPresent(abstractNodeCostSearch -> PathRenderer.handleEntity2(entity, factor, abstractNodeCostSearch));
    }

    public static final void renderAxisAlignedBB(AxisAlignedBB axisAlignedBB) {
        float amountF = 0.002f;
        AxisAlignedBB axisAlignedBB2 = axisAlignedBB.expand((double)amountF, (double)amountF, (double)amountF).offset(-PathRenderer.c_.getRenderManager().viewerPosX, -PathRenderer.c_.getRenderManager().viewerPosY, -PathRenderer.c_.getRenderManager().viewerPosZ);
        worldRenderer.begin(3, DefaultVertexFormats.POSITION);
        worldRenderer.pos(axisAlignedBB2.minX, axisAlignedBB2.minY, axisAlignedBB2.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.maxX, axisAlignedBB2.minY, axisAlignedBB2.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.maxX, axisAlignedBB2.minY, axisAlignedBB2.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.minX, axisAlignedBB2.minY, axisAlignedBB2.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.minX, axisAlignedBB2.minY, axisAlignedBB2.minZ).endVertex();
        tessellator.draw();
        worldRenderer.begin(3, DefaultVertexFormats.POSITION);
        worldRenderer.pos(axisAlignedBB2.minX, axisAlignedBB2.maxY, axisAlignedBB2.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.maxX, axisAlignedBB2.maxY, axisAlignedBB2.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.maxX, axisAlignedBB2.maxY, axisAlignedBB2.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.minX, axisAlignedBB2.maxY, axisAlignedBB2.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.minX, axisAlignedBB2.maxY, axisAlignedBB2.minZ).endVertex();
        tessellator.draw();
        worldRenderer.begin(1, DefaultVertexFormats.POSITION);
        worldRenderer.pos(axisAlignedBB2.minX, axisAlignedBB2.minY, axisAlignedBB2.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.minX, axisAlignedBB2.maxY, axisAlignedBB2.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.maxX, axisAlignedBB2.minY, axisAlignedBB2.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.maxX, axisAlignedBB2.maxY, axisAlignedBB2.minZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.maxX, axisAlignedBB2.minY, axisAlignedBB2.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.maxX, axisAlignedBB2.maxY, axisAlignedBB2.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.minX, axisAlignedBB2.minY, axisAlignedBB2.maxZ).endVertex();
        worldRenderer.pos(axisAlignedBB2.minX, axisAlignedBB2.maxY, axisAlignedBB2.maxZ).endVertex();
        tessellator.draw();
    }

    private static final void handleEntity2(Entity entity, float amountF, AbstractNodeCostSearch abstractNodeCostSearch) {
        abstractNodeCostSearch.getOptional().ifPresent(target -> PathRenderer.handleEntity(entity, amountF, (BaritoneApi)target));
        abstractNodeCostSearch.getOptional2().ifPresent(baritoneApi2 -> PathRenderer.handleEntity3(entity, amountF, (BaritoneApi)baritoneApi2));
    }

    private static final void handleEntity3(Entity entity, float amountF, BaritoneApi baritoneApi) {
        PathRenderer.renderBaritoneApi(baritoneApi, 0, entity, amountF, (Color)BaritoneCore.getBaritoneSettings().colorMostRecentConsidered.value, (Boolean)BaritoneCore.getBaritoneSettings().fadePath.value, 10, 20);
        PathRenderer.renderEntity(entity, Collections.singletonList(baritoneApi.getBetterBlockPos2()), (Color)BaritoneCore.getBaritoneSettings().colorMostRecentConsidered.value);
    }

    public static final void renderBaritoneApi(BaritoneApi baritoneApi, int value, Entity entity, float amountF, Color color, boolean enabled, int value2, int value3) {
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate((int)770, (int)771, (int)1, (int)0);
        GlStateManager.color((float)color.getColorComponents(null)[0], (float)color.getColorComponents(null)[1], (float)color.getColorComponents(null)[2], (float)0.4f);
        GL11.glLineWidth(((Float)BaritoneCore.getBaritoneSettings().pathRenderLineWidthPixels.value).floatValue());
        GlStateManager.disableTexture2D();
        GlStateManager.depthMask((boolean)false);
        if (((Boolean)BaritoneCore.getBaritoneSettings().renderPathIgnoreDepth.value).booleanValue()) {
            GlStateManager.disableDepth();
        }
        List list = baritoneApi.getList2();
        Tessellator tessellator = Tessellator.getInstance();
        int value4 = value2 + value;
        int value5 = value3 + value;
        int value6 = value;
        while (value6 < list.size() - 1) {
            BetterBlockPos betterBlockPos = (BetterBlockPos)((Object)list.get(value6));
            int value7 = value6 + 1;
            BetterBlockPos betterBlockPos2 = (BetterBlockPos)((Object)list.get(value7));
            int value8 = betterBlockPos2.blockX - betterBlockPos.blockX;
            int value9 = betterBlockPos2.blockY - betterBlockPos.blockY;
            int value10 = betterBlockPos2.blockZ - betterBlockPos.blockZ;
            while (!(value7 + 1 >= list.size() || enabled && value7 + 1 >= value4 || value8 != ((BetterBlockPos)((Object)list.get((int)(value7 + 1)))).blockX - betterBlockPos2.blockX || value9 != ((BetterBlockPos)((Object)list.get((int)(value7 + 1)))).blockY - betterBlockPos2.blockY || value10 != ((BetterBlockPos)((Object)list.get((int)(value7 + 1)))).blockZ - betterBlockPos2.blockZ)) {
                betterBlockPos2 = (BetterBlockPos)((Object)list.get(++value7));
            }
            double posX = betterBlockPos.blockX;
            double posY = betterBlockPos.blockY;
            double posZ = betterBlockPos.blockZ;
            double posX2 = betterBlockPos2.blockX;
            double posY2 = betterBlockPos2.blockY;
            double posZ2 = betterBlockPos2.blockZ;
            if (enabled) {
                float amountF2;
                if (value6 <= value4) {
                    amountF2 = 0.4f;
                } else {
                    if (value6 > value5) break;
                    amountF2 = 0.4f * (1.0f - (float)(value6 - value4) / (float)(value5 - value4));
                }
                GlStateManager.color((float)color.getColorComponents(null)[0], (float)color.getColorComponents(null)[1], (float)color.getColorComponents(null)[2], (float)amountF2);
            }
            PathRenderer.renderDistance(posX, posY, posZ, posX2, posY2, posZ2);
            tessellator.draw();
            value6 = value7;
        }
        if (((Boolean)BaritoneCore.getBaritoneSettings().renderPathIgnoreDepth.value).booleanValue()) {
            GlStateManager.enableDepth();
        }
        GlStateManager.depthMask((boolean)true);
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }
}

