package intent.zeroday.ui.component;

import java.util.Arrays;

public final class GuiZeroMovingHelper extends GuiZeroMinecraftHelper {
   

   public boolean isActive() {
      
      double amountD;
      int value = (amountD = this.entries.get(0) - (1.0)) == 0.0 ? 0 : (amountD < 0.0 ? -1 : 1);
      value = ((!((value) != 0)) ? 1 : 0);

      return (((value) & 1) != 0);
   }

   public GuiZeroMovingHelper(boolean enabled) {
      super();
      
      
      this.entries = Arrays.asList(0.0);
      this.updateFlag(enabled);
      this.tRUE = "Is Moving";
   }

   

   @Override
   public boolean isActive2() {
      
      boolean moving = this.minecraft.thePlayer.isMoving();
      if (moving == this.isActive()) {
            return true;
         }

         moving = false;

      return moving;
   }

   public void updateFlag(boolean enabled) {
      this.entries.set(0, enabled ? 1.0 : 0.0);
   }

   
}
