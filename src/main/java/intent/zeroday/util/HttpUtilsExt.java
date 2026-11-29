package intent.zeroday.util;
import intent.zeroday.event.EventBus;
import intent.zeroday.browser.CefLifeSpanHelper;
import intent.zeroday.browser.CefDisplayHandlerListener;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.util.GuiClientApiHelper;
import intent.zeroday.util.FontRendererExt;
import intent.zeroday.util.MCEFUtil;
import intent.zeroday.browser.MCEFHelper;
import intent.zeroday.util.GuiClientCefBrowser;
import intent.zeroday.util.CouldHelper;
import intent.zeroday.browser.CefBrowserUtil;
import intent.zeroday.browser.CefMessageRouterHelper;
import intent.zeroday.util.GuiClientApiUtil;
import intent.zeroday.util.TaskHelper;
import intent.zeroday.browser.YoutubeHelper;
import intent.zeroday.util.GameSettingsExt;
import intent.zeroday.util.GuiClientApiEntry;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import intent.zeroday.util.McefPlatformConfig;
import org.cef.CefSettings;

import org.cef.OS;

import intent.zeroday.event.impl.EventRender2D;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import org.cef.CefApp;
import org.cef.CefClient;
import org.cef.browser.CefBrowserOsr;
import org.cef.browser.CefMessageRouter;
import org.cef.browser.CefRenderer;

public final class HttpUtilsExt extends MCEFHelper {
   public static String absolutePath;
   
   private transient CefMessageRouter cefMessageRouter;
   private transient HashMap<String, String> lookupMap;
   private transient CefApp cefApp;
   private transient GameSettingsExt gameSettingsExt;
   private transient String nameText;
   public static boolean hasSeparatorChar;
   private transient Minecraft minecraft;
   private transient CefDisplayHandlerListener cefDisplayHandlerListener;
   private transient CefClient cefClient;
   
   
   private transient CouldHelper couldHelper;
   public transient ArrayList<CefBrowserOsr> entries = new ArrayList<>();

   @Override
   public void updateString(String str) {
      
      if (GuiClientCefBrowser.activeState2) {
         this.gameSettingsExt.updateString(str);
      }
   }

   @Override
   public GuiClientApiHelper resolveGuiClientApiHelper(String str, boolean enabled) {
      if (hasSeparatorChar) {
         return new YoutubeHelper();
      }

      CefBrowserOsr cefBrowserOsr = (CefBrowserOsr)this.cefClient.createBrowser(str, true, enabled);
      cefBrowserOsr.setCloseAllowed();
      cefBrowserOsr.createImmediately();
      this.entries.add(cefBrowserOsr);
      return cefBrowserOsr;
   }

   @Override
   public void updateGuiClientApiEntry(GuiClientApiEntry guiClientApiEntry) {
      this.cefDisplayHandlerListener.updateGuiClientApiEntry(guiClientApiEntry);
   }

   @Override
   public boolean canAcceptString(String str) {
      return this.couldHelper.canAcceptString(str);
   }

   public void applyCefBrowserOsr(CefBrowserOsr cefBrowserOsr2) {
      this.entries.remove(cefBrowserOsr2);
   }

   @Override
   public void renderOverlay() {
      
      if (!hasSeparatorChar) {
         MCEFUtil.processString3("Shutting down JCEF...");
         CefBrowserOsr.CLEANUP = false;

         for (CefBrowserOsr cefBrowserOsr3 : this.entries) {
            cefBrowserOsr3.close();
         }

         this.entries.clear();
         if (GuiClientCefBrowser.activeState6) {
            CefRenderer.dumpVRAMLeak();
         }

         this.updateTime(100L);
         CefApp.forceShutdownState();
         this.cefClient.dispose();
         if (GuiClientCefBrowser.activeState5) {
            this.cefApp.N_Shutdown();
         }
      }
   }

   @Override
   public String transformString(String toLowerCase) {
      toLowerCase = toLowerCase.toLowerCase();
      String lookupMap = this.lookupMap.get(toLowerCase);
      if (lookupMap != null) {
         return lookupMap;
      }

      String str = toLowerCase;
      switch (toLowerCase.hashCode()) {
         case 3401:
            if (str.equals("js")) {
               return "text/javascript";
            }
            break;
         case 98819:
            if (str.equals("css")) {
               return "text/css";
            }
            break;
         case 102340:
            if (str.equals("gif")) {
               return "image/gif";
            }
            break;
         case 103649:
            if (str.equals("htm")) {
               return "text/html";
            }
            break;
         case 105441:
            if (str.equals("jpg")) {
               return "image/jpeg";
            }
            break;
         case 111145:
            if (str.equals("png")) {
               return "image/png";
            }
            break;
         case 114276:
            if (str.equals("svg")) {
               return "image/svg+xml";
            }
            break;
         case 115312:
            if (str.equals("txt")) {
               return "text/plain";
            }
            break;
         case 118807:
            if (str.equals("xml")) {
               return "text/xml";
            }
            break;
         case 3213227:
            if (str.equals("html")) {
               return "text/html";
            }
            break;
         case 3268712:
            if (str.equals("jpeg")) {
               return "image/jpeg";
            }
      }

      return null;
   }

   private void updateTime(long timestampMs) {
      long timeMs = System.currentTimeMillis();

      do {
         this.cefApp.N_DoMessageLoopWork();
      } while (System.currentTimeMillis() - timeMs < timestampMs);
   }

   public void renderOverlay2() {
      
      
      
      
      Pattern pattern = Pattern.compile("^(\\S+)\\s+(\\S+)\\s*(\\S*)\\s*(\\S*)$");
      String str = "";
      int value = 0;
      this.lookupMap.clear();

      try {
         BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(HttpUtilsExt.class.getResourceAsStream("/assets/mcef/mime.types")));

         while (true) {
            value++;
            str = bufferedReader.readLine();

            try {
               if (str == null) {
                  break;
               }
            } catch (Throwable err) {
               throw err;
            }

            str = str.trim();
            if (!str.startsWith("#")) {
               Matcher matcher2 = pattern.matcher(str);

               try {
                  if (!matcher2.matches()) {
                     continue;
                  }
               } catch (Throwable err2) {
                  throw err2;
               }

               this.lookupMap.put(matcher2.group(2), matcher2.group(1));
               if (matcher2.groupCount() >= 4 && !matcher2.group(3).isEmpty()) {
                  this.lookupMap.put(matcher2.group(3), matcher2.group(1));
                  if (matcher2.groupCount() >= 5 && !matcher2.group(4).isEmpty()) {
                     this.lookupMap.put(matcher2.group(4), matcher2.group(1));
                  }
               }
            }
         }

         FontRendererExt.updateObject(bufferedReader);
      } catch (Throwable err3) {
         
         
         MCEFUtil.handleString("[Mime Types] Error while parsing \"%s\" at line %d:", str, value);
         err3.printStackTrace();
      }

      MCEFUtil.processString3("Loaded %d mime types", this.lookupMap.size());
   }

   @Override
   public boolean isActive() {
      return hasSeparatorChar;
   }

   public void onRender2D(EventRender2D eventRender2D) {
      
      
      
      if (!eventRender2D.isPre()) {
         this.minecraft.mcProfiler.startSection("MCEF");
         if (this.cefApp != null) {
            this.cefApp.N_DoMessageLoopWork();
         }

         for (CefBrowserOsr cefBrowserOsr4 : this.entries) {
            cefBrowserOsr4.mcefUpdate();
         }

         this.cefDisplayHandlerListener.updateState();
         this.minecraft.mcProfiler.endSection();
      }
   }

   @Override
   public void updateGuiClientApiUtil(GuiClientApiUtil guiClientApiUtil) {
      if (!hasSeparatorChar) {
         this.cefMessageRouter.addHandler(new CefMessageRouterHelper(guiClientApiUtil), false);
      }
   }

   public HttpUtilsExt() {
      this.minecraft = Minecraft.getMinecraft();
      this.cefDisplayHandlerListener = new CefDisplayHandlerListener();
      this.lookupMap = new HashMap<>();
      this.couldHelper = new CouldHelper();
   }

   public CefApp getCefApp() {
      return this.cefApp;
   }

   @Override
   public void updateState() {
      
      
      
      this.gameSettingsExt = new GameSettingsExt();
      this.gameSettingsExt.updateState();
   }

   @Override
   public void handleString(
      String str, Class targetClass, boolean enabled, boolean enabled2, boolean enabled3, boolean enabled4, boolean enabled5, boolean enabled6, boolean enabled7
   ) {
      this.couldHelper.handleString(str, targetClass, enabled, enabled2, enabled3, enabled4, enabled5, enabled6, enabled7);
   }

   @Override
   public GuiClientApiHelper resolveGuiClientApiHelper2(String str) {
      
      return this.resolveGuiClientApiHelper(str, false);
   }

   

   static {
      absolutePath = ".";
      hasSeparatorChar = false;
   }




   @Override
   public void syncStorage() {
        Object target;
        Object target2;
        Object declaredField;
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        this.couldHelper.setArgs(GuiClientCefBrowser.textValueArray);
        
        absolutePath = GuiFalseZeroDevelop.getFile4().getAbsolutePath().replaceAll("\\\\", "/");
        if (absolutePath.endsWith(".")) {
            absolutePath = absolutePath.substring(0, absolutePath.length() - 1);
        }
        if (absolutePath.endsWith("/")) {
            absolutePath = absolutePath.substring(0, absolutePath.length() - 1);
        }
        File file = new File(new File(absolutePath), "config");
        McefPlatformConfig platform = new McefPlatformConfig();
        TaskHelper zDClass621 = new TaskHelper();
        platform.updateState();
        File[] fileArray = platform.getFileArray();
        if (!platform.canAcceptFile(file, false)) {
            MCEFUtil.processString2("There was a problem while establishing file list. Uninstall may not delete all files.", new Object[0]);
        }
        if (!platform.canAcceptAssetTaskCallback(zDClass621)) {
            MCEFUtil.processString2("Going in virtual mode; couldn't download resources.", new Object[0]);
            hasSeparatorChar = true;
            return;
        }
        if (!platform.canAcceptFile(file, true)) {
            MCEFUtil.processString2("There was a problem while updating file list. Uninstall may not delete all files.", new Object[0]);
        }
        this.nameText = platform.getString();
        zDClass621.resetState();
        if (hasSeparatorChar) {
            return;
        }
        MCEFUtil.processString3("Now adding \"%s\" to java.library.path", absolutePath);
        try {
            declaredField = ClassLoader.class.getDeclaredField("usr_paths");
            ((Field)declaredField).setAccessible(true);
            target2 = (String[])((Field)declaredField).get(null);
            target = new String[((String[])target2).length + 1];
            System.arraycopy(target2, 0, target, 1, ((String[])target2).length);
            ((String[])target)[0] = absolutePath.replace('/', File.separatorChar);
            ((Field)declaredField).set(null, target);
        }
        catch (Exception exception) {
            
            MCEFUtil.handleString("Failed to do it! Entering virtual mode...", new Object[0]);
            exception.printStackTrace();
            hasSeparatorChar = true;
            return;
        }
        MCEFUtil.processString3("Done without errors.", new Object[0]);
        if (OS.isLinux()) {
            MCEFUtil.processString3("Applying linux patch...", new Object[0]);
            CefBrowserUtil.canAcceptFileArray(fileArray);
        }
        declaredField = OS.isWindows() ? ".exe" : "";
        target2 = new CefSettings();
        ((CefSettings)target2).windowless_rendering_enabled = true;
        Object target3 = target2;
        target3.getClass();
        ((CefSettings)target2).background_color = new CefSettings.ColorType((CefSettings)target3, 0, 255, 255, 255);
        ((CefSettings)target2).locales_dir_path = new File(absolutePath, "MCEFLocales").getAbsolutePath();
        ((CefSettings)target2).cache_path = new File(absolutePath, "Cache").getAbsolutePath();
        ((CefSettings)target2).browser_subprocess_path = new File(absolutePath, "jcef_helper" + (String)declaredField).getAbsolutePath();
        try {
            target = new ArrayList();
            if (OS.isWindows()) {
                ((ArrayList)target).add("d3dcompiler_47.dll");
                ((ArrayList)target).add("libGLESv2.dll");
                ((ArrayList)target).add("libEGL.dll");
                ((ArrayList)target).add("chrome_elf.dll");
                ((ArrayList)target).add("libcef.dll");
                ((ArrayList)target).add("jcef.dll");
            } else {
                ((ArrayList)target).add("libcef.so");
                ((ArrayList)target).add("libjcef.so");
            }
            Iterator iterator = ((ArrayList)target).iterator();
            while (true) {
                if (!iterator.hasNext()) {
                    CefApp.startup();
                    this.cefApp = CefApp.getInstance((CefSettings)target2);
                    this.renderOverlay2();
                    CefApp.addAppHandler(this.couldHelper);
                    this.cefClient = this.cefApp.createClient();
                    break;
                }
                String str = (String)iterator.next();
                File file2 = new File(absolutePath, str);
                try {
                    file2 = file2.getCanonicalFile();
                }
                catch (IOException iOException) {
                    file2 = file2.getAbsoluteFile();
                }
                System.load(file2.getPath());
            }
        }
        catch (Throwable throwable) {
            
            MCEFUtil.handleString("Going in virtual mode; couldn't initialize CEF.", new Object[0]);
            throwable.printStackTrace();
            hasSeparatorChar = true;
            return;
        }
        MCEFUtil.processString3(this.cefApp.getVersion().toString(), new Object[0]);
        this.cefMessageRouter = CefMessageRouter.create(new CefMessageRouter.CefMessageRouterConfig("mcefQuery", "mcefCancel"));
        this.cefClient.addMessageRouter(this.cefMessageRouter);
        this.cefClient.addDisplayHandler(this.cefDisplayHandlerListener);
        this.cefClient.addLifeSpanHandler(new CefLifeSpanHelper(this));
        EventBus.register(this);
        if (GuiClientCefBrowser.activeState2) {
            this.gameSettingsExt.updateState2();
        }
        MCEFUtil.processString3("MCEF loaded successfuly.", new Object[0]);
    }

   
}
