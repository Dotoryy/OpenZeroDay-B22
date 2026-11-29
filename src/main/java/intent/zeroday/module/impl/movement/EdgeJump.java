package intent.zeroday.module.impl.movement;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class EdgeJump extends Module {
   public static boolean activeState = false;

   @Override
   public void updateState() {
      
      boolean enabled = this.isEnabled();
         if (enabled) {
            boolean hasMotionZ = Speed.hasMotionZ;
            if (!hasMotionZ) {
               boolean onGround = mc.thePlayer.onGround;
               if (onGround) {
                  boolean sneaking = mc.thePlayer.isSneaking();
                  if (!sneaking) {
                     boolean pressed = mc.gameSettings.keyBindSneak.pressed;
                     if (!pressed
                        && mc.theWorld
                           .getCollidingBoundingBoxes(
                              mc.thePlayer,
                              mc.thePlayer
                                 .getEntityBoundingBox()
                                 .offset(0.0, (-0.5), 0.0)
                                 .expand((-0.001), 0.0, (-0.001))
                           )
                           .isEmpty()) {
                        mc.thePlayer.jump();
                        this.resetState2();
                     }
                  }
               }
            }
         }
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public EdgeJump() {
      super("EdgeJump", "Parkour off the edge of a block.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.updateState13();
   }
}
