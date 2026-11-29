package intent.zeroday.module.impl.zerodays;

import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ClampedNumberSetting;
import intent.zeroday.setting.impl.NumberSetting;
import java.util.Random;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;

public final class Velocity extends Module {
   public transient BooleanSetting affectVelocitySetting;
   public static boolean activeState = false;
   public transient ClampedNumberSetting horizontalSetting;
   public transient BooleanSetting affectExplosionsSetting;
   public transient NumberSetting chanceSetting;
   public transient BooleanSetting reverseSetting;
   transient Random highlycustomizablewaytoreduceoreliminateknockbackRandom;
   public transient ClampedNumberSetting verticalSetting;

   public Velocity() {
      super("Velocity", "Highly customizable way to reduce or eliminate knockback.", 0, -16711775, Category.ZERODAYS);
      
      
      
      this.highlycustomizablewaytoreduceoreliminateknockbackRandom = new Random();
      this.chanceSetting = new NumberSetting("Chance", 100.0, 0.0, 100.0, 1.0, "%", this);
      this.horizontalSetting = new ClampedNumberSetting("Horizontal", 0.0, 30.0, 0.0, 100.0, 1.0, "%", this);
      this.verticalSetting = new ClampedNumberSetting("Vertical", 0.0, 50.0, 0.0, 100.0, 1.0, "%", this);
      this.reverseSetting = new BooleanSetting("Reverse", false, this);
      this.affectExplosionsSetting = new BooleanSetting("Affect Explosions", true, this);
      this.affectVelocitySetting = new BooleanSetting("Affect Velocity", true, this);
      this.updateModuleStateTypeArray(
         Module$StateType.NCP, Module$StateType.AAC, Module$StateType.CUBECRAFT, Module$StateType.GWEN, Module$StateType.WATCHDOG
      );
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public void onPacket(EventPacket eventPacket) {
      
      boolean condition = (int)this.horizontalSetting.coordVal3 == (int)this.horizontalSetting.coordVal;
      boolean condition2 = (int)this.verticalSetting.coordVal3 == (int)this.verticalSetting.coordVal;
      String str = "H: "
         + (
            condition
               ? (int)this.horizontalSetting.coordVal3 + "% "
               : (int)this.horizontalSetting.coordVal3 + "% < " + (int)this.horizontalSetting.coordVal + "% "
         )
         + "V: "
         + (
            condition2
               ? (int)this.verticalSetting.coordVal3 + "%"
               : (int)this.verticalSetting.coordVal3 + "% < " + (int)this.verticalSetting.coordVal + "%"
         );
      this.setDisplayName("Velocity \u00a77" + str + ((int)this.chanceSetting.getValue() == 100 ? "" : " | C: " + (int)this.chanceSetting.getValue() + "%"));
      if (this.affectVelocitySetting.isActive()
         && eventPacket.getPacket() instanceof S12PacketEntityVelocity
         && this.highlycustomizablewaytoreduceoreliminateknockbackRandom.nextInt(100) < this.chanceSetting.getValue()) {
         S12PacketEntityVelocity s12PacketEntityVelocity = (S12PacketEntityVelocity)eventPacket.getPacket();
         if (mc.theWorld.getEntityByID(s12PacketEntityVelocity.getEntityID()) == mc.thePlayer) {
            double amountD = this.verticalSetting.getRandomValue() / (100.0);
            double amountD2 = this.horizontalSetting.getRandomValue() / (100.0);
            if (this.reverseSetting.isEnabled()) {
               s12PacketEntityVelocity.motionX = (int)(s12PacketEntityVelocity.getMotionX() * -amountD2);
               s12PacketEntityVelocity.motionY = (int)(s12PacketEntityVelocity.getMotionY() * amountD);
               s12PacketEntityVelocity.motionZ = (int)(s12PacketEntityVelocity.getMotionZ() * -amountD2);
            } else {
               s12PacketEntityVelocity.motionX = (int)(s12PacketEntityVelocity.getMotionX() * amountD2);
               s12PacketEntityVelocity.motionY = (int)(s12PacketEntityVelocity.getMotionY() * amountD);
               s12PacketEntityVelocity.motionZ = (int)(s12PacketEntityVelocity.getMotionZ() * amountD2);
            }

            if (this.chanceSetting.getValue() >= 100.0
               && this.horizontalSetting.getRandomValue() == 0.0
               && this.verticalSetting.getRandomValue() == 0.0) {
               eventPacket.setCancelled(true);
            }

            this.resetState2();
         }
      }

      if (this.affectExplosionsSetting.isActive()
         && eventPacket.getPacket() instanceof S27PacketExplosion
         && this.highlycustomizablewaytoreduceoreliminateknockbackRandom.nextInt(100) < this.chanceSetting.getValue()) {
         S27PacketExplosion s27PacketExplosion = (S27PacketExplosion)eventPacket.getPacket();
         double amountD3 = this.verticalSetting.getRandomValue() / (100.0);
         double amountD4 = this.horizontalSetting.getRandomValue() / (100.0);
         if (this.reverseSetting.isEnabled()) {
            s27PacketExplosion.floatValue = (int)(s27PacketExplosion.getFloatValue() * -amountD4);
            s27PacketExplosion.floatValue2 = (int)(s27PacketExplosion.getFloatValue2() * amountD3);
            s27PacketExplosion.floatValue3 = (int)(s27PacketExplosion.getFloatValue3() * -amountD4);
         } else {
            s27PacketExplosion.floatValue = (int)(s27PacketExplosion.getFloatValue() * amountD4);
            s27PacketExplosion.floatValue2 = (int)(s27PacketExplosion.getFloatValue2() * amountD3);
            s27PacketExplosion.floatValue3 = (int)(s27PacketExplosion.getFloatValue3() * amountD4);
         }

         this.resetState2();
         eventPacket.setCancelled(true);
      }
   }
}
