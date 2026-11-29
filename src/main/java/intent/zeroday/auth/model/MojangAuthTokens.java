package intent.zeroday.auth.model;

public final class MojangAuthTokens {
   public transient String nameText;
   public transient String nameText2;
   public transient String nameText3;
   public transient String nameText4;

   public boolean isActive() {
      return this.nameText2 != null;
   }

   public MojangAuthTokens(String nameText2, String nameText, String nameText4, String nameText3) {
      this.nameText2 = nameText2;
      this.nameText = nameText;
      this.nameText4 = nameText4;
      this.nameText3 = nameText3;
   }

   public MojangAuthTokens() {
   }
}
