package intent.zeroday.module.impl.movement;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.util.TimerUtil;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;

public final class KeepSneak extends Module {
   private transient TimerUtil timerUtil;
   public transient ModeSetting packetSetting;
   public transient boolean sneakwithoutholdingdownshiftField;
   public static boolean hasThePlayer = false;

   public void updateState2() {
      
      this.setDisplayName("KeepSneak \u00a77Legit");
      mc.gameSettings.keyBindSneak.pressed = true;
   }

   public KeepSneak() {
      super("KeepSneak", "Sneak without holding down shift.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.sneakwithoutholdingdownshiftField = false;
      this.timerUtil = new TimerUtil();
      this.packetSetting = new ModeSetting("Mode", this, "Legit", "Packet");
      this.updateState13();
   }

   @Override
   public void onDisable() {
      
      
      mc.gameSettings.keyBindSneak.pressed = false;
      mc.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(mc.thePlayer, Action.STOP_SNEAKING));
      this.resetState2();
      hasThePlayer = false;
      super.onDisable();
   }

   @Override
   public void updateState() {
      
      
      
      if (this.isEnabled()) {
         if (this.packetSetting.getMode().equals("Legit")) {
            this.updateState2();
            this.resetState2();
         } else {
            this.sendPacketUpdate();
            this.resetState2();
         }
      }
   }

   @Override
   public void onEnable() {
      hasThePlayer = true;
      this.sneakwithoutholdingdownshiftField = true;
   }

   public void sendPacketUpdate() {
      
      
      
      this.setDisplayName("KeepSneak \u00a77Packet");
      
      if (this.sneakwithoutholdingdownshiftField && this.timerUtil.hasTimeElapsed(100L, true)) {
            mc.gameSettings.keyBindSneak.pressed = false;
            this.sneakwithoutholdingdownshiftField = false;
         }

         mc.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(mc.thePlayer, Action.START_SNEAKING));
   }
}
