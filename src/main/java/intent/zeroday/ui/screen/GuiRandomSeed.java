package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiSpawnDesktopUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCustomizeWorldScreen;
import net.minecraft.client.gui.GuiFlatPresets;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;

public final class GuiRandomSeed extends GuiScreen {
   private transient GuiButton guiButton;
   private transient GuiScreen guiScreen;
   private transient String labelText;
   private transient GuiButton guiButton2;
   private transient GuiButton guiButton3;
   private transient String buttonList2;
   private transient GuiTextField guiTextField;

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      
      super.keyTyped(typedChar, keyCode);
      this.guiTextField.textboxKeyTyped(typedChar, keyCode);
   }

   public GuiRandomSeed(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   @Override
   public void initGui() {
      
      
      
      
      
      
      this.labelText = I18n.format("wdl.gui.generator.seed");
      int textWidth = this.fontRendererObj.getStringWidth(this.labelText + " ");
      this.buttonList.clear();
      this.buttonList2 = I18n.format("wdl.gui.generator.title", WDLManager.worldDownloaderERROR2.replace('@', ':'));
      int value = this.height / 4 - 15;
      this.guiTextField = new GuiTextField(40, this.fontRendererObj, this.width / 2 - (100 - textWidth), value, 200 - textWidth, 18);
      this.guiTextField.setText(WDLManager.properties.getProperty("RandomSeed"));
      value += 22;
      this.guiButton = new GuiButton(1, this.width / 2 - 100, value, this.getString2());
      this.buttonList.add(this.guiButton);
      value += 22;
      this.guiButton2 = new GuiButton(2, this.width / 2 - 100, value, this.getString());
      this.buttonList.add(this.guiButton2);
      value += 22;
      this.guiButton3 = new GuiButton(3, this.width / 2 - 100, value, "");
      this.updateState2();
      this.buttonList.add(this.guiButton3);
      this.buttonList.add(new GuiButton(100, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
   }

   private void updateState() {
      
      
      
      
      String property = WDLManager.properties.getProperty("MapGenerator");
      if (property.equals("void")) {
         WDLManager.properties.setProperty("MapGenerator", "default");
         WDLManager.properties.setProperty("GeneratorName", "default");
         WDLManager.properties.setProperty("GeneratorVersion", "1");
         WDLManager.properties.setProperty("GeneratorOptions", "");
      } else if (property.equals("default")) {
         WDLManager.properties.setProperty("MapGenerator", "flat");
         WDLManager.properties.setProperty("GeneratorName", "flat");
         WDLManager.properties.setProperty("GeneratorVersion", "0");
         WDLManager.properties.setProperty("GeneratorOptions", "");
      } else if (property.equals("flat")) {
         WDLManager.properties.setProperty("MapGenerator", "largeBiomes");
         WDLManager.properties.setProperty("GeneratorName", "largeBiomes");
         WDLManager.properties.setProperty("GeneratorVersion", "0");
         WDLManager.properties.setProperty("GeneratorOptions", "");
      } else if (property.equals("largeBiomes")) {
         WDLManager.properties.setProperty("MapGenerator", "amplified");
         WDLManager.properties.setProperty("GeneratorName", "amplified");
         WDLManager.properties.setProperty("GeneratorVersion", "0");
         WDLManager.properties.setProperty("GeneratorOptions", "");
      } else if (property.equals("amplified")) {
         WDLManager.properties.setProperty("MapGenerator", "custom");
         WDLManager.properties.setProperty("GeneratorName", "custom");
         WDLManager.properties.setProperty("GeneratorVersion", "0");
         WDLManager.properties.setProperty("GeneratorOptions", "");
      } else if (property.equals("custom")) {
         WDLManager.properties.setProperty("MapGenerator", "legacy");
         WDLManager.properties.setProperty("GeneratorName", "default_1_1");
         WDLManager.properties.setProperty("GeneratorVersion", "0");
         WDLManager.properties.setProperty("GeneratorOptions", "");
      } else {
         WDLManager.properties.setProperty("MapGenerator", "void");
         WDLManager.properties.setProperty("GeneratorName", "flat");
         WDLManager.properties.setProperty("GeneratorVersion", "0");
         WDLManager.properties.setProperty("GeneratorOptions", ";0");
      }

      this.guiButton.displayString = this.getString2();
      this.updateState2();
   }

   private String getString() {
      
      
      return I18n.format("wdl.gui.generator.generateStructures." + WDLManager.properties.getProperty("MapFeatures"));
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      GuiSpawnDesktopUtil.handleIndex(23, 32, 0, 0, this.height, this.width);
      this.processFontRenderer2(this.fontRendererObj, this.buttonList2, this.width / 2, 8.0F, 16777215);
      this.processFontRenderer(this.fontRendererObj, this.labelText, this.width / 2 - 100, this.height / 4 - 10, 16777215);
      this.guiTextField.drawTextBox();
      super.drawScreen(mouseX, mouseY, partialTicks);
      String str = null;
      if (GuiSpawnDesktopUtil.canAcceptIndex(mouseX, mouseY, this.guiTextField)) {
         str = I18n.format("wdl.gui.generator.seed.description");
      } else if (this.guiButton.isMouseOver()) {
         str = I18n.format("wdl.gui.generator.generator.description");
      } else if (this.guiButton2.isMouseOver()) {
         str = I18n.format("wdl.gui.generator.generateStructures.description");
      }

      GuiSpawnDesktopUtil.handleString(str, this.width, this.height, 48);
   }

   private void updateState2() {
      
      
      if (WDLManager.properties.getProperty("MapGenerator", "").equals("flat")) {
         this.guiButton3.visible = true;
         this.guiButton3.displayString = I18n.format("wdl.gui.generator.flatSettings");
      } else if (WDLManager.properties.getProperty("MapGenerator", "").equals("custom")) {
         this.guiButton3.visible = true;
         this.guiButton3.displayString = I18n.format("wdl.gui.generator.customSettings");
      } else {
         this.guiButton3.visible = false;
      }
   }

   private String getString2() {
      
      
      return I18n.format("wdl.gui.generator.generator." + WDLManager.properties.getProperty("MapGenerator"));
   }

   @Override
   public void actionPerformed(GuiButton guiButton4) {
      
      
      
      
      
      
      if (guiButton4.enabled) {
         if (guiButton4.id == 1) {
            this.updateState();
         } else if (guiButton4.id == 2) {
            this.updateState3();
         } else if (guiButton4.id == 3) {
            if (WDLManager.properties.getProperty("MapGenerator", "").equals("flat")) {
               this.mc.displayGuiScreen(new GuiFlatPresets(new GuiRandomSeed$GuiCreateFlatWorldImpl(this)));
            } else if (WDLManager.properties.getProperty("MapGenerator", "").equals("custom")) {
               this.mc
                  .displayGuiScreen(
                     new GuiCustomizeWorldScreen(
                        new GuiRandomSeed$GuiCreateWorldImpl(this), WDLManager.properties.getProperty("GeneratorOptions", "")
                     )
                  );
            }
         } else if (guiButton4.id == 100) {
            this.mc.displayGuiScreen(this.guiScreen);
         }
      }
   }

   @Override
   public void updateScreen() {
      
      this.guiTextField.updateCursorCounter();
      super.updateScreen();
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
      this.guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
   }

   private void updateState3() {
      
      
      if (WDLManager.properties.getProperty("MapFeatures").equals("true")) {
         WDLManager.properties.setProperty("MapFeatures", "false");
      } else {
         WDLManager.properties.setProperty("MapFeatures", "true");
      }

      this.guiButton2.displayString = this.getString();
   }

   @Override
   public void onGuiClosed() {
      
      
      WDLManager.properties.setProperty("RandomSeed", this.guiTextField.getText());
      WDLManager.updateState2();
   }
}
