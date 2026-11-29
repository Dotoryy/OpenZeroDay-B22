package intent.zeroday.browser;
import intent.zeroday.ui.component.GuiCustomScreen16Inner2ApiHelper;
import intent.zeroday.util.GuiClientApi;
import intent.zeroday.util.GuiClientApiHelper;
import intent.zeroday.util.GuiClientCefBrowser;
import intent.zeroday.util.GuiClientGuiClient;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.event.impl.EventRender2D;
import intent.zeroday.module.impl.player.Browser;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.CustomFontRenderer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.screen.GuiRender2DUtilScreen;
import intent.zeroday.ui.screen.GuiRender2DUtilScreen$StateType;
import intent.zeroday.ui.screen.GuiBrowser;
import intent.zeroday.ui.widget.CustomGuiTextField;
import intent.zeroday.util.render.Render2DUtil;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;

public final class GuiBrowserShadowHelper extends GuiCustomScreen16Inner2ApiHelper implements Render2DUtil {
   public transient float renderPos;
   public transient boolean hasAnimationTimer4;
   public transient GuiClientApiHelper guiClientApiHelper;
   private static int[] intValueArray;
   public transient float renderPos2;
   public transient float renderPos3;
   public transient AnimationTimer animationTimer;
   public transient boolean hasHeight;
   public transient float renderPos4;
   public transient float renderPos5;
   public transient AnimationTimer animationTimer2;
   public transient boolean expanded;
   public transient CustomGuiTextField customGuiTextField;
   public static float renderPos6 = 1.0F;
   private transient String urL;
   public transient AnimationTimer animationTimer3;
   public transient boolean hasAnimationTimer7;
   public transient float renderPos7;
   public transient AnimationTimer animationTimer4;
   public transient AnimationTimer animationTimer5;
   public transient AnimationTimer animationTimer6;
   private transient String text;
   public transient AnimationTimer animationTimer7;

   public GuiBrowserShadowHelper(
      String str,
      float amountF,
      float amountF2,
      float amountF3,
      float amountF4,
      float amountF5,
      float amountF6,
      float amountF7,
      float amountF8,
      float amountF9,
      float amountF10,
      boolean enabled,
      boolean enabled2,
      boolean enabled3,
      boolean enabled4,
      boolean enabled5,
      boolean enabled6,
      GuiBrowserModeType guiBrowserModeType2
   ) {
      super(str, amountF, amountF2, amountF3, amountF4, amountF5, amountF6, amountF7, amountF8, 1.7777778F, amountF9, amountF10, enabled, enabled2, enabled3, enabled4, enabled5, enabled6, false, guiBrowserModeType2);
      
      
      this.guiClientApiHelper = null;
      this.expanded = true;
      this.animationTimer4 = new AnimationTimer();
      this.animationTimer3 = new AnimationTimer();
      this.animationTimer5 = new AnimationTimer();
      this.animationTimer6 = new AnimationTimer();
      this.animationTimer2 = new AnimationTimer();
      this.animationTimer = new AnimationTimer();
      this.animationTimer7 = new AnimationTimer();
      if (this.guiClientApiHelper == null) {
         GuiClientApi guiClientApi = GuiClientGuiClient.getMcefHelper();
         if (guiClientApi == null) {
            return;
         }

         this.guiClientApiHelper = guiClientApi.resolveGuiClientApiHelper(
            this.text == null ? GuiClientCefBrowser.labelText : this.text, false
         );
         this.text = null;
      }

      if (this.customGuiTextField == null) {
         this.customGuiTextField = new CustomGuiTextField(0, Minecraft.getMinecraft().fontRendererObj, 5.0F, 5.0F, 5.0F, 5.0F);
      }

      if (this.guiClientApiHelper != null) {
         this.guiClientApiHelper.resize((int)amountF3 * 2, (int)amountF4 * 2);
      }
   }

   @Override
   public void renderIndex(int renderPos, int renderPos7, GuiRender2DUtilScreen$StateType stateType, int value, char charCode, int value2) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      int value3 = Render2DUtil.transformIndex3(-1140850689, this.renderPos13);
      int value4 = Render2DUtil.transformIndex3(-1, this.renderPos13);
      ScaledResolution scaledRes = new ScaledResolution(Minecraft.getMinecraft());
      float amountF = 10.5F;
      float amountF2 = 22.5F;
      GuiScreen guiScreen = Minecraft.getMinecraft().currentScreen;
      boolean condition = this.hasHeight || GuiScreen.isAltKeyDown();
      if (stateType == GuiRender2DUtilScreen$StateType.TYPE && GuiScreen.isKeyComboCtrlV(value2) && condition && !this.customGuiTextField.isFocused()) {
         try {
            String transferData = (String)Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null).getTransferData(DataFlavor.stringFlavor);
            if (this.guiClientApiHelper != null) {
               char[] charValArr;
               int length = (charValArr = transferData.toCharArray()).length;

               for (int idx = 0; idx < length; idx++) {
                  char charCode2 = charValArr[idx];
                  this.guiClientApiHelper.injectKeyTyped(charCode2, 0);
               }
            }
         } catch (HeadlessException | UnsupportedFlavorException | IOException ex) {
            ex.printStackTrace();
         }
      } else {
         if (stateType == GuiRender2DUtilScreen$StateType.CLICK) {
            this.customGuiTextField.mouseClicked(renderPos, renderPos7, value);
         }

         if (stateType == GuiRender2DUtilScreen$StateType.RELEASE) {
            this.customGuiTextField.handleIndex(renderPos, renderPos7, value);
         }

         if (stateType == GuiRender2DUtilScreen$StateType.TICK
            && !this.customGuiTextField.getText().equals(this.guiClientApiHelper.getURL())
            && !this.customGuiTextField.isFocused()) {
            this.customGuiTextField.setText(this.guiClientApiHelper.getURL());
         }

         if (stateType == GuiRender2DUtilScreen$StateType.TYPE) {
            if (value2 == 28 && this.customGuiTextField.isFocused() && !this.customGuiTextField.getText().isEmpty()) {
               this.updateState();
               return;
            }

            this.customGuiTextField.textboxKeyTyped(charCode, value2);
         }

         if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
            this.customGuiTextField.renderOverlay();
            this.animationTimer6.interpolate(guiScreen instanceof GuiBrowser ? 0.0F : this.renderPos12, 3.0F);
            this.animationTimer2.interpolate(guiScreen instanceof GuiBrowser ? 20.0F : this.renderPos17, 3.0F);
            this.animationTimer.interpolate(guiScreen instanceof GuiBrowser ? scaledRes.getScaledWidth() : this.scaledWidth, 2.0F);
            this.animationTimer7.interpolate(guiScreen instanceof GuiBrowser ? scaledRes.getScaledHeight() - 20 : this.renderPos15, 2.0F);
            this.animationTimer5.interpolate(!(guiScreen instanceof GuiBrowser) && !(guiScreen instanceof GuiChat) ? 0 : 1, 2.0F);
            if (this.guiClientApiHelper != null) {
               this.guiClientApiHelper.resize((int)this.animationTimer.getOutput() * 2, (int)this.animationTimer7.getOutput() * 2);
            }
         }

         float renderPos3 = this.expanded ? Math.round(this.animationTimer6.getOutput() * 2.0F) / 2.0F : this.renderPos12;
         float renderPos2 = this.expanded ? Math.round(this.animationTimer2.getOutput() * 2.0F) / 2.0F : this.renderPos17;
         float amountF3 = this.expanded ? Math.round(this.animationTimer.getOutput() * 2.0F) / 2.0F : this.scaledWidth;
         float amountF4 = this.expanded ? Math.round(this.animationTimer7.getOutput() * 2.0F) / 2.0F : this.renderPos15;
         float amountF5 = (guiScreen instanceof GuiBrowser ? 0.0F : this.renderPos12 - renderPos3) / (amountF3 / 35.0F);
         if (stateType == GuiRender2DUtilScreen$StateType.RELEASE) {
            this.hasAnimationTimer7 = false;
         }

         if ((stateType == GuiRender2DUtilScreen$StateType.CLICK || stateType == GuiRender2DUtilScreen$StateType.RELEASE)
            && condition
            && value == 1
            && stateType == GuiRender2DUtilScreen$StateType.CLICK
            && renderPos >= renderPos3
            && renderPos7 >= renderPos2
            && renderPos < renderPos3 + amountF3
            && renderPos7 < renderPos2 + amountF4) {
            this.guiClientApiHelper.injectMouseMove((int)(renderPos - renderPos3), (int)(renderPos7 - renderPos2), 0, false);
            this.guiClientApiHelper.injectMouseButton((int)(renderPos - renderPos3), (int)(renderPos7 - renderPos2), 0, 1, true, 1);
            this.guiClientApiHelper.injectMouseButton((int)(renderPos - renderPos3), (int)(renderPos7 - renderPos2), 0, 1, false, 1);
         }

         if (stateType == GuiRender2DUtilScreen$StateType.DRAW) {
            GlStateManager.pushMatrix();
            if (this.text != null && this.guiClientApiHelper != null) {
               this.guiClientApiHelper.loadURL(this.text);
               this.text = null;
            }

            if (this.urL != null && this.guiClientApiHelper.getURL().equals(this.urL)) {
               this.urL = null;
            }

            if (this.expanded) {
               Render2DUtil.a_(amountF5, renderPos3 + amountF3 / 2.0F, renderPos2 + amountF4 / 2.0F);
            }

            if (this.expanded2 && this.hasAnimationTimer7 && !condition) {
               float amountF6 = this.renderPos3 + renderPos - this.renderPos;
               float amountF7 = this.renderPos2 + renderPos7 - this.renderPos7;
               this.renderPos12 = this.expanded6
                  ? Math.max(0.0F, Math.min(scaledRes.getScaledWidth() - (amountF3 + (this.expanded8 ? 20 : 0)), amountF6))
                  : amountF6;
               this.renderPos17 = this.expanded6 ? Math.max(16.0F, Math.min(scaledRes.getScaledHeight() - (amountF4 + (this.expanded8 ? 20 : 0)), amountF7)) : amountF7;
            }
         }

         if (stateType == GuiRender2DUtilScreen$StateType.CLICK
            && (value == 0 || value == 1)
            && !condition
            && this.expanded2
            && GuiRender2DUtilScreen.checkFloat2((float)renderPos3, (float)renderPos2, (float)(amountF3 - 8.5F), (float)amountF4, renderPos, renderPos7)) {
            this.renderPos = renderPos;
            this.renderPos7 = renderPos7;
            this.renderPos3 = (int)renderPos3;
            this.renderPos2 = (int)renderPos2;
            this.hasAnimationTimer7 = true;
         }

         GlStateManager.disableAlpha();
         GlStateManager.enableBlend();
         float amountF8 = (float)(ZeroDayClient.computeObjectFromClass(Browser.class).opacitySetting.getValue() / (100.0));
         
         
         Render2DUtil.renderString3(
            "ui/shadow_bar.png",
            renderPos3 + amountF2 / 2.0F,
            renderPos2 - amountF,
            0.0F,
            0.0F,
            amountF3 - amountF2 - 0.5F,
            amountF,
            510.5F,
            amountF,
            this.renderPos13 * amountF8,
            true
         );
         
         
         Render2DUtil.renderString3(
            "ui/shadow_corner.png",
            renderPos3 + amountF3 - 11.5F - 0.5F,
            renderPos2 - 10.5F,
            0.0F,
            0.0F,
            23.0F,
            22.5F,
            23.0F,
            22.5F,
            this.renderPos13 * amountF8,
            true
         );
         
         Render2DUtil.a_(270.0F, renderPos3, renderPos2);
         
         Render2DUtil.renderString3(
            "ui/shadow_bar.png",
            renderPos3 - amountF4 + amountF2 / 2.0F + 1.0F,
            renderPos2 - amountF,
            0.0F,
            0.0F,
            amountF4 - amountF2 - 1.0F,
            amountF,
            510.5F,
            amountF,
            this.renderPos13 * amountF8,
            true
         );
         
         
         Render2DUtil.renderString3(
            "ui/shadow_corner.png",
            renderPos3 - 11.25F - 0.25F,
            renderPos2 - 10.75F + 0.5F,
            0.0F,
            0.5F,
            21.5F,
            21.5F,
            22.0F,
            23.0F,
            this.renderPos13 * amountF8,
            true
         );
         
         Render2DUtil.b_(270.0F, renderPos3, renderPos2);
         
         Render2DUtil.a_(180.0F, renderPos3, renderPos2);
         Render2DUtil.renderString3(
            "ui/shadow_bar.png",
            renderPos3 - amountF3 + amountF2 / 2.0F,
            renderPos2 - amountF - amountF4,
            0.0F,
            0.0F,
            amountF3 - amountF2 - 1.0F,
            amountF,
            510.5F,
            amountF,
            this.renderPos13 * amountF8,
            true
         );
         
         
         Render2DUtil.renderString3(
            "ui/shadow_corner.png",
            renderPos3 - 11.25F - 0.75F,
            renderPos2 - amountF4 - 10.75F + 0.75F,
            0.0F,
            0.5F,
            22.5F,
            22.0F,
            23.0F,
            22.5F,
            this.renderPos13 * amountF8,
            true
         );
         
         Render2DUtil.b_(180.0F, renderPos3, renderPos2);
         
         Render2DUtil.a_(90.0F, renderPos3, renderPos2);
         Render2DUtil.renderString3(
            "ui/shadow_bar.png",
            renderPos3 + amountF2 / 2.0F + 0.5F,
            renderPos2 - amountF - amountF3,
            0.0F,
            0.0F,
            amountF4 - amountF2 - 0.5F,
            amountF,
            510.5F,
            amountF,
            this.renderPos13 * amountF8,
            true
         );
         
         
         Render2DUtil.renderString3(
            "ui/shadow_corner.png",
            renderPos3 + amountF4 - 11.25F,
            renderPos2 - amountF3 - 10.5F,
            0.5F,
            0.0F,
            21.5F,
            22.0F,
            22.5F,
            23.0F,
            this.renderPos13 * amountF8,
            true
         );
         Render2DUtil.b_(90.0F, renderPos3, renderPos2);
         boolean enabled = canAcceptAngle(renderPos3, renderPos2, amountF3, amountF4);
         if (stateType == GuiRender2DUtilScreen$StateType.TYPE && condition && this.guiClientApiHelper != null && enabled) {
            if (Keyboard.isKeyDown(value2)) {
               this.guiClientApiHelper.injectKeyPressedByKeyCode(value2, charCode, 0);
               this.guiClientApiHelper.injectKeyReleasedByKeyCode(value2, charCode, 0);
            }

            if (value2 != 0) {
               this.guiClientApiHelper.injectKeyTyped(charCode, 0);
            }
         }

         if (stateType == GuiRender2DUtilScreen$StateType.DRAW && this.guiClientApiHelper != null && condition) {
            this.guiClientApiHelper.injectMouseMove((int)((renderPos - renderPos3) * 2.0F), (int)((renderPos7 - renderPos2) * 2.0F), 0, (renderPos7 - renderPos2) * 2.0F < 0.0F);
         }

         if (condition && (stateType == GuiRender2DUtilScreen$StateType.CLICK || stateType == GuiRender2DUtilScreen$StateType.RELEASE) && this.guiClientApiHelper != null) {
            this.guiClientApiHelper
               .injectMouseButton(
                  (int)((renderPos - renderPos3) * 2.0F), (int)((renderPos7 - renderPos2) * 2.0F), 0, value + 1, stateType == GuiRender2DUtilScreen$StateType.CLICK, 1
               );
         }

         if (condition && stateType == GuiRender2DUtilScreen$StateType.DRAW) {
            int intValue26 = GuiScreen.intValue26;
            if (intValue26 != 0) {
               this.guiClientApiHelper.injectMouseWheel(renderPos, renderPos7, 0, 1, GuiScreen.intValue26);
               GuiScreen.intValue26 = 0;
            }
         }

         if (this.expanded8 && this.guiBrowserModeType != null) {
            float minVal = Math.min(120.0F, amountF4 / 2.0F);
            float minVal2 = Math.min(120.0F, amountF3 / 2.0F);
            switch (getIndexArray()[this.guiBrowserModeType.ordinal()]) {
               case 1:
                  float amountF9 = 4.0F;
                  int value5 = Render2DUtil.transformIndex3(value3, this.animationTimer4.getOutput() * this.animationTimer5.getOutput());
                  Render2DUtil.renderAngle3(
                     renderPos3 + amountF3 - minVal2,
                     renderPos2 + amountF4 + this.renderPos10 + amountF9 / 2.0F,
                     renderPos3 + amountF3 - this.renderPos10 * 1.5F,
                     renderPos2 + amountF4 + this.renderPos10 + amountF9 / 2.0F,
                     amountF9,
                     6,
                     value5
                  );
                  FontManager.customFontRenderer36
                     .resolveIndex2(
                        String.valueOf((int)amountF3 * 2) + "px",
                        (double)(renderPos3 + amountF3 - minVal2),
                        renderPos2 + amountF4 + this.renderPos10 + amountF9 * 2.0F,
                        value5
                     );
                  Render2DUtil.renderAngle3(
                     renderPos3 + amountF3 + this.renderPos10 + amountF9 / 2.0F,
                     renderPos2 + amountF4 + this.renderPos10 - minVal,
                     renderPos3 + amountF3 + this.renderPos10 + amountF9 / 2.0F,
                     renderPos2 + amountF4 - this.renderPos10 * 1.5F,
                     amountF9,
                     6,
                     value5
                  );
                  FontManager.customFontRenderer36
                     .resolveIndex2(
                        String.valueOf((int)amountF4 * 2) + "px",
                        (double)(renderPos3 + amountF3 + this.renderPos10 + amountF9 * 2.0F),
                        renderPos2 + amountF4 + this.renderPos10 - minVal,
                        value5
                     );
                  
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  
                  Render2DUtil.renderString2(
                     "ui/triangle.png",
                     renderPos3 + amountF3 + this.renderPos10 + amountF9 / 2.0F - 9.0F,
                     renderPos2 + amountF4 - 3.0F,
                     10.0F,
                     10.0F,
                     this.renderPos13 * (0.5F + this.animationTimer4.getOutput() / 2.0F) * this.animationTimer5.getOutput(),
                     true
                  );
                  boolean condition2 = !condition
                     && (
                        canAcceptAngle(renderPos3 + amountF3, renderPos2 + amountF4 + this.renderPos10 - minVal, 24.0F, minVal + 20.0F)
                           || canAcceptAngle(renderPos3 + amountF3 - minVal2, renderPos2 + amountF4, minVal2, 24.0F)
                     );
                  if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
                     this.animationTimer4.interpolate(!this.hasAnimationTimer4 && !condition2 ? 0 : 1, 2.0F);
                  }

                  if ((stateType == GuiRender2DUtilScreen$StateType.CLICK || stateType == GuiRender2DUtilScreen$StateType.RELEASE) && !condition) {
                     if (this.hasAnimationTimer4) {
                        if ((value == 0 || value == 1) && stateType == GuiRender2DUtilScreen$StateType.RELEASE) {
                           this.hasAnimationTimer4 = false;
                           this.guiClientApiHelper.resize((int)this.scaledWidth * 2, (int)this.renderPos15 * 2);
                        }
                     } else if (stateType == GuiRender2DUtilScreen$StateType.CLICK && (value == 0 || value == 1) && condition2) {
                        this.hasAnimationTimer4 = true;
                     }
                  }

                  if (stateType == GuiRender2DUtilScreen$StateType.DRAW && this.hasAnimationTimer4 && !condition) {
                     int value6 = (int)(renderPos - renderPos3);
                     int value7 = (int)(renderPos7 - renderPos2);
                     if (value7 >= value6) {
                        double amountD = (double)value7 * this.renderPos16;
                        this.updateAngle(!this.expanded7 && !Keyboard.isKeyDown(42) ? (int)amountD : value6);
                        this.updateAngle2(value7);
                     } else {
                        double amountD2 = value6 * (1.0) / this.renderPos16;
                        this.updateAngle(value6);
                        this.updateAngle2(!this.expanded7 && !Keyboard.isKeyDown(42) ? (int)amountD2 : value7);
                     }
                  }
               case 2:
               case 3:
            }
         }

         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         float amountF10 = 23.0F * this.animationTimer5.getOutput();
         this.customGuiTextField.setMaxStringLength(1048576);
         this.customGuiTextField
            .handleAngle(renderPos3 + 6.0F + 32.0F + 11.0F + 14.0F, renderPos2 - 16.0F - this.renderPos10 + 23.0F - amountF10, amountF3 - 2.0F - 20.0F - 48.0F, 18.0F);
         this.customGuiTextField.setLabelText("Go to URL");
         Render2DUtil.handleAngle2(renderPos3, renderPos2 - amountF10, amountF3, amountF10, -1879048192);
         if (stateType == GuiRender2DUtilScreen$StateType.DRAW) {
            this.customGuiTextField.handleIndex2(renderPos, renderPos7, this.renderPos13 * this.animationTimer5.getOutput());
         }

         boolean enabled2 = canAcceptAngle(renderPos3 + amountF3 - 2.0F - 20.0F + 9.0F - 0.5F, 9.0F + renderPos2 - 20.0F - this.renderPos10 - 0.5F, 7.0F, 7.0F);
         boolean enabled3 = canAcceptAngle(renderPos3 + 6.0F + 14.0F, 9.0F + renderPos2 - 20.0F - this.renderPos10, 7.0F, 7.0F);
         boolean enabled4 = canAcceptAngle(renderPos3 + 6.0F + 28.0F, 9.0F + renderPos2 - 20.0F - this.renderPos10, 7.0F, 7.0F);
         boolean enabled5 = canAcceptAngle(renderPos3 + 6.0F + 42.0F, 9.0F + renderPos2 - 20.0F - this.renderPos10, 7.0F, 7.0F);
         Render2DUtil.renderString3(
            "ui/browser_actions.png",
            renderPos3 + 1.0F + amountF3 - 2.0F - 20.0F + 1.0F + 7.0F - 0.5F,
            9.0F + renderPos2 - 20.0F - this.renderPos10 - 0.5F + 23.0F - amountF10,
            22.5F,
            0.0F,
            7.0F,
            8.0F,
            41.0F,
            8.0F,
            this.renderPos13 * (enabled2 ? 0.7F : 1.0F) * this.animationTimer5.getOutput(),
            true
         );
         CustomFontRenderer font2 = FontManager.customFontRenderer12;
         CustomFontRenderer font3;
         String str;
         if (!condition) {
            font3 = font2;
            str = "Lock to interact";
         } else {
            font3 = font2;
            str = "Unlock to drag";
         }

         font3.resolveIndex(
            str,
            renderPos3,
            renderPos2 - 16.0F - this.renderPos10 - FontManager.customFontRenderer12.getHeight() - 5.0F + 23.0F - amountF10,
            Render2DUtil.transformIndex3(-1862270977, this.animationTimer5.getOutput())
         );
         if (stateType == GuiRender2DUtilScreen$StateType.CLICK && enabled2 && !this.customGuiTextField.getText().isEmpty()) {
            this.updateState();
         } else if (stateType == GuiRender2DUtilScreen$StateType.CLICK && enabled3) {
            this.guiClientApiHelper.goBack();
         } else if (stateType == GuiRender2DUtilScreen$StateType.CLICK && enabled4) {
            this.guiClientApiHelper.goForward();
         } else if (stateType == GuiRender2DUtilScreen$StateType.CLICK && enabled5) {
            this.updateState();
         } else {
            Render2DUtil.renderString3(
               "ui/browser_actions.png",
               renderPos3 + 6.0F + 14.0F,
               9.0F + renderPos2 - 20.0F - this.renderPos10 + 23.0F - amountF10,
               7.5F,
               0.5F,
               7.0F,
               7.0F,
               41.0F,
               8.0F,
               this.renderPos13 * (enabled3 ? 0.7F : 1.0F) * this.animationTimer5.getOutput(),
               true
            );
            
            
            Render2DUtil.renderString3(
               "ui/browser_actions.png",
               renderPos3 + 6.0F + 28.0F,
               9.0F + renderPos2 - 20.0F - this.renderPos10 + 23.0F - amountF10,
               0.0F,
               0.5F,
               7.0F,
               7.0F,
               41.0F,
               8.0F,
               this.renderPos13 * (enabled4 ? 0.7F : 1.0F) * this.animationTimer5.getOutput(),
               true
            );
            if (!this.guiClientApiHelper.isPageLoading()) {
               Render2DUtil.renderString3(
                  "ui/browser_actions.png",
                  renderPos3 + 6.0F + 42.0F,
                  9.0F + renderPos2 - 20.0F - this.renderPos10 + 23.0F - amountF10,
                  15.0F,
                  0.5F,
                  7.0F,
                  7.0F,
                  41.0F,
                  8.0F,
                  this.renderPos13 * (enabled5 ? 0.7F : 1.0F) * this.animationTimer5.getOutput(),
                  true
               );
            } else {
               Render2DUtil.renderString3(
                  "ui/browser_actions.png",
                  renderPos3 + 6.0F + 42.0F,
                  9.0F + renderPos2 - 20.0F - this.renderPos10 - 0.5F + 23.0F - amountF10,
                  34.0F,
                  0.0F,
                  7.0F,
                  8.0F,
                  41.0F,
                  8.0F,
                  this.renderPos13 * (enabled5 ? 0.7F : 1.0F) * this.animationTimer5.getOutput(),
                  true
               );
            }

            boolean enabled6 = canAcceptAngle(
               renderPos3 + 6.0F, renderPos2 - 3.5F - FontManager.customFontRenderer36.getHeight() - this.renderPos10 - 0.5F, 5.5F, 7.0F
            );
            if (stateType == GuiRender2DUtilScreen$StateType.CLICK && (value == 0 || value == 1) && enabled6) {
               this.hasHeight = !condition;
            } else {
               float amountF11 = renderPos3 + 6.0F;
               float amountF12 = renderPos2 - 3.5F - FontManager.customFontRenderer36.getHeight() - this.renderPos10 - 0.5F + 23.0F - amountF10;
               float amountF13 = 5.5F;
               float amountF14 = amountF12;
               float amountF15 = amountF11;
               String str2 = "ui/lock.png";
               String str3;
               float amountF16;
               float amountF17;
               byte byteData;
               if (condition) {
                  str3 = str2;
                  amountF16 = amountF15;
                  amountF12 = amountF14;
                  amountF17 = amountF13;
                  byteData = 0;
               } else {
                  str3 = str2;
                  amountF16 = amountF15;
                  amountF12 = amountF14;
                  amountF17 = amountF13;
                  byteData = 1;
               }

               Render2DUtil.renderString3(
                  str3,
                  amountF16,
                  amountF12,
                  amountF17 * byteData,
                  0.0F,
                  5.5F,
                  7.0F,
                  11.0F,
                  7.0F,
                  this.renderPos13 * (enabled6 ? 0.7F : 1.0F) * this.animationTimer5.getOutput(),
                  true
               );
               if (stateType == GuiRender2DUtilScreen$StateType.TICK) {
                  this.animationTimer3.interpolate(condition ? 1 : 0, 2.0F);
               }

               if (stateType == GuiRender2DUtilScreen$StateType.DRAW) {
                  if (this.guiClientApiHelper != null) {
                     GlStateManager.disableDepth();
                     GlStateManager.enableTexture2D();
                     GlStateManager.color(1.0F, 1.0F, 1.0F, (float)(ZeroDayClient.computeObjectFromClass(Browser.class).opacitySetting.getValue() / (100.0)));
                     this.guiClientApiHelper.draw(renderPos3, renderPos2 + amountF4, renderPos3 + amountF3, renderPos2);
                     GlStateManager.enableDepth();
                  } else {
                     Render2DUtil.handleAngle2(renderPos3, renderPos2, amountF3, amountF4, value3);
                  }

                  GlStateManager.popMatrix();
               }
            }
         }
      }
   }

   public boolean isActive() {
      return this.urL != null;
   }

   public static final boolean canAcceptAngle(float amountF, float amountF2, float amountF3, float amountF4) {
      return Minecraft.getMinecraft().currentScreen instanceof GuiChat
         ? GuiChat.intValue3 >= amountF && GuiChat.intValue6 >= amountF2 && GuiChat.intValue3 < amountF + amountF3 && GuiChat.intValue6 < amountF2 + amountF4
         : GuiRender2DUtilScreen.insideWindow >= amountF
            && GuiRender2DUtilScreen.offsetPx6 >= amountF2
            && GuiRender2DUtilScreen.insideWindow < amountF + amountF3
            && GuiRender2DUtilScreen.offsetPx6 < amountF2 + amountF4;
   }

   public void updateState() {
      
      
      String str = this.customGuiTextField.getText();
      if (!str.contains(".")) {
         str = String.format("https://www.google.com/search?q=%s&sourceid=chrome&ie=UTF-8", str.replace(" ", "%20"));
      }

      this.urL = this.text = str;
   }

   public void onMinecraft(EventMinecraft eventMinecraft) {
      
      GuiScreen guiScreen2 = Minecraft.getMinecraft().currentScreen;
      if (!(guiScreen2 instanceof GuiBrowser)) {
         this.renderIndex(0, 0, GuiRender2DUtilScreen$StateType.TICK, 0, ' ', 0);
      }
   }

   public static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }

      int[] intValArr = new int[GuiBrowserModeType.values().length];

      try {
         intValArr[GuiBrowserModeType.BOX.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[GuiBrowserModeType.CORNER.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[GuiBrowserModeType.SQUARE.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      intValueArray = intValArr;
      return intValArr;
   }

   public void onRender2D(EventRender2D eventRender2D) {
      
      if (!eventRender2D.isPre()) {
         GuiScreen guiScreen3 = Minecraft.getMinecraft().currentScreen;
         if (!(guiScreen3 instanceof GuiBrowser)) {
            boolean matchesType = guiScreen3 instanceof GuiChat;
            GuiBrowserShadowHelper guiBrowserShadowHelper = this;
            GuiBrowserShadowHelper guiBrowserShadowHelper2;
            int intValue3;
            if (matchesType) {
               guiBrowserShadowHelper2 = guiBrowserShadowHelper;
               intValue3 = GuiChat.intValue3;
            } else {
               guiBrowserShadowHelper2 = guiBrowserShadowHelper;
               intValue3 = 0;
            }

            int value = intValue3;
            GuiBrowserShadowHelper guiBrowserShadowHelper3 = guiBrowserShadowHelper2;
            int intValue6;
            if (matchesType) {
               guiBrowserShadowHelper2 = guiBrowserShadowHelper3;
               intValue3 = value;
               intValue6 = GuiChat.intValue6;
            } else {
               guiBrowserShadowHelper2 = guiBrowserShadowHelper3;
               intValue3 = value;
               intValue6 = 0;
            }

            guiBrowserShadowHelper2.renderIndex(intValue3, intValue6, GuiRender2DUtilScreen$StateType.DRAW, 0, ' ', 0);
         }
      }
   }
}
