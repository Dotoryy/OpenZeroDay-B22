package intent.zeroday.ui.component;

import java.util.Arrays;
import net.minecraft.util.BlockPos;

public final class GuiZeroSolidHelper extends GuiZeroMinecraftHelper {
   

   

   

   public void updateFlag(boolean enabled) {
      this.entries.set(0, enabled ? 1.0 : 0.0);
   }

   public boolean isActive() {
      
      double amountD;
      int value = (amountD = this.entries.get(0) - (1.0)) == 0.0 ? 0 : (amountD < 0.0 ? -1 : 1);
      value = ((!((value) != 0)) ? 1 : 0);

      return (((value) & 1) != 0);
   }

   public GuiZeroSolidHelper(boolean enabled) {
      super();
      
      
      this.entries = Arrays.asList(0.0);
      this.updateFlag(enabled);
      this.tRUE = "Solid Block Below";
   }

   @Override
   public boolean isActive2() {
      
      

      boolean fullCube = this.minecraft
         .theWorld
         .getBlockState(new BlockPos(this.minecraft.thePlayer.posX, this.minecraft.thePlayer.posY - (0.1), this.minecraft.thePlayer.posZ))
         .getBlock()
         .isFullCube();
      boolean active = this.isActive();
      boolean enabled = active;
      if (fullCube) {
         boolean opaqueCube = this.minecraft
            .theWorld
            .getBlockState(
               new BlockPos(this.minecraft.thePlayer.posX, this.minecraft.thePlayer.posY - (0.1), this.minecraft.thePlayer.posZ)
            )
            .getBlock()
            .isOpaqueCube();
         boolean enabled2 = active;
         enabled = enabled2;
         if (opaqueCube) {
            return enabled2;
         }
      }

      return !enabled;
   }
}
