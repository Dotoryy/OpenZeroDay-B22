package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiUpdateReleaseHelper;
import intent.zeroday.util.GuiReloadGuiList;
import intent.zeroday.util.GuiSpawnDesktopUtil;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;

// $VF: synthetic class
public final class GuiUpdateMinecraftVersion$GuiScreenImpl extends GuiScreen {
   private transient GuiUpdateMinecraftVersion guiUpdateMinecraftVersion;
   transient GuiUpdateMinecraftVersion guiUpdateMinecraftVersion2;
   private transient GuiReloadGuiList guiReloadGuiList;
   private transient GuiUpdateReleaseHelper guiUpdateReleaseHelper;

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      this.guiReloadGuiList.mouseClicked(mouseX, mouseY, mouseButton);
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      
      if (!this.guiReloadGuiList.mouseReleased(mouseX, mouseY, state)) {
         super.mouseReleased(mouseX, mouseY, state);
      }
   }

   @Override
   public void actionPerformed(GuiButton guiButton) throws IOException {
      
      
      
      int value = guiButton.id;
      int value2;
      if (value == 0) {
            GuiSpawnDesktopUtil.updateString(this.guiUpdateReleaseHelper.htmlUrlText);
         }

         value2 = guiButton.id;

      byte byteData = 1;
      int value3 = value2;
      byte byteData2;
      if (value3 == byteData) {
            GuiSpawnDesktopUtil.updateString(this.guiUpdateReleaseHelper.guiMainMenuExt.postText);
         }

         value2 = guiButton.id;
         byteData2 = 100;

      if (value2 == byteData2) {
         this.mc.displayGuiScreen(this.guiUpdateMinecraftVersion);
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      if (this.guiReloadGuiList != null) {
         this.guiReloadGuiList.drawScreen(mouseX, mouseY, partialTicks);
         this.processFontRenderer2(
            this.fontRendererObj,
            GuiUpdateMinecraftVersion.resolveString3(this.guiUpdateMinecraftVersion2, this.guiUpdateReleaseHelper),
            this.width / 2,
            8.0F,
            16777215
         );
         super.drawScreen(mouseX, mouseY, partialTicks);
      }
   }

   @Override
   public void handleMouseInput() throws IOException {
      
      
      super.handleMouseInput();
      this.guiReloadGuiList.handleMouseInput();
   }

   @Override
   public void initGui() {
      
      
      
      
      
      this.buttonList.add(new GuiButton(0, this.width / 2 - 155, 18, 150, 20, I18n.format("wdl.gui.updates.update.viewOnline")));
      
      GuiUpdateMinecraftVersion$GuiScreenImpl guiScreenImpl = this;
      if (this.guiUpdateReleaseHelper.guiMainMenuExt != null) {
            this.buttonList.add(new GuiButton(1, this.width / 2 + 5, 18, 150, 20, I18n.format("wdl.gui.updates.update.viewForumPost")));
         }

         this.buttonList.add(new GuiButton(100, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
         this.guiReloadGuiList = new GuiReloadGuiList(this.mc, this.width, this.height, 39, 32);
         this.guiReloadGuiList.updateString(GuiUpdateMinecraftVersion.resolveString3(this.guiUpdateMinecraftVersion2, this.guiUpdateReleaseHelper));
         this.guiReloadGuiList.updateString(I18n.format("wdl.gui.updates.update.releaseDate", this.guiUpdateReleaseHelper.publishedText));
         this.guiReloadGuiList
            .updateString(GuiUpdateMinecraftVersion.resolveString4(this.guiUpdateMinecraftVersion2, this.guiUpdateReleaseHelper));
         this.guiReloadGuiList.updateState2();
         guiScreenImpl = this;

      guiScreenImpl.guiReloadGuiList.updateString(this.guiUpdateReleaseHelper.bodyTextField);
   }

   public GuiUpdateMinecraftVersion$GuiScreenImpl(GuiUpdateMinecraftVersion guiUpdateMinecraftVersio, GuiUpdateMinecraftVersion guiUpdateMinecraftVersio2, GuiUpdateReleaseHelper guiUpdateReleaseHelper2) {
      super();
      this.guiUpdateMinecraftVersion2 = guiUpdateMinecraftVersio;
      
      this.guiUpdateMinecraftVersion = guiUpdateMinecraftVersio2;
      this.guiUpdateReleaseHelper = guiUpdateReleaseHelper2;
   }
}
