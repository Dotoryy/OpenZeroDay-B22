package intent.zeroday.module.impl.ghost;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ClampedNumberSetting;
import intent.zeroday.util.TimerUtil;
import net.minecraft.client.gui.inventory.GuiInventory;

public final class Refill extends Module {
   public transient BooleanSetting soupSetting;
   public transient ClampedNumberSetting msSetting;
   public transient TimerUtil timerUtil4;
   public transient BooleanSetting potionsSetting;
   public transient TimerUtil timerUtil;
   public transient ClampedNumberSetting msSetting2;
   public transient TimerUtil timerUtil2;
   public transient TimerUtil timerUtil3;
   transient float automaticallyputhealthpotionsintoyourhotbarField;
   public static boolean activeState = false;

   @Override
   public void updateState() {
      
      boolean enabled = this.isEnabled();
         if (enabled) {
            boolean matchesType = mc.currentScreen instanceof GuiInventory;
            boolean enabled2 = this.potionsSetting.isEnabled();
            if (enabled2
               && matchesType
               && ZeroDayClient.autoEatBlockHelper.isActive9()
               && ZeroDayClient.autoEatBlockHelper.isActive8()
               && this.timerUtil4.hasTimeElapsed((long)this.msSetting2.getRandomValue(), true)
               && this.timerUtil2.hasTimeElapsed((long)this.msSetting.getRandomValue(), false)) {
               mc.playerController
                  .windowClick(mc.thePlayer.inventoryContainer.windowId, ZeroDayClient.autoEatBlockHelper.getIndex8(), 0, 1, mc.thePlayer);
               this.resetState2();
            }

            boolean enabled3 = this.soupSetting.isEnabled();
            if (enabled3) {
               boolean enabled4 = matchesType;
               if (enabled4) {
                  boolean active9 = ZeroDayClient.autoEatBlockHelper.isActive9();
                  if (active9) {
                     boolean active4 = ZeroDayClient.autoEatBlockHelper.isActive4();
                     if (active4) {
                        boolean timeElapsed = this.timerUtil3.hasTimeElapsed((long)this.msSetting2.getRandomValue(), true);
                        if (timeElapsed) {
                           int value = mc.thePlayer.ticksExisted % 2;
                           if (value == 0 && this.timerUtil.hasTimeElapsed((long)this.msSetting.getRandomValue(), false)) {
                              mc.playerController
                                 .windowClick(mc.thePlayer.inventoryContainer.windowId, ZeroDayClient.autoEatBlockHelper.getIndex(), 0, 1, mc.thePlayer);
                              this.resetState2();
                           }
                        }
                     }
                  }
               }
            }
         }
   }

   public Refill() {
      super("Refill", "Automatically put health potions into your hotbar.", 0, -16711775, Category.GHOST);
      
      
      
      this.automaticallyputhealthpotionsintoyourhotbarField = 8.0F;
      this.timerUtil = new TimerUtil();
      this.timerUtil2 = new TimerUtil();
      this.timerUtil3 = new TimerUtil();
      this.timerUtil4 = new TimerUtil();
      this.soupSetting = new BooleanSetting("Soup", true, this);
      this.potionsSetting = new BooleanSetting("Potions", true, this);
      this.msSetting = new ClampedNumberSetting("Initial Delay", 300.0, 400.0, 0.0, 1000.0, 10.0, "ms", this);
      this.msSetting2 = new ClampedNumberSetting("Delay", 50.0, 100.0, 50.0, 500.0, 10.0, "ms", this);
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
      this.timerUtil.reset();
      this.timerUtil2.reset();
      this.timerUtil3.reset();
      this.timerUtil4.reset();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
