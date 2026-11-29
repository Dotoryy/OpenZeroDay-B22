package intent.zeroday.ui.component;

import java.util.Arrays;

public final class GuiZeroGroundUtil extends GuiZeroMinecraftHelper {
   

   public GuiZeroGroundUtil(boolean enabled) {
      super();
      
      
      this.entries = Arrays.asList(0.0);
      this.updateFlag(enabled);
      this.tRUE = "On Ground";
   }

   public void updateFlag(boolean enabled) {
      this.entries.set(0, enabled ? 1.0 : 0.0);
   }

   

   public boolean isActive() {
      
      double amountD;
      int value = (amountD = this.entries.get(0) - (1.0)) == 0.0 ? 0 : (amountD < 0.0 ? -1 : 1);
      value = ((!((value) != 0)) ? 1 : 0);

      return (((value) & 1) != 0);
   }

   @Override
   public boolean isActive2() {
      
      boolean active = this.isActive();
      if (active == this.minecraft.thePlayer.onGround) {
            return true;
         }

         active = false;

      return active;
   }

   
}
