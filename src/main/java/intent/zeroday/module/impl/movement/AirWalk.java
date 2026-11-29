package intent.zeroday.module.impl.movement;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;

public final class AirWalk extends Module {
   
   
   public static boolean activeState;
   
   transient double targetY;

   static {
      activeState = false;
   }




   public AirWalk() {
      super("AirWalk", "Walk on air as if it's ground.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.updateModuleStateTypeArray(Module$StateType.NONE);
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
      this.targetY = mc.thePlayer.posY;
      mc.thePlayer.setPosition(mc.thePlayer.posX, mc.thePlayer.posY + (0.01), mc.thePlayer.posZ);
      this.resetState2();
   }

   @Override
   public void updateState() {
      
      if (this.isEnabled()) {
         this.resetState2();
         if (mc.thePlayer.posY <= this.targetY) {
            mc.thePlayer.onGround = true;
            mc.thePlayer.motionY = 0.0;
         } else {
            mc.thePlayer.onGround = false;
         }
      }
   }

   

   @Override
   public void onDisable() {
      activeState = false;
      mc.thePlayer.capabilities.isFlying = false;
   }
}
