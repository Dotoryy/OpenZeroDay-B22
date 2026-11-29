package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiReloadGuiList;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;

public final class GuiWdlAbout extends GuiScreen {
   private static String comPokechu22WorldDownloaderText = "https://github.com/Pokechu22/WorldDownloader";
   private static String labelText = "http://www.minecraftforum.net/forums/mapping-and-modding/minecraft-mods/2520465";
   private transient GuiScreen guiScreen;
   private static String comuyjulianLiteModWDLText = "https://github.com/uyjulian/LiteModWDL/";
   private transient GuiReloadGuiList guiReloadGuiList;

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      if (this.guiReloadGuiList != null) {
         this.guiReloadGuiList.drawScreen(mouseX, mouseY, partialTicks);
         super.drawScreen(mouseX, mouseY, partialTicks);
         this.processFontRenderer2(this.fontRendererObj, I18n.format("wdl.gui.about.title"), this.width / 2, 2.0F, 16777215);
      }
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      
      if (!this.guiReloadGuiList.mouseReleased(mouseX, mouseY, state)) {
         super.mouseReleased(mouseX, mouseY, state);
      }
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      this.guiReloadGuiList.mouseClicked(mouseX, mouseY, mouseButton);
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }

   @Override
   public void initGui() {
      
      
      
      
      
      this.buttonList.add(new GuiButton(0, this.width / 2 - 155, 18, 150, 20, I18n.format("wdl.gui.about.extensions")));
      
      this.buttonList.add(new GuiButton(1, this.width / 2 + 5, 18, 150, 20, I18n.format("wdl.gui.about.debugInfo")));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
      String str = "1.8.9a-beta2";
      String str2 = WDLManager.getString3();
      this.guiReloadGuiList = new GuiReloadGuiList(this.mc, this.width, this.height, 39, 32);
      this.guiReloadGuiList.updateString(I18n.format("wdl.gui.about.blurb"));
      this.guiReloadGuiList.updateState2();
      this.guiReloadGuiList.updateString(I18n.format("wdl.gui.about.version", str, str2));
      this.guiReloadGuiList.updateState2();
      String toString = WDLManager.minecraft.getLanguageManager().getCurrentLanguage().toString();
      String format = I18n.format("wdl.translatorCredit", toString);
      
      if (format != null && !format.isEmpty()) {
            this.guiReloadGuiList.updateString(format);
            this.guiReloadGuiList.updateState2();
         }

         this.guiReloadGuiList
            .handleString(
               I18n.format("wdl.gui.about.forumThread"), "http://www.minecraftforum.net/forums/mapping-and-modding/minecraft-mods/2520465"
            );
         this.guiReloadGuiList.updateState2();
         this.guiReloadGuiList.handleString(I18n.format("wdl.gui.about.coremodSrc"), "https://github.com/Pokechu22/WorldDownloader");
         this.guiReloadGuiList.updateState2();
         this.guiReloadGuiList.handleString(I18n.format("wdl.gui.about.litemodSrc"), "https://github.com/uyjulian/LiteModWDL/");
   }

   @Override
   public void actionPerformed(GuiButton guiButton) throws IOException {
      
      
      
      
      if (guiButton.id == 0) {
         this.mc.displayGuiScreen(new GuiWdlExtensions(this));
      } else if (guiButton.id == 1) {
         setClipboardString(WDLManager.getString5());
         guiButton.displayString = I18n.format("wdl.gui.about.debugInfo.copied");
      } else if (guiButton.id == 2) {
         this.mc.displayGuiScreen(this.guiScreen);
      }
   }

   public GuiWdlAbout(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   @Override
   public void handleMouseInput() throws IOException {
      
      
      super.handleMouseInput();
      this.guiReloadGuiList.handleMouseInput();
   }
}
