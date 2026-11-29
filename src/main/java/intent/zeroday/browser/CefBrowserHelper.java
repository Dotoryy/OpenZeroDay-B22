package intent.zeroday.browser;
import intent.zeroday.util.GuiClientApiEntry;


import org.cef.browser.CefBrowser;
import org.cef.browser.CefBrowserOsr;

public final class CefBrowserHelper {
   private transient CefBrowser cefBrowser;
   private static int[] intValueArray;
   private transient BrowserPageState browserPageState;
   private transient String nameText;

   public static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }

      int[] intValArr = new int[BrowserPageState.values().length];

      try {
         intValArr[BrowserPageState.ADDRESS_CHANGE.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[BrowserPageState.STATUS_MESSAGE.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[BrowserPageState.TITLE_CHANGE.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      try {
         intValArr[BrowserPageState.TOOLTIP.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError4) {
      }

      intValueArray = intValArr;
      return intValArr;
   }

   private CefBrowserHelper(CefBrowser cefBrowser2, String nameText, BrowserPageState browserPageState) {
      this.cefBrowser = cefBrowser2;
      this.nameText = nameText;
      this.browserPageState = browserPageState;
   }

   public static final void handleCefBrowserHelper(CefBrowserHelper cefBrowserHelper, GuiClientApiEntry guiClientApiEntry) {
      
      
      cefBrowserHelper.updateGuiClientApiEntry(guiClientApiEntry);
   }

   private void updateGuiClientApiEntry(GuiClientApiEntry guiClientApiEntry2) {
      
      
      
      switch (getIndexArray()[this.browserPageState.ordinal()]) {
         case 1:
            guiClientApiEntry2.handleGuiClientApiHelper3((CefBrowserOsr)this.cefBrowser, this.nameText);
            break;
         case 2:
            guiClientApiEntry2.handleGuiClientApiHelper((CefBrowserOsr)this.cefBrowser, this.nameText);
            break;
         case 3:
            guiClientApiEntry2.handleGuiClientApiHelper5((CefBrowserOsr)this.cefBrowser, this.nameText);
            break;
         case 4:
            guiClientApiEntry2.handleGuiClientApiHelper2((CefBrowserOsr)this.cefBrowser, this.nameText);
      }
   }

   public CefBrowserHelper(CefBrowser cefBrowser3, String str, BrowserPageState browserPageState, CefBrowserHelper cefBrowserHelper2) {
      this(cefBrowser3, str, browserPageState);
   }
}
