package intent.zeroday.module.impl.zerodays;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import net.minecraft.network.play.client.C03PacketPlayer;

public final class Firion extends Module {
   public static boolean activeState;

   @Override
   public void onEnable() {
      
      activeState = true;
      String str = mc.isSingleplayer() ? "" : mc.getCurrentServerData().serverIP;
      if (str.equals("mc.hypixel.net")) {
         ZeroDayClient.updateString2("\u00a7c[WARNING] \u00a7fFirion does not work on hypixel and may result in a kick. Use at your own risk.");
      }
   }

   public Firion() {
      super("Firion", "Resist fire when not submerged in it.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.updateModuleStateTypeArray(Module$StateType.NONE);
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         if (mc.thePlayer.isBurning()) {
            for (int idx = 0; idx <= 200; idx++) {
               mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(mc.thePlayer.onGround));
            }

            this.resetState2();
         }
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
