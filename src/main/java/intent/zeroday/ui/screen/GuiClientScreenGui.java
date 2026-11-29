package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiClientApi;
import intent.zeroday.util.GuiClientApiHelper;
import intent.zeroday.util.GuiClientCefBrowser;
import intent.zeroday.util.GuiClientGuiClient;
import intent.zeroday.util.GameSettingsExt;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public final class GuiClientScreenGui extends GuiScreen {
   private static String beazAZ09Text = "^https?://(?:www\\.)?youtu\\.be/([a-zA-Z0-9_\\-]+)$";
   private transient GuiButton guiButton;
   private static String labelText = "^https?://(?:www\\.)?youtube\\.com/embed/([a-zA-Z0-9_\\-]+)(\\?.+)?$";
   private transient String labelText2;
   private transient GuiButton guiButton2;
   public transient GuiClientApiHelper guiClientApiHelper = null;
   private transient GuiButton guiButton3;
   private static String comwatchvazAZ09Text = "^https?://(?:www\\.)?youtube\\.com/watch\\?v=([a-zA-Z0-9_\\-]+)$";
   private transient GuiButton guiButton4;
   private transient GuiButton guiButton5 = null;
   public static GuiClientSubScreen guiClientSubScreen;
   private transient GuiTextField guiTextField;

   @Override
   public void updateScreen() {
      if (this.labelText2 != null && this.guiClientApiHelper != null) {
         this.guiClientApiHelper.loadURL(this.labelText2);
         this.labelText2 = null;
      }
   }

   @Override
   public void initGui() {
      
      
      
      
      GameSettingsExt.gameSettingsExt.guiClientSubScreen = null;
      if (this.guiClientApiHelper == null) {
         GuiClientApi guiClientApi = GuiClientGuiClient.getMcefHelper();
         if (guiClientApi == null) {
            return;
         }

         this.guiClientApiHelper = guiClientApi.resolveGuiClientApiHelper(this.labelText2 == null ? GuiClientCefBrowser.labelText : this.labelText2, false);
         this.labelText2 = null;
      }

      if (this.guiClientApiHelper != null) {
         this.guiClientApiHelper.resize(this.mc.displayWidth, this.mc.displayHeight - this.transformIndex(20));
      }

      Keyboard.enableRepeatEvents(true);
      this.buttonList.clear();
      if (this.guiTextField == null) {
         this.buttonList.add(this.guiButton5 = new GuiButton(0, 0, 0, 20, 20, "<"));
         this.buttonList.add(this.guiButton3 = new GuiButton(1, 20, 0, 20, 20, ">"));
         this.buttonList.add(this.guiButton2 = new GuiButton(2, this.width - 60, 0, 20, 20, "Go"));
         this.buttonList.add(this.guiButton4 = new GuiButton(3, this.width - 20, 0, 20, 20, "_"));
         this.buttonList.add(this.guiButton = new GuiButton(4, this.width - 40, 0, 20, 20, "YT"));
         this.guiButton.enabled = false;
         this.guiTextField = new GuiTextField(5, this.fontRendererObj, 40, 0, this.width - 100, 20);
         this.guiTextField.setMaxStringLength(65535);
      } else {
         this.buttonList.add(this.guiButton5);
         this.buttonList.add(this.guiButton3);
         this.buttonList.add(this.guiButton2);
         this.buttonList.add(this.guiButton4);
         this.buttonList.add(this.guiButton);
         this.guiButton.xPosition = this.width - 40;
         this.guiButton2.xPosition = this.width - 60;
         this.guiButton4.xPosition = this.width - 20;
         String str = this.guiTextField.getText();
         this.guiTextField = new GuiTextField(5, this.fontRendererObj, 40, 0, this.width - 100, 20);
         this.guiTextField.setMaxStringLength(65535);
         this.guiTextField.setText(str);
      }
   }

   public GuiClientScreenGui(String str) {
      this.guiButton3 = null;
      this.guiButton2 = null;
      this.guiButton4 = null;
      this.guiButton = null;
      this.guiTextField = null;
      this.labelText2 = null;
      this.labelText2 = str == null ? GuiClientCefBrowser.labelText : str;
   }

   @Override
   public void handleInput() {
      
      
      
      
      

      while (Keyboard.next()) {
         if (Keyboard.getEventKey() == 1) {
            this.mc.displayGuiScreen(null);
            return;
         }

         boolean eventKeyState = Keyboard.getEventKeyState();
         boolean focused = this.guiTextField.isFocused();
         char eventCharacter = Keyboard.getEventCharacter();
         int eventKey = Keyboard.getEventKey();
         if (this.guiClientApiHelper != null && !focused) {
            if (eventKeyState) {
               this.guiClientApiHelper.injectKeyPressedByKeyCode(eventKey, eventCharacter, 0);
            } else {
               this.guiClientApiHelper.injectKeyReleasedByKeyCode(eventKey, eventCharacter, 0);
            }

            if (eventCharacter != 0) {
               this.guiClientApiHelper.injectKeyTyped(eventCharacter, 0);
            }
         }

         if (!eventKeyState && focused && eventKey == 28) {
            this.actionPerformed(this.guiButton2);
         } else if (eventKeyState) {
            this.guiTextField.textboxKeyTyped(eventCharacter, eventKey);
         }
      }

      while (Mouse.next()) {
         int eventButton = Mouse.getEventButton();
         boolean eventButtonState = Mouse.getEventButtonState();
         int eventX = Mouse.getEventX();
         int eventY = Mouse.getEventY();
         int eventDWheel = Mouse.getEventDWheel();
         if (this.guiClientApiHelper != null) {
            int value = this.mc.displayHeight - eventY - this.transformIndex(20);
            if (eventDWheel != 0) {
               this.guiClientApiHelper.injectMouseWheel(eventX, value, 0, 1, eventDWheel);
            } else if (eventButton == -1) {
               this.guiClientApiHelper.injectMouseMove(eventX, value, 0, value < 0);
            } else {
               this.guiClientApiHelper.injectMouseButton(eventX, value, 0, eventButton + 1, eventButtonState, 1);
            }
         }

         if (eventButtonState) {
            int value2 = eventX * this.width / this.mc.displayWidth;
            int value3 = this.height - eventY * this.height / this.mc.displayHeight - 1;

            try {
               this.mouseClicked(value2, value3, eventButton);
            } catch (Throwable err) {
               err.printStackTrace();
            }

            this.guiTextField.mouseClicked(value2, value3, eventButton);
         }
      }
   }

   public void updateString(String labelText2) {
      if (this.guiClientApiHelper == null) {
         this.labelText2 = labelText2;
      } else {
         this.guiClientApiHelper.loadURL(labelText2);
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      this.guiTextField.drawTextBox();
      super.drawScreen(mouseX, mouseY, partialTicks);
      if (this.guiClientApiHelper != null) {
         GlStateManager.disableDepth();
         GlStateManager.enableTexture2D();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.guiClientApiHelper.draw(0.0, this.height, this.width, 20.0);
         GlStateManager.enableDepth();
      }
   }

   public void handleGuiClientApiHelper(GuiClientApiHelper guiClientApiHelper2, String str) {
      
      
      if (guiClientApiHelper2 == this.guiClientApiHelper && this.guiTextField != null) {
         this.guiTextField.setText(str);
         this.guiButton.enabled = str.matches("^https?://(?:www\\.)?youtube\\.com/watch\\?v=([a-zA-Z0-9_\\-]+)$")
            || str.matches("^https?://(?:www\\.)?youtu\\.be/([a-zA-Z0-9_\\-]+)$")
            || str.matches("^https?://(?:www\\.)?youtube\\.com/embed/([a-zA-Z0-9_\\-]+)(\\?.+)?$");
      }
   }

   @Override
   public void onGuiClosed() {
      if (!GameSettingsExt.gameSettingsExt.isActive() && this.guiClientApiHelper != null) {
         this.guiClientApiHelper.close();
      }

      Keyboard.enableRepeatEvents(false);
   }

   public int transformIndex(int value) {
      double amountD = (double)value / this.height * this.mc.displayHeight;
      return (int)amountD;
   }

   public GuiClientScreenGui() {
      this.guiButton3 = null;
      this.guiButton2 = null;
      this.guiButton4 = null;
      this.guiButton = null;
      this.guiTextField = null;
      this.labelText2 = null;
      this.labelText2 = GuiClientCefBrowser.labelText;
   }

   @Override
   public void actionPerformed(GuiButton guiButton6) {
      
      
      
      
      if (this.guiClientApiHelper != null) {
         if (guiButton6.id == 0) {
            this.guiClientApiHelper.goBack();
         } else if (guiButton6.id == 1) {
            this.guiClientApiHelper.goForward();
         } else if (guiButton6.id == 2) {
            String transformString2 = GameSettingsExt.gameSettingsExt.getGuiClientApi().transformString2(this.guiTextField.getText());
            this.guiClientApiHelper.loadURL(transformString2);
         } else if (guiButton6.id == 3) {
            GameSettingsExt.gameSettingsExt.setGuiClientScreenGui(this);
            this.mc.displayGuiScreen(null);
         } else if (guiButton6.id == 4) {
            String urL = this.guiClientApiHelper.getURL();
            String str = null;
            boolean enabled = false;
            if (urL.matches("^https?://(?:www\\.)?youtube\\.com/watch\\?v=([a-zA-Z0-9_\\-]+)$")) {
               str = urL.replaceFirst("^https?://(?:www\\.)?youtube\\.com/watch\\?v=([a-zA-Z0-9_\\-]+)$", "$1");
            } else if (urL.matches("^https?://(?:www\\.)?youtu\\.be/([a-zA-Z0-9_\\-]+)$")) {
               str = urL.replaceFirst("^https?://(?:www\\.)?youtu\\.be/([a-zA-Z0-9_\\-]+)$", "$1");
            } else if (urL.matches("^https?://(?:www\\.)?youtube\\.com/embed/([a-zA-Z0-9_\\-]+)(\\?.+)?$")) {
               enabled = true;
            }

            if (str != null || enabled) {
               GameSettingsExt.gameSettingsExt.setGuiClientScreenGui(this);
               this.mc.displayGuiScreen(guiClientSubScreen = new GuiClientSubScreen(this.guiClientApiHelper, str));
            }
         }
      }
   }
}
