package intent.zeroday.wdl.handler;

import net.minecraft.client.multiplayer.WorldClient;

public interface IWdlEntityTrackCallback extends GuiWdlApi {
   void handleWorldClient(WorldClient world, boolean enabled);
}
