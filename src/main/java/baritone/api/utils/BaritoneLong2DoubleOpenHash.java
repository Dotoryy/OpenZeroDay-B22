package baritone.api.utils;
import baritone.api.movement.CalculationContext;


import baritone.api.utils.BetterBlockPos;
import baritone.pathing.BaritoneHelperCore;
import it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import java.util.Iterator;

public final class BaritoneLong2DoubleOpenHash {
   
   private transient Long2DoubleOpenHashMap long2DoubleOpenHashMap;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public BaritoneLong2DoubleOpenHash(IPlayerContext playerContext, BaritoneApi baritoneApi, CalculationContext calcContext) {
      this(baritoneApi, calcContext);
      
      
      
      
      Iterator iter = BaritoneHelperHandler.resolveList(playerContext).iterator();
      

      while (true) {
         Object target;
         if (!iter.hasNext()) {
            target = BaritoneHelperCore.a_;
            BaritoneHelperCore.a_.updateString("Favoring size: " + this.long2DoubleOpenHashMap.size());
               return;
         } else {
            target = iter.next();
         }

         BaritoneHelperHandler baritoneHelperHandler = (BaritoneHelperHandler)target;
         baritoneHelperHandler.updateLong2DoubleOpenHashMap(this.long2DoubleOpenHashMap);
      }
   }

   public boolean isActive() {
      return this.long2DoubleOpenHashMap.isEmpty();
   }

   public BaritoneLong2DoubleOpenHash(BaritoneApi baritoneApi2, CalculationContext calcContext) {
      
      this.long2DoubleOpenHashMap = new Long2DoubleOpenHashMap();
      this.long2DoubleOpenHashMap.defaultReturnValue(1.0);
      double value5 = calcContext.value5;
      
      if (value5 != 1.0) {
         BaritoneApi baritoneApi3 = baritoneApi2;
         if (baritoneApi2 == null) {
               return;
            }

            baritoneApi3 = baritoneApi2;

         baritoneApi3.getList2().forEach((BetterBlockPos pos2) -> this.handleDistance(value5, pos2));
      }
   }

   private void handleDistance(double amountD, BetterBlockPos pos) {
      this.long2DoubleOpenHashMap.put(BetterBlockPos.longHash2(pos), amountD);
   }

   

   public double resolveDistance(long timestampMs) {
      return this.long2DoubleOpenHashMap.get(timestampMs);
   }

   
}
