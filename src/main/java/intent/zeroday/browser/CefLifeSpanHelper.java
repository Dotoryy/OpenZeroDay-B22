package intent.zeroday.browser;
import intent.zeroday.util.HttpUtilsExt;


import org.cef.browser.CefBrowser;
import org.cef.handler.CefLifeSpanHandlerAdapter;

public final class CefLifeSpanHelper extends CefLifeSpanHandlerAdapter {
   public transient HttpUtilsExt httpUtilsExt;

   public CefLifeSpanHelper(HttpUtilsExt httpUtilsExt2) {
      super();
      this.httpUtilsExt = httpUtilsExt2;
      
   }

   @Override
   public boolean doClose(CefBrowser cefBrowser) {
      cefBrowser.close(true);
      return false;
   }
}
