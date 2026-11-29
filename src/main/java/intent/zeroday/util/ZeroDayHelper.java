package intent.zeroday.util;

public final class ZeroDayHelper {
   private transient String nameText;
   private transient String nameText2;
   private transient String nameText3;

   public String getNameText2() {
      return this.nameText2;
   }

   public String getNameText() {
      return this.nameText;
   }

   public ZeroDayHelper(String nameText, String nameText2, String nameText3) {
      this.nameText = nameText;
      this.nameText2 = nameText2;
      this.nameText3 = nameText3;
   }

   public String getNameText3() {
      return this.nameText3;
   }
}
