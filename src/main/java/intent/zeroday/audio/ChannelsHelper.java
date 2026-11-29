package intent.zeroday.audio;


public final class ChannelsHelper {
   public static int count;
   public static ChannelsHelper channelsHelper;
   public static int count2;
   
   
   
   public static int count3;
   public static int count4;
   public static ChannelsHelper channelsHelper2;
   private transient int count5;
   public static ChannelsHelper channelsHelper3;
   public static ChannelsHelper channelsHelper4;

   private ChannelsHelper(int count5) {
      
      this.count5 = count5;
      if (count5 < 0 || count5 > 3) {
         throw new IllegalArgumentException("channels");
      }
   }

   

   static {
      channelsHelper2 = new ChannelsHelper(1);
      channelsHelper4 = new ChannelsHelper(2);
      channelsHelper = new ChannelsHelper(0);
      channelsHelper3 = new ChannelsHelper(3);
   }




   @Override
   public boolean equals(Object target) {
      
      boolean enabled = false;
      
      boolean matchesType = target instanceof ChannelsHelper;
      if (matchesType) {
            ChannelsHelper channelsHelper5 = (ChannelsHelper)target;
            enabled = channelsHelper5.count5 == this.count5;
         }

         matchesType = enabled;

      return matchesType;
   }

   public int getIndex() {
      
      int count5 = this.count5;
      count5 = this.count5 == 0 ? 2 : 1;

      return count5;
   }

   @Override
   public int hashCode() {
      return this.count5;
   }

   public static final ChannelsHelper resolveChannelsHelper(int value) {
      
      switch (value) {
         case 0:
            return channelsHelper;
         case 1:
            return channelsHelper2;
         case 2:
            return channelsHelper4;
         case 3:
            return channelsHelper3;
         default:
            throw new IllegalArgumentException("Invalid channel code: " + value);
      }
   }

   public int getCount5() {
      return this.count5;
   }

   
}
