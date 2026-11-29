package intent.zeroday.irc.protocol;


public final class IrcConnectionHelper {
   private transient String nameText;
   private transient String nameText2;
   private transient String nameText3;

   public int resolveIndex(Object target) {
      
      byte byteData = ((byte) ((target instanceof IrcConnectionHelper) ? 1 : 0));
      if (byteData != 0) {
            IrcConnectionHelper ircConnectionHelper = (IrcConnectionHelper)target;
            return ircConnectionHelper.nameText2.compareTo(this.nameText2);
         }

         byteData = -1;

      return byteData;
   }

   public boolean isActive() {
      
      int value = this.nameText3.indexOf(64);
      if (value >= 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   @Override
   public int hashCode() {
      return this.nameText2.hashCode();
   }

   public String getNameText3() {
      return this.nameText3;
   }

   public String getNameText() {
      return this.nameText;
   }

   public boolean canAcceptString(String str) {
      return str.toLowerCase().equals(this.nameText2);
   }

   public IrcConnectionHelper(String nameText3, String nameText) {
      this.nameText3 = nameText3;
      this.nameText = nameText;
      this.nameText2 = nameText.toLowerCase();
   }

   @Override
   public String toString() {
      return this.getNameText3() + this.getNameText();
   }

   public boolean isActive2() {
      return this.nameText3.indexOf(43) >= 0;
   }

   @Override
   public boolean equals(Object target) {
      
      boolean matchesType = target instanceof IrcConnectionHelper;
      if (matchesType) {
            IrcConnectionHelper ircConnectionHelper2 = (IrcConnectionHelper)target;
            return ircConnectionHelper2.nameText2.equals(this.nameText2);
         }

         matchesType = false;

      return matchesType;
   }
}
