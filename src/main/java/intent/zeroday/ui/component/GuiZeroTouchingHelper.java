package intent.zeroday.ui.component;

import java.util.Arrays;

public final class GuiZeroTouchingHelper extends GuiZeroMinecraftHelper {
   

   

   @Override
   public boolean isActive2() {
      
      boolean active = this.isActive();
      if (active == this.minecraft.thePlayer.isCollidedHorizontally) {
            return true;
         }

         active = false;

      return active;
   }

   

   public boolean isActive() {
      
      double amountD;
      int value = (amountD = this.entries.get(0) - (1.0)) == 0.0 ? 0 : (amountD < 0.0 ? -1 : 1);
      value = ((!((value) != 0)) ? 1 : 0);

      return (((value) & 1) != 0);
   }

   public GuiZeroTouchingHelper(boolean enabled) {
      super();
      
      
      this.entries = Arrays.asList(0.0);
      this.updateFlag(enabled);
      this.tRUE = "Touching Wall";
   }

   public void updateFlag(boolean enabled) {
      this.entries.set(0, enabled ? 1.0 : 0.0);
   }
}
