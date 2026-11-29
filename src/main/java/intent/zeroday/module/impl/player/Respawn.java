package intent.zeroday.module.impl.player;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class Respawn extends Module {
   public static boolean activeState;
   
   
   

   @Override
   public void onEnable() {
      activeState = true;
   }

   public Respawn() {
      super("Respawn", "Automatically respawn when dead.", 0, -13638656, Category.PLAYER);
      
      
      
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   

   static {
      activeState = false;
   }




   @Override
   public void updateState() {
      
      
      byte byteData = ((byte) ((this.isEnabled()) ? 1 : 0));
      if (byteData == 0) {
            return;
         }

         float amountF;
         byteData = (byte)((amountF = mc.thePlayer.getHealth() - 0.0F) == 0.0F ? 0 : (amountF < 0.0F ? -1 : 1));

      if (byteData <= 0) {
         mc.thePlayer.respawnPlayer();
         this.resetState2();
      }
   }
}
