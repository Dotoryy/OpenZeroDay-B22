package intent.zeroday.module.impl.ghost;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ClampedNumberSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemSword;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class TriggerBot extends Module {
   public transient ClampedNumberSetting cPSSetting;
   public static Random random = new Random();
   public transient BooleanSetting playersOnlySetting;
   public transient BooleanSetting weaponsOnlySetting;
   public transient NumberSetting rangeSetting;
   private transient TimerUtil timerUtil;
   public static boolean activeState = false;
   public transient BooleanSetting autoBlockSetting;
   private transient Entity automaticallyhitplayersthatyourelookingatEntity;
   public transient BooleanSetting ignoreNakedsSetting;
   public static String assistText = "assist";
   public transient BooleanSetting autoDisableSetting;

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public TriggerBot() {
      super("TriggerBot", "Automatically hit players that you're looking at.", 0, -16711775, Category.GHOST);
      
      
      
      this.automaticallyhitplayersthatyourelookingatEntity = null;
      this.timerUtil = new TimerUtil();
      this.autoBlockSetting = new BooleanSetting("AutoBlock", false, this);
      this.playersOnlySetting = new BooleanSetting("Players Only", true, this);
      this.ignoreNakedsSetting = new BooleanSetting("Ignore Nakeds", true, this);
      this.weaponsOnlySetting = new BooleanSetting("Weapons Only", true, this);
      this.autoDisableSetting = new BooleanSetting("AutoDisable", true, this);
      this.cPSSetting = new ClampedNumberSetting("CPS", 7.0, 11.0, 1.0, 20.0, 1.0, this);
      this.rangeSetting = new NumberSetting("Range", 4.0, 1.0, 7.0, 0.1, this);
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      
      
      
      boolean enabled = this.isEnabled();
         if (enabled) {
            this.setDisplayName("TriggerBot \u00a77" + this.cPSSetting.coordVal3 + " - " + this.cPSSetting.coordVal);
            if (mc.thePlayer.ticksExisted < 2) {
               TriggerBot triggerBot = this;
               if (triggerBot.autoDisableSetting.isEnabled()) {
                  this.toggle();
               }
            }

            if (mc.currentScreen == null) {
               boolean enabled2 = this.weaponsOnlySetting.isEnabled();
               if (!enabled2
                  || mc.thePlayer.getHeldItem() != null
                     && (mc.thePlayer.getHeldItem().getItem() instanceof ItemSword || mc.thePlayer.getHeldItem().getItem() instanceof ItemAxe)) {
                  boolean enabled3 = ZeroDayClient.triggerBotMinecraftHelper.canAcceptEntity(this.automaticallyhitplayersthatyourelookingatEntity);
                  if (enabled3 && !mc.thePlayer.isSwingInProgress) {
                     Entity entity2 = this.automaticallyhitplayersthatyourelookingatEntity;
                     if (!GuiZeroGuiZero.canAcceptString(entity2.getName())) {
                        mc.thePlayer.swingItem();
                     }
                  }
               }

               MovingObjectPosition movingObjectPosition = mc.objectMouseOver;
               if (movingObjectPosition.entityHit != null) {
                  MovingObjectPosition movingObjectPosition2 = mc.objectMouseOver;
                  if (movingObjectPosition2.typeOfHit == MovingObjectType.ENTITY) {
                     Entity entity3 = mc.objectMouseOver.entityHit;
                     boolean enabled4 = ZeroDayClient.triggerBotMinecraftHelper.canAcceptEntity(entity3);
                     if (enabled4) {
                        this.automaticallyhitplayersthatyourelookingatEntity = entity3;
                        boolean enabled5 = this.weaponsOnlySetting.isEnabled();
                        if (!enabled5
                           || mc.thePlayer.getHeldItem() != null
                              && (mc.thePlayer.getHeldItem().getItem() instanceof ItemSword || mc.thePlayer.getHeldItem().getItem() instanceof ItemAxe)) {
                           int value = mc.thePlayer.ticksExisted % 2;
                           if (value == 0) {
                              boolean timeElapsed = this.timerUtil.hasTimeElapsed((long)((1000.0) / this.cPSSetting.getRandomValue()), true);
                              if (timeElapsed) {
                                 double amountD;
                                 int value2 = (amountD = random.nextFloat() - (0.3)) == 0.0 ? 0 : (amountD < 0.0 ? -1 : 1);
                                 if (value2 < 0
                                    && mc.thePlayer.getHeldItem() != null
                                    && mc.thePlayer.getHeldItem().getItem() != null
                                    && mc.thePlayer.getHeldItem().getItem() instanceof ItemSword
                                    && this.autoBlockSetting.isEnabled()
                                    && !GuiZeroGuiZero.canAcceptString(entity3.getName())) {
                                    mc.thePlayer.setItemInUse(mc.thePlayer.getHeldItem(), mc.thePlayer.getHeldItem().getMaxItemUseDuration());
                                    this.resetState2();
                                 }

                                 boolean enabled6 = GuiZeroGuiZero.canAcceptString(entity3.getName());
                                 if (!enabled6 && !mc.thePlayer.isEating()) {
                                    ZeroDayClient.triggerBotMinecraftHelper.updateEntity(entity3);
                                    this.resetState2();
                                 }

                                 this.timerUtil.reset();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
   }
}
