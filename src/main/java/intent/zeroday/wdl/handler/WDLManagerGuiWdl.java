package intent.zeroday.wdl.handler;

import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.storage.SaveHandler;
import net.minecraft.world.storage.WorldInfo;

public interface WDLManagerGuiWdl extends GuiWdlApi {
   void handleWorldClient(WorldClient world2, WorldInfo worldInfo, SaveHandler saveHandler, NBTTagCompound nbtTagCompound);
}
