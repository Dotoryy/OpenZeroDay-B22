package intent.zeroday.module.impl.movement;

import intent.zeroday.event.impl.EventPlayerMove;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;

public final class WallRun extends Module {
   public transient boolean runreallyfastwhenagainstawallAACField;
   public static boolean activeState = false;

   public WallRun() {
      super("WallRun", "Run really fast when against a wall (AAC).", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.runreallyfastwhenagainstawallAACField = false;
      this.setDisplayName("WallRun \u00a77AAC");
      this.updateModuleStateTypeArray(Module$StateType.AAC);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      
      activeState = false;
      super.onDisable();
   }

   public void onPlayerMove(EventPlayerMove eventPlayerMove) {
      
      if (mc.thePlayer.onGround && !mc.gameSettings.keyBindJump.pressed && mc.thePlayer.isCollidedHorizontally) {
         this.resetState();
         this.resetState2();
         this.runreallyfastwhenagainstawallAACField = false;
      } else if (mc.thePlayer.moveForward > 0.0F && !this.runreallyfastwhenagainstawallAACField) {
         mc.thePlayer.setSpeed(0.15F);
         this.resetState2();
         this.runreallyfastwhenagainstawallAACField = true;
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }


   public void resetState() {
      mc.thePlayer.motionX *= 1.87;
      mc.thePlayer.motionZ *= 1.87;
   }
}
