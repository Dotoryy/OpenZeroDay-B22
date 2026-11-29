package intent.zeroday.wdl.handler;

import net.minecraft.block.Block;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.world.chunk.Chunk;

public interface IWdlChunkSaveCallback extends GuiWdlApi {
   boolean canAcceptString2(String str, BlockPos pos, Block block2, NBTTagCompound nbtTagCompound, Chunk chunk2);
}
