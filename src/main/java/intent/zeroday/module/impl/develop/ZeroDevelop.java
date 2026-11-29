package intent.zeroday.module.impl.develop;

import com.google.common.collect.Lists;
import com.google.common.io.Files;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.ui.screen.GuiZeroDevelopManager$ModuleEntry;
import intent.zeroday.ui.component.GuiZeroClientUtil;
import intent.zeroday.util.IZeroDevelopModuleBridge;
import intent.zeroday.util.GuiFalseZeroDevelop;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public final class ZeroDevelop extends Module implements IZeroDevelopModuleBridge {
   public transient BooleanSetting externalImportingSetting;
   public static boolean hasExternalImportingSetting;
   public transient List<GuiZeroClientUtil> develophacksinsideofZeroDayList;
   public transient BooleanSetting debugModeSetting;
   public transient Thread threadRef;
   public transient BooleanSetting liveCodeSetting;
   public static boolean hasLiveCodeSetting;
   public transient Thread threadRef2;
   public static boolean activeState = false;
   public static boolean hasDebugModeSetting;

   private static final void syncStorage() {
      
      

      while (true) {
         for (GuiZeroDevelopManager$ModuleEntry moduleEntry : ZeroDayClient.guiZeroDevelopManager.entries) {
            if (!moduleEntry.dataFile.getAbsolutePath().contains(GuiFalseZeroDevelop.getFile().getAbsolutePath())
               && moduleEntry.dataFile.lastModified() > moduleEntry.lastTimeMs) {
               moduleEntry.updateState();
               moduleEntry.lastTimeMs = moduleEntry.dataFile.lastModified();
            }
         }

         try {
            Thread.sleep(500L);
         } catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
         }
      }
   }

   public ZeroDevelop() {
      super("ZeroDevelop", "Develop hacks inside of ZeroDay.", 0, -1113857, Category.DEVELOP);
      
      
      
      this.develophacksinsideofZeroDayList = Lists.newArrayList();
      this.debugModeSetting = new BooleanSetting("Debug Mode", false, this);
      this.liveCodeSetting = new BooleanSetting("Live Code", false, this);
      this.externalImportingSetting = new BooleanSetting("External Importing", false, this);
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      hasDebugModeSetting = this.debugModeSetting.active;
      hasLiveCodeSetting = this.liveCodeSetting.active;
      hasExternalImportingSetting = this.externalImportingSetting.active;
      if (hasLiveCodeSetting && this.threadRef2 == null) {
         this.threadRef2 = new Thread(ZeroDevelop::syncStorage);
         this.threadRef2.start();
      }

      if (!hasExternalImportingSetting && mc.currentScreen != ZeroDayClient.guiZeroDevelopManager) {
         if (this.threadRef != null && !this.threadRef.isAlive()) {
            this.threadRef = null;
         }
      } else if (this.threadRef == null) {
         this.threadRef = new Thread(ZeroDevelop::syncStorage2);
         this.threadRef.start();
      }
   }

   @Override
   public void updateFileArray(File[] fileArr) {
   }

   @Override
   public void onEnable() {
      
      
      activeState = true;
      ZeroDayClient.guiZeroDevelopManager.guiScreen = mc.currentScreen;
      mc.displayGuiScreen(ZeroDayClient.guiZeroDevelopManager);
      this.toggle();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   private static final void syncStorage2() {
      

      while (hasExternalImportingSetting) {
         File file = new File(System.getProperty("user.home"), "ImportQueue.zerodevelop");
         if (file.exists()) {
            try {
               List list = Files.readLines(file, StandardCharsets.UTF_8);
               if (!list.isEmpty()) {
                  String str = (String)list.get(0);
                  mc.displayGuiScreen(ZeroDayClient.guiZeroDevelopManager);
                  ZeroDayClient.guiZeroDevelopManager.selectedFile = new File(str);
                  ZeroDayClient.guiZeroDevelopManager.hasScaledHeight = true;
               }

               file.delete();
            } catch (IOException ioException) {
               ioException.printStackTrace();
            }
         }

         try {
            Thread.sleep(1000L);
         } catch (InterruptedException interruptedException2) {
            interruptedException2.printStackTrace();
         }
      }
   }
}
