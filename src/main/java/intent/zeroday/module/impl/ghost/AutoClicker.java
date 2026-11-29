package intent.zeroday.module.impl.ghost;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ClampedNumberSetting;
import intent.zeroday.util.TimerUtil;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public final class AutoClicker extends Module {
   public transient ClampedNumberSetting sSetting;
   private transient TimerUtil autoclickerTimerUtil;
   public transient BooleanSetting allowBlockingSetting;
   public static boolean activeState = false;

   @Override
   public void updateState() {
      
      
      boolean enabled = this.isEnabled();
         if (enabled) {
            this.setDisplayName(this.getName() + " \u00a77" + this.sSetting.coordVal3 + " - " + this.sSetting.coordVal);
            if (mc.gameSettings.keyBindAttack.pressed) {
               float amountF = (float)((1000.0) / this.sSetting.getRandomValue());
               boolean timeElapsed = this.autoclickerTimerUtil.hasTimeElapsed((long)amountF, true);
               if (timeElapsed) {
                  boolean blocking = mc.thePlayer.isBlocking();
                  if (blocking && this.allowBlockingSetting.isEnabled()) {
                     mc.thePlayer.sendQueue.addToSendQueueSilent(new C07PacketPlayerDigging(Action.RELEASE_USE_ITEM, new BlockPos(0, 0, 0), EnumFacing.UP));
                     this.resetState2();
                  }

                  if (mc.thePlayer.isBlocking()) {
                     AutoClicker autoClicker = this;
                     if (!autoClicker.allowBlockingSetting.isEnabled()) {
                        return;
                     }
                  }

                  mc.clickMouse();
                  this.resetState2();
               }
            }
         }
   }

   public AutoClicker() {
      super("AutoClicker", "Automatically click when attack key is down. (Ghost Friendly)", 0, -1113857, Category.GHOST);
      
      
      
      this.autoclickerTimerUtil = new TimerUtil();
      this.sSetting = new ClampedNumberSetting("Click Speed", 9.0, 12.0, 1.0, 20.0, 1.0, "/s", this);
      this.allowBlockingSetting = new BooleanSetting("Allow Blocking", true, this);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
      mc.gameSettings.keyBindAttack.pressed = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
