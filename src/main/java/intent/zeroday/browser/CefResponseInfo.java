package intent.zeroday.browser;

import org.cef.misc.IntRef;
import org.cef.misc.StringRef;
import org.cef.network.CefResponse;

public final class CefResponseInfo implements ICefResponseInfo {
   private transient IntRef intRef;
   private transient CefResponse cefResponse;
   private transient StringRef stringRef;

   @Override
   public void updateString2(String str) {
      this.cefResponse.setMimeType(str);
   }

   @Override
   public void updateString(String str) {
      this.cefResponse.setStatusText(str);
   }

   @Override
   public void updateIndex(int value) {
      this.cefResponse.setStatus(value);
   }

   @Override
   public void updateIndex2(int value) {
      this.intRef.set(value);
   }

   @Override
   public void updateString3(String str) {
      this.stringRef.set(str);
   }

   public CefResponseInfo(CefResponse cefResponse2, IntRef intRef2, StringRef stringRef2) {
      this.cefResponse = cefResponse2;
      this.intRef = intRef2;
      this.stringRef = stringRef2;
   }
}
