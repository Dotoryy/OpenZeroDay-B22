package intent.zeroday.util;
import intent.zeroday.browser.ICefQueryCallback;


import intent.zeroday.event.EventBus;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.ui.screen.GuiClientScreenGui;
import intent.zeroday.ui.screen.GuiClientSubScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;

public final class GameSettingsExt implements GuiClientApiEntry, GuiClientApiUtil {
   
   public transient GuiClientSubScreen guiClientSubScreen;
   
   private transient GuiClientScreenGui guiClientScreenGui;
   
   public static GameSettingsExt gameSettingsExt;
   private transient GuiClientApi guiClientApi;
   private transient Minecraft minecraft;
   private transient KeyBinding miscKeyBinding;

   

   public GameSettingsExt() {
      
      this.guiClientSubScreen = null;
      this.miscKeyBinding = new KeyBinding("Open Browser", 68, "key.categories.misc");
      this.minecraft = Minecraft.getMinecraft();
      this.guiClientScreenGui = null;
   }

   

   public void setGuiClientScreenGui(GuiClientScreenGui guiClientScreenGui2) {
      this.guiClientScreenGui = guiClientScreenGui2;
   }

   @Override
   public boolean canAcceptGuiClientApiHelper(GuiClientApiHelper guiClientApiHelper2, long timestampMs, String str, boolean enabled, ICefQueryCallback cefQueryCallback) {
      if (guiClientApiHelper2 != null && str.equalsIgnoreCase("username")) {
         if (guiClientApiHelper2.getURL().startsWith("mod://")) {
            this.minecraft.addScheduledTask((() -> this.updateCefQueryCallback(cefQueryCallback)));
         } else {
            cefQueryCallback.handleIndex(403, "Can't access username from external page");
         }

         return true;
      } else {
         return false;
      }
   }

   public void updateState() {
      
      
      this.guiClientApi = GuiClientGuiClient.getMcefHelper();
      if (this.guiClientApi != null) {
         this.guiClientApi
            .handleString("mod", DefaultResourcePackExt.class, true, false, false, true, true, false, false);
      }
   }

   @Override
   public void handleGuiClientApiHelper(GuiClientApiHelper guiClientApiHelper3, String str) {
   }

   @Override
   public void handleGuiClientApiHelper2(GuiClientApiHelper guiClientApiHelper4, String str) {
   }

   private void updateCefQueryCallback(ICefQueryCallback cefQueryCallback) {
      

      try {
         String username = this.minecraft.getSession().getUsername();
         cefQueryCallback.updateString(username);
      } catch (Throwable err) {
         cefQueryCallback.handleIndex(500, "Internal error.");
         MCEFUtil.processString2("Could not get username from JavaScript:");
         err.printStackTrace();
      }
   }

   @Override
   public void handleGuiClientApiHelper3(GuiClientApiHelper guiClientApiHelper5, String str) {
      
      if (this.minecraft.currentScreen instanceof GuiClientScreenGui) {
         ((GuiClientScreenGui)this.minecraft.currentScreen).handleGuiClientApiHelper(guiClientApiHelper5, str);
      } else if (this.isActive()) {
         this.guiClientScreenGui.handleGuiClientApiHelper(guiClientApiHelper5, str);
      }
   }

   public void updateString(String str) {
      
      
      
      if (this.minecraft.currentScreen instanceof GuiClientScreenGui) {
         ((GuiClientScreenGui)this.minecraft.currentScreen).updateString(str);
      } else if (this.isActive()) {
         this.minecraft.displayGuiScreen(this.guiClientScreenGui);
         this.guiClientScreenGui.updateString(str);
         this.guiClientScreenGui = null;
      } else {
         this.minecraft.displayGuiScreen(new GuiClientScreenGui(str));
      }
   }

   @Override
   public void handleGuiClientApiHelper4(GuiClientApiHelper guiClientApiHelper6, long timestampMs) {
   }

   public void updateState2() {
      
      
      
      
      gameSettingsExt = this;
      EventBus.register(this);
      if (this.guiClientApi != null) {
         this.guiClientApi.updateGuiClientApiEntry((GuiClientApiEntry)this);
         this.guiClientApi.updateGuiClientApiUtil((GuiClientApiUtil)this);
      }
   }

   public void onMinecraft(EventMinecraft eventMinecraft) {
      
      if (this.miscKeyBinding.isPressed() && !(this.minecraft.currentScreen instanceof GuiClientScreenGui)) {
         this.minecraft.displayGuiScreen(this.isActive() ? this.guiClientScreenGui : new GuiClientScreenGui());
         this.guiClientScreenGui = null;
      }
   }

   

   public GuiClientApi getGuiClientApi() {
      return this.guiClientApi;
   }

   @Override
   public void handleGuiClientApiHelper5(GuiClientApiHelper guiClientApiHelper7, String str) {
   }

   public boolean isActive() {
      return this.guiClientScreenGui != null;
   }

   public GuiClientApiHelper getGuiClientApiHelper() {
      if (this.minecraft.currentScreen instanceof GuiClientScreenGui) {
         return ((GuiClientScreenGui)this.minecraft.currentScreen).guiClientApiHelper;
      } else {
         return this.guiClientScreenGui != null ? this.guiClientScreenGui.guiClientApiHelper : null;
      }
   }
}
