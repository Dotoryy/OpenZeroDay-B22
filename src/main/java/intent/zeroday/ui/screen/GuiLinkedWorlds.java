package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiSpawnDesktopUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;

public final class GuiLinkedWorlds extends GuiLinkedSubScreen {
   private transient GuiLinkedWorlds$Callback callback;
   private transient int viewWidth;
   private transient GuiTextField guiTextField;
   private transient GuiButton guiButton;
   private transient GuiButton guiButton2;
   private transient GuiButton guiButton3;
   private transient int id;
   private transient List<GuiLinkedWorlds$Entry> worldnameList;
   private transient String text;
   private transient GuiTextField guiTextField2;
   private transient List<GuiLinkedWorlds$Entry> linkedworldsList;
   private transient boolean hasId;
   private transient GuiButton guiButton4;
   private transient String labelText3;
   private transient GuiButton guiButton5;
   private transient GuiLinkedWorlds$Entry entry;

   static final List resolveList(GuiLinkedWorlds guiLinkedWorlds) {
      return guiLinkedWorlds.worldnameList;
   }

   static final GuiLinkedWorlds$Entry resolveGuiLinkedWorldsEntry(GuiLinkedWorlds guiLinkedWorlds2) {
      return guiLinkedWorlds2.entry;
   }

   public GuiLinkedWorlds(String labelText3, GuiLinkedWorlds$Callback callback2) {
      super();
      
      
      this.id = 0;
      this.text = "";
      this.labelText3 = labelText3;
      this.callback = callback2;
      String[] textArr = WDLManager.properties2.getProperty("LinkedWorlds").split("\\|");
      this.linkedworldsList = new ArrayList<>();
      String[] textArr2 = textArr;
      int length = textArr.length;

      for (int idx = 0; idx < length; idx++) {
         String str = textArr2[idx];
         if (str != null && !str.isEmpty()) {
            Properties properties = WDLManager.resolveProperties(str);
            if (properties.containsKey("WorldName")) {
               String property = properties.getProperty("WorldName", str);
               this.linkedworldsList.add(new GuiLinkedWorlds$Entry(str, property));
            }
         }
      }

      this.worldnameList = new ArrayList<>();
      this.worldnameList.addAll(this.linkedworldsList);
   }

   private void renderOverlay() {
      
      
      
      
      
      if (this.entry != null) {
         String str = "Info about " + this.entry.labelText2;
         List list = this.entry.getList();
         int textWidth = this.fontRendererObj.getStringWidth(str);

         for (String str2 : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (list)) {
            int textWidth2 = this.fontRendererObj.getStringWidth(str2);
            if (textWidth2 > textWidth) {
               textWidth = textWidth2;
            }
         }

         processInt14(2, 61, 5 + textWidth + 3, this.height - 61, Integer.MIN_VALUE);
         this.processFontRenderer(this.fontRendererObj, str, 5.0F, 64.0F, 16777215);
         int value = 64 + this.fontRendererObj.FONT_HEIGHT;

         for (String str3 : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (list)) {
            this.processFontRenderer(this.fontRendererObj, str3, 5.0F, value, 16777215);
            value += this.fontRendererObj.FONT_HEIGHT;
         }
      }
   }

   static final int resolveIndex(GuiLinkedWorlds guiLinkedWorlds3) {
      return guiLinkedWorlds3.id;
   }

   @Override
   public void actionPerformed(GuiButton guiButton6) {
      
      
      if (guiButton6.enabled) {
         if (guiButton6 instanceof GuiLinkedWorlds$GuiButtonImpl) {
            this.entry = ((GuiLinkedWorlds$GuiButtonImpl)guiButton6).getGuiLinkedWorldsEntry();
            if (this.entry != null) {
               this.guiButton5.enabled = true;
            } else {
               this.guiButton5.enabled = false;
            }
         } else if (guiButton6.id == -1) {
            this.callback.updateState();
         } else if (guiButton6.id == -2) {
            this.callback.updateString(this.entry.labelText);
         } else if (guiButton6.id == -3) {
            this.hasId = true;
         } else if (guiButton6.id == -4) {
            this.id--;
         } else if (guiButton6.id == -5) {
            this.id++;
         }
      }
   }

   private void updateString2(String str) {
      
      
      String str2 = str;
      char[] charValArr = "\\/:*?\"<>|.".toCharArray();
      char[] charValArr2 = charValArr;
      int length = charValArr.length;

      for (int idx = 0; idx < length; idx++) {
         char charCode = charValArr2[idx];
         str2 = str2.replace(charCode, '_');
      }

      Properties properties3 = new Properties(WDLManager.properties2);
      properties3.setProperty("WorldName", str);
      String property = WDLManager.properties2.getProperty("LinkedWorlds");
      property = property + "|" + str2;
      WDLManager.properties2.setProperty("LinkedWorlds", property);
      WDLManager.writeString(str2, properties3);
      this.linkedworldsList.add(new GuiLinkedWorlds$Entry(str2, str));
      this.updateState2();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void initGui() {
      
      
      
      
      super.initGui();
      
      this.viewWidth = (this.width - 50) / 155;
      int viewWidth = this.viewWidth;
      byte byteData = 1;
      if (this.viewWidth < 1) {
            this.viewWidth = 1;
         }

         viewWidth = this.viewWidth * 155 + 45;
         byteData = 2;

      int value = viewWidth / byteData;
      int value2 = this.height - 49;
      this.guiButton4 = new GuiButton(-1, this.width / 2 - 155, this.height - 25, 150, 20, I18n.format("gui.cancel"));
      this.buttonList.add(this.guiButton4);
      this.guiButton5 = new GuiButton(-2, this.width / 2 + 5, this.height - 25, 150, 20, I18n.format("wdl.gui.multiworldSelect.done"));
      this.guiButton5.enabled = this.entry != null;
      this.buttonList.add(this.guiButton5);
      this.guiButton3 = new GuiButton(-4, this.width / 2 - value, value2, 20, 20, "<");
      this.buttonList.add(this.guiButton3);
      int value3 = 0;
      

      while (true) {
         while (value3 < this.viewWidth) {
            this.buttonList.add(new GuiLinkedWorlds$GuiButtonImpl(this, value3, this.width / 2 - value + value3 * 155 + 25, value2, 150, 20));
            value3++;
         }

         this.guiButton = new GuiButton(-5, this.width / 2 - value + 25 + this.viewWidth * 155, value2, 20, 20, ">");
         this.buttonList.add(this.guiButton);
         this.guiButton2 = new GuiButton(-3, this.width / 2 - 155, 29, 150, 20, I18n.format("wdl.gui.multiworldSelect.newName"));
         this.buttonList.add(this.guiButton2);
         this.guiTextField = new GuiTextField(40, this.fontRendererObj, this.width / 2 - 155, 29, 150, 20);
         this.guiTextField2 = new GuiTextField(41, this.fontRendererObj, this.width / 2 + 5, 29, 150, 20);
         this.guiTextField2.setText(this.text);
         return;

         
      }
   }

   private void updateState2() {
      String toLowerCase = this.text.toLowerCase();
      this.worldnameList.clear();

      for (GuiLinkedWorlds$Entry mapEntry : this.linkedworldsList) {
         if (mapEntry.labelText2.toLowerCase().contains(toLowerCase)) {
            this.worldnameList.add(mapEntry);
         }
      }
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      super.mouseClicked(mouseX, mouseY, mouseButton);
      if (this.hasId) {
         this.guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
      }

      this.guiTextField2.mouseClicked(mouseX, mouseY, mouseButton);
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      
      
      
      
      
      if (keyCode == 1) {
         this.callback.updateState();
      }

      super.keyTyped(typedChar, keyCode);
      if (this.hasId) {
         this.guiTextField.textboxKeyTyped(typedChar, keyCode);
         if (keyCode == 28) {
            String str = this.guiTextField.getText();
            if (str != null && !str.isEmpty()) {
               this.updateString2(str);
               this.guiTextField.setText("");
               this.hasId = false;
            }
         }
      }

      if (this.guiTextField2.textboxKeyTyped(typedChar, keyCode)) {
         this.text = this.guiTextField2.getText();
         this.updateState2();
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      if (this.id >= this.linkedworldsList.size() - this.viewWidth) {
         this.id = this.linkedworldsList.size() - this.viewWidth;
         this.guiButton.enabled = false;
      } else {
         this.guiButton.enabled = true;
      }

      if (this.id <= 0) {
         this.id = 0;
         this.guiButton3.enabled = false;
      } else {
         this.guiButton3.enabled = true;
      }

      GuiSpawnDesktopUtil.renderIndex(53, 53, 0, 0, this.height, this.width);
      this.processFontRenderer2(this.fontRendererObj, this.labelText3, this.width / 2, 8.0F, 16777215);
      this.processFontRenderer2(this.fontRendererObj, I18n.format("wdl.gui.multiworldSelect.subtitle"), this.width / 2, 18.0F, 16711680);
      if (this.hasId) {
         this.guiTextField.drawTextBox();
      }

      this.guiTextField2.drawTextBox();
      if (this.guiTextField2.getText().isEmpty() && !this.guiTextField2.isFocused()) {
         this.processFontRenderer(
            this.fontRendererObj,
            I18n.format("wdl.gui.multiworldSelect.search"),
            this.guiTextField2.xPosition + 4,
            this.guiTextField2.yPosition + 6,
            9474192
         );
      }

      this.guiButton2.visible = !this.hasId;
      super.drawScreen(mouseX, mouseY, partialTicks);
      this.renderOverlay();
   }

   @Override
   public void updateScreen() {
      
      this.guiTextField.updateCursorCounter();
      this.guiTextField2.updateCursorCounter();
      super.updateScreen();
   }
}
