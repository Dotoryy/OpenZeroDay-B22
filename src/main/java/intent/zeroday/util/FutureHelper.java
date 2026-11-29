package intent.zeroday.util;

import net.minecraft.util.BlockPos;

public final class FutureHelper {
   private transient BlockPos blockPos;
   private transient String nameText;
   private transient long lastTimeMs;
   
   private transient int count;

   private FutureHelper(long lastTimeMs, int count, String nameText, BlockPos pos) {
      
      this.lastTimeMs = lastTimeMs;
      this.count = count;
      this.nameText = nameText;
      this.blockPos = pos;
      System.out.println("Future inventory created " + lastTimeMs + " " + count + " " + nameText + " " + pos);
   }

   public static final int resolveIndex(FutureHelper futureHelper) {
      return futureHelper.count;
   }

   

   public FutureHelper(long timestampMs, int value, String str, BlockPos pos2, FutureHelper futureHelper2) {
      this(timestampMs, value, str, pos2);
      
      
   }

   public static final long resolveTime(FutureHelper futureHelper3) {
      return futureHelper3.lastTimeMs;
   }

   

   public static final String resolveString(FutureHelper futureHelper4) {
      return futureHelper4.nameText;
   }

   public static final BlockPos resolveBlockPos(FutureHelper futureHelper5) {
      return futureHelper5.blockPos;
   }
}
