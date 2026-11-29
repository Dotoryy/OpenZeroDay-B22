package intent.zeroday.browser;

import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.callback.CefSchemeHandlerFactory;
import org.cef.handler.CefResourceHandler;
import org.cef.network.CefRequest;

public final class CefSchemeHandlerHelper implements CefSchemeHandlerFactory {
   private transient Class<? extends ICefResourceProvider> componentRef;

   @Override
   public CefResourceHandler create(CefBrowser cefBrowser, CefFrame cefFrame, String str, CefRequest cefRequest) {
      try {
         return new CefResourceHandlerHelper(this.componentRef.newInstance());
      } catch (Throwable err) {
         err.printStackTrace();
         return null;
      }
   }

   public CefSchemeHandlerHelper(Class targetClass, CefSchemeHandlerHelper cefSchemeHandlerHelper) {
      this(targetClass);
   }

   private CefSchemeHandlerHelper(Class<? extends ICefResourceProvider> componentRef) {
      this.componentRef = componentRef;
   }
}
