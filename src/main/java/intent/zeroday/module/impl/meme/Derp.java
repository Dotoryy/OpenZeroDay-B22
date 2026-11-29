package intent.zeroday.module.impl.meme;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.module.impl.player.MinerBot;

public final class Derp extends Module {
   public transient float moving;
   public static boolean activeState = false;
   public transient float factor;

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public Derp() {
      super("Derp", "Derp out your head server side.", 0, -37376, Category.MEME);
      
      
      
      this.updateModuleStateTypeArray(Module$StateType.NCP, Module$StateType.AAC);
      this.updateState13();
   }

   public void onMotion(EventMotion eventMotion) {
      
      if (eventMotion.getState() == EventState.PRE) {
         float amountF;
         int value = (amountF = KillAura.resolveAngle(0.0, 20.0) - 3.0F) == 0.0F ? 0 : (amountF < 0.0F ? -1 : 1);
         if (value <= 0) {
               return;
            }

            value = ((mc.thePlayer.isMoving()) ? 1 : 0);

         if (value == 0) {
            this.moving = (float)MinerBot.transformDistance(
               this.moving + KillAura.resolveAngle((-50.0), 50.0), (-180.0), 180.0
            );
            eventMotion.setYaw(this.moving);
         }

         this.factor = (float)MinerBot.transformDistance(this.factor + KillAura.resolveAngle((-50.0), 50.0), (-90.0), 90.0);
         eventMotion.setPitch(this.factor);
         this.resetState2();
      }
   }
}
