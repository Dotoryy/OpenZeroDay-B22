package baritone.api.movement;

import net.minecraft.world.border.WorldBorder;

public final class PathFavoring {
   private transient double coordVal;
   private transient double coordVal2;
   private transient double coordVal3;
   private transient double coordVal4;

   public boolean canAcceptIndex(int value, int value2) {
      return value + 1 > this.coordVal3 && value < this.coordVal4 && value2 + 1 > this.coordVal2 && value2 < this.coordVal;
   }

   public PathFavoring(WorldBorder worldBorder) {
      
      
      
      
      
      this.coordVal3 = worldBorder.minX();
      this.coordVal4 = worldBorder.maxX();
      this.coordVal2 = worldBorder.minZ();
      this.coordVal = worldBorder.maxZ();
   }

   public boolean canAcceptIndex2(int value, int value2) {
      
      double amountD;
      int value3 = (amountD = value - this.coordVal3) == 0.0 ? 0 : (amountD < 0.0 ? -1 : 1);
      if (value3 > 0 && value + 1 < this.coordVal4 && value2 > this.coordVal2 && value2 + 1 < this.coordVal) {
            return true;
         }

         value3 = 0;

      return (((value3) & 1) != 0);
   }
}
