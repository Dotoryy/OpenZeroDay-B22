package intent.zeroday.browser;

import org.cef.callback.CefQueryCallback;

public final class CefQueryCallbackAdapter implements ICefQueryCallback {
   private transient CefQueryCallback cefQueryCallback;

   @Override
   public void handleIndex(int value, String str) {
      this.cefQueryCallback.failure(value, str);
   }

   public CefQueryCallbackAdapter(CefQueryCallback cefQueryCallback2) {
      this.cefQueryCallback = cefQueryCallback2;
   }

   @Override
   public void updateString(String str) {
      this.cefQueryCallback.success(str);
   }
}
