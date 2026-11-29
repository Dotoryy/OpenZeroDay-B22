package intent.zeroday.browser;
import intent.zeroday.util.GuiClientApiUtil;


import org.cef.browser.CefBrowser;
import org.cef.browser.CefBrowserOsr;
import org.cef.browser.CefFrame;
import org.cef.callback.CefQueryCallback;
import org.cef.handler.CefMessageRouterHandlerAdapter;

public final class CefMessageRouterHelper extends CefMessageRouterHandlerAdapter {
   private transient GuiClientApiUtil guiClientApiUtil;

   @Override
   public boolean onQuery(CefBrowser cefBrowser, CefFrame cefFrame, long timestampMs, String str, boolean enabled, CefQueryCallback cefQueryCallback, long timestampMs2) {
      
      return this.guiClientApiUtil.canAcceptGuiClientApiHelper((CefBrowserOsr)cefBrowser, timestampMs, str, enabled, new CefQueryCallbackAdapter(cefQueryCallback));
   }

   public CefMessageRouterHelper(GuiClientApiUtil guiClientApiUtil2) {
      this.guiClientApiUtil = guiClientApiUtil2;
   }

   @Override
   public void onQueryCanceled(CefBrowser cefBrowser2, CefFrame cefFrame2, long timestampMs) {
      this.guiClientApiUtil.handleGuiClientApiHelper4((CefBrowserOsr)cefBrowser2, timestampMs);
   }
}
