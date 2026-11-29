package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiUpdateReleaseHelper;
import intent.zeroday.util.GuiUpdateUpdateAllow;
import intent.zeroday.util.GuiSpawnDesktopUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;

public final class GuiUpdateMinecraftVersion extends GuiScreen {
   private static int offsetPx2;
   private transient GuiScreen guiScreen;
   private transient GuiButton guiButton;
   private static int offsetPx3;
   private transient GuiUpdateMinecraftVersion$GuiListExtendedImpl guiListExtendedImpl;
   private transient GuiButton guiButton2;

   private String getString() {
      
      
      
      return I18n.format(
         "wdl.gui.updates.updateMinecraftVersion." + WDLManager.properties4.getProperty("UpdateMinecraftVersion"), WDLManager.getString()
      );
   }

   private String getString2() {
      
      
      return I18n.format("wdl.gui.updates.updateAllowBetas." + WDLManager.properties4.getProperty("UpdateAllowBetas"));
   }

   @Override
   public void actionPerformed(GuiButton guiButton3) throws IOException {
      
      
      
      if (guiButton3.id == 0) {
         this.updateState2();
      }

      if (guiButton3.id == 1) {
         this.updateState3();
      }

      if (guiButton3.id == 100) {
         this.mc.displayGuiScreen(this.guiScreen);
      }
   }

   @Override
   public void handleMouseInput() throws IOException {
      
      
      super.handleMouseInput();
      this.guiListExtendedImpl.handleMouseInput();
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      if (this.guiListExtendedImpl != null) {
         GuiUpdateMinecraftVersion$GuiListExtendedImpl.updateGuiUpdateMinecraftVersionGuiListExtendedImpl(this.guiListExtendedImpl);
         this.guiListExtendedImpl.drawScreen(mouseX, mouseY, partialTicks);
         if (!GuiUpdateUpdateAllow.isActiveState2()) {
            this.processFontRenderer2(this.fontRendererObj, I18n.format("wdl.gui.updates.pleaseWait"), this.width / 2, this.height / 2, 16777215);
         } else if (GuiUpdateUpdateAllow.isActiveState3()) {
            String labelText3 = GuiUpdateUpdateAllow.getLabelText3();
            this.processFontRenderer2(
               this.fontRendererObj,
               I18n.format("wdl.gui.updates.checkFailed"),
               this.width / 2,
               this.height / 2 - this.fontRendererObj.FONT_HEIGHT / 2,
               16733525
            );
            this.processFontRenderer2(
               this.fontRendererObj, I18n.format(labelText3), this.width / 2, this.height / 2 + this.fontRendererObj.FONT_HEIGHT / 2, 16733525
            );
         }

         this.processFontRenderer2(this.fontRendererObj, I18n.format("wdl.gui.updates.title"), this.width / 2, 8.0F, 16777215);
         super.drawScreen(mouseX, mouseY, partialTicks);
         if (this.guiButton2.isMouseOver()) {
            GuiSpawnDesktopUtil.handleString(
               I18n.format("wdl.gui.updates.updateMinecraftVersion.description", WDLManager.getString()),
               this.width,
               this.height,
               32
            );
         } else if (this.guiButton.isMouseOver()) {
            GuiSpawnDesktopUtil.handleString(I18n.format("wdl.gui.updates.updateAllowBetas.description"), this.width, this.height, 32);
         }
      }
   }

   private void updateState2() {
      
      
      String property = WDLManager.properties4.getProperty("UpdateMinecraftVersion");
      if (property.equals("client")) {
         WDLManager.properties4.setProperty("UpdateMinecraftVersion", "server");
      } else if (property.equals("server")) {
         WDLManager.properties4.setProperty("UpdateMinecraftVersion", "any");
      } else {
         WDLManager.properties4.setProperty("UpdateMinecraftVersion", "client");
      }

      this.guiButton2.displayString = this.getString();
   }

   private String resolveString(GuiUpdateReleaseHelper guiUpdateReleaseHelper) {
      
      
      String tagNameText = guiUpdateReleaseHelper.tagNameText;
      String str = "?";
      if (guiUpdateReleaseHelper.guiMainMenuExt != null) {
         str = guiUpdateReleaseHelper.guiMainMenuExt.minecraftText;
      }

      return guiUpdateReleaseHelper.prereleaseField
         ? I18n.format("wdl.gui.updates.update.title.prerelease", tagNameText, str)
         : I18n.format("wdl.gui.updates.update.title.release", tagNameText, str);
   }

   @Override
   public void onGuiClosed() {
      
      WDLManager.syncStorage3();
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      this.guiListExtendedImpl.mouseClicked(mouseX, mouseY, mouseButton);
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }

   static final Minecraft resolveMinecraft2(GuiUpdateMinecraftVersion guiUpdateMinecraftVersio) {
      return guiUpdateMinecraftVersio.mc;
   }

   private String resolveString2(GuiUpdateReleaseHelper guiUpdateReleaseHelper2) {
      
      
      String str = "?";
      String str2 = "?";
      String str3 = "?";
      if (guiUpdateReleaseHelper2.guiMainMenuExt != null) {
         str = guiUpdateReleaseHelper2.guiMainMenuExt.loaderText;
         str2 = guiUpdateReleaseHelper2.guiMainMenuExt.minecraftText;
         String[] textArr = guiUpdateReleaseHelper2.guiMainMenuExt.minecraftcompatiBleField;
         if (textArr.length == 1) {
            str3 = I18n.format("wdl.gui.updates.update.version.listSingle", textArr[0]);
         } else if (textArr.length == 2) {
            str3 = I18n.format("wdl.gui.updates.update.version.listDouble", textArr[0], textArr[1]);
         } else {
            StringBuilder builder = new StringBuilder();

            for (int idx = 0; idx < textArr.length; idx++) {
               if (idx == 0) {
                  builder.append(I18n.format("wdl.gui.updates.update.version.listStart", textArr[idx]));
               } else if (idx == textArr.length - 1) {
                  builder.append(I18n.format("wdl.gui.updates.update.version.listEnd", textArr[idx]));
               } else {
                  builder.append(I18n.format("wdl.gui.updates.update.version.listMiddle", textArr[idx]));
               }
            }

            str3 = builder.toString();
         }
      }

      return I18n.format("wdl.gui.updates.update.version", str, str2, str3);
   }

   static final String resolveString3(GuiUpdateMinecraftVersion guiUpdateMinecraftVersio2, GuiUpdateReleaseHelper guiUpdateReleaseHelper3) {
      
      
      return guiUpdateMinecraftVersio2.resolveString(guiUpdateReleaseHelper3);
   }

   @Override
   public void initGui() {
      
      
      
      this.guiListExtendedImpl = new GuiUpdateMinecraftVersion$GuiListExtendedImpl(this);
      this.guiButton2 = new GuiButton(0, this.width / 2 - 155, 18, 150, 20, this.getString());
      this.buttonList.add(this.guiButton2);
      this.guiButton = new GuiButton(1, this.width / 2 + 5, 18, 150, 20, this.getString2());
      this.buttonList.add(this.guiButton);
      this.buttonList.add(new GuiButton(100, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
   }

   static final String resolveString4(GuiUpdateMinecraftVersion guiUpdateMinecraftVersio3, GuiUpdateReleaseHelper guiUpdateReleaseHelper4) {
      
      
      return guiUpdateMinecraftVersio3.resolveString2(guiUpdateReleaseHelper4);
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      
      if (!this.guiListExtendedImpl.mouseReleased(mouseX, mouseY, state)) {
         super.mouseReleased(mouseX, mouseY, state);
      }
   }

   static final FontRenderer resolveFontRenderer(GuiUpdateMinecraftVersion guiUpdateMinecraftVersio4) {
      return guiUpdateMinecraftVersio4.fontRendererObj;
   }

   public GuiUpdateMinecraftVersion(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   private void updateState3() {
      
      
      if (WDLManager.properties4.getProperty("UpdateAllowBetas").equals("true")) {
         WDLManager.properties4.setProperty("UpdateAllowBetas", "false");
      } else {
         WDLManager.properties4.setProperty("UpdateAllowBetas", "true");
      }

      this.guiButton.displayString = this.getString2();
   }
}
