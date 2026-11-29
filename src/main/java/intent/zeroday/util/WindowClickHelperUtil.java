package intent.zeroday.util;

public final class WindowClickHelperUtil {
   public transient int count;
   public transient int count2;
   public transient int count3;
   public transient int count4;

   @Override
   public String toString() {
      return "WindowClick [window="
         + this.count3
         + ", slot="
         + this.count
         + ", button="
         + this.count4
         + ", clickType="
         + this.count2
         + "]";
   }

   public WindowClickHelperUtil(int count3, int count, int count4, int count2) {
      this.count3 = count3;
      this.count = count;
      this.count4 = count4;
      this.count2 = count2;
   }
}
