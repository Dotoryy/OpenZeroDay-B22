package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiSpawnGuiText;
import intent.zeroday.util.GuiSpawnDesktopUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;

public final class GuiPlayerHealth extends GuiScreen {
   private transient GuiSpawnGuiText guiSpawnGuiText;
   private transient GuiButton guiButton;
   private transient GuiButton guiButton2;
   private transient String buttonList2;
   private transient GuiButton guiButton3;
   private transient GuiScreen guiScreen;
   private transient boolean hasProperty = false;
   private transient int guiButton42;
   private transient GuiSpawnGuiText guiSpawnGuiText2;
   private transient GuiButton guiButton4;
   private transient GuiSpawnGuiText guiSpawnGuiText3;

   private void updateState() {
      
      
      String property = WDLManager.properties2.getProperty("PlayerHealth");
      if (property.equals("keep")) {
         WDLManager.properties2.setProperty("PlayerHealth", "20");
      } else if (property.equals("20")) {
         WDLManager.properties2.setProperty("PlayerHealth", "keep");
      }

      this.guiButton.displayString = this.getString();
   }

   @Override
   public void updateScreen() {
      
      this.guiSpawnGuiText3.updateCursorCounter();
      this.guiSpawnGuiText2.updateCursorCounter();
      this.guiSpawnGuiText.updateCursorCounter();
      super.updateScreen();
   }

   private String getString() {
      
      
      String format = I18n.format("wdl.gui.player.health." + WDLManager.properties2.getProperty("PlayerHealth"));
      if (format.startsWith("wdl.gui.player.health.")) {
         format = I18n.format("wdl.gui.player.health.custom", WDLManager.properties2.getProperty("PlayerHealth"));
      }

      return format;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      
      super.keyTyped(typedChar, keyCode);
      this.guiSpawnGuiText3.textboxKeyTyped(typedChar, keyCode);
      this.guiSpawnGuiText2.textboxKeyTyped(typedChar, keyCode);
      this.guiSpawnGuiText.textboxKeyTyped(typedChar, keyCode);
   }

   @Override
   public void initGui() {
      
      
      
      
      
      
      
      this.buttonList.clear();
      this.buttonList2 = I18n.format("wdl.gui.player.title", WDLManager.worldDownloaderERROR2.replace('@', ':'));
      int value = this.height / 4 - 15;
      this.guiButton = new GuiButton(1, this.width / 2 - 100, value, this.getString());
      this.buttonList.add(this.guiButton);
      value += 22;
      this.guiButton3 = new GuiButton(2, this.width / 2 - 100, value, this.getString2());
      this.buttonList.add(this.guiButton3);
      value += 22;
      this.guiButton4 = new GuiButton(3, this.width / 2 - 100, value, this.getString3());
      this.buttonList.add(this.guiButton4);
      value += 22;
      this.guiButton42 = value + 4;
      this.guiSpawnGuiText3 = new GuiSpawnGuiText(40, this.fontRendererObj, this.width / 2 - 87, value, 50, 16);
      this.guiSpawnGuiText2 = new GuiSpawnGuiText(41, this.fontRendererObj, this.width / 2 - 19, value, 50, 16);
      this.guiSpawnGuiText = new GuiSpawnGuiText(42, this.fontRendererObj, this.width / 2 + 48, value, 50, 16);
      this.guiSpawnGuiText3.setText(WDLManager.properties.getProperty("PlayerX"));
      this.guiSpawnGuiText2.setText(WDLManager.properties.getProperty("PlayerY"));
      this.guiSpawnGuiText.setText(WDLManager.properties.getProperty("PlayerZ"));
      this.guiSpawnGuiText3.setMaxStringLength(7);
      this.guiSpawnGuiText2.setMaxStringLength(7);
      this.guiSpawnGuiText.setMaxStringLength(7);
      value += 18;
      this.guiButton2 = new GuiButton(4, this.width / 2 - 0, value, 100, 20, I18n.format("wdl.gui.player.setPositionToCurrentPosition"));
      this.buttonList.add(this.guiButton2);
      this.updateState2();
      this.buttonList.add(new GuiButton(100, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
      if (this.hasProperty) {
         this.guiSpawnGuiText3.mouseClicked(mouseX, mouseY, mouseButton);
         this.guiSpawnGuiText2.mouseClicked(mouseX, mouseY, mouseButton);
         this.guiSpawnGuiText.mouseClicked(mouseX, mouseY, mouseButton);
      }
   }

   private void updateState2() {
      
      this.hasProperty = WDLManager.properties.getProperty("PlayerPos").equals("xyz");
      this.guiButton2.visible = this.hasProperty;
   }

   private String getString2() {
      
      
      String format = I18n.format("wdl.gui.player.hunger." + WDLManager.properties2.getProperty("PlayerFood"));
      if (format.startsWith("wdl.gui.player.hunger.")) {
         format = I18n.format("wdl.gui.player.hunger.custom", WDLManager.properties2.getProperty("PlayerFood"));
      }

      return format;
   }

   public GuiPlayerHealth(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   private void updateState3() {
      
      
      String property = WDLManager.properties2.getProperty("PlayerFood");
      if (property.equals("keep")) {
         WDLManager.properties2.setProperty("PlayerFood", "20");
      } else if (property.equals("20")) {
         WDLManager.properties2.setProperty("PlayerFood", "keep");
      }

      this.guiButton3.displayString = this.getString2();
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      GuiSpawnDesktopUtil.handleIndex(23, 32, 0, 0, this.height, this.width);
      this.processFontRenderer2(this.fontRendererObj, this.buttonList2, this.width / 2, 8.0F, 16777215);
         String str = null;
         boolean hasProperty = this.hasProperty;
         if (hasProperty) {
            this.processFontRenderer(this.fontRendererObj, "X:", this.width / 2 - 99, this.guiButton42, 16777215);
            this.processFontRenderer(this.fontRendererObj, "Y:", this.width / 2 - 31, this.guiButton42, 16777215);
            this.processFontRenderer(this.fontRendererObj, "Z:", this.width / 2 + 37, this.guiButton42, 16777215);
            this.guiSpawnGuiText3.drawTextBox();
            this.guiSpawnGuiText2.drawTextBox();
            this.guiSpawnGuiText.drawTextBox();
            boolean enabled = GuiSpawnDesktopUtil.canAcceptIndex(mouseX, mouseY, this.guiSpawnGuiText3);
            if (enabled) {
               str = I18n.format("wdl.gui.player.positionTextBox.description", "X");
            } else {
               boolean enabled2 = GuiSpawnDesktopUtil.canAcceptIndex(mouseX, mouseY, this.guiSpawnGuiText2);
               if (enabled2) {
                  str = I18n.format("wdl.gui.player.positionTextBox.description", "Y");
               } else if (GuiSpawnDesktopUtil.canAcceptIndex(mouseX, mouseY, this.guiSpawnGuiText)) {
                  str = I18n.format("wdl.gui.player.positionTextBox.description", "Z");
               }
            }

            boolean mouseOver = this.guiButton2.isMouseOver();
            if (mouseOver) {
               str = I18n.format("wdl.gui.player.setPositionToCurrentPosition.description");
            }
         }

         boolean mouseOver2 = this.guiButton.isMouseOver();
         if (mouseOver2) {
            str = I18n.format("wdl.gui.player.health.description");
         }

         boolean mouseOver3 = this.guiButton3.isMouseOver();
         if (mouseOver3) {
            str = I18n.format("wdl.gui.player.hunger.description");
         }

         if (this.guiButton4.isMouseOver()) {
            str = I18n.format("wdl.gui.player.position.description");
         }

         super.drawScreen(mouseX, mouseY, partialTicks);
         String str2 = str;
         if (str2 != null) {
            GuiSpawnDesktopUtil.handleString(str, this.width, this.height, 48);
         }
   }

   private String getString3() {
      
      
      return I18n.format("wdl.gui.player.position." + WDLManager.properties.getProperty("PlayerPos"));
   }

   @Override
   public void actionPerformed(GuiButton guiButton5) {
      
      
      
      
      
      if (guiButton5.enabled) {
         if (guiButton5.id == 1) {
            this.updateState();
         } else if (guiButton5.id == 2) {
            this.updateState3();
         } else if (guiButton5.id == 3) {
            this.updateState4();
         } else if (guiButton5.id == 4) {
            this.updateState5();
         } else if (guiButton5.id == 100) {
            this.mc.displayGuiScreen(this.guiScreen);
         }
      }
   }

   private void updateState4() {
      
      
      
      String property = WDLManager.properties.getProperty("PlayerPos");
      if (property.equals("keep")) {
         WDLManager.properties.setProperty("PlayerPos", "xyz");
      } else if (property.equals("xyz")) {
         WDLManager.properties.setProperty("PlayerPos", "keep");
      }

      this.guiButton4.displayString = this.getString3();
      this.updateState2();
   }

   @Override
   public void onGuiClosed() {
      
      
      if (this.hasProperty) {
         WDLManager.properties.setProperty("PlayerX", this.guiSpawnGuiText3.getText());
         WDLManager.properties.setProperty("PlayerY", this.guiSpawnGuiText2.getText());
         WDLManager.properties.setProperty("PlayerZ", this.guiSpawnGuiText.getText());
      }

      WDLManager.updateState2();
   }

   private void updateState5() {
      
      
      this.guiSpawnGuiText3.updateIndex((int)WDLManager.entityPlayerSP.posX);
      this.guiSpawnGuiText2.updateIndex((int)WDLManager.entityPlayerSP.posY);
      this.guiSpawnGuiText.updateIndex((int)WDLManager.entityPlayerSP.posZ);
   }
}
