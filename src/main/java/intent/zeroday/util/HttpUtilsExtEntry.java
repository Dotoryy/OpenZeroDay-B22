package intent.zeroday.util;

import java.io.IOException;

public final class HttpUtilsExtEntry {
   public transient String nameText;
   public transient String nameText2;

   public String getNameText2() {
      return this.nameText2;
   }

   public String getNameText() {
      return this.nameText;
   }

   public HttpUtilsExtEntry(String nameText2, String nameText) {
      this.nameText2 = nameText2;
      this.nameText = nameText;
   }

   public HttpUtilsExtHelper getHttpUtilsExtHelper() throws ExceptionUtil, IOException {
      
      
      return HttpUtilsExtHelper.resolveHttpUtilsExtHelper(this.getNameText2(), this.getNameText());
   }
}
