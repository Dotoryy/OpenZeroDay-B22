package intent.zeroday.wdl.handler;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.storage.SaveHandler;

public interface WDLManagerGuiUtil extends GuiWdlApi {
   void handleEntityPlayerSP(EntityPlayerSP player, SaveHandler saveHandler, NBTTagCompound nbtTagCompound);
}
