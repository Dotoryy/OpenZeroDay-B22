package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiSpawnGuiText;
import intent.zeroday.util.GuiSpawnDesktopUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;

public final class GuiSpawnX extends GuiScreen {
   private transient GuiScreen guiScreen;
   private transient GuiSpawnGuiText guiSpawnGuiText;
   private transient boolean hasProperty = false;
   private transient GuiButton guiButton;
   private transient GuiButton guiButton2;
   private transient GuiButton guiButton3;
   private transient GuiButton guiButton4;
   private transient GuiButton guiButton5;
   private transient int guiButton22;
   private transient String buttonList2;
   private transient GuiSpawnGuiText guiSpawnGuiText2;
   private transient GuiButton guiButton6;
   private transient GuiSpawnGuiText guiSpawnGuiText3;

   @Override
   public void onGuiClosed() {
      
      
      if (this.hasProperty) {
         WDLManager.properties.setProperty("SpawnX", this.guiSpawnGuiText2.getText());
         WDLManager.properties.setProperty("SpawnY", this.guiSpawnGuiText.getText());
         WDLManager.properties.setProperty("SpawnZ", this.guiSpawnGuiText3.getText());
      }

      WDLManager.updateState2();
   }

   private String getString() {
      
      
      return I18n.format("wdl.gui.world.allowCheats." + WDLManager.properties2.getProperty("AllowCheats"));
   }

   private String getString2() {
      
      
      return I18n.format("wdl.gui.world.weather." + WDLManager.properties2.getProperty("Weather"));
   }

   private String getString3() {
      
      
      String format = I18n.format("wdl.gui.world.time." + WDLManager.properties2.getProperty("Time"));
      if (format.startsWith("wdl.gui.world.time.")) {
         format = I18n.format("wdl.gui.world.time.custom", WDLManager.properties2.getProperty("Time"));
      }

      return format;
   }

   private String getString4() {
      
      
      return I18n.format("wdl.gui.world.spawn." + WDLManager.properties.getProperty("Spawn"));
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      
      super.keyTyped(typedChar, keyCode);
      this.guiSpawnGuiText2.textboxKeyTyped(typedChar, keyCode);
      this.guiSpawnGuiText.textboxKeyTyped(typedChar, keyCode);
      this.guiSpawnGuiText3.textboxKeyTyped(typedChar, keyCode);
   }

   private String getString5() {
      
      
      return I18n.format("wdl.gui.world.gamemode." + WDLManager.properties2.getProperty("GameType"));
   }

   private void updateState() {
      
      
      String property = WDLManager.properties2.getProperty("Weather");
      if (property.equals("keep")) {
         WDLManager.properties2.setProperty("Weather", "sunny");
      } else if (property.equals("sunny")) {
         WDLManager.properties2.setProperty("Weather", "rain");
      } else if (property.equals("rain")) {
         WDLManager.properties2.setProperty("Weather", "thunderstorm");
      } else if (property.equals("thunderstorm")) {
         WDLManager.properties2.setProperty("Weather", "keep");
      }

      this.guiButton.displayString = this.getString2();
   }

   public GuiSpawnX(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   private void updateState2() {
      
      
      if (WDLManager.properties2.getProperty("AllowCheats").equals("true")) {
         WDLManager.properties2.setProperty("AllowCheats", "false");
      } else {
         WDLManager.properties2.setProperty("AllowCheats", "true");
      }

      this.guiButton4.displayString = this.getString();
   }

   private void updateState3() {
      
      
      this.guiSpawnGuiText2.updateIndex((int)WDLManager.entityPlayerSP.posX);
      this.guiSpawnGuiText.updateIndex((int)WDLManager.entityPlayerSP.posY);
      this.guiSpawnGuiText3.updateIndex((int)WDLManager.entityPlayerSP.posZ);
   }

   private void updateState4() {
      
      
      String property = WDLManager.properties2.getProperty("GameType");
      if (property.equals("keep")) {
         WDLManager.properties2.setProperty("GameType", "creative");
      } else if (property.equals("creative")) {
         WDLManager.properties2.setProperty("GameType", "survival");
      } else if (property.equals("survival")) {
         WDLManager.properties2.setProperty("GameType", "hardcore");
      } else if (property.equals("hardcore")) {
         WDLManager.properties2.setProperty("GameType", "keep");
      }

      this.guiButton3.displayString = this.getString5();
   }

   private void updateState5() {
      
      boolean hasProperty = WDLManager.properties.getProperty("Spawn").equals("xyz");
      this.hasProperty = hasProperty;
      this.guiButton5.visible = hasProperty;
   }

   @Override
   public void actionPerformed(GuiButton guiButton7) {
      
      
      
      
      
      
      
      if (guiButton7.enabled) {
         if (guiButton7.id == 1) {
            this.updateState4();
         } else if (guiButton7.id == 2) {
            this.updateState6();
         } else if (guiButton7.id == 3) {
            this.updateState();
         } else if (guiButton7.id == 4) {
            this.updateState7();
         } else if (guiButton7.id == 5) {
            this.updateState3();
         } else if (guiButton7.id == 6) {
            this.updateState2();
         } else if (guiButton7.id == 100) {
            this.mc.displayGuiScreen(this.guiScreen);
         }
      }
   }

   private void updateState6() {
      
      
      String property = WDLManager.properties2.getProperty("Time");
      if (property.equals("keep")) {
         WDLManager.properties2.setProperty("Time", "23000");
      } else if (property.equals("23000")) {
         WDLManager.properties2.setProperty("Time", "0");
      } else if (property.equals("0")) {
         WDLManager.properties2.setProperty("Time", "6000");
      } else if (property.equals("6000")) {
         WDLManager.properties2.setProperty("Time", "11500");
      } else if (property.equals("11500")) {
         WDLManager.properties2.setProperty("Time", "12500");
      } else if (property.equals("12500")) {
         WDLManager.properties2.setProperty("Time", "18000");
      } else {
         WDLManager.properties2.setProperty("Time", "keep");
      }

      this.guiButton6.displayString = this.getString3();
   }

   @Override
   public void updateScreen() {
      
      this.guiSpawnGuiText2.updateCursorCounter();
      this.guiSpawnGuiText.updateCursorCounter();
      this.guiSpawnGuiText3.updateCursorCounter();
      super.updateScreen();
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      GuiSpawnDesktopUtil.handleIndex(23, 32, 0, 0, this.height, this.width);
      this.processFontRenderer2(this.fontRendererObj, this.buttonList2, this.width / 2, 8.0F, 16777215);
      if (this.hasProperty) {
         this.processFontRenderer(this.fontRendererObj, "X:", this.width / 2 - 99, this.guiButton22, 16777215);
         this.processFontRenderer(this.fontRendererObj, "Y:", this.width / 2 - 31, this.guiButton22, 16777215);
         this.processFontRenderer(this.fontRendererObj, "Z:", this.width / 2 + 37, this.guiButton22, 16777215);
         this.guiSpawnGuiText2.drawTextBox();
         this.guiSpawnGuiText.drawTextBox();
         this.guiSpawnGuiText3.drawTextBox();
      }

      super.drawScreen(mouseX, mouseY, partialTicks);
      String str = null;
      if (this.guiButton4.isMouseOver()) {
         str = I18n.format("wdl.gui.world.allowCheats.description");
      } else if (this.guiButton3.isMouseOver()) {
         str = I18n.format("wdl.gui.world.gamemode.description");
      } else if (this.guiButton6.isMouseOver()) {
         str = I18n.format("wdl.gui.world.time.description");
      } else if (this.guiButton.isMouseOver()) {
         str = I18n.format("wdl.gui.world.weather.description");
      } else if (this.guiButton2.isMouseOver()) {
         str = I18n.format("wdl.gui.world.spawn.description");
      } else if (this.guiButton5.isMouseOver()) {
         str = I18n.format("wdl.gui.world.setSpawnToCurrentPosition.description");
      }

      if (this.hasProperty) {
         if (GuiSpawnDesktopUtil.canAcceptIndex(mouseX, mouseY, this.guiSpawnGuiText2)) {
            str = I18n.format("wdl.gui.world.spawnPos.description", "X");
         } else if (GuiSpawnDesktopUtil.canAcceptIndex(mouseX, mouseY, this.guiSpawnGuiText)) {
            str = I18n.format("wdl.gui.world.spawnPos.description", "Y");
         } else if (GuiSpawnDesktopUtil.canAcceptIndex(mouseX, mouseY, this.guiSpawnGuiText3)) {
            str = I18n.format("wdl.gui.world.spawnPos.description", "Z");
         }
      }

      GuiSpawnDesktopUtil.handleString(str, this.width, this.height, 48);
   }

   @Override
   public void initGui() {
      
      
      
      
      
      
      
      
      
      this.buttonList.clear();
      this.buttonList2 = I18n.format("wdl.gui.world.title", WDLManager.worldDownloaderERROR2.replace('@', ':'));
      int value = this.height / 4 - 15;
      this.guiButton3 = new GuiButton(1, this.width / 2 - 100, value, this.getString5());
      this.buttonList.add(this.guiButton3);
      value += 22;
      this.guiButton4 = new GuiButton(6, this.width / 2 - 100, value, this.getString());
      this.buttonList.add(this.guiButton4);
      value += 22;
      this.guiButton6 = new GuiButton(2, this.width / 2 - 100, value, this.getString3());
      this.buttonList.add(this.guiButton6);
      value += 22;
      this.guiButton = new GuiButton(3, this.width / 2 - 100, value, this.getString2());
      this.buttonList.add(this.guiButton);
      value += 22;
      this.guiButton2 = new GuiButton(4, this.width / 2 - 100, value, this.getString4());
      this.buttonList.add(this.guiButton2);
      value += 22;
      this.guiButton22 = value + 4;
      this.guiSpawnGuiText2 = new GuiSpawnGuiText(40, this.fontRendererObj, this.width / 2 - 87, value, 50, 16);
      this.guiSpawnGuiText = new GuiSpawnGuiText(41, this.fontRendererObj, this.width / 2 - 19, value, 50, 16);
      this.guiSpawnGuiText3 = new GuiSpawnGuiText(42, this.fontRendererObj, this.width / 2 + 48, value, 50, 16);
      this.guiSpawnGuiText2.setText(WDLManager.properties.getProperty("SpawnX"));
      this.guiSpawnGuiText.setText(WDLManager.properties.getProperty("SpawnY"));
      this.guiSpawnGuiText3.setText(WDLManager.properties.getProperty("SpawnZ"));
      this.guiSpawnGuiText2.setMaxStringLength(7);
      this.guiSpawnGuiText.setMaxStringLength(7);
      this.guiSpawnGuiText3.setMaxStringLength(7);
      value += 18;
      this.guiButton5 = new GuiButton(5, this.width / 2, value, 100, 20, I18n.format("wdl.gui.world.setSpawnToCurrentPosition"));
      this.buttonList.add(this.guiButton5);
      this.updateState5();
      this.buttonList.add(new GuiButton(100, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
   }

   private void updateState7() {
      
      
      
      String property = WDLManager.properties.getProperty("Spawn");
      if (property.equals("auto")) {
         WDLManager.properties.setProperty("Spawn", "player");
      } else if (property.equals("player")) {
         WDLManager.properties.setProperty("Spawn", "xyz");
      } else if (property.equals("xyz")) {
         WDLManager.properties.setProperty("Spawn", "auto");
      }

      this.guiButton2.displayString = this.getString4();
      this.updateState5();
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
      if (this.hasProperty) {
         this.guiSpawnGuiText2.mouseClicked(mouseX, mouseY, mouseButton);
         this.guiSpawnGuiText.mouseClicked(mouseX, mouseY, mouseButton);
         this.guiSpawnGuiText3.mouseClicked(mouseX, mouseY, mouseButton);
      }
   }
}
