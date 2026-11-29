package intent.zeroday.browser;
import intent.zeroday.util.GuiClientApiEntry;


import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.entity.Entity;
import org.cef.CefSettings.LogSeverity;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.handler.CefDisplayHandler;

public final class CefDisplayHandlerListener implements CefDisplayHandler {
   private transient ArrayList<CefBrowserHelper> entries;
   private transient ArrayList<GuiClientApiEntry> entries2 = new ArrayList<>();

   public void updateGuiClientApiEntry(GuiClientApiEntry guiClientApiEntry) {
      this.entries2.add(guiClientApiEntry);
   }

   @Override
   public void onAddressChange(CefBrowser cefBrowser, CefFrame cefFrame, String str) {
      synchronized (this.entries) {
         this.entries.add(new CefBrowserHelper(cefBrowser, str, BrowserPageState.ADDRESS_CHANGE, null));
      }
   }

   public CefDisplayHandlerListener() {
      this.entries = new ArrayList<>();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void updateState() {
      
      
      Entity[] entityArr = null;
      ArrayList entries = this.entries;
      synchronized (this.entries){} // $VF: monitorenter 
      Entity[] entityArr2 = entityArr;

      try {
         Object target;
         if (this.entries.isEmpty()) {
            target = entries;
            if (entityArr2 == null) {
               // $VF: monitorexit
               return;
            }
         } else {
            target = this.entries.remove(0);
         }

         while (true) {
            CefBrowserHelper cefBrowserHelper = (CefBrowserHelper)target;
            Iterator iter = this.entries2.iterator();
            

            while (iter.hasNext()) {
               GuiClientApiEntry guiClientApiEntry2 = (GuiClientApiEntry)iter.next();
               CefBrowserHelper.handleCefBrowserHelper(cefBrowserHelper, guiClientApiEntry2);
            }

            if (this.entries.isEmpty()) {
               target = entries;
               // $VF: monitorexit
                  return;
            } else {
               target = this.entries.remove(0);
            }
         }
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public boolean onTooltip(CefBrowser cefBrowser2, String str) {
      synchronized (this.entries) {
         this.entries.add(new CefBrowserHelper(cefBrowser2, str, BrowserPageState.TOOLTIP, null));
         return false;
      }
   }

   @Override
   public boolean onConsoleMessage(CefBrowser cefBrowser3, LogSeverity logSeverity, String str, String str2, int value) {
      return false;
   }

   @Override
   public void onStatusMessage(CefBrowser cefBrowser4, String str) {
      synchronized (this.entries) {
         this.entries.add(new CefBrowserHelper(cefBrowser4, str, BrowserPageState.STATUS_MESSAGE, null));
      }
   }

   @Override
   public void onTitleChange(CefBrowser cefBrowser5, String str) {
      synchronized (this.entries) {
         this.entries.add(new CefBrowserHelper(cefBrowser5, str, BrowserPageState.TITLE_CHANGE, null));
      }
   }
}
