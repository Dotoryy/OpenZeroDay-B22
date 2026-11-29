package intent.zeroday.module.impl.player;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import net.minecraft.potion.Potion;

public final class AutoEat extends Module {
   public transient double automaticallyeatwhenhungryField;
   public transient BooleanSetting whenAttackingSetting;
   public transient NumberSetting healthThresholdSetting;
   public transient BooleanSetting foodSetting;
   private transient int hotbarSlot;
   private transient boolean hasWhenAttackingSetting;
   public transient NumberSetting hungerThresholdSetting;
   public static boolean hasKeyBindUseItem;
   public transient BooleanSetting goldenHeadSetting;
   public static boolean activeState = false;
   public transient BooleanSetting goldenAppleSetting;

   public void updateState2() {
      
      
      
      float foodLevel = mc.thePlayer.getFoodStats().getFoodLevel();
      float health = mc.thePlayer.getHealth();
      boolean condition = this.goldenAppleSetting.isActive()
         && health <= this.healthThresholdSetting.getValue()
         && ZeroDayClient.autoEatBlockHelper.isActive6()
         && !mc.thePlayer.isPotionActive(Potion.regeneration);
      boolean condition2 = this.goldenHeadSetting.isActive() && health <= this.healthThresholdSetting.getValue() && ZeroDayClient.autoEatBlockHelper.isActive14();
      boolean condition3 = this.foodSetting.isActive()
         && ZeroDayClient.autoEatBlockHelper.isActive12()
         && foodLevel <= this.hungerThresholdSetting.getValue()
         && (!Scaffold.hasHotbarSlot || ZeroDayClient.computeObjectFromClass(Scaffold.class).item2 != mc.thePlayer.inventory.currentItem);
      this.hasWhenAttackingSetting = (
               !mc.gameSettings.keyBindAttack.isKeyDown() && (!KillAura.hasAnimationTimer6 || KillAura.entityLivingBase2 == null)
                  || this.whenAttackingSetting.isActive()
            )
            && condition
         || condition2
         || condition3;
      if (!hasKeyBindUseItem && !this.hasWhenAttackingSetting) {
         this.hotbarSlot = mc.thePlayer.inventory.currentItem;
      } else if (this.hasWhenAttackingSetting) {
         if (condition2) {
            ZeroDayClient.autoEatBlockHelper.updateIndex(ZeroDayClient.autoEatBlockHelper.getIndex2());
            mc.gameSettings.keyBindUseItem.pressed = true;
            hasKeyBindUseItem = true;
            this.resetState2();
         } else if (condition) {
            ZeroDayClient.autoEatBlockHelper.updateIndex(ZeroDayClient.autoEatBlockHelper.getIndex5());
            mc.gameSettings.keyBindUseItem.pressed = true;
            hasKeyBindUseItem = true;
            this.resetState2();
         } else if (condition3) {
            ZeroDayClient.autoEatBlockHelper.updateIndex(ZeroDayClient.autoEatBlockHelper.getIndex10());
            mc.gameSettings.keyBindUseItem.pressed = true;
            hasKeyBindUseItem = true;
            this.resetState2();
         }
      } else if (hasKeyBindUseItem && !this.hasWhenAttackingSetting) {
         mc.thePlayer.inventory.currentItem = this.hotbarSlot;
         mc.gameSettings.keyBindUseItem.pressed = false;
         hasKeyBindUseItem = false;
         this.resetState2();
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public AutoEat() {
      super("AutoEat", "Automatically eat when hungry.", 0, -13638656, Category.PLAYER);
      
      
      
      this.automaticallyeatwhenhungryField = 15.0;
      this.foodSetting = new BooleanSetting("Food", true, this);
      this.goldenAppleSetting = new BooleanSetting("Golden Apple", true, this);
      this.goldenHeadSetting = new BooleanSetting("Golden Head", true, this);
      this.whenAttackingSetting = new BooleanSetting("When Attacking", false, this);
      this.hungerThresholdSetting = new NumberSetting("Hunger Threshold", 17.0, 1.0, 20.0, 1.0, this);
      this.healthThresholdSetting = new NumberSetting("Health Threshold", 17.0, 1.0, 20.0, 1.0, this);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void updateState() {
      
      if (this.isEnabled()) {
         this.updateState2();
         this.setDisplayName("AutoEat \u00a77" + this.hungerThresholdSetting.getValue());
      }
   }
}
