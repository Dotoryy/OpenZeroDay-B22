package intent.zeroday.browser;
import intent.zeroday.util.GuiClientCefBrowser;
import intent.zeroday.util.HttpPipelineExtEntry;
import intent.zeroday.util.MCEFUtil;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public final class CefBrowserAdapter {
   private transient Random random;
   private static HttpPipelineExtEntry[] httpPipelineExtEntryArray;
   private transient HttpPipelineExtEntry httpPipelineExtEntry;
   
   
   private transient ArrayList<HttpPipelineExtEntry> entries;
   public static CefBrowserAdapter cefBrowserAdapter;
   

   private CefBrowserAdapter() {
      
      
      this.entries = new ArrayList<>();
      this.random = new Random();
      this.isActive();
   }

   

   private void updateState() {
      
      this.entries.clear();
      if (GuiClientCefBrowser.labelText2 != null) {
         this.entries.add(new HttpPipelineExtEntry("user-forced", GuiClientCefBrowser.labelText2, 4));
      } else {
         ArrayList list = new ArrayList<>(Arrays.asList(httpPipelineExtEntryArray));

         while (!list.isEmpty()) {
            HttpPipelineExtEntry httpPipelineExtEntry2 = (HttpPipelineExtEntry)list.remove(this.random.nextInt(list.size()));
            if (httpPipelineExtEntry2.isActive()) {
               this.entries.add(httpPipelineExtEntry2);
            }
         }

         if (!GuiClientCefBrowser.activeState7) {
            list.addAll(Arrays.asList(httpPipelineExtEntryArray));

            while (!list.isEmpty()) {
               HttpPipelineExtEntry httpPipelineExtEntry3 = (HttpPipelineExtEntry)list.remove(this.random.nextInt(list.size()));
               if (!httpPipelineExtEntry3.isActive()) {
                  this.entries.add(httpPipelineExtEntry3);
               }
            }
         }
      }
   }

   public boolean isActive() {
      
      
      
      
      boolean enabled = true;
      if (this.entries.isEmpty()) {
         this.updateState();
         enabled = false;
      }

      this.httpPipelineExtEntry = this.entries.remove(0);
      MCEFUtil.processString3(this.httpPipelineExtEntry.getString());
      return enabled;
   }

   static {
      httpPipelineExtEntryArray = new HttpPipelineExtEntry[]{
                        new HttpPipelineExtEntry("montoyo.net (over HTTPS)", "https://montoyo.net/jcef", 3),
                        new HttpPipelineExtEntry("montoyo.net (non-secure)", "http://montoyo.net/jcef", 0)
                     };
      cefBrowserAdapter = new CefBrowserAdapter();
   }




   public HttpPipelineExtEntry getHttpPipelineExtEntry() {
      return this.httpPipelineExtEntry;
   }
}
