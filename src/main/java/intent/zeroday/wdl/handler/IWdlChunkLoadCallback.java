package intent.zeroday.wdl.handler;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;

public interface IWdlChunkLoadCallback extends GuiWdlApi {
   boolean canAcceptBlockPos(BlockPos pos, NBTTagCompound nbtTagCompound, AnvilImportStatus anvilImportStatus);

   void handleBlockPos(BlockPos pos2, NBTTagCompound nbtTagCompound2, AnvilImportStatus anvilImportStatus);
}
