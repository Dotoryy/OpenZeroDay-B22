package intent.zeroday.ui.screen;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.widget.CustomGuiTextField;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.EntityRendererExt;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.irc.protocol.IRCChatHelper;
import intent.zeroday.browser.GuiDiscordLoginHelper;
import intent.zeroday.browser.GuiDiscordHelper;
import intent.zeroday.browser.GuiDiscordDataModel;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.main.Main;
import net.minecraft.client.renderer.GlStateManager;

public final class GuiDiscordIntegrated extends GuiRender2DUtilScreen {
   public transient AnimationTimer animationTimer;
   public transient GuiDiscordHelper guiDiscordHelper;
   public transient GuiDiscordHelper guiDiscordHelper2;
   public transient CustomGuiTextField customGuiTextField;
   public static GuiDiscordDataModel guiDiscordDataModel;
   public transient boolean hasAnimationTimer;
   public static boolean hasLoggedIn;

   static final List resolveList(GuiDiscordIntegrated guiDiscordIntegrated) {
      return guiDiscordIntegrated.entries4;
   }

   @Override
   public void handleIndex(int value, int value2, GuiRender2DUtilScreen$StateType stateType, int value3, char charCode, int value4) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
         this.animationTimer.interpolate(this.hasAnimationTimer ? 0 : 1, 2.0F);
         GuiZeroCustomUtil.updateGuiScreen(this);
         if (this.hasAnimationTimer && this.animationTimer.getOutput() < 0.01) {
            this.updateState8();
         }
      }

      if (stateType == GuiRender2DUtilScreen$StateType.TYPE) {
         if (value4 == 1) {
            this.hasAnimationTimer = true;
         }

         if (!hasLoggedIn) {
            if (value4 == 15 && this.customGuiTextField.isFocused()) {
               this.customGuiTextField.setFocused(!this.customGuiTextField.isFocused());
            }

            if (value4 == 28 && !this.customGuiTextField.getText().isEmpty() && this.customGuiTextField.isFocused()) {
               this.guiDiscordHelper2.updateState3();
            }
         }
      }

      if (stateType == GuiRender2DUtilScreen$StateType.DRAW) {
         EntityRendererExt.renderAngle3((int)(this.animationTimer.getOutput() * 15.0F) + 1);
         processInt14(0, 0, this.width, this.height, (int)(this.animationTimer.getOutput() * 160.0F) << 24);
         float output = this.animationTimer.getOutput();
         float amountF = this.animationTimer.getOutput() / 4.0F + 0.75F;
         int rgbColor = new Color(1.0F, 1.0F, 1.0F, output).getRGB();
         int value5 = (int)(this.animationTimer.getOutput() * 255.0F) << 24 | 45379;
         processFloat4(this.width / 2.0F, this.height / 2.0F, amountF);
         if (!hasLoggedIn) {
            this.renderAngle(output, amountF, rgbColor);
         } else {
            float amountF2 = 250.0F;
            float amountF3 = 150.0F;
            float amountF4 = this.width / 2.0F - amountF2 / 2.0F;
            float amountF5 = this.height / 2.0F - amountF3 / 2.0F;
            float amountF6 = 4.0F;
            processDouble9(
               (double)(amountF4 - 2.0F),
               (double)amountF5,
               (double)amountF4,
               (double)(amountF5 + amountF3),
               (int)(this.animationTimer.getOutput() * 255.0F) << 24 | 45379
            );
            processDouble9(
               (double)amountF4,
               (double)amountF5,
               (double)(amountF4 + amountF2),
               (double)(amountF5 + amountF3),
               (int)(this.animationTimer.getOutput() * 255.0F) << 24 | 3750201
            );
            boolean condition = guiDiscordDataModel.username == null || guiDiscordDataModel.username.isEmpty();
            String str = !condition ? guiDiscordDataModel.username : guiDiscordDataModel.email;
            String str2 = (String)(condition ? FontManager.customFontRenderer24 : FontManager.customFontRenderer7)
               .resolveList2(str, 120.0)
               .get(0);
            if (str2.length() < str.length()) {
               str2 = str2 + "...";
            }

            (condition ? FontManager.customFontRenderer24 : FontManager.customFontRenderer7).resolveIndex(str2, amountF4 + amountF6, amountF5 + amountF6, rgbColor);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            FontManager.customFontRenderer29
               .resolveIndex(
                  guiDiscordDataModel.discordTag,
                  amountF4 + amountF6,
                  amountF5 + amountF6 + 4.0F + (condition ? FontManager.customFontRenderer24 : FontManager.customFontRenderer7).getHeight(),
                  rgbColor
               );
            String str3 = guiDiscordDataModel.discordId != null && !guiDiscordDataModel.discordId.isEmpty()
               ? "Discord Integrated"
               : "Not Discord Integrated";
            float amountF7 = 8 + FontManager.customFontRenderer29.resolveIndex4(str3);
            processFloat6((float)(amountF4 + amountF2 - amountF7 - amountF6), (float)(amountF5 + amountF6), (float)amountF7, (float)14.5F, value5);
            FontManager.customFontRenderer29.resolveIndex(str3, amountF4 + amountF2 - amountF7 + 4.0F - amountF6, amountF5 + 55.0F - 42.0F - 8.0F + amountF6, rgbColor);
            String str4 = guiDiscordDataModel.twoFactor ? "2FA Enabled" : "2FA Not Enabled";
            float amountF8 = 8 + FontManager.customFontRenderer29.resolveIndex4(str4);
            processFloat6((float)(amountF4 + amountF2 - amountF8 - amountF6), (float)(amountF5 + amountF6 + 14.5F + 4.0F), (float)amountF8, (float)14.5F, value5);
            FontManager.customFontRenderer29.resolveIndex(str4, amountF4 + amountF2 - amountF8 + 4.0F - amountF6, amountF5 + 13.0F + 14.5F - 4.0F + amountF6, rgbColor);
            processFloat4(
               amountF4 + amountF2 - this.guiDiscordHelper.guiDiscordHelperUtil.getAngle() / 2.0F - 4.0F,
               amountF5 + amountF3 - this.guiDiscordHelper.guiDiscordHelperUtil.getAngle2() / 2.0F - 4.0F,
               amountF
            );
            this.guiDiscordHelper
               .handleString(
                  "LOG OUT",
                  amountF4 + amountF2 - this.guiDiscordHelper.guiDiscordHelperUtil.getAngle() - 4.0F,
                  amountF5 + amountF3 - this.guiDiscordHelper.guiDiscordHelperUtil.getAngle2() - 4.0F,
                  32.5F,
                  12.5F,
                  output
               );
            processFloat5(
               (float)(amountF4 + amountF2 - this.guiDiscordHelper.guiDiscordHelperUtil.getAngle() / 2.0F - 4.0F),
               (float)(amountF5 + amountF3 - this.guiDiscordHelper.guiDiscordHelperUtil.getAngle2() / 2.0F - 4.0F),
               amountF
            );
            FontManager.customFontRenderer24.resolveIndex("Intent IRC", amountF4 + 6.0F, amountF5 + amountF3 - 30.0F, -1);
            String str5 = IRCChatHelper.connectedPropertiesExt == null
               ? "Not connected"
               : transformString("user", IRCChatHelper.connectedPropertiesExt.getAsInt4())
                  + (
                     IRCChatHelper.connectedPropertiesExt.getAsInt4() == IRCChatHelper.connectedPropertiesExt.getAsInt3()
                        ? ""
                        : " | " + IRCChatHelper.connectedPropertiesExt.getAsInt3() + " total"
                  )
                  + " online";
            FontManager.customFontRenderer29.resolveIndex(str5, amountF4 + 6.0F, amountF5 + amountF3 - 12.0F, -1);
         }

         GuiZeroCustomUtil.renderGuiScreen(this, output);
         processFloat5((float)(this.width / 2.0F), (float)(this.height / 2.0F), amountF);
      }
   }

   public static final String transformString(String str, int value) {
      return value + " " + str + (value == 1 ? "" : "s");
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      super.keyTyped(typedChar, keyCode);
   }

   public void renderAngle(float amountF, float amountF2, int value) {
      
      
      
      
      
      
      
      processDouble9(
         (double)(this.width / 2.0F - 75.0F - 2.0F),
         (double)(this.height / 2.0F - 50.0F),
         (double)(this.width / 2.0F - 75.0F),
         (double)(this.height / 2.0F + 50.0F),
         (int)(this.animationTimer.getOutput() * 255.0F) << 24 | 45379
      );
      processDouble9(
         (double)(this.width / 2.0F - 75.0F),
         (double)(this.height / 2.0F - 50.0F),
         (double)(this.width / 2.0F + 75.0F),
         (double)(this.height / 2.0F + 50.0F),
         (int)(this.animationTimer.getOutput() * 255.0F) << 24 | 3750201
      );
      processFloat4(this.width / 2.0F + 55.0F, this.height / 2.0F + 40.0F, amountF2);
      this.guiDiscordHelper2
         .handleString(
            "LOGIN",
            this.width / 2.0F - this.guiDiscordHelper2.guiDiscordHelperUtil.getAngle() / 2.0F + 55.0F,
            this.height / 2.0F - this.guiDiscordHelper2.guiDiscordHelperUtil.getAngle2() / 2.0F + 40.0F,
            32.5F,
            12.5F,
            amountF
         );
      processFloat5((float)(this.width / 2.0F + 55.0F), (float)(this.height / 2.0F + 40.0F), amountF2);
      processFloat4(this.width / 2.0F - 70.0F, this.height / 2.0F - 45.0F, amountF2);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      FontManager.customFontRenderer21.resolveIndex2("Log in with your", (double)(this.width / 2.0F - 70.0F), this.height / 2.0F - 45.0F, value);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      FontManager.customFontRenderer34.resolveIndex2("Intent Account", (double)(this.width / 2.0F - 70.0F), this.height / 2.0F - 45.0F + 12.0F, value);
      processFloat5((float)(this.width / 2.0F - 70.0F), (float)(this.height / 2.0F - 45.0F), amountF2);
      this.customGuiTextField.handleAngle(this.width / 2.0F - 70.0F, this.height / 2.0F - this.guiDiscordHelper2.guiDiscordHelperUtil.getAngle2() / 2.0F - 10.0F, 138.0F, 16.0F);
      processFloat4(this.width / 2.0F, this.height / 2.0F - 8.0F - this.guiDiscordHelper2.guiDiscordHelperUtil.getAngle2() / 2.0F, amountF2);
      this.customGuiTextField.handleIndex2(insideWindow, offsetPx6, this.transformAngle(amountF));
      processFloat5((float)(this.width / 2.0F), (float)(this.height / 2.0F - 8.0F - this.guiDiscordHelper2.guiDiscordHelperUtil.getAngle2() / 2.0F), amountF2);
   }

   public void updateState3() {
      
      this.entries4.clear();
      this.customGuiTextField = new CustomGuiTextField(1, minecraft.fontRendererObj, 0.0F, 0.0F, 0.0F, 0.0F);
      this.customGuiTextField.setMaxStringLength(128);
      this.customGuiTextField.setLabelText("API Key");
      this.updateCustomGuiTextFieldArray(this.customGuiTextField);
   }

   @Override
   public void initGui() {
      
      super.initGui();
   }

   public GuiDiscordIntegrated(GuiScreen guiScreen2) {
      super();
      
      
      this.animationTimer = new AnimationTimer();
      this.guiDiscordHelper = new GuiDiscordIntegrated$1(this, guiDiscordHelperUtil);
      this.guiDiscordHelper2 = new GuiDiscordIntegrated$2(this, guiDiscordHelperUtil);
      this.expanded2 = true;
      this.guiScreen = guiScreen2;
      this.updateGuiDiscordHelperArray(this.guiDiscordHelper2, this.guiDiscordHelper);
      if (hasLoggedIn) {
         this.guiDiscordHelper2.resetState2();
         this.guiDiscordHelper.resetState3();
         this.entries4.clear();
      } else {
         this.guiDiscordHelper.resetState2();
         this.guiDiscordHelper2.resetState3();
         this.updateState3();
      }

      if (!hasLoggedIn && ZeroDayClient.nameText != null && !ZeroDayClient.nameText.isEmpty()) {
         new Thread(this::updateState4).start();
      }
   }

   private void updateState4() {
      
      
      
      guiDiscordDataModel = new GuiDiscordLoginHelper().resolveGuiDiscordDataModel2(ZeroDayClient.nameText);
      if (guiDiscordDataModel == GuiDiscordLoginHelper.guiDiscordDataModel) {
         GuiZeroCustomUtil.handleString2("Login Error", "Email or password was incorrect.", GuiZeroModeType.IMPORTANT, GuiDiscordIntegrated.class);
      } else if (guiDiscordDataModel == GuiDiscordLoginHelper.guiDiscordDataModel2) {
         GuiZeroCustomUtil.handleString2("Account Error", "Unable to parse account data.", GuiZeroModeType.IMPORTANT, GuiDiscordIntegrated.class);
      } else if (guiDiscordDataModel != null) {
         Main.intentApiKey = this.customGuiTextField.getText();
         GuiZeroCustomUtil.handleString2("Intent.Store", "Logged into " + guiDiscordDataModel.username, GuiZeroModeType.INFO, GuiDiscordIntegrated.class);
         this.entries4.clear();
         this.guiDiscordHelper2.resetState2();
         this.guiDiscordHelper.resetState3();
      }

      hasLoggedIn = guiDiscordDataModel.loggedIn;
      this.guiDiscordHelper2.updateFlag(false);
   }
}
