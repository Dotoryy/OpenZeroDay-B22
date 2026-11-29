package intent.zeroday.ui.screen;

import intent.zeroday.wdl.handler.WdlPermissionsUtil;
import intent.zeroday.util.GuiReloadGuiList;
import java.io.IOException;
import java.util.Map.Entry;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;

public final class GuiPermissionRequest extends GuiScreen {
   private transient GuiButton guiButton;
   private transient GuiTextField guiTextField;
   private transient GuiScreen guiScreen;
   private static int offsetPx;
   private static int offsetPx2;
   private transient GuiReloadGuiList guiReloadGuiList;

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      
      this.guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
      this.guiReloadGuiList.mouseClicked(mouseX, mouseY, mouseButton);
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      
      
      
      
      
      
      super.keyTyped(typedChar, keyCode);
      this.guiTextField.textboxKeyTyped(typedChar, keyCode);
      if (this.guiTextField.isFocused()) {
         String str = this.guiTextField.getText();
         boolean enabled = false;
         if (str.contains("=")) {
            String[] textArr = str.split("=", 2);
            if (textArr.length == 2) {
               String str2 = textArr[0];
               String str3 = textArr[1];
               enabled = WdlPermissionsUtil.canAcceptString(str2, str3);
               if (enabled && keyCode == 28) {
                  this.guiTextField.setText("");
                  enabled = false;
                  WdlPermissionsUtil.handleString(str2, str3);
                  this.guiReloadGuiList.updateString("Requesting '" + str2 + "' to be '" + str3 + "'.");
                  this.guiButton.enabled = true;
               }
            }
         }

         this.guiTextField.setTextColor(enabled ? 4251712 : 14696512);
      }
   }

   @Override
   public void actionPerformed(GuiButton guiButton2) throws IOException {
      
      
      if (guiButton2.id == 1) {
         WdlPermissionsUtil.sendPacketUpdate();
         guiButton2.displayString = "Submitted!";
      }

      if (guiButton2.id == 100) {
         this.mc.displayGuiScreen(this.guiScreen);
      }

      if (guiButton2.id == 200) {
         this.mc.displayGuiScreen(new GuiReloadPermissions(this.guiScreen));
      }

      if (guiButton2.id == 202) {
         this.mc.displayGuiScreen(new GuiSendRequest(this.guiScreen));
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      if (this.guiReloadGuiList != null) {
         this.guiReloadGuiList.drawScreen(mouseX, mouseY, partialTicks);
         this.guiTextField.drawTextBox();
         this.processFontRenderer2(this.fontRendererObj, "Permission request", this.width / 2, 8.0F, 16777215);
         super.drawScreen(mouseX, mouseY, partialTicks);
      }
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      
      if (!this.guiReloadGuiList.mouseReleased(mouseX, mouseY, state)) {
         super.mouseReleased(mouseX, mouseY, state);
      }
   }

   @Override
   public void initGui() {
      
      
      this.guiReloadGuiList = new GuiReloadGuiList(this.mc, this.width, this.height, 61, 32);
      this.guiReloadGuiList.updateString("\u00a7c\u00a7lThis is a work in progress.");
      
      this.guiReloadGuiList.updateString("You can request permissions in this GUI, although it currently requires manually specifying the names.");
      this.guiReloadGuiList.updateState2();
      this.guiReloadGuiList.updateString("Boolean fields: " + WdlPermissionsUtil.getentityrangesList);
      this.guiReloadGuiList.updateString("Integer fields: " + WdlPermissionsUtil.saveradiusList);
      this.guiReloadGuiList.updateState2();

      for (Entry mapEntry : WdlPermissionsUtil.getMap2().entrySet()) {
         this.guiReloadGuiList.updateString("Requesting '" + (String)mapEntry.getKey() + "' to be '" + (String)mapEntry.getValue() + "'.");
      }

      this.guiTextField = new GuiTextField(0, this.fontRendererObj, this.width / 2 - 155, 18, 150, 20);
      this.guiButton = new GuiButton(1, this.width / 2 + 5, 18, 150, 20, "Submit request");
      this.guiButton.enabled = !WdlPermissionsUtil.getMap2().isEmpty();
      this.buttonList.add(this.guiButton);
      this.buttonList.add(new GuiButton(100, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
      this.buttonList.add(new GuiButton(200, this.width / 2 - 155, 39, 100, 20, I18n.format("wdl.gui.permissions.current")));
      this.buttonList.add(new GuiButton(201, this.width / 2 - 50, 39, 100, 20, I18n.format("wdl.gui.permissions.request")));
      this.buttonList.add(new GuiButton(202, this.width / 2 + 55, 39, 100, 20, I18n.format("wdl.gui.permissions.overrides")));
   }

   @Override
   public void updateScreen() {
      
      this.guiTextField.updateCursorCounter();
      super.updateScreen();
   }

   @Override
   public void handleMouseInput() throws IOException {
      
      
      super.handleMouseInput();
      this.guiReloadGuiList.handleMouseInput();
   }

   public GuiPermissionRequest(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }
}
