package intent.zeroday.util;
import intent.zeroday.wdl.handler.WDLManagerEnumChat;
import intent.zeroday.wdl.handler.WdlCategoryHelper;



public final class MessageRegistratHelper {
   public transient String nameText;
   public transient WdlCategoryHelper wdlCategoryHelper;
   public transient WDLManagerEnumChat wdlManagerEnumChat;

   @Override
   public String toString() {
      return "MessageRegistration [name=" + this.nameText + ", type=" + this.wdlManagerEnumChat + ", category=" + this.wdlCategoryHelper + "]";
   }

   @Override
   public boolean equals(Object target) {
      MessageRegistratHelper messageRegistratHelper = this;
         if (messageRegistratHelper == target) {
            return true;
         }

         Object target2 = target;
         if (target2 == null) {
            return false;
         }

         Object target3 = target;
         if (!(target3 instanceof MessageRegistratHelper)) {
            return false;
         }

         MessageRegistratHelper messageRegistratHelper2 = (MessageRegistratHelper)target;
         String nameText = this.nameText;
         if (nameText == null) {
            if (messageRegistratHelper2.nameText != null) {
               return false;
            }
         } else if (!this.nameText.equals(messageRegistratHelper2.nameText)) {
            return false;
         }

         WdlCategoryHelper wdlCategoryHelper2 = this.wdlCategoryHelper;
         if (wdlCategoryHelper2 == null) {
            if (messageRegistratHelper2.wdlCategoryHelper != null) {
               return false;
            }
         } else if (!this.wdlCategoryHelper.equals(messageRegistratHelper2.wdlCategoryHelper)) {
            return false;
         }

         WDLManagerEnumChat wdlManagerEnumChat2 = this.wdlManagerEnumChat;
         if (wdlManagerEnumChat2 == null) {
            if (messageRegistratHelper2.wdlManagerEnumChat != null) {
               return false;
            }
         } else {
            boolean enabled = this.wdlManagerEnumChat.equals(messageRegistratHelper2.wdlManagerEnumChat);
            if (!enabled) {
               return false;
            }
         }

         return true;
   }

   public MessageRegistratHelper(String nameText, WDLManagerEnumChat wdlManagerEnumChat3, WdlCategoryHelper wdlCategoryHelper3) {
      this.nameText = nameText;
      this.wdlManagerEnumChat = wdlManagerEnumChat3;
      this.wdlCategoryHelper = wdlCategoryHelper3;
   }

   @Override
   public int hashCode() {
      int value = 1;
      value = 31 * value + (this.nameText == null ? 0 : this.nameText.hashCode());
      value = 31 * value + (this.wdlCategoryHelper == null ? 0 : this.wdlCategoryHelper.hashCode());
      return 31 * value + (this.wdlManagerEnumChat == null ? 0 : this.wdlManagerEnumChat.hashCode());
   }
}
