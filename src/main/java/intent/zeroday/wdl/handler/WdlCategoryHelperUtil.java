package intent.zeroday.wdl.handler;

import net.minecraft.client.resources.I18n;

public final class WdlCategoryHelperUtil extends WdlCategoryHelper {
   public transient String nameText2;

   @Override
   public String getString() {
      
      return I18n.format(this.nameText2);
   }

   public WdlCategoryHelperUtil(String str, String nameText2) {
      super(str);
      this.nameText2 = nameText2;
   }
}
