package intent.zeroday.util;
import intent.zeroday.util.module.KillAuraCubecraftUtil;


import intent.zeroday.event.impl.EventWorldChange;
import net.minecraft.client.Minecraft;

public final class DiscordRPCHelper {
   public void onWorldChange(EventWorldChange eventWorldChange) {
      
      GuiFeaturesUtilHelper.updateString(Minecraft.getMinecraft().isSingleplayer() ? "Playing Singleplayer" : "Playing " + KillAuraCubecraftUtil.getString());
   }
}
