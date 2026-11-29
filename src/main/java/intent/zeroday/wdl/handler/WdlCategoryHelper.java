package intent.zeroday.wdl.handler;


public abstract class WdlCategoryHelper {
   public transient String nameText;
   public static WdlCategoryHelper corerecommendedWdlCategoryHelper = new WdlCategoryHelperUtil("CORE_RECOMMENDED", "wdl.messages.category.core_recommended");
   public static WdlCategoryHelper coredebugWdlCategoryHelper = new WdlCategoryHelperUtil("CORE_DEBUG", "wdl.messages.category.core_debug");

   @Override
   public boolean equals(Object target) {
      WdlCategoryHelper wdlCategoryHelper = this;
         if (wdlCategoryHelper == target) {
            return true;
         }

         if (target == null) {
            return false;
         }

         Class targetClass = this.getClass();
         if (targetClass != target.getClass()) {
            return false;
         }

         WdlCategoryHelper wdlCategoryHelper2 = (WdlCategoryHelper)target;
         String nameText = this.nameText;
         if (nameText == null) {
            if (wdlCategoryHelper2.nameText != null) {
               return false;
            }
         } else {
            boolean enabled = this.nameText.equals(wdlCategoryHelper2.nameText);
            if (!enabled) {
               return false;
            }
         }

         return true;
   }

   public WdlCategoryHelper(String nameText) {
      this.nameText = nameText;
   }

   public abstract String getString();

   @Override
   public String toString() {
      
      return "MessageTypeCategory [internalName=" + this.nameText + ", displayName=" + this.getString() + "]";
   }

   @Override
   public int hashCode() {
      byte byteData = 1;
      return 31 * byteData + (this.nameText == null ? 0 : this.nameText.hashCode());
   }
}
