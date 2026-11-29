package intent.zeroday.module.impl.combat;

import intent.zeroday.event.impl.EventWalkingPlayer;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;

public final class Regen extends Module {
   public transient NumberSetting sSetting;
   public transient NumberSetting healthCutoffSetting;
   public static boolean activeState;
   public transient NumberSetting hungerCutoffSetting;

   @Override
   public void onEnable() {
      
      activeState = true;
      String str = mc.isSingleplayer() ? "" : mc.getCurrentServerData().serverIP;
      if (str.equals("mc.hypixel.net")) {
         GuiZeroCustomUtil.handleString(
            "Bypass Warning", "Regen does not work on hypixel and may result in a kick or ban.", 2000L, GuiZeroModeType.IMPORTANT
         );
      }
   }

   @Override
   public void onDisable() {
      
      super.onDisable();
      activeState = false;
   }

   public void onWalkingPlayer(EventWalkingPlayer eventWalkingPlayer) {
      
      
      
      if (!this.getDisplayName().equalsIgnoreCase("Regen \u00a77" + this.sSetting.getValue())) {
         this.setDisplayName("Regen \u00a77" + this.sSetting.getValue());
      }

      int value = (int)((2.0) * this.sSetting.getValue());
      if (mc.thePlayer.onGround
         && mc.thePlayer.getHealth() <= this.healthCutoffSetting.getValue()
         && mc.thePlayer.getFoodStats().getFoodLevel() >= this.hungerCutoffSetting.getValue()) {
         for (int idx = 0; idx < value; idx++) {
            mc.thePlayer
               .sendQueue
               .addToSendQueue(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ, mc.thePlayer.onGround));
         }

         this.resetState2();
      }
   }

   public Regen() {
      super("Regen", "Regenerate health faster than normal.", 0, -13638656, Category.COMBAT);
      
      
      
      this.sSetting = new NumberSetting("Half Hearts", 25.0, 1.0, 60.0, 1.0, "/s", this);
      this.healthCutoffSetting = new NumberSetting("Health Cutoff", 18.0, 1.0, 20.0, 1.0, this);
      this.hungerCutoffSetting = new NumberSetting("Hunger Cutoff", 17.0, 1.0, 20.0, 1.0, this);
      this.updateModuleStateTypeArray(Module$StateType.NONE);
      this.updateState13();
   }
}
