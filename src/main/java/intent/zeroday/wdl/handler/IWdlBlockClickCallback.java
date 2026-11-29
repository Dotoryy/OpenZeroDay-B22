package intent.zeroday.wdl.handler;

import net.minecraft.client.multiplayer.WorldClient;

public interface IWdlBlockClickCallback extends GuiWdlApi {
   void handleWorldClient(WorldClient world, String str, byte[] byteValArr);
}
