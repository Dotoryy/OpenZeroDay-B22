package intent.zeroday.ui.screen;
import intent.zeroday.ui.screen.GuiConnectionMask;
import intent.zeroday.ui.screen.GuiDownloads;
import intent.zeroday.auth.model.AuthAccountUtil;
import java.lang.invoke.LambdaMetafactory;
import java.util.function.Consumer;
import net.minecraft.client.gui.GuiMainMenu;

import intent.zeroday.alt.AltAccountManager;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.CustomFontRenderer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.widget.CustomGuiTextField;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.auth.model.GuiApiHourUtil;
import intent.zeroday.util.EntityRendererExt;
import intent.zeroday.util.module.KillAuraChestESP;
import intent.zeroday.auth.model.GuiApiAnimationTimer;
import intent.zeroday.auth.model.AltAccountHelper;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.auth.model.GuiApiAuthAccount;
import intent.zeroday.auth.model.GuiApiHelper;
import intent.zeroday.auth.model.AltAccountModeHelper;
import intent.zeroday.auth.model.GuiApiMojangUtil;
import intent.zeroday.ui.component.GuiSlideAnimationTimer;
import intent.zeroday.auth.model.GuiApiAltsUtil;
import intent.zeroday.auth.model.GuiApiModeType;
import intent.zeroday.auth.model.GuiApiPassUtil;
import intent.zeroday.util.GuiFeaturesUtilHelper;
import intent.zeroday.ui.component.HudRendererMinecraftUtil;
import intent.zeroday.util.render.Render2DUtil;
import java.awt.Color;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class GuiApi extends GuiScreen {
   public transient boolean expanded;
   public transient boolean hasScaledHeight;
   public transient boolean hasGuiSlideAnimationTimer;
   public transient AltAccountManager altAccountManager;
   public transient boolean hasImageFound;
   public transient GuiSlideAnimationTimer guiSlideAnimationTimer;
   public transient int scaledHeight;
   public transient CustomGuiTextField customGuiTextField;
   public transient AnimationTimer animationTimer;
   public transient GuiScreen guiScreen;
   public transient CustomGuiTextField customGuiTextField2;
   public transient int offsetPx;
   public transient float guiSlideAnimationTimer2;
   public transient boolean hasText;
   public transient boolean hasScaledHeight2;
   public transient boolean hasCustomGuiTextField2;
   public transient List<CustomGuiTextField> entries;
   public transient CustomGuiTextField customGuiTextField3;
   public transient AnimationTimer animationTimer2;
   public transient boolean hasAltAccountManager2;
   public transient List<AltAccountManager> empty;
   public transient CustomGuiTextField customGuiTextField4;
   public transient int offsetPx2;
   public transient AnimationTimer animationTimer3;
   public transient boolean expanded2;
   public transient AnimationTimer animationTimer4;
   public transient boolean hasGuiSlideAnimationTimer2;
   public transient boolean hasScaledHeight3;
   public transient int resourceManager;
   public transient AltAccountManager altAccountManager2;
   public transient boolean hasCustomGuiTextField22;
   private static int[] intValueArray;
   public transient int offsetPx3;
   public transient int offsetPx4;
   public transient boolean expanded3;

   private void updateString(String str) {
      
      if (str != null) {
         this.mc.session = GuiApiMojangUtil.resolveSession2(str);
      }
   }

   private static final long resolveTime(Object target) {
      return ((AltAccountManager)target).lastLogin;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) throws IOException {
      
      
      
      
      if (keyCode == 1) {
         if (this.hasAltAccountManager2) {
            this.hasAltAccountManager2 = false;
            this.altAccountManager2 = null;
            return;
         }

         if (this.expanded2) {
            this.expanded2 = false;
            this.empty = null;
            return;
         }

         this.hasScaledHeight3 = true;
      }

      if (keyCode == 28 && this.expanded2) {
         this.updateState();
      } else if (keyCode == 57 && this.expanded2) {
         this.expanded2 = false;
         this.empty = null;
      } else {
         boolean enabled = false;

         for (CustomGuiTextField customGuiTextField5 : this.entries) {
            if (customGuiTextField5.getVisible() && customGuiTextField5.isFocused()) {
               enabled = true;
            }
         }

         if (isKeyComboCtrlV(keyCode) && !enabled) {
            try {
               label78: {
                  String transferData = (String)Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null).getTransferData(DataFlavor.stringFlavor);

                  try {
                     if (transferData.contains("api-")) {
                        GuiZeroCustomUtil.handleString2("Altening API Key", "Attempting to login...", GuiZeroModeType.CLIPBOARD, this.getClass());
                        this.updateString2(transferData);
                        break label78;
                     }
                  } catch (Exception ex) {
                     throw ex;
                  }

                  if (transferData.contains("@")) {
                     ArrayList empty = new ArrayList();
                     GuiApiPassUtil.handleString(transferData, empty);
                     if (!empty.isEmpty()) {
                        this.empty = empty;
                        this.expanded2 = true;
                        this.resourceManager = 0;
                        this.hasImageFound = false;
                     }
                  }
               }
            } catch (Exception ex2) {
               ex2.printStackTrace();
            }
         }

         if (!this.expanded2) {
            this.entries.forEach(((customGuiTextField6) -> GuiApi.handleChar(typedChar, keyCode, customGuiTextField6)));
         }
      }
   }

   private static final void handleIndex(int posX, int posY, int posZ, CustomGuiTextField customGuiTextField7) {
      
      if (customGuiTextField7.getVisible()) {
         customGuiTextField7.mouseClicked(posX, posY, posZ);
      }
   }

   public void renderAltAccountModeHelper(AltAccountModeHelper altAccountModeHelper2, float left, float top, float right, float bottom) {
      
      
      
      
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/servers.png"));
      GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(right));
      if (bottom > 0.0F) {
         this.renderOverlay2();
         processDouble10(left, top, altAccountModeHelper2.ordinal() * 16 + 0.2F, 0.25, 15.600000381469727, 15.5, 96.0, 16.0);
      } else {
         processDouble10(left, top, altAccountModeHelper2.ordinal() * 16, 0.0, 16.0, 16.0, 96.0, 16.0);
      }
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
        String str;
        String str2;
        String[] stringArray;
        float amountF;
        float amountF2;
        
        
        
        
        
        block26: {
            
            
            
            
            
            
            
            
            
            float amountF3 = 2.0f;
            float amountF4 = 22.0f;
            if (this.expanded2) {
                ScaledResolution scaledResolution = new ScaledResolution(this.mc);
                float amountF5 = 109.5f;
                float amountF6 = 303.0f;
                float amountF7 = (float)Math.round(((float)scaledResolution.getScaledWidth() / 2.0f - amountF6 / 2.0f) * 2.0f) / 2.0f;
                float amountF8 = (float)Math.round(((float)scaledResolution.getScaledHeight() / 2.0f - amountF5 / 2.0f) * 2.0f) / 2.0f;
                if (state != 0) return;
                if (!this.hasScaledHeight2) return;
                if (!this.expanded2) return;
                if (this.empty == null) return;
                if (!GuiApi.checkFloat2(amountF7 + 158.0f, amountF8 + 89.0f, 70.0f, 25.0f, mouseX, mouseY)) return;
                this.hasScaledHeight2 = false;
                this.updateState();
                return;
            }
            this.entries.forEach(customGuiTextField8 -> GuiApi.handleIndex3(mouseX, mouseY, state, customGuiTextField8));
            this.handleIndex4(mouseX, mouseY, amountF3, amountF4 - this.guiSlideAnimationTimer.getAngle(), state, false);
            float amountF9 = amountF3 + 290.0f;
            float amountF10 = amountF4 + 4.0f;
            amountF2 = amountF3 + 290.0f;
            amountF = amountF4 + 103.0f;
            if (state == 0 && GuiApiPassUtil.isActive2() && this.hasGuiSlideAnimationTimer && GuiApi.checkFloat2(amountF9 + 100.0f - 32.5f - 5.0f, amountF10 + 57.5f, 32.5f, 12.5f, mouseX, mouseY)) {
                this.updateString2(this.customGuiTextField3.getText());
            }
            if (state == 0 && GuiApiPassUtil.isActive4() && this.hasText && GuiApiPassUtil.isActive3() && GuiApi.checkFloat2(amountF9 + 100.0f - 32.5f - 5.0f - 20.0f, amountF10 + 57.5f, 52.5f, 12.5f, mouseX, mouseY)) {
                this.hasText = false;
                GuiApiPassUtil.updateFlag(false);
            }
            if (state == 0 && this.expanded3 && GuiApi.checkFloat2(amountF2 + 62.5f - 32.5f - 5.0f, amountF + 57.5f, 32.5f, 12.5f, mouseX, mouseY)) {
                this.expanded3 = false;
                if (!this.customGuiTextField.getText().isEmpty() && (!this.customGuiTextField4.getText().isEmpty() || this.customGuiTextField.getText().contains("@alt.com")) && this.customGuiTextField.getText().contains("@")) {
                    if (GuiApiAltsUtil.resolveAltAccountManager(this.customGuiTextField.getText()) == null) {
                        GuiApiAltsUtil.updateAltAccountManager(new AltAccountManager(this.customGuiTextField.getText(), this.customGuiTextField.getText().contains("@alt.com") ? "password" : this.customGuiTextField4.getText(), this.customGuiTextField.getText().contains("@alt.com")).resolveAltAccountManager(!this.expanded));
                        this.customGuiTextField.setText("");
                        this.customGuiTextField4.setText("");
                    } else {
                        this.customGuiTextField.setText("");
                        this.customGuiTextField4.setText("");
                        
                        GuiZeroCustomUtil.handleString2("Error", "Account already added", GuiZeroModeType.IMPORTANT, this.getClass());
                    }
                } else if (!this.customGuiTextField2.getText().isEmpty() && this.customGuiTextField2.getText().contains(":") && this.customGuiTextField2.getText().contains("@")) {
                    try {
                        stringArray = this.customGuiTextField2.getText().split(":");
                        str2 = stringArray[0];
                        str = stringArray[1];
                    }
                    catch (Exception exception) {
                        
                        GuiZeroCustomUtil.handleString("Error", exception.toString(), 2000L, GuiZeroModeType.IMPORTANT, this.getClass());
                        break block26;
                    }
                    if (GuiApiAltsUtil.resolveAltAccountManager(str2) == null) {
                        GuiApiAltsUtil.updateAltAccountManager(new AltAccountManager(str2, str, str2.contains("@alt.com")).resolveAltAccountManager(!this.expanded));
                        this.customGuiTextField2.setText("");
                    } else {
                        this.customGuiTextField2.setText("");
                        
                        GuiZeroCustomUtil.handleString2("Error", "Account already added", GuiZeroModeType.IMPORTANT, this.getClass());
                    }
                }
            }
        }
        if (state == 0 && GuiApi.checkFloat2(amountF2 + 62.5f - 32.5f - 20.0f - 5.0f, amountF - 18.0f + 57.5f, 90.0f, 12.5f, mouseX, mouseY)) {
            AuthAccountUtil.updateConsumer((java.util.function.Consumer<java.lang.String>) this::updateString);
        }
        if (state != 0) return;
        if (!this.hasCustomGuiTextField22) return;
        if (!GuiApi.checkFloat2(amountF2 + 100.0f - 32.5f - 5.0f, amountF + 57.5f, 32.5f, 12.5f, mouseX, mouseY)) return;
        this.hasCustomGuiTextField22 = false;
        if (!this.customGuiTextField.getText().isEmpty() && this.customGuiTextField4.getText().isEmpty() && !this.customGuiTextField.getText().contains("@alt.com")) {
            GuiApiAltsUtil.handleAltAccountManager2(new AltAccountManager(this.customGuiTextField.getText(), "", false).resolveAltAccountManager(!this.expanded), true);
            this.customGuiTextField.setText("");
            return;
        }
        if (!this.customGuiTextField.getText().isEmpty() && (!this.customGuiTextField4.getText().isEmpty() || this.customGuiTextField.getText().contains("@alt.com")) && this.customGuiTextField.getText().contains("@")) {
            if (GuiApiAltsUtil.resolveAltAccountManager(this.customGuiTextField.getText()) != null) {
                GuiApiAltsUtil.handleAltAccountManager2(GuiApiAltsUtil.resolveAltAccountManager(this.customGuiTextField.getText()), true);
                this.customGuiTextField.setText("");
                this.customGuiTextField4.setText("");
                return;
            }
            GuiApiAltsUtil.handleAltAccountManager2(new AltAccountManager(this.customGuiTextField.getText(), this.customGuiTextField.getText().contains("@alt.com") ? "password" : this.customGuiTextField4.getText(), this.customGuiTextField.getText().contains("@alt.com")).resolveAltAccountManager(!this.expanded), true);
            this.customGuiTextField.setText("");
            this.customGuiTextField4.setText("");
            return;
        }
        if (this.customGuiTextField2.getText().isEmpty()) return;
        if (!this.customGuiTextField2.getText().contains(":")) return;
        if (!this.customGuiTextField2.getText().contains("@")) return;
        try {
            stringArray = this.customGuiTextField2.getText().split(":");
            str2 = stringArray[0];
            str = stringArray[1];
        }
        catch (Exception exception) {
            
            GuiZeroCustomUtil.handleString("Error", exception.toString(), 2000L, GuiZeroModeType.IMPORTANT, this.getClass());
            return;
        }
        if (GuiApiAltsUtil.resolveAltAccountManager(str2) == null) {
            GuiApiAltsUtil.handleAltAccountManager2(new AltAccountManager(str2, str, str2.contains("@alt.com")).resolveAltAccountManager(!this.expanded), true);
            this.customGuiTextField2.setText("");
            return;
        }
        GuiApiAltsUtil.handleAltAccountManager2(GuiApiAltsUtil.resolveAltAccountManager(str2), true);
        this.customGuiTextField2.setText("");
    }

   public float transformAngle(float amountF) {
      return amountF + 1.0E-10F;
   }

   public void renderIndex(int value, int value2, float amountF, float amountF2, float amountF3) {
      float amountF4;
      
      
      
      
      
      
      
      
      
      
      
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/alteningShadow.png"));
      GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF));
      GlStateManager.enableBlend();
      Gui.processDouble10(amountF2 - 28.5F, amountF3 - 26.5F, 0.0, 0.0, 155.0, 128.0, 155.0, 128.0);
      processFloat6(amountF2, amountF3, 100.0F, 75.0F, this.transformIndex(-12632257, amountF));
      processFloat6(amountF2 - 2.0F, amountF3, 2.0F, 75.0F, this.transformIndex(-16731837, amountF));
      if (this.customGuiTextField.getText().contains("@alt.com") || this.customGuiTextField2.getText().contains("@alt.com")) {
         this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/alteningSmall.png"));
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.enableBlend();
         Gui.processDouble10(amountF2 + 7.0F, amountF3 + 57.5F, 0.0, 0.0, 11.0, 12.5, 11.0, 12.5);
      }

      boolean expanded = this.expanded;
      float amountF5 = amountF2 + 62.5F - 32.5F - 5.0F - 20.0F;
      float amountF6 = amountF3 + 57.5F;
      boolean enabled = checkFloat2(amountF5, amountF6, 12.5F, 12.5F, value, value2);
      GuiApi guiApi = this;
      float amountF7 = 12.5F;
      float amountF8 = 12.5F;
      float amountF9 = amountF6;
      float amountF10 = amountF5;
      float amountF11;
      float amountF12;
      float amountF13;
      float amountF14;
      GuiApi guiApi2;
      int value3;
      if (expanded) {
         GuiApi guiApi3 = guiApi;
         float amountF15 = amountF7;
         float amountF16 = amountF8;
         float amountF17 = amountF9;
         float amountF18 = amountF10;
         if (enabled) {
            amountF11 = amountF18;
            amountF12 = amountF17;
            amountF13 = amountF16;
            amountF14 = amountF15;
            guiApi2 = guiApi3;
            value3 = -16725428;
         } else {
            amountF11 = amountF18;
            amountF12 = amountF17;
            amountF13 = amountF16;
            amountF14 = amountF15;
            guiApi2 = guiApi3;
            value3 = -16731837;
         }
      } else {
         amountF11 = amountF10;
         amountF12 = amountF9;
         amountF13 = amountF8;
         amountF14 = amountF7;
         guiApi2 = guiApi;
         value3 = -1;
      }

      label111: {
         processFloat6(amountF11, amountF12, amountF13, amountF14, guiApi2.transformIndex(value3, amountF));
         float amountF19 = amountF;
         float amountF20 = 1.0F;
         float amountF21 = 1.0F;
         float amountF22 = 1.0F;
         if (!expanded) {
            float amountF23 = amountF19;
            float amountF24 = amountF20;
            float amountF25 = amountF21;
            float amountF26 = amountF22;
            if (enabled) {
               amountF11 = amountF26;
               amountF12 = amountF25;
               amountF13 = amountF24;
               amountF14 = amountF23;
               amountF4 = 1.4F;
               break label111;
            }

            amountF11 = amountF26;
            amountF12 = amountF25;
            amountF13 = amountF24;
            amountF14 = amountF23;
         } else {
            amountF11 = amountF22;
            amountF12 = amountF21;
            amountF13 = amountF20;
            amountF14 = amountF19;
         }

         amountF4 = 1.0F;
      }

      GlStateManager.color(amountF11, amountF12, amountF13, amountF14 / amountF4);
      
      
      amountF12 = amountF5 + 2.5F;
      float amountF27 = amountF6 + 2.0F;
      float amountF28 = amountF12;
      String str = "AltManager/brand.png";
      String str2;
      if (expanded) {
         str2 = str;
         amountF12 = amountF28;
         amountF13 = amountF27;
         amountF14 = 0.0F;
      } else {
         str2 = str;
         amountF12 = amountF28;
         amountF13 = amountF27;
         amountF14 = 7.5F;
      }

      Render2DUtil.renderString(str2, amountF12, amountF13, amountF14, 0.0F, 7.5F, 8.0F, 15.0F, 8.0F);
      if (this.customGuiTextField.isFocused() || !this.customGuiTextField.getText().isEmpty()) {
         this.customGuiTextField2.setVisible(false);
         if (!this.customGuiTextField.getText().isEmpty()) {
            this.customGuiTextField4.setVisible(true);
         }
      } else if (!this.customGuiTextField4.isFocused() && this.customGuiTextField4.getText().isEmpty()) {
         this.customGuiTextField2.setVisible(true);
      } else {
         this.customGuiTextField2.setVisible(false);
         this.customGuiTextField4.setVisible(true);
      }

      if (this.customGuiTextField2.getVisible()) {
         if (!this.customGuiTextField2.isFocused() && this.customGuiTextField2.getText().isEmpty()) {
            this.customGuiTextField.setVisible(true);
            if (!this.customGuiTextField.isFocused() && this.customGuiTextField.getText().isEmpty()) {
               this.customGuiTextField4.setVisible(false);
            } else {
               this.customGuiTextField4.setVisible(true);
            }
         } else {
            this.customGuiTextField.setVisible(false);
            this.customGuiTextField4.setVisible(false);
         }
      }

      byte byteData = -32;
      this.customGuiTextField.handleAngle(amountF2 + 1.0F + 5.0F, amountF3 + 17.0F + 20.5F + byteData, 88.0F, 16.0F);
      if (this.customGuiTextField.getVisible()) {
         byteData += 16;
      }

      this.customGuiTextField4.handleAngle(amountF2 + 1.0F + 5.0F, amountF3 + 17.0F + 20.5F + byteData, 88.0F, 16.0F);
      if (this.customGuiTextField4.getVisible()) {
         byteData += 16;
      }

      if (this.customGuiTextField2.getVisible()) {
         this.customGuiTextField2.handleAngle(amountF2 + 1.0F + 5.0F, amountF3 + 17.0F + 20.5F + byteData, 88.0F, 16.0F);
      }

      if (this.customGuiTextField.getVisible()) {
         this.customGuiTextField.handleIndex2(value, value2, this.transformAngle(amountF));
      }

      if (this.customGuiTextField4.getVisible()) {
         this.customGuiTextField4.handleIndex2(value, value2, this.transformAngle(amountF));
      }

      if (this.customGuiTextField2.getVisible()) {
         this.customGuiTextField2.handleIndex2(value, value2, this.transformAngle(amountF));
      }

      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      processFloat6(amountF2 + 62.5F - 32.5F - 20.0F - 5.0F, amountF3 - 18.0F + 57.5F, 90.0F, 12.5F, this.transformIndex(-1, amountF));
      float amountF29 = amountF;
      float amountF30 = 1.0F;
      float amountF31 = 1.0F;
      float amountF32 = 1.0F;
      float amountF33;
      if (enabled) {
         amountF11 = amountF32;
         amountF12 = amountF31;
         amountF13 = amountF30;
         amountF14 = amountF29;
         amountF33 = 1.4F;
      } else {
         amountF11 = amountF32;
         amountF12 = amountF31;
         amountF13 = amountF30;
         amountF14 = amountF29;
         amountF33 = 1.0F;
      }

      GlStateManager.color(amountF11, amountF12, amountF13, amountF14 / amountF33);
      
      
      Render2DUtil.renderString("AltManager/brand.png", amountF5 + 2.5F, amountF6 + 2.0F - 18.0F, 7.5F, 0.0F, 7.5F, 8.0F, 15.0F, 8.0F);
      FontManager.customFontRenderer35
         .resolveIndex2(
            "MICROSOFT LOGIN",
            (double)(amountF2 + 62.5F - 32.5F - 22.0F + 16.25F),
            amountF3 + 57.5F - 16.5F + 1.0F + FontManager.customFontRenderer36.getHeight() / 2.0F - 1.0F,
            this.transformIndex(-16777216, amountF)
         );
      processFloat6(
         amountF2 + 62.5F - 32.5F - 5.0F,
         amountF3 + 57.5F,
         32.5F,
         12.5F,
         this.transformIndex(
            checkFloat2(amountF2 + 62.5F - 32.5F - 5.0F, amountF3 + 57.5F, 32.5F, 12.5F, value, value2)
               ? (this.expanded3 ? -16719275 : -16725428)
               : -16731837,
            amountF
         )
      );
      FontManager.customFontRenderer36
         .resolveAngle5(
            "ADD",
            amountF2 + 62.5F - 32.5F - 5.0F + 16.25F,
            amountF3 + 57.5F + 1.0F + FontManager.customFontRenderer36.getHeight() / 2.0F - 1.0F,
            this.transformIndex(-1, amountF)
         );
      processFloat6(
         amountF2 + 100.0F - 32.5F - 5.0F,
         amountF3 + 57.5F,
         32.5F,
         12.5F,
         this.transformIndex(
            checkFloat2(amountF2 + 100.0F - 32.5F - 5.0F, amountF3 + 57.5F, 32.5F, 12.5F, value, value2) ? (this.hasCustomGuiTextField22 ? -16719275 : -16725428) : -16731837, amountF
         )
      );
      FontManager.customFontRenderer36
         .resolveAngle5(
            "LOGIN",
            amountF2 + 100.0F - 16.25F - 5.0F - 0.5F,
            amountF3 + 57.5F + 1.0F + FontManager.customFontRenderer36.getHeight() / 2.0F - 1.0F,
            this.transformIndex(-1, amountF)
         );
   }

   public void renderIndex2(int value, int value2, ScaledResolution scaledRes, float amountF) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      EntityRendererExt.renderAngle3(15.0F);
      float amountF2 = 109.5F;
      float amountF3 = 303.0F;
      float amountF4 = Math.round((scaledRes.getScaledWidth() / 2.0F - amountF3 / 2.0F) * 2.0F) / 2.0F;
      float amountF5 = Math.round((scaledRes.getScaledHeight() / 2.0F - amountF2 / 2.0F) * 2.0F) / 2.0F;
      GlStateManager.enableBlend();
      GlStateManager.disableAlpha();
      GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF));
      AltAccountManager altAccountManager3 = this.empty.get(0);
      String str = altAccountManager3.password != null ? altAccountManager3.password.replaceAll(".", "*") : "";
      String str2 = altAccountManager3.username == null ? "" : altAccountManager3.username;
      boolean condition = altAccountManager3.username != null;
      String uuid = altAccountManager3.uuid;
      String email = altAccountManager3.email;
      FontManager.customFontRenderer24
         .resolveIndex6(
            "Add " + this.empty.size() + " Alt" + (this.empty.size() == 1 ? "" : "s") + "?",
            amountF4 + 26.5F,
            amountF5 + 5.0F,
            this.transformIndex(-1, amountF)
         );
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/addAltsPrompt.png"));
      Gui.processDouble10(amountF4, amountF5, 0.0, 0.0, amountF3, amountF2, amountF3, amountF2);
      if (altAccountManager3.hasAltening) {
         this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/alteningMedium.png"));
         Gui.processDouble10(amountF4 + 262.5F - 8.0F, amountF5 + 26.5F + 8.0F, 0.0, 0.0, 14.0, 16.0, 14.0, 16.0);
      }

      processFloat6(
         amountF4 + 158.0F,
         amountF5 + 89.0F,
         70.0F,
         25.0F,
         this.transformIndex(
            checkFloat2(amountF4 + 158.0F, amountF5 + 89.0F, 70.0F, 25.0F, value, value2) ? (this.hasScaledHeight2 ? -16719275 : -16725428) : -16731837, amountF
         )
      );
      FontManager.customFontRenderer7
         .resolveAngle5(
            "ADD",
            amountF4 + 158.0F + 35.0F,
            amountF5 + 89.0F - 2.0F + FontManager.customFontRenderer7.getHeight() - 2.5F - 12.5F,
            this.transformIndex(-1, amountF)
         );
      float amountF6 = 60.5F;
      float amountF7 = 31.0F;
      if (condition) {
         FontManager.customFontRenderer34.resolveIndex6(str2, amountF4 + amountF6, amountF5 - 1.5F + amountF7, this.transformIndex(-1, amountF));
         FontManager.customFontRenderer34
            .resolveIndex6(
               email,
               amountF4 + amountF6 + FontManager.customFontRenderer34.resolveIndex4(str2) + 4.0F,
               amountF5 - 1.5F + amountF7,
               this.transformIndex(-1862270977, amountF)
            );
      } else {
         FontManager.customFontRenderer34.resolveIndex6(email, amountF4 + amountF6, amountF5 - 1.5F + amountF7, this.transformIndex(-1, amountF));
      }

      FontManager.customFontRenderer27.resolveIndex6(str, amountF4 + amountF6, amountF5 + 8.5F + amountF7, this.transformIndex(-1, amountF));
      if (str2 != null) {
         ThreadDownloadImageData threadDownloadImageData = AbstractClientPlayer.computeThreadDownloadImageDataFromResourceLocation(
            AbstractClientPlayer.getLocationSkin(str2), uuid == null ? "" : uuid
         );
         if (this.resourceManager < 5) {
            try {
               threadDownloadImageData.loadTexture(this.mc.getResourceManager());
            } catch (Exception ex3) {
               ex3.printStackTrace();
            }

            this.resourceManager++;
         }

         this.hasImageFound = threadDownloadImageData.imageFound == null ? false : threadDownloadImageData.imageFound;
      }

      this.mc.getTextureManager().bindTexture(AbstractClientPlayer.getLocationSkin(str2 == null ? "Steve" : str2));
      GlStateManager.disableAlpha();
      GlStateManager.enableBlend();
      GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF));
      if (this.hasImageFound) {
         Gui.processDouble10(amountF4 + 28.65F + 4.0F, amountF5 + 26.65F + 4.0F, 0.0, 0.0, 24.0, 24.0, 38.0, 38.0);
      } else {
         Gui.processDouble10(amountF4 + 28.65F + 4.0F, amountF5 + 26.65F + 4.0F, 24.0, 24.0, 24.0, 24.0, 192.0, 192.0);
      }

      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.enableBlend();
   }

   public void handleIndex2(int value, int value2, float amountF, float amountF2) {
      ScaledResolution scaledRes2 = new ScaledResolution(this.mc);
      int value3 = 0;
      float amountF3 = 4.0F;
      float amountF4 = 34.0F;
      float amountF5 = 2.0F;
      float amountF6 = 240.0F;
      float amountF7 = amountF + 4.0F + 2.0F;
      float amountF8 = amountF2 + 4.0F + value3 * (amountF3 * 2.0F + amountF4 + amountF5);
      if (GuiApiAltsUtil.altAccountManager != null && !GuiApiAltsUtil.entries.contains(GuiApiAltsUtil.altAccountManager)) {
         if (!this.expanded2
            && this.canAcceptScaledResolution(scaledRes2, amountF2, value, value2)
            && checkFloat2(amountF7 - 2.0F, amountF8, amountF6 + amountF3 * 2.0F, amountF4 + amountF3 * 2.0F, value, value2)) {
            GuiApiAltsUtil.altAccountManager.animationTimer.interpolate(Mouse.isButtonDown(0) ? 0.02F : 0.05F, 1.5F);
         } else {
            GuiApiAltsUtil.altAccountManager.animationTimer.interpolate(0.0F, 1.5F);
         }

         value3++;
      }

      for (AltAccountManager altAccountManager4 : GuiApiAltsUtil.entries) {
         amountF7 = amountF + 4.0F + 2.0F;
         amountF8 = amountF2 + 4.0F + value3 * (amountF3 * 2.0F + amountF4 + amountF5);
         if (!this.expanded2
            && this.canAcceptScaledResolution(scaledRes2, amountF2, value, value2)
            && checkFloat2(amountF7 - 2.0F, amountF8, amountF6 + amountF3 * 2.0F, amountF4 + amountF3 * 2.0F, value, value2)) {
            altAccountManager4.animationTimer.interpolate(Mouse.isButtonDown(0) ? 0.02F : 0.05F, 1.5F);
         } else {
            altAccountManager4.animationTimer.interpolate(0.0F, 1.5F);
         }

         if (altAccountManager4.altAccountHelper != null) {
            int value4 = 0;
            int value5 = 0;

            for (GuiApiAnimationTimer guiApiAnimationTimer : altAccountManager4.altAccountHelper.entries) {
               if (guiApiAnimationTimer.altAccountModeType != null
                  && checkFloat2(amountF7 + amountF3 + amountF6 - 12.0F - 4.0F - value5 * 18, amountF8 + amountF4 - 12.0F - value4 * 18, 16.0F, 16.0F, value, value2)) {
                  guiApiAnimationTimer.animationTimer.interpolate(1.0F, 1.5F);
               } else {
                  guiApiAnimationTimer.animationTimer.interpolate(0.0F, 1.5F);
               }

               value4++;
               value4 = 0;
               value5++;
            }
         }

         value3++;
      }
   }

   public int transformIndex(int value, float amountF) {
      Color color2 = new Color(value);
      return new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), (int)(amountF * (value >> 24 & 0xFF))).getRGB();
   }

   private static final void handleIndex3(int posX, int posY, int posZ, CustomGuiTextField customGuiTextField9) {
      if (customGuiTextField9.getVisible()) {
         customGuiTextField9.handleIndex(posX, posY, posZ);
      }
   }

   @Override
   public void drawScreen(int offsetPx, int offsetPx2, float partialTicks) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      this.offsetPx = offsetPx;
      this.offsetPx2 = offsetPx2;
      ScaledResolution scaledRes3 = new ScaledResolution(this.mc);
      if (this.guiScreen != null) {
         this.guiScreen.drawScreen(scaledRes3.getScaledWidth() + 1, scaledRes3.getScaledHeight() + 1, partialTicks);
         GlStateManager.colorMask(true, true, true, true);
      }

      float amountF = 2.0F;
      float amountF2 = 22.0F;
      float minVal = Math.min(1.0F, Math.max(0.0F, this.animationTimer4.getOutput()));
      EntityRendererExt.renderAngle3((int)(this.animationTimer4.getOutput() * 15.0F) + 1);
      processInt14(0, 0, scaledRes3.getScaledWidth(), scaledRes3.getScaledHeight(), (int)(this.animationTimer4.getOutput() * 160.0F) << 24);
      GlStateManager.translate(scaledRes3.getScaledWidth() / 2.0F, scaledRes3.getScaledHeight() / 2.0F, 0.0F);
      GlStateManager.scale(this.animationTimer4.getOutput() / 4.0F + 0.75F, this.animationTimer4.getOutput() / 4.0F + 0.75F, 0.0F);
      GlStateManager.translate(-scaledRes3.getScaledWidth() / 2.0F, -scaledRes3.getScaledHeight() / 2.0F, 0.0F);
      FontManager.customFontRenderer24
         .resolveIndex6(
            GuiApiAltsUtil.entries.size() + " Alt" + (GuiApiAltsUtil.entries.size() != 1 ? "s" : ""),
            amountF + 4.0F,
            amountF2 - 20.0F + 4.0F,
            this.transformIndex(-1, minVal)
         );
      if (this.checkFloat(
         amountF + 240.0F - FontManager.customFontRenderer24.resolveIndex4(GuiApiAltsUtil.guiApiModeType.labelText) - 4.0F,
         amountF2 - 20.0F + 4.0F,
         amountF + 240.0F + 13.5F,
         amountF2 - 20.0F + 6.0F + 11.5F,
         offsetPx,
         offsetPx2
      )) {
         int value = 0;
         HudRendererMinecraftUtil.renderFlag2(false);
         processDouble9(amountF + 100.0F, amountF2 - 20.0F + 4.0F, amountF + 240.0F + 13.5F, amountF2 - 20.0F + 12.0F + 11.5F, -1);
         HudRendererMinecraftUtil.renderFlag4(true);
         GuiApiModeType[] guiApiModeTypeArr;
         int length = (guiApiModeTypeArr = GuiApiModeType.values()).length;

         for (int idx = 0; idx < length; idx++) {
            GuiApiModeType guiApiModeType2 = guiApiModeTypeArr[idx];
            CustomFontRenderer font2 = FontManager.customFontRenderer24;
            String labelText = guiApiModeType2.labelText;
            float amountF3 = amountF + 240.0F - FontManager.customFontRenderer24.resolveIndex4(guiApiModeType2.labelText) - 4.0F;
            float elapsedMs = amountF2 - 20.0F + 4.0F + value * 18 - this.animationTimer2.getOutput() * 18.0F;
            GuiApi guiApi4 = this;
            float amountF4 = elapsedMs;
            float amountF5 = amountF3;
            String str = labelText;
            CustomFontRenderer font3 = font2;
            font3.resolveIndex6(str, amountF5, amountF4, guiApi4.transformIndex(-1140850689, minVal));
            value++;
         }

         HudRendererMinecraftUtil.renderOverlay2();
         this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/sort.png"));
         float amountF6 = this.transformAngle(minVal);
         float amountF7 = 1.0F;
         float amountF8 = 1.0F;
         float amountF9 = 1.0F;
         GlStateManager.color(amountF9, amountF8, amountF7, amountF6 / 1.5F);
         Gui.processDouble10(amountF + 240.0F, amountF2 - 20.0F + 6.0F, 0.0, 0.0, 13.5, 11.5, 13.5, 11.5);
         this.renderScaledResolution(scaledRes3, minVal);
         float amountF10 = amountF + 290.0F;
         float amountF11 = amountF2 + 4.0F;
         this.renderIndex4(offsetPx, offsetPx2, minVal, amountF10, amountF11);
         float amountF12 = amountF + 290.0F;
         float amountF13 = amountF2 + 103.0F;
         this.renderIndex(offsetPx, offsetPx2, minVal, amountF12, amountF13);
         this.guiSlideAnimationTimer.renderPos = (
                     GuiApiAltsUtil.entries.size() + (GuiApiAltsUtil.altAccountManager != null && !GuiApiAltsUtil.entries.contains(GuiApiAltsUtil.altAccountManager) ? 1 : 0)
                  )
                  * 44
               - scaledRes3.getScaledHeight()
               + 65
            + amountF2;
         this.guiSlideAnimationTimer.updateState();
         this.renderIndex3(offsetPx, offsetPx2, amountF, amountF2 - this.guiSlideAnimationTimer.getAngle(), minVal);
         if (this.hasAltAccountManager2 && this.altAccountManager2 != null) {
            this.renderIndex5(offsetPx, offsetPx2);
         }

         if (this.expanded2 && this.empty != null) {
            this.renderIndex2(offsetPx, offsetPx2, scaledRes3, minVal);
         }

         GuiZeroCustomUtil.renderGuiScreen(this, minVal);
      } else {
         int value2 = 0;
         HudRendererMinecraftUtil.renderFlag2(false);
         processDouble9(amountF + 100.0F, amountF2 - 20.0F + 4.0F, amountF + 240.0F + 13.5F, amountF2 - 20.0F + 12.0F + 11.5F, -1);
         HudRendererMinecraftUtil.renderFlag4(true);
         GuiApiModeType[] guiApiModeTypeArr2;
         int length2 = (guiApiModeTypeArr2 = GuiApiModeType.values()).length;

         for (int idx2 = 0; idx2 < length2; idx2++) {
            GuiApiModeType guiApiModeType3 = guiApiModeTypeArr2[idx2];
            CustomFontRenderer font4 = FontManager.customFontRenderer24;
            String labelText2 = guiApiModeType3.labelText;
            float amountF14 = amountF + 240.0F - FontManager.customFontRenderer24.resolveIndex4(guiApiModeType3.labelText) - 4.0F;
            float elapsedMs2 = amountF2 - 20.0F + 4.0F + value2 * 18 - this.animationTimer2.getOutput() * 18.0F;
            GuiApi guiApi5 = this;
            float amountF15 = elapsedMs2;
            float amountF16 = amountF14;
            String str2 = labelText2;
            CustomFontRenderer font5 = font4;
            font5.resolveIndex6(str2, amountF16, amountF15, guiApi5.transformIndex(-1, minVal));
            value2++;
         }

         HudRendererMinecraftUtil.renderOverlay2();
         this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/sort.png"));
         float amountF17 = this.transformAngle(minVal);
         float amountF18 = 1.0F;
         float amountF19 = 1.0F;
         float amountF20 = 1.0F;
         GlStateManager.color(amountF20, amountF19, amountF18, amountF17 / 1.0F);
         Gui.processDouble10(amountF + 240.0F, amountF2 - 20.0F + 6.0F, 0.0, 0.0, 13.5, 11.5, 13.5, 11.5);
         this.renderScaledResolution(scaledRes3, minVal);
         float amountF21 = amountF + 290.0F;
         float amountF22 = amountF2 + 4.0F;
         this.renderIndex4(offsetPx, offsetPx2, minVal, amountF21, amountF22);
         float amountF23 = amountF + 290.0F;
         float amountF24 = amountF2 + 103.0F;
         this.renderIndex(offsetPx, offsetPx2, minVal, amountF23, amountF24);
         this.guiSlideAnimationTimer.renderPos = (
                     GuiApiAltsUtil.entries.size() + (GuiApiAltsUtil.altAccountManager != null && !GuiApiAltsUtil.entries.contains(GuiApiAltsUtil.altAccountManager) ? 1 : 0)
                  )
                  * 44
               - scaledRes3.getScaledHeight()
               + 65
            + amountF2;
         this.guiSlideAnimationTimer.updateState();
         this.renderIndex3(offsetPx, offsetPx2, amountF, amountF2 - this.guiSlideAnimationTimer.getAngle(), minVal);
         if (this.hasAltAccountManager2 && this.altAccountManager2 != null) {
            this.renderIndex5(offsetPx, offsetPx2);
         }

         if (this.expanded2 && this.empty != null) {
            this.renderIndex2(offsetPx, offsetPx2, scaledRes3, minVal);
         }

         GuiZeroCustomUtil.renderGuiScreen(this, minVal);
      }
   }

   private static final String resolveString(AltAccountManager altAccountManager5) {
      return altAccountManager5.username != null && !altAccountManager5.username.isEmpty() ? altAccountManager5.username : "z";
   }

   private static final void updateCustomGuiTextField(CustomGuiTextField customGuiTextField10) {
      
      if (customGuiTextField10.getVisible()) {
         customGuiTextField10.renderOverlay();
      }
   }

   public void updateScaledResolution(ScaledResolution scaledRes4) {
      
      
      if (checkFloat2(
         scaledRes4.getScaledWidth() / 2.0F - 113.5F + 11.5F, scaledRes4.getScaledHeight() - 51 + 14, 21.0F, 31.5F, this.offsetPx, this.offsetPx2
      )) {
         this.hasScaledHeight3 = true;
      } else if (checkFloat2(
         scaledRes4.getScaledWidth() / 2.0F - 63.0F + 12.0F, scaledRes4.getScaledHeight() - 50.5F + 12.0F, 37.0F, 33.0F, this.offsetPx, this.offsetPx2
      )) {
         this.mc.displayGuiScreen(new GuiDownloads(this));
      } else if (checkFloat2(
         scaledRes4.getScaledWidth() / 2.0F + -4.0F + 12.5F, scaledRes4.getScaledHeight() - 52.5F + 13.0F, 41.0F, 33.5F, this.offsetPx, this.offsetPx2
      )) {
         this.mc.displayGuiScreen(new GuiConnectionMask(this));
      } else if (checkFloat2(
         scaledRes4.getScaledWidth() / 2.0F + 57.5F + 13.0F, scaledRes4.getScaledHeight() - 49.5F + 11.5F, 43.0F, 32.5F, this.offsetPx, this.offsetPx2
      )) {
         GuiApiAltsUtil.updateState3();
      }
   }

   public void renderScaledResolution(ScaledResolution scaledRes5, float amountF) {
      
      
      
      
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/exit.png"));
      GlStateManager.color(
         1.0F,
         1.0F,
         1.0F,
         checkFloat2(
               scaledRes5.getScaledWidth() / 2.0F - 113.5F + 11.5F, scaledRes5.getScaledHeight() - 51 + 14, 21.0F, 31.5F, this.offsetPx, this.offsetPx2
            )
            ? amountF / 2.0F
            : amountF + 1.0E-6F
      );
      Gui.processDouble10(
         scaledRes5.getScaledWidth() / 2.0F - 113.5F, scaledRes5.getScaledHeight() - 51, 0.0, 0.0, 46.5, 51.0, 46.5, 51.0
      );
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/import.png"));
      GlStateManager.color(
         1.0F,
         1.0F,
         1.0F,
         checkFloat2(
               scaledRes5.getScaledWidth() / 2.0F - 63.0F + 12.0F,
               scaledRes5.getScaledHeight() - 50.5F + 12.0F,
               37.0F,
               33.0F,
               this.offsetPx,
               this.offsetPx2
            )
            ? amountF / 2.0F
            : amountF + 1.0E-6F
      );
      Gui.processDouble10(
         scaledRes5.getScaledWidth() / 2.0F - 63.0F, scaledRes5.getScaledHeight() - 50.5F, 0.0, 0.0, 62.0, 50.5, 62.0, 50.5
      );
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/proxies.png"));
      GlStateManager.color(
         1.0F,
         1.0F,
         1.0F,
         checkFloat2(
               scaledRes5.getScaledWidth() / 2.0F + -4.0F + 12.5F,
               scaledRes5.getScaledHeight() - 52.5F + 13.0F,
               41.0F,
               33.5F,
               this.offsetPx,
               this.offsetPx2
            )
            ? amountF / 2.0F
            : amountF + 1.0E-6F
      );
      Gui.processDouble10(
         scaledRes5.getScaledWidth() / 2.0F + -4.0F, scaledRes5.getScaledHeight() - 52.5F, 0.0, 0.0, 66.5, 52.5, 66.5, 52.5
      );
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/random.png"));
      GlStateManager.color(
         1.0F,
         1.0F,
         1.0F,
         checkFloat2(
               scaledRes5.getScaledWidth() / 2.0F + 57.5F + 13.0F,
               scaledRes5.getScaledHeight() - 49.5F + 11.5F,
               43.0F,
               32.5F,
               this.offsetPx,
               this.offsetPx2
            )
            ? amountF / 2.0F
            : amountF + 1.0E-6F
      );
      Gui.processDouble10(
         scaledRes5.getScaledWidth() / 2.0F + 57.5F, scaledRes5.getScaledHeight() - 49.5F, 0.0, 0.0, 69.5, 50.5, 69.5, 49.5
      );
   }

   @Override
   public void processFloat2(float amountF) {
      
      if (this.guiScreen != null) {
         this.guiScreen.processFloat2(amountF);
      }
   }

   static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }

      int[] intValArr = new int[GuiApiModeType.values().length];

      try {
         intValArr[GuiApiModeType.BANS.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[GuiApiModeType.DATE_ADDED.ordinal()] = 5;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[GuiApiModeType.EMAIL.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      try {
         intValArr[GuiApiModeType.LAST_LOGIN.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError4) {
      }

      try {
         intValArr[GuiApiModeType.USERNAME.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError5) {
      }

      intValueArray = intValArr;
      return intValArr;
   }

   public void handleIndex4(int offsetPx4, int offsetPx3, float amountF, float amountF2, int value, boolean enabled) {
      ScaledResolution scaledRes6 = new ScaledResolution(this.mc);
      int value2 = 0;
      float amountF3 = 4.0F;
      float amountF4 = 34.0F;
      float amountF5 = 2.0F;
      float amountF6 = 240.0F;
      int value3 = -1;
      float amountF7 = amountF + 4.0F + 2.0F;
      float amountF8 = amountF2 + 4.0F + value2 * (amountF3 * 2.0F + amountF4 + amountF5);
      if (GuiApiAltsUtil.altAccountManager != null && !GuiApiAltsUtil.entries.contains(GuiApiAltsUtil.altAccountManager)) {
         if (amountF8 > 0.0F
            && amountF8 < scaledRes6.getScaledHeight() - 70
            && this.canAcceptScaledResolution(scaledRes6, amountF2, offsetPx4, offsetPx3)
            && checkFloat2(amountF7 - 2.0F, amountF8, amountF6 + amountF3 * 2.0F, amountF4 + amountF3 * 2.0F, offsetPx4, offsetPx3)) {
            if (this.hasAltAccountManager2 && this.altAccountManager2 != null) {
               this.hasAltAccountManager2 = false;
               this.altAccountManager2 = null;
            } else if (value == 1 && enabled) {
               this.altAccountManager2 = GuiApiAltsUtil.altAccountManager;
            } else if (value == 1 && GuiApiAltsUtil.altAccountManager == this.altAccountManager2) {
               this.hasAltAccountManager2 = true;
               this.offsetPx4 = offsetPx4;
               this.offsetPx3 = offsetPx3;
            }
         }

         value2++;
      }

      for (AltAccountManager altAccountManager6 : GuiApiAltsUtil.entries) {
         amountF7 = amountF + 4.0F + 2.0F;
         amountF8 = amountF2 + 4.0F + value2 * (amountF3 * 2.0F + amountF4 + amountF5);
         if (amountF8 > 0.0F && amountF8 < scaledRes6.getScaledHeight() - 60 && value3 == -1) {
            value3 = value2 + 1;
         }

         if (amountF8 > 0.0F
            && amountF8 < scaledRes6.getScaledHeight() - 70
            && this.canAcceptScaledResolution(scaledRes6, amountF2, offsetPx4, offsetPx3)
            && checkFloat2(amountF7 - 2.0F, amountF8, amountF6 + amountF3 * 2.0F, amountF4 + amountF3 * 2.0F, offsetPx4, offsetPx3)) {
            if (this.hasAltAccountManager2 && this.altAccountManager2 != null) {
               this.hasAltAccountManager2 = false;
               this.altAccountManager2 = null;
            } else if (value == 1 && enabled) {
               this.altAccountManager2 = altAccountManager6;
            } else if (value == 1 && altAccountManager6 == this.altAccountManager2) {
               this.hasAltAccountManager2 = true;
               this.offsetPx4 = offsetPx4;
               this.offsetPx3 = offsetPx3;
            } else if (value == 0 && enabled) {
               this.altAccountManager = altAccountManager6;
            } else if (value == 0 && this.altAccountManager == altAccountManager6) {
               GuiApiAltsUtil.handleAltAccountManager2(this.altAccountManager, true);
            }
         }

         value2++;
      }

      if (this.guiSlideAnimationTimer.isActive()) {
         float amountF9 = amountF6 + amountF3 * 2.0F + 2.0F;
         float amountF10 = amountF9
            / (
               Math.min(
                     15,
                     Math.max(4, GuiApiAltsUtil.entries.size() + (GuiApiAltsUtil.altAccountManager != null && !GuiApiAltsUtil.entries.contains(GuiApiAltsUtil.altAccountManager) ? 1 : 0))
                  )
                  / 1.5F
            );
         float amountF11 = amountF + 4.0F + this.guiSlideAnimationTimer.getAngle2() * (amountF9 - amountF10);
         this.hasGuiSlideAnimationTimer2 = false;
         if (checkFloat2(amountF11, scaledRes6.getScaledHeight() - 56, amountF10, 4.0F, offsetPx4, offsetPx3) && enabled) {
            this.scaledHeight = offsetPx4;
            this.guiSlideAnimationTimer2 = this.guiSlideAnimationTimer.getAngle2();
            this.hasGuiSlideAnimationTimer2 = true;
         }
      }
   }

   private static final long resolveTime2(Object target) {
      return ((AltAccountManager)target).added;
   }

   @Override
   public void initGui() {
      
      ScaledResolution scaledRes7 = new ScaledResolution(this.mc);
      if (this.guiScreen != null && !this.hasCustomGuiTextField2) {
         this.guiScreen.setWorldAndResolution(this.mc, scaledRes7.getScaledWidth(), scaledRes7.getScaledHeight());
      }

      GuiFeaturesUtilHelper.updateString("Account Manager");
      net.minecraft.client.gui.GuiMainMenu.initializingBrowserField = true;
      this.guiSlideAnimationTimer = new GuiSlideAnimationTimer(scaledRes7.getScaledHeight() - 40, 44.0F);
      this.customGuiTextField3 = new CustomGuiTextField(1, this.mc.fontRendererObj, 0.0F, 0.0F, 90.0F, 16.0F);
      this.customGuiTextField3.setMaxStringLength(128);
      this.customGuiTextField3.setLabelText("API Token");
      this.customGuiTextField = new CustomGuiTextField(1, this.mc.fontRendererObj, 0.0F, 0.0F, 90.0F, 16.0F);
      this.customGuiTextField.setMaxStringLength(128);
      this.customGuiTextField.setLabelText("Email / Username");
      this.customGuiTextField4 = new CustomGuiTextField(1, this.mc.fontRendererObj, 0.0F, 0.0F, 90.0F, 16.0F);
      this.customGuiTextField4.setMaxStringLength(128);
      this.customGuiTextField4.setLabelText("Password");
      this.customGuiTextField2 = new CustomGuiTextField(1, this.mc.fontRendererObj, 0.0F, 0.0F, 90.0F, 16.0F);
      this.customGuiTextField2.setMaxStringLength(128);
      this.customGuiTextField2.setLabelText("Email:Password");
      this.entries.addAll(Arrays.asList(this.customGuiTextField3, this.customGuiTextField, this.customGuiTextField4, this.customGuiTextField2));
      this.hasCustomGuiTextField2 = false;
      ArrayList list = new ArrayList();

      for (AltAccountManager altAccountManager7 : GuiApiAltsUtil.entries) {
         if (altAccountManager7.hasAltening && altAccountManager7.alteningExpiration < Instant.now().getEpochSecond()) {
            list.add(altAccountManager7);
         }
      }

      GuiApiAltsUtil.entries.removeAll(list);
   }

   public boolean canAcceptScaledResolution(ScaledResolution scaledRes8, float amountF, int value, int value2) {
      return this.checkFloat(0.0F, amountF + 4.0F + this.guiSlideAnimationTimer.getAngle(), scaledRes8.getScaledWidth(), scaledRes8.getScaledHeight() - 60, value, value2);
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
      
      
      float amountF = 2.0F;
      float amountF2 = 22.0F;
      boolean enabled = this.checkFloat(
         amountF + 240.0F - FontManager.customFontRenderer24.resolveIndex4(GuiApiAltsUtil.guiApiModeType.labelText) - 4.0F,
         amountF2 - 20.0F + 4.0F,
         amountF + 240.0F + 13.5F,
         amountF2 - 20.0F + 6.0F + 11.5F,
         mouseX,
         mouseY
      );
      if (enabled) {
         GuiApiAltsUtil.guiApiModeType = GuiApiAltsUtil.guiApiModeType.ordinal() >= GuiApiModeType.values().length - 1
            ? GuiApiModeType.values()[0]
            : GuiApiModeType.values()[GuiApiAltsUtil.guiApiModeType.ordinal() + 1];
      }

      ScaledResolution scaledRes9 = new ScaledResolution(this.mc);
      if (!this.expanded2) {
         if (this.hasAltAccountManager2 && this.altAccountManager2 != null && this.canAcceptIndex(mouseX, mouseY)) {
            return;
         }

         if (this.hasAltAccountManager2 && this.canAcceptScaledResolution(scaledRes9, amountF2, mouseX, mouseY)) {
            this.hasAltAccountManager2 = false;
            this.altAccountManager2 = null;
            return;
         }

         this.updateScaledResolution(scaledRes9);
         this.entries.forEach((CustomGuiTextField customGuiTextField12) -> GuiApi.handleIndex(mouseX, mouseY, mouseButton, customGuiTextField12));
         this.handleIndex4(mouseX, mouseY, amountF, amountF2 - this.guiSlideAnimationTimer.getAngle(), mouseButton, true);
         float amountF3 = amountF + 290.0F;
         float amountF4 = amountF2 + 4.0F;
         float amountF5 = amountF + 290.0F;
         float amountF6 = amountF2 + 103.0F;
         if (mouseButton == 0 && checkFloat2(amountF3 + 100.0F - 32.5F - 41.5F, amountF4 + 57.5F, 12.5F, 12.5F, mouseX, mouseY)) {
            GuiApiAltsUtil.hasAddGenerated = !GuiApiAltsUtil.hasAddGenerated;
         }

         if (mouseButton == 0 && GuiApiPassUtil.isActive2() && checkFloat2(amountF3 + 100.0F - 32.5F - 5.0F, amountF4 + 57.5F, 32.5F, 12.5F, mouseX, mouseY)) {
            this.hasGuiSlideAnimationTimer = true;
         }

         if (mouseButton == 0
            && GuiApiPassUtil.isActive4()
            && GuiApiPassUtil.isActive3()
            && checkFloat2(amountF3 + 100.0F - 32.5F - 5.0F - 20.0F, amountF4 + 57.5F, 52.5F, 12.5F, mouseX, mouseY)) {
            this.hasText = true;
         }

         if (mouseButton == 0 && checkFloat2(amountF5 + 62.5F - 32.5F - 5.0F, amountF6 + 57.5F, 32.5F, 12.5F, mouseX, mouseY)) {
            this.expanded3 = true;
         }

         if (mouseButton == 0 && checkFloat2(amountF5 + 100.0F - 32.5F - 5.0F, amountF6 + 57.5F, 32.5F, 12.5F, mouseX, mouseY)) {
            this.hasCustomGuiTextField22 = true;
         }

         float amountF7 = amountF5 + 62.5F - 32.5F - 5.0F - 20.0F;
         float amountF8 = amountF6 + 57.5F;
         if (mouseButton == 0 && checkFloat2(amountF7, amountF8, 12.5F, 12.5F, mouseX, mouseY)) {
            this.expanded = !this.expanded;
         }

         if (mouseButton == 0 && checkFloat2(amountF3 + 160.0F - 32.5F - 41.5F + 3.0F, amountF4 + 31.0F, 10.0F, 10.0F, mouseX, mouseY)) {
            GuiApiAltsUtil.guiApiDataHelper = null;
            GuiApiAltsUtil.alteningToken = null;
            return;
         }
      } else if (this.expanded2 && this.empty != null) {
         float amountF9 = 109.5F;
         float amountF10 = 303.0F;
         float amountF11 = Math.round((scaledRes9.getScaledWidth() / 2.0F - amountF10 / 2.0F) * 2.0F) / 2.0F;
         float amountF12 = Math.round((scaledRes9.getScaledHeight() / 2.0F - amountF9 / 2.0F) * 2.0F) / 2.0F;
         if (mouseButton == 0 && checkFloat2(amountF11 + 158.0F, amountF12 + 89.0F, 70.0F, 25.0F, mouseX, mouseY)) {
            this.hasScaledHeight2 = true;
         }
      }
   }

   private static final String resolveString2(AltAccountManager altAccountManager8) {
      return altAccountManager8.email;
   }

   public boolean canAcceptIndex(int value, int value2) {
      for (int idx = 0; idx < 4; idx++) {
         if (checkFloat2(this.offsetPx4 + 7.5F, this.offsetPx3 - 10 + 10 * idx, 65.0F, 10.0F, value, value2)) {
            switch (idx) {
               case 0:
                  GuiApiAltsUtil.entries.remove(this.altAccountManager2);
                  return true;
               case 1:
                  if (GuiApiAltsUtil.resolveAltAccountManager(this.altAccountManager2.email) == null) {
                     GuiApiAltsUtil.updateAltAccountManager(this.altAccountManager2);
                  }

                  return true;
               case 2:
                  this.altAccountManager2.altAccountHelper = new AltAccountHelper();
                  return true;
               case 3:
                  GuiApiAltsUtil.handleAltAccountManager2(this.altAccountManager2, false);
                  return true;
            }
         }
      }

      return false;
   }

   public void renderOverlay() {
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void renderIndex3(int value, int value2, float amountF, float amountF2, float amountF3) {
      java.lang.StringBuilder builder;
      java.lang.StringBuilder builder2;
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      Entity[] entityArr;
      ScaledResolution scaledRes10;
      int value3;
      float amountF4;
      float amountF5;
      float amountF6;
      float amountF7;
      float amountF8;
      int value4;
      int value5;
      List list;
      label587: {
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         scaledRes10 = new ScaledResolution(this.mc);
         HudRendererMinecraftUtil.renderFlag2(false);
         processDouble9(0.0, amountF2 + 4.0F + this.guiSlideAnimationTimer.getAngle(), scaledRes10.getScaledWidth(), scaledRes10.getScaledHeight() - 60, -1);
         HudRendererMinecraftUtil.renderFlag4(true);
         value3 = 0;
         amountF4 = 4.0F;
         amountF5 = 34.0F;
         Entity[] entityArr2 = null;
         amountF6 = 2.0F;
         amountF7 = 240.0F;
         amountF8 = 28.0F;
         entityArr = entityArr2;
         value4 = -1;
         value5 = -1;
         
         float amountF9 = amountF2 + 4.0F + value3 * (amountF4 * 2.0F + amountF5 + amountF6);
         if (GuiApiAltsUtil.altAccountManager != null) {
            List list2 = GuiApiAltsUtil.entries;
            

            if (!list2.contains(GuiApiAltsUtil.altAccountManager)) {
               if (amountF9 > 0.0F && amountF9 < scaledRes10.getScaledHeight() - 60) {
                  if (value4 == -1) {
                     value4 = value3 + 1;
                  }

                  value5 = value3 + 1;
               }

               value3++;
            }
         }

         list = GuiApiAltsUtil.entries;
      }

      Iterator iter = list.iterator();
      

      while (true) {
         Object target;
         if (!iter.hasNext()) {
            HudRendererMinecraftUtil.renderOverlay2();
            GuiSlideAnimationTimer guiSlideAnimationTimer2 = this.guiSlideAnimationTimer;
            if (guiSlideAnimationTimer2.isActive()) {
                  float amountF10 = amountF7 + amountF4 * 2.0F + 2.0F;
                  float amountF11 = amountF10
                     / (
                        Math.min(
                              15,
                              Math.max(
                                 4,
                                 GuiApiAltsUtil.entries.size() + (GuiApiAltsUtil.altAccountManager != null && !GuiApiAltsUtil.entries.contains(GuiApiAltsUtil.altAccountManager) ? 1 : 0)
                              )
                           )
                           / 1.5F
                     );
                  float amountF12 = amountF + 4.0F + this.guiSlideAnimationTimer.getAngle2() * (amountF10 - amountF11);
                  String str = value4 + " - " + value5;
                  float amountF13 = FontManager.customFontRenderer21.resolveIndex4(str);
                  processFloat6(
                     amountF + 4.0F,
                     scaledRes10.getScaledHeight() - 56,
                     amountF10,
                     2.0F + this.animationTimer3.getOutput(),
                     this.transformIndex(-13750738, amountF3)
                  );
                  processFloat6(
                     amountF12,
                     scaledRes10.getScaledHeight() - 56,
                     amountF11,
                     2.0F + Math.min(2.0F, this.animationTimer3.getOutput() + this.animationTimer.getOutput()),
                     this.transformIndex(Color.HSBtoRGB(0.397222F, 1.0F, 0.69F + this.animationTimer.getOutput() / 8.0F), amountF3)
                  );
                  FontManager.customFontRenderer21
                     .resolveIndex2(
                        str,
                        (double)(amountF12 + amountF13 > amountF + 4.0F + amountF10 ? amountF12 - amountF13 + amountF11 : amountF12),
                        scaledRes10.getScaledHeight() - 50 + Math.min(2.0F, this.animationTimer3.getOutput() + this.animationTimer.getOutput()),
                        this.transformIndex(-1, amountF3)
                     );
                  this.hasScaledHeight = checkFloat2(amountF12, scaledRes10.getScaledHeight() - 56, amountF11, 4.0F, value, value2);
                  if (this.hasGuiSlideAnimationTimer2) {
                     float amountF14 = Math.min(1.0F, Math.max(0.0F, this.guiSlideAnimationTimer2 + (value - this.scaledHeight) / (amountF10 - amountF11)))
                        * this.guiSlideAnimationTimer.renderPos;
                     this.guiSlideAnimationTimer.animationTimer2 = amountF14;
                  }
               }

               HudRendererMinecraftUtil.renderFlag2(false);
               processDouble9(0.0, amountF2 + 4.0F + this.guiSlideAnimationTimer.getAngle(), scaledRes10.getScaledWidth(), scaledRes10.getScaledHeight() - 60, -1);
               HudRendererMinecraftUtil.renderFlag4(true);
               value3 = 0;
               if (GuiApiAltsUtil.altAccountManager != null && !GuiApiAltsUtil.entries.contains(GuiApiAltsUtil.altAccountManager)) {
                  float amountF15 = amountF + 4.0F + 2.0F;
                  float amountF16 = amountF2 + 4.0F + value3 * (amountF4 * 2.0F + amountF5 + amountF6);
                  if (amountF16 > -40.0F && amountF16 < scaledRes10.getScaledHeight() - 60) {
                     String str2 = GuiApiAltsUtil.altAccountManager.username == null ? "" : GuiApiAltsUtil.altAccountManager.username;
                     boolean condition = GuiApiAltsUtil.altAccountManager.username != null && !GuiApiAltsUtil.altAccountManager.username.isEmpty();
                     GlStateManager.pushMatrix();
                     if (GuiApiAltsUtil.altAccountManager.animationTimer.getOutput() > 0.0F) {
                        processFloat4(
                           amountF15 + amountF7 / 2.0F + amountF4, amountF16 + amountF5 / 2.0F + amountF4, GuiApiAltsUtil.altAccountManager.animationTimer.getOutput() + 1.0F
                        );
                     }

                     processFloat6(amountF15, amountF16, amountF7 + amountF4 * 2.0F, amountF5 + amountF4 * 2.0F, this.transformIndex(1613639214, amountF3));
                     processFloat6(amountF15 - 2.0F, amountF16, 2.0F, amountF5 + amountF4 * 2.0F, this.transformIndex(-16731837, amountF3));
                     String str3 = GuiApiAltsUtil.altAccountManager.hasAltening
                        ? "The Altening"
                           + (
                              GuiApiAltsUtil.altAccountManager.alteningExpiration > 0L
                                 ? " - Expires in " + GuiApiHourUtil.resolveString2(GuiApiAltsUtil.altAccountManager.alteningExpiration)
                                 : ""
                           )
                        : GuiApiAltsUtil.altAccountManager.password.replaceAll(".", "*");
                     if (condition) {
                        FontManager.customFontRenderer34.resolveIndex6(str2, amountF15 + amountF4 + amountF8, amountF16 - 1.5F + amountF4, this.transformIndex(-1, amountF3));
                        FontManager.customFontRenderer34
                           .resolveIndex6(
                              GuiApiAltsUtil.altAccountManager.hasAltening ? GuiApiAltsUtil.altAccountManager.email.replaceAll("-[\\d\\w]{5}", "-*****") : GuiApiAltsUtil.altAccountManager.email,
                              amountF15 + amountF4 + amountF8 + FontManager.customFontRenderer34.resolveIndex4(str2) + 4.0F,
                              amountF16 - 1.5F + amountF4,
                              this.transformIndex(-1862270977, amountF3)
                           );
                     } else {
                        FontManager.customFontRenderer34
                           .resolveIndex6(
                              GuiApiAltsUtil.altAccountManager.hasAltening ? GuiApiAltsUtil.altAccountManager.email.replaceAll("-[\\d\\w]{5}", "-*****") : GuiApiAltsUtil.altAccountManager.email,
                              amountF15 + amountF4 + amountF8,
                              amountF16 - 1.5F + amountF4,
                              this.transformIndex(-1, amountF3)
                           );
                     }

                     (GuiApiAltsUtil.altAccountManager.hasAltening ? FontManager.customFontRenderer12 : FontManager.customFontRenderer27)
                        .resolveIndex6(str3, amountF15 + amountF4 + amountF8, amountF16 + 8.5F + amountF4, this.transformIndex(-1, amountF3));
                     if (GuiApiAltsUtil.altAccountManager.hasAltening) {
                        boolean condition2;
                        boolean condition3;
                        boolean condition4;
                        boolean condition5;
                        StringBuilder builder3;
                        String str4;
                        label556: {
                           condition3 = GuiApiAltsUtil.altAccountManager.hypixelLevel > 0;
                           condition4 = GuiApiAltsUtil.altAccountManager.hypixelRank != null;
                           condition5 = GuiApiAltsUtil.altAccountManager.mineplexLevel > 0;
                           condition2 = GuiApiAltsUtil.altAccountManager.mineplexRank != null;
                           StringBuilder builder4;
                           StringBuilder builder5 = builder4 = null;
                           if (!condition3) {
                              StringBuilder builder6 = builder4;
                              StringBuilder builder7 = builder5;
                              if (!condition4) {
                                 builder = builder7;
                                 builder3 = builder6;
                                 str4 = "";
                                 break label556;
                              }

                              builder = builder7;
                              builder3 = builder6;
                           } else {
                              builder = builder5;
                              builder3 = builder4;
                           }

                           str4 = "Hypixel";
                        }

                        builder = new StringBuilder(String.valueOf(str4));
                        StringBuilder builder8 = builder;
                        StringBuilder builder9;
                        String str5;
                        if (condition4) {
                           builder9 = builder8;
                           str5 = " " + GuiApiAltsUtil.altAccountManager.hypixelRank;
                        } else {
                           builder9 = builder8;
                           str5 = "";
                        }

                        StringBuilder builder10 = builder9.append(str5);
                        String str6;
                        if (condition3) {
                           builder9 = builder10;
                           str6 = " Level " + GuiApiAltsUtil.altAccountManager.hypixelLevel;
                        } else {
                           builder9 = builder10;
                           str6 = "";
                        }

                        String toString;
                        label549: {
                           toString = builder9.append(str6).toString();
                           StringBuilder builder11;
                           StringBuilder builder12 = builder11 = null;
                           if (!condition5) {
                              StringBuilder builder13 = builder11;
                              StringBuilder builder14 = builder12;
                              if (!condition2) {
                                 builder9 = builder14;
                                 builder3 = builder13;
                                 str4 = "";
                                 break label549;
                              }

                              builder9 = builder14;
                              builder3 = builder13;
                           } else {
                              builder9 = builder12;
                              builder3 = builder11;
                           }

                           str4 = "Mineplex";
                        }

                        builder9 = new StringBuilder(String.valueOf(str4));
                        StringBuilder builder15 = builder9;
                        String str7;
                        if (condition2) {
                           builder9 = builder15;
                           str7 = " " + GuiApiAltsUtil.altAccountManager.mineplexRank;
                        } else {
                           builder9 = builder15;
                           str7 = "";
                        }

                        StringBuilder builder16 = builder9.append(str7);
                        String str8;
                        if (condition5) {
                           builder9 = builder16;
                           str8 = " Level " + GuiApiAltsUtil.altAccountManager.mineplexLevel;
                        } else {
                           builder9 = builder16;
                           str8 = "";
                        }

                        String toString2 = builder9.append(str8).toString();
                        FontManager.customFontRenderer12
                           .resolveIndex6(toString + " " + toString2, amountF15 + amountF4 + amountF8, amountF16 + 8.5F + 8.5F + amountF4, this.transformIndex(-1, amountF3));
                     }

                     if (str2 != null) {
                        ThreadDownloadImageData threadDownloadImageData2 = AbstractClientPlayer.computeThreadDownloadImageDataFromResourceLocation(
                           AbstractClientPlayer.getLocationSkin(str2 == null ? "Steve" : str2),
                           GuiApiAltsUtil.altAccountManager.uuid == null ? "" : GuiApiAltsUtil.altAccountManager.uuid
                        );
                        if (GuiApiAltsUtil.altAccountManager.count < 5) {
                           try {
                              threadDownloadImageData2.loadTexture(this.mc.getResourceManager());
                           } catch (Exception ex4) {
                              ex4.printStackTrace();
                           }

                           GuiApiAltsUtil.altAccountManager.count++;
                        }

                        GuiApiAltsUtil.altAccountManager.active = threadDownloadImageData2.imageFound == null ? false : threadDownloadImageData2.imageFound;
                     }

                     this.mc.getTextureManager().bindTexture(AbstractClientPlayer.getLocationSkin(str2 == null ? "Steve" : str2));
                     GlStateManager.disableAlpha();
                     GlStateManager.enableBlend();
                     GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF3));
                     if (GuiApiAltsUtil.altAccountManager.animationTimer.currentValue > 0.0F) {
                        if (GuiApiAltsUtil.altAccountManager.active) {
                           this.renderOverlay2();
                        } else {
                           this.renderOverlay();
                        }
                     }

                     if (GuiApiAltsUtil.altAccountManager.active) {
                        if (GuiApiAltsUtil.altAccountManager.animationTimer.currentValue > 0.0F) {
                           Gui.processDouble10(
                              amountF15 + amountF4, amountF16 + amountF4, 0.20000000298023224, 0.20000000298023224, 23.600000381469727, 23.600000381469727, 38.0, 38.0
                           );
                        } else {
                           Gui.processDouble10(amountF15 + amountF4, amountF16 + amountF4, 0.0, 0.0, 24.0, 24.0, 38.0, 38.0);
                        }
                     } else if (GuiApiAltsUtil.altAccountManager.animationTimer.currentValue > 0.0F) {
                        Gui.processDouble10(
                           amountF15 + amountF4, amountF16 + amountF4, 24.200000762939453, 24.200000762939453, 23.600000381469727, 23.600000381469727, 192.0, 192.0
                        );
                     } else {
                        Gui.processDouble10(amountF15 + amountF4, amountF16 + amountF4, 24.0, 24.0, 24.0, 24.0, 192.0, 192.0);
                     }

                     if (GuiApiAltsUtil.altAccountManager.lastLogin == 0L) {
                        GlStateManager.enableBlend();
                        KillAuraChestESP.renderDistance5(
                           amountF15 + amountF4 + 24.0F, amountF16 + amountF4, 1.5F, this.transformIndex(-16731837, amountF3), this.transformIndex(-16731837, amountF3)
                        );
                        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                     }

                     int session2 = GuiApiAltsUtil.altAccountManager.session2;
                     if (session2 != -1) {
                        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/status-sheet.png"));
                        GlStateManager.pushMatrix();
                        if (session2 == 0) {
                           GlStateManager.translate(amountF15 + amountF7 + amountF4 * 2.0F - 10.0F - 4.0F + 5.0F, amountF16 + amountF4 + 5.0F, 0.0F);
                           GlStateManager.rotate((float)(System.currentTimeMillis() / 2L % 360L), 0.0F, 0.0F, 1.0F);
                           GlStateManager.translate(-(amountF15 + amountF7 + amountF4 * 2.0F - 10.0F - 4.0F + 5.0F), -(amountF16 + amountF4 + 5.0F), 0.0F);
                        }

                        this.renderOverlay2();
                        if (GuiApiAltsUtil.altAccountManager.animationTimer.currentValue > 0.0F) {
                           Gui.processDouble10(
                              amountF15 + amountF7 + amountF4 * 2.0F - 10.0F - 4.0F,
                              amountF16 + amountF4,
                              session2 * 10 + 0.2F,
                              0.20000000298023224,
                              9.600000381469727,
                              9.600000381469727,
                              30.0,
                              10.0
                           );
                        } else {
                           Gui.processDouble10(
                              amountF15 + amountF7 + amountF4 * 2.0F - 10.0F - 4.0F,
                              amountF16 + amountF4,
                              session2 * 10,
                              0.0,
                              10.0,
                              10.0,
                              30.0,
                              10.0
                           );
                        }

                        GlStateManager.popMatrix();
                     }

                     FontManager.customFontRenderer12
                        .resolveIndex6(
                           "Temporary Alt",
                           amountF15 + amountF4,
                           amountF16 + amountF5 - FontManager.customFontRenderer12.getHeight() - 2.0F + amountF4,
                           this.transformIndex(-1, amountF3)
                        );
                     if (GuiApiAltsUtil.altAccountManager.altAccountHelper != null) {
                        int value6 = 0;
                        int value7 = 0;

                        for (GuiApiAnimationTimer guiApiAnimationTimer2 : GuiApiAltsUtil.altAccountManager.altAccountHelper.entries) {
                           float amountF17 = Math.round((1.0F - amountF3) * 100.0F) / 100.0F + GuiApiAltsUtil.altAccountManager.animationTimer.currentValue;
                           this.renderAltAccountModeHelper(
                              guiApiAnimationTimer2.altAccountModeHelper,
                              amountF15 + amountF4 + amountF7 - 12.0F - 4.0F - value7 * 18,
                              amountF16 + amountF5 - 12.0F - value6 * 18,
                              amountF3,
                              Math.round((1.0F - amountF3) * 100.0F) / 100.0F + amountF17
                           );
                           if (guiApiAnimationTimer2.lastTimeMs > 0L) {
                              this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/clock.png"));
                              GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF3));
                              if (amountF17 > 0.0F) {
                                 this.renderOverlay2();
                                 processDouble10(
                                    amountF15 + amountF4 + amountF7 - 12.0F - 4.0F - value7 * 18 + 11.0F,
                                    amountF16 + amountF5 - 15.0F - value6 * 18,
                                    0.0,
                                    0.0,
                                    7.0,
                                    6.989999771118164,
                                    7.0,
                                    7.0
                                 );
                              } else {
                                 processDouble10(
                                    amountF15 + amountF4 + amountF7 - 12.0F - 4.0F - value7 * 18 + 11.0F,
                                    amountF16 + amountF5 - 15.0F - value6 * 18,
                                    0.0,
                                    0.0,
                                    7.0,
                                    7.0,
                                    7.0,
                                    7.0
                                 );
                              }
                           }

                           value6++;
                           value6 = 0;
                           value7++;
                        }

                        value6 = 0;
                        value7 = 0;

                        for (GuiApiAnimationTimer guiApiAnimationTimer3 : GuiApiAltsUtil.altAccountManager.altAccountHelper.entries) {
                           if (guiApiAnimationTimer3.altAccountModeType != null && guiApiAnimationTimer3.animationTimer.getOutput() > 0.0F) {
                              processFloat5(
                                 amountF15 + amountF7 / 2.0F + amountF4,
                                 amountF16 + amountF5 / 2.0F + amountF4,
                                 GuiApiAltsUtil.altAccountManager.animationTimer.getOutput() + 1.0F
                              );
                              String str9 = guiApiAnimationTimer3.altAccountModeHelper.nameText + " " + guiApiAnimationTimer3.altAccountModeType.nameText + " Ban";
                              float amountF18 = amountF15 + amountF4 + amountF7 - 12.0F - 4.0F - value7 * 18 + 18.0F + 6.0F;
                              float amountF19 = amountF16 + amountF5 - 12.0F - value6 * 18;
                              if (guiApiAnimationTimer3.lastTimeMs > 0L) {
                                 String str10 = "Ends in " + GuiApiHourUtil.resolveString2(guiApiAnimationTimer3.lastTimeMs);
                                 processFloat6(amountF18, amountF19, 2.0F, 23.0F, this.transformIndex(-16731837, guiApiAnimationTimer3.animationTimer.getOutput()));
                                 processFloat6(
                                    amountF18 + 2.0F,
                                    amountF19,
                                    Math.max(FontManager.customFontRenderer36.resolveIndex4(str9), FontManager.customFontRenderer36.resolveIndex4(str10))
                                       + 4,
                                    23.0F,
                                    this.transformIndex(-13750738, guiApiAnimationTimer3.animationTimer.getOutput())
                                 );
                                 FontManager.customFontRenderer36
                                    .resolveIndex(str9, amountF18 + 4.0F, amountF19 + 3.0F, this.transformIndex(-1, guiApiAnimationTimer3.animationTimer.getOutput()));
                                 GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                                 FontManager.customFontRenderer36
                                    .resolveIndex(str10, amountF18 + 4.0F, amountF19 + 14.0F, this.transformIndex(-1, guiApiAnimationTimer3.animationTimer.getOutput()));
                              } else {
                                 processFloat6(amountF18, amountF19, 2.0F, 12.0F, this.transformIndex(-16731837, guiApiAnimationTimer3.animationTimer.getOutput()));
                                 processFloat6(
                                    amountF18 + 2.0F,
                                    amountF19,
                                    FontManager.customFontRenderer36.resolveIndex4(str9) + 4,
                                    12.0F,
                                    this.transformIndex(-13750738, guiApiAnimationTimer3.animationTimer.getOutput())
                                 );
                                 FontManager.customFontRenderer36
                                    .resolveIndex(str9, amountF18 + 4.0F, amountF19 + 3.0F, this.transformIndex(-1, guiApiAnimationTimer3.animationTimer.getOutput()));
                              }
                           }

                           value6++;
                           value6 = 0;
                           value7++;
                        }
                     }

                     GlStateManager.popMatrix();
                  }

                  value3++;
               }

               for (AltAccountManager altAccountManager9 : GuiApiAltsUtil.entries) {
                  float amountF20 = amountF + 4.0F + 2.0F;
                  float amountF21 = amountF2 + 4.0F + value3 * (amountF4 * 2.0F + amountF5 + amountF6);
                  if (amountF21 > -40.0F && amountF21 < scaledRes10.getScaledHeight() - 60) {
                     String str11 = altAccountManager9.username == null ? "" : altAccountManager9.username;
                     boolean condition6 = altAccountManager9.username != null && !altAccountManager9.username.isEmpty();
                     GlStateManager.pushMatrix();
                     if (altAccountManager9.animationTimer.getOutput() > 0.0F) {
                        processFloat4(amountF20 + amountF7 / 2.0F + amountF4, amountF21 + amountF5 / 2.0F + amountF4, altAccountManager9.animationTimer.getOutput() + 1.0F);
                     }

                     processFloat6(amountF20, amountF21, amountF7 + amountF4 * 2.0F, amountF5 + amountF4 * 2.0F, this.transformIndex(-13750738, amountF3));
                     processFloat6(amountF20 - 2.0F, amountF21, 2.0F, amountF5 + amountF4 * 2.0F, this.transformIndex(-16731837, amountF3));
                     String str12 = altAccountManager9.hasAltening
                        ? (altAccountManager9.alteningExpiration > 0L ? "Expires in " + GuiApiHourUtil.resolveString2(altAccountManager9.alteningExpiration) : "")
                        : altAccountManager9.password.replaceAll(".", "*");
                     if (condition6) {
                        FontManager.customFontRenderer34.resolveIndex6(str11, amountF20 + amountF4 + amountF8, amountF21 - 1.5F + amountF4, this.transformIndex(-1, amountF3));
                        FontManager.customFontRenderer34
                           .resolveIndex6(
                              altAccountManager9.hasAltening ? altAccountManager9.email.replaceAll("-[\\d\\w]{5}", "-*****") : altAccountManager9.email,
                              amountF20 + amountF4 + amountF8 + FontManager.customFontRenderer34.resolveIndex4(str11) + 4.0F,
                              amountF21 - 1.5F + amountF4,
                              this.transformIndex(-1862270977, amountF3)
                           );
                     } else {
                        FontManager.customFontRenderer34
                           .resolveIndex6(
                              altAccountManager9.hasAltening ? altAccountManager9.email.replaceAll("-[\\d\\w]{5}", "-*****") : altAccountManager9.email,
                              amountF20 + amountF4 + amountF8,
                              amountF21 - 1.5F + amountF4,
                              this.transformIndex(-1, amountF3)
                           );
                     }

                     (altAccountManager9.hasAltening ? FontManager.customFontRenderer12 : FontManager.customFontRenderer27)
                        .resolveIndex6(str12, amountF20 + amountF4 + amountF8, amountF21 + 8.5F + amountF4, this.transformIndex(-1, amountF3));
                     if (altAccountManager9.hasAltening) {
                        boolean condition7;
                        boolean condition8;
                        boolean condition9;
                        boolean condition10;
                        StringBuilder builder17;
                        String str13;
                        label501: {
                           condition7 = altAccountManager9.hypixelLevel > 0;
                           condition8 = altAccountManager9.hypixelRank != null;
                           condition9 = altAccountManager9.mineplexLevel > 0;
                           condition10 = altAccountManager9.mineplexRank != null;
                           StringBuilder builder18;
                           StringBuilder builder19 = builder18 = null;
                           if (!condition7) {
                              StringBuilder builder20 = builder18;
                              StringBuilder builder21 = builder19;
                              if (!condition8) {
                                 builder2 = builder21;
                                 builder17 = builder20;
                                 str13 = "";
                                 break label501;
                              }

                              builder2 = builder21;
                              builder17 = builder20;
                           } else {
                              builder2 = builder19;
                              builder17 = builder18;
                           }

                           str13 = "Hypixel";
                        }

                        builder2 = new StringBuilder(String.valueOf(str13));
                        StringBuilder builder22 = builder2;
                        StringBuilder builder23;
                        String str14;
                        if (condition8) {
                           builder23 = builder22;
                           str14 = " " + altAccountManager9.hypixelRank;
                        } else {
                           builder23 = builder22;
                           str14 = "";
                        }

                        StringBuilder builder24 = builder23.append(str14);
                        String str15;
                        if (condition7) {
                           builder23 = builder24;
                           str15 = " Level " + altAccountManager9.hypixelLevel;
                        } else {
                           builder23 = builder24;
                           str15 = "";
                        }

                        String toString3;
                        label494: {
                           toString3 = builder23.append(str15).toString();
                           StringBuilder builder25;
                           StringBuilder builder26 = builder25 = null;
                           if (!condition9) {
                              StringBuilder builder27 = builder25;
                              StringBuilder builder28 = builder26;
                              if (!condition10) {
                                 builder23 = builder28;
                                 builder17 = builder27;
                                 str13 = "";
                                 break label494;
                              }

                              builder23 = builder28;
                              builder17 = builder27;
                           } else {
                              builder23 = builder26;
                              builder17 = builder25;
                           }

                           str13 = "Mineplex";
                        }

                        builder23 = new StringBuilder(String.valueOf(str13));
                        StringBuilder builder29 = builder23;
                        String str16;
                        if (condition10) {
                           builder23 = builder29;
                           str16 = " " + altAccountManager9.mineplexRank;
                        } else {
                           builder23 = builder29;
                           str16 = "";
                        }

                        StringBuilder builder30 = builder23.append(str16);
                        String str17;
                        if (condition9) {
                           builder23 = builder30;
                           str17 = " Level " + altAccountManager9.mineplexLevel;
                        } else {
                           builder23 = builder30;
                           str17 = "";
                        }

                        String toString4 = builder23.append(str17).toString();
                        String str18 = !toString3.isEmpty() && !toString4.isEmpty()
                           ? toString3 + " - " + toString4
                           : (toString3.isEmpty() && !toString4.isEmpty() ? toString4 : (!toString3.isEmpty() && toString4.isEmpty() ? toString3 : ""));
                        FontManager.customFontRenderer12.resolveIndex6(str18, amountF20 + amountF4 + amountF8, amountF21 + 8.5F + 8.5F + amountF4, this.transformIndex(-1, amountF3));
                     }

                     if (str11 != null) {
                        ThreadDownloadImageData threadDownloadImageData3 = AbstractClientPlayer.computeThreadDownloadImageDataFromResourceLocation(
                           AbstractClientPlayer.getLocationSkin(str11 == null ? "Steve" : str11),
                           altAccountManager9.uuid == null ? "" : altAccountManager9.uuid
                        );
                        if (altAccountManager9.count < 5) {
                           try {
                              threadDownloadImageData3.loadTexture(this.mc.getResourceManager());
                           } catch (Exception ex5) {
                              ex5.printStackTrace();
                           }

                           altAccountManager9.count++;
                        }

                        altAccountManager9.active = threadDownloadImageData3.imageFound == null ? false : threadDownloadImageData3.imageFound;
                     }

                     this.mc.getTextureManager().bindTexture(AbstractClientPlayer.getLocationSkin(str11 == null ? "Steve" : str11));
                     GlStateManager.disableAlpha();
                     GlStateManager.enableBlend();
                     GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF3));
                     if (altAccountManager9.animationTimer.currentValue > 0.0F) {
                        if (altAccountManager9.active) {
                           this.renderOverlay2();
                        } else {
                           this.renderOverlay();
                        }
                     }

                     if (altAccountManager9.active) {
                        if (altAccountManager9.animationTimer.currentValue > 0.0F) {
                           Gui.processDouble10(
                              amountF20 + amountF4,
                              amountF21 + amountF4,
                              0.20000000298023224,
                              0.20000000298023224,
                              23.600000381469727,
                              23.600000381469727,
                              38.0,
                              38.0
                           );
                        } else {
                           Gui.processDouble10(amountF20 + amountF4, amountF21 + amountF4, 0.0, 0.0, 24.0, 24.0, 38.0, 38.0);
                        }
                     } else if (altAccountManager9.animationTimer.currentValue > 0.0F) {
                        Gui.processDouble10(
                           amountF20 + amountF4, amountF21 + amountF4, 24.200000762939453, 24.200000762939453, 23.600000381469727, 23.600000381469727, 192.0, 192.0
                        );
                     } else {
                        Gui.processDouble10(amountF20 + amountF4, amountF21 + amountF4, 24.0, 24.0, 24.0, 24.0, 192.0, 192.0);
                     }

                     if (altAccountManager9.lastLogin == 0L) {
                        GlStateManager.enableBlend();
                        KillAuraChestESP.renderDistance5(
                           amountF20 + amountF4 + 24.0F, amountF21 + amountF4, 1.5F, this.transformIndex(-16731837, amountF3), this.transformIndex(-16731837, amountF3)
                        );
                        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                     }

                     int session3 = altAccountManager9.session2;
                     if (session3 != -1 && (GuiApiAltsUtil.altAccountManager == altAccountManager9 || session3 != 2)) {
                        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/status-sheet.png"));
                        GlStateManager.pushMatrix();
                        if (session3 == 0) {
                           GlStateManager.translate(amountF20 + amountF7 + amountF4 * 2.0F - 10.0F - 4.0F + 5.0F, amountF21 + amountF4 + 5.0F, 0.0F);
                           GlStateManager.rotate((float)(System.currentTimeMillis() / 2L % 360L), 0.0F, 0.0F, 1.0F);
                           GlStateManager.translate(-(amountF20 + amountF7 + amountF4 * 2.0F - 10.0F - 4.0F + 5.0F), -(amountF21 + amountF4 + 5.0F), 0.0F);
                        }

                        this.renderOverlay2();
                        if (altAccountManager9.animationTimer.currentValue > 0.0F) {
                           Gui.processDouble10(
                              amountF20 + amountF7 + amountF4 * 2.0F - 10.0F - 4.0F,
                              amountF21 + amountF4,
                              session3 * 10 + 0.2F,
                              0.20000000298023224,
                              9.600000381469727,
                              9.600000381469727,
                              30.0,
                              10.0
                           );
                        } else {
                           Gui.processDouble10(
                              amountF20 + amountF7 + amountF4 * 2.0F - 10.0F - 4.0F,
                              amountF21 + amountF4,
                              session3 * 10,
                              0.0,
                              10.0,
                              10.0,
                              30.0,
                              10.0
                           );
                        }

                        GlStateManager.popMatrix();
                     }

                     if (altAccountManager9.lastLogin > 0L) {
                        FontManager.customFontRenderer12
                           .resolveIndex6(
                              "Last login " + GuiApiHourUtil.resolveString3(altAccountManager9.lastLogin),
                              amountF20 + amountF4,
                              amountF21 + amountF5 - FontManager.customFontRenderer12.getHeight() - 2.0F + amountF4,
                              this.transformIndex(-1, amountF3)
                           );
                     } else {
                        FontManager.customFontRenderer12
                           .resolveIndex6(
                              "Added " + GuiApiHourUtil.resolveString3(altAccountManager9.added),
                              amountF20 + amountF4,
                              amountF21 + amountF5 - FontManager.customFontRenderer12.getHeight() - 2.0F + amountF4,
                              this.transformIndex(-1, amountF3)
                           );
                     }

                     if (altAccountManager9.altAccountHelper != null) {
                        int value8 = 0;
                        int value9 = 0;

                        for (GuiApiAnimationTimer guiApiAnimationTimer4 : altAccountManager9.altAccountHelper.entries) {
                           float amountF22 = Math.round((1.0F - amountF3) * 100.0F) / 100.0F + altAccountManager9.animationTimer.currentValue;
                           this.renderAltAccountModeHelper(
                              guiApiAnimationTimer4.altAccountModeHelper,
                              amountF20 + amountF4 + amountF7 - 12.0F - 4.0F - value9 * 18,
                              amountF21 + amountF5 - 12.0F - value8 * 18,
                              amountF3,
                              Math.round((1.0F - amountF3) * 100.0F) / 100.0F + amountF22
                           );
                           if (guiApiAnimationTimer4.lastTimeMs > 0L) {
                              this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/clock.png"));
                              GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF3));
                              if (amountF22 > 0.0F) {
                                 this.renderOverlay2();
                                 processDouble10(
                                    amountF20 + amountF4 + amountF7 - 12.0F - 4.0F - value9 * 18 + 11.0F,
                                    amountF21 + amountF5 - 15.0F - value8 * 18,
                                    0.0,
                                    0.0,
                                    7.0,
                                    6.989999771118164,
                                    7.0,
                                    7.0
                                 );
                              } else {
                                 processDouble10(
                                    amountF20 + amountF4 + amountF7 - 12.0F - 4.0F - value9 * 18 + 11.0F,
                                    amountF21 + amountF5 - 15.0F - value8 * 18,
                                    0.0,
                                    0.0,
                                    7.0,
                                    7.0,
                                    7.0,
                                    7.0
                                 );
                              }
                           }

                           value8++;
                           value8 = 0;
                           value9++;
                        }

                        value8 = 0;
                        value9 = 0;

                        for (GuiApiAnimationTimer guiApiAnimationTimer5 : altAccountManager9.altAccountHelper.entries) {
                           if (guiApiAnimationTimer5.altAccountModeType != null && guiApiAnimationTimer5.animationTimer.getOutput() > 0.0F) {
                              processFloat5(
                                 amountF20 + amountF7 / 2.0F + amountF4, amountF21 + amountF5 / 2.0F + amountF4, altAccountManager9.animationTimer.getOutput() + 1.0F
                              );
                              String str19 = guiApiAnimationTimer5.altAccountModeHelper.nameText + " " + guiApiAnimationTimer5.altAccountModeType.nameText + " Ban";
                              float amountF23 = amountF20 + amountF4 + amountF7 - 12.0F - 4.0F - value9 * 18 + 18.0F + 6.0F;
                              float amountF24 = amountF21 + amountF5 - 12.0F - value8 * 18;
                              if (guiApiAnimationTimer5.lastTimeMs > 0L) {
                                 String str20 = "Ends in " + GuiApiHourUtil.resolveString2(guiApiAnimationTimer5.lastTimeMs);
                                 processFloat6(amountF23, amountF24, 2.0F, 23.0F, this.transformIndex(-16731837, guiApiAnimationTimer5.animationTimer.getOutput()));
                                 processFloat6(
                                    amountF23 + 2.0F,
                                    amountF24,
                                    Math.max(FontManager.customFontRenderer36.resolveIndex4(str19), FontManager.customFontRenderer36.resolveIndex4(str20))
                                       + 4,
                                    23.0F,
                                    this.transformIndex(-13750738, guiApiAnimationTimer5.animationTimer.getOutput())
                                 );
                                 FontManager.customFontRenderer36
                                    .resolveIndex(str19, amountF23 + 4.0F, amountF24 + 3.0F, this.transformIndex(-1, guiApiAnimationTimer5.animationTimer.getOutput()));
                                 GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                                 FontManager.customFontRenderer36
                                    .resolveIndex(str20, amountF23 + 4.0F, amountF24 + 14.0F, this.transformIndex(-1, guiApiAnimationTimer5.animationTimer.getOutput()));
                              } else {
                                 processFloat6(amountF23, amountF24, 2.0F, 12.0F, this.transformIndex(-16731837, guiApiAnimationTimer5.animationTimer.getOutput()));
                                 processFloat6(
                                    amountF23 + 2.0F,
                                    amountF24,
                                    FontManager.customFontRenderer36.resolveIndex4(str19) + 4,
                                    12.0F,
                                    this.transformIndex(-13750738, guiApiAnimationTimer5.animationTimer.getOutput())
                                 );
                                 FontManager.customFontRenderer36
                                    .resolveIndex(str19, amountF23 + 4.0F, amountF24 + 3.0F, this.transformIndex(-1, guiApiAnimationTimer5.animationTimer.getOutput()));
                              }
                           }

                           value8++;
                           value8 = 0;
                           value9++;
                        }
                     }

                     GlStateManager.popMatrix();
                  }

                  value3++;
               }

               HudRendererMinecraftUtil.renderOverlay2();
               return;

            
         } else {
            target = iter.next();
         }

         AltAccountManager altAccountManager10 = (AltAccountManager)target;
         float amountF25 = amountF + 4.0F + 2.0F;
         float amountF26 = amountF2 + 4.0F + value3 * (amountF4 * 2.0F + amountF5 + amountF6);
         float amountF27;
         int value10 = (amountF27 = amountF26 - 0.0F) == 0.0F ? 0 : (amountF27 < 0.0F ? -1 : 1);
         int value11;
         if (value10 > 0 && amountF26 < scaledRes10.getScaledHeight() - 60) {
               if (value4 == -1) {
                  value4 = value3 + 1;
               }

               value5 = value3 + 1;
            }

            float amountF28;
            value11 = (amountF28 = amountF26 - -40.0F) == 0.0F ? 0 : (amountF28 < 0.0F ? -1 : 1);

         int value12 = value11;
         if (value12 > 0) {
               float amountF29;
               int value13 = (amountF29 = amountF26 - (scaledRes10.getScaledHeight() - 60)) == 0.0F ? 0 : (amountF29 < 0.0F ? -1 : 1);
               if (entityArr == null) {
                  if (value13 < 0) {
                     GlStateManager.enableBlend();
                     GlStateManager.disableAlpha();
                     GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF3));
                     this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/shadow.png"));
                     GlStateManager.pushMatrix();
                     if (altAccountManager10.animationTimer.getOutput() > 0.0F) {
                        processFloat4(amountF25 + amountF7 / 2.0F + amountF4, amountF26 + amountF5 / 2.0F + amountF4, altAccountManager10.animationTimer.getOutput() + 1.0F);
                     }

                     Gui.processDouble10(amountF25 - 46.5F, amountF26 - 36.0F, 0.0, 0.0, 339.0, 132.0, 339.0, 132.0);
                     GlStateManager.popMatrix();
                     value3++;
                  } else {
                     value3++;
                  }
               } else {
                  if (value13 > 0) {
                     processFloat4(amountF25 + amountF7 / 2.0F + amountF4, amountF26 + amountF5 / 2.0F + amountF4, altAccountManager10.animationTimer.getOutput() + 1.0F);
                  }

                  Gui.processDouble10(amountF25 - 46.5F, amountF26 - 36.0F, 0.0, 0.0, 339.0, 132.0, 339.0, 132.0);
                  GlStateManager.popMatrix();
                  value3++;
               }
            } else {
               value3++;
            }
      }
   }

   public void renderIndex4(int value, int value2, float amountF, float amountF2, float amountF3) {
      
      
      
      
      
      
      
      
      
      
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/alteningShadow.png"));
      GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF));
      GlStateManager.enableBlend();
      Gui.processDouble10(amountF2 - 28.5F, amountF3 - 26.5F, 0.0, 0.0, 155.0, 128.0, 155.0, 128.0);
      processFloat6(amountF2, amountF3, 100.0F, 30.0F, this.transformIndex(-13750738, amountF));
      processFloat6(amountF2, amountF3 + 30.0F, 100.0F, 45.0F, this.transformIndex(-12632257, amountF));
      processFloat6(amountF2 - 2.0F, amountF3, 2.0F, 75.0F, this.transformIndex(-16731837, amountF));
      if (!GuiApiPassUtil.isActive4()) {
         this.customGuiTextField3.handleAngle(amountF2 + 1.0F + 5.0F, amountF3 + 17.0F + 20.5F, 88.0F, 16.0F);
         this.customGuiTextField3.handleIndex2(value, value2, this.transformAngle(amountF));
         processFloat6(
            amountF2 + 100.0F - 32.5F - 5.0F,
            amountF3 + 57.5F,
            32.5F,
            12.5F,
            this.transformIndex(
               checkFloat2(amountF2 + 100.0F - 32.5F - 5.0F, amountF3 + 57.5F, 32.5F, 12.5F, value, value2) ? (this.hasGuiSlideAnimationTimer ? -16719275 : -16725428) : -16731837, amountF
            )
         );
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (GuiApiPassUtil.isActive2()) {
            FontManager.customFontRenderer36
               .resolveIndex2(
                  "LOGIN",
                  (double)(amountF2 + 100.0F - 32.5F - 5.0F - 0.5F + FontManager.customFontRenderer36.resolveIndex4("LOGIN") / 2.0F - 10.5F),
                  amountF3 + 57.5F + 1.0F + FontManager.customFontRenderer36.getHeight() / 2.0F - 1.0F,
                  this.transformIndex(-1, amountF)
               );
         } else if (GuiApiPassUtil.isActive()) {
            float amountF4 = amountF2 + 100.0F - 32.5F - 5.0F + 16.25F - 5.0F;
            float amountF5 = amountF3 + 57.5F + 1.0F;
            this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/status-sheet.png"));
            GlStateManager.pushMatrix();
            GlStateManager.translate(amountF4 + 5.0F, amountF5 + 5.0F, 0.0F);
            GlStateManager.rotate((float)(System.currentTimeMillis() / 2L % 360L), 0.0F, 0.0F, 1.0F);
            GlStateManager.translate(-(amountF4 + 5.0F), -(amountF5 + 5.0F), 0.0F);
            this.renderOverlay2();
            GlStateManager.enableBlend();
            GlStateManager.color(1.0F, 1.0F, 1.0F, amountF);
            Gui.processDouble10(amountF4, amountF5, 0.0, 0.0, 10.0, 10.0, 30.0, 10.0);
            GlStateManager.popMatrix();
         }
      } else {
         FontManager.customFontRenderer34
            .resolveIndex2(
               GuiApiAltsUtil.guiApiDataHelper.getUsername(), (double)(amountF2 + 1.0F + 5.0F), amountF3 + 17.0F + 20.5F, this.transformIndex(-1, amountF)
            );
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         FontManager.customFontRenderer34
            .resolveIndex2(
               (GuiApiAltsUtil.guiApiDataHelper.getPremiumName() == null ? "FREE" : GuiApiAltsUtil.guiApiDataHelper.getPremiumName().toUpperCase())
                  + " / "
                  + GuiApiAltsUtil.guiApiDataHelper.getExpires(),
               (double)(amountF2 + 1.0F + 5.0F),
               amountF3 + 17.0F + 20.5F + 9.0F,
               this.transformIndex(-1, amountF)
            );
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         FontManager.customFontRenderer34
            .resolveAngle5(
               "Add",
               amountF2 + 100.0F - 32.5F - 41.5F - 11.5F,
               amountF3 + 57.5F + 1.0F + FontManager.customFontRenderer34.getHeight() / 2.0F,
               this.transformIndex(-1, amountF)
            );
         if (GuiApiAltsUtil.hasAddGenerated) {
            processFloat6(
               amountF2 + 100.0F - 32.5F - 41.5F,
               amountF3 + 57.5F,
               12.5F,
               12.5F,
               this.transformIndex(
                  checkFloat2(amountF2 + 100.0F - 32.5F - 41.5F, amountF3 + 57.5F, 12.5F, 12.5F, value, value2) ? (this.hasGuiSlideAnimationTimer ? -16719275 : -16725428) : -16731837,
                  amountF
               )
            );
            this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/check.png"));
            GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF));
            GlStateManager.enableBlend();
            Gui.processDouble10(amountF2 + 100.0F - 32.5F - 41.0F, amountF3 + 60.0F - 0.5F, 0.0, 0.0, 11.0, 8.0, 11.0, 8.0);
         } else {
            processFloat6(
               amountF2 + 100.0F - 32.5F - 41.5F,
               amountF3 + 57.5F,
               1.5F,
               12.5F,
               this.transformIndex(
                  checkFloat2(amountF2 + 100.0F - 32.5F - 41.5F, amountF3 + 57.5F, 12.5F, 12.5F, value, value2) ? (this.hasGuiSlideAnimationTimer ? -16719275 : -16725428) : -16731837,
                  amountF
               )
            );
            processFloat6(
               amountF2 + 100.0F - 32.5F - 41.5F + 11.0F,
               amountF3 + 57.5F,
               1.5F,
               12.5F,
               this.transformIndex(
                  checkFloat2(amountF2 + 100.0F - 32.5F - 41.5F, amountF3 + 57.5F, 12.5F, 12.5F, value, value2) ? (this.hasGuiSlideAnimationTimer ? -16719275 : -16725428) : -16731837,
                  amountF
               )
            );
            processFloat6(
               amountF2 + 100.0F - 32.5F - 41.5F,
               amountF3 + 57.5F,
               12.5F,
               1.5F,
               this.transformIndex(
                  checkFloat2(amountF2 + 100.0F - 32.5F - 41.5F, amountF3 + 57.5F, 12.5F, 12.5F, value, value2) ? (this.hasGuiSlideAnimationTimer ? -16719275 : -16725428) : -16731837,
                  amountF
               )
            );
            processFloat6(
               amountF2 + 100.0F - 32.5F - 41.5F,
               amountF3 + 57.5F + 11.0F,
               12.5F,
               1.5F,
               this.transformIndex(
                  checkFloat2(amountF2 + 100.0F - 32.5F - 41.5F, amountF3 + 57.5F, 12.5F, 12.5F, value, value2) ? (this.hasGuiSlideAnimationTimer ? -16719275 : -16725428) : -16731837,
                  amountF
               )
            );
         }

         processFloat6(
            amountF2 + 100.0F - 32.5F - 5.0F - 20.0F,
            amountF3 + 57.5F,
            52.5F,
            12.5F,
            this.transformIndex(
               checkFloat2(amountF2 + 100.0F - 32.5F - 5.0F - 20.0F, amountF3 + 57.5F, 52.5F, 12.5F, value, value2) ? (this.hasGuiSlideAnimationTimer ? -16719275 : -16725428) : -16731837,
               amountF
            )
         );
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (GuiApiPassUtil.isActive3()) {
            FontManager.customFontRenderer36
               .resolveAngle5(
                  "GENERATE",
                  amountF2 + 100.0F - 32.5F - 5.0F - 0.5F + 6.5F,
                  amountF3 + 57.5F + 1.0F + FontManager.customFontRenderer36.getHeight() / 2.0F - 1.0F,
                  this.transformIndex(-1, amountF)
               );
         } else if (GuiApiPassUtil.isActive5()) {
            float amountF6 = amountF2 + 100.0F - 32.5F - 5.0F + 6.25F - 5.0F;
            float amountF7 = amountF3 + 57.5F + 1.0F;
            this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/status-sheet.png"));
            GlStateManager.pushMatrix();
            GlStateManager.translate(amountF6 + 5.0F, amountF7 + 5.0F, 0.0F);
            GlStateManager.rotate((float)(System.currentTimeMillis() / 2L % 360L), 0.0F, 0.0F, 1.0F);
            GlStateManager.translate(-(amountF6 + 5.0F), -(amountF7 + 5.0F), 0.0F);
            this.renderOverlay2();
            GlStateManager.enableBlend();
            GlStateManager.color(1.0F, 1.0F, 1.0F, amountF);
            Gui.processDouble10(amountF6, amountF7, 0.0, 0.0, 10.0, 10.0, 30.0, 10.0);
            GlStateManager.popMatrix();
         }

         processFloat6(
            amountF2 + 160.0F - 32.5F - 41.5F + 3.0F,
            amountF3 + 31.0F,
            10.0F,
            10.0F,
            this.transformIndex(checkFloat2(amountF2 + 160.0F - 32.5F - 41.5F + 3.0F, amountF3 + 31.0F, 10.0F, 10.0F, value, value2) ? -16725428 : -16731837, amountF)
         );
         this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/logout.png"));
         GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF));
         GlStateManager.enableBlend();
         Gui.processDouble10(amountF2 + 160.0F - 32.5F - 37.0F, amountF3 + 32.5F, 0.0, 0.0, 7.5, 7.0, 7.5, 7.0);
      }

      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/alteningXzeroday.png"));
      GlStateManager.color(1.0F, 1.0F, 1.0F, this.transformAngle(amountF));
      GlStateManager.enableBlend();
      Gui.processDouble10(amountF2 + 5.0F, amountF3 + 4.0F, 0.0, 0.0, 90.0, 22.5, 90.0, 22.5);
   }

   public void updateString2(String str) {
      
      this.hasGuiSlideAnimationTimer = false;
      if (!str.isEmpty() && str.contains("api-")) {
         (GuiApiPassUtil.threadRef = new Thread((() -> GuiApi.updateString3(str)))).start();
      }
   }

   public GuiApi(GuiScreen guiScreen2) {
      super();
      
      
      this.animationTimer4 = new AnimationTimer();
      this.animationTimer2 = new AnimationTimer();
      this.animationTimer3 = new AnimationTimer();
      this.animationTimer = new AnimationTimer();
      this.entries = new ArrayList<>();
      this.hasCustomGuiTextField2 = true;
      this.expanded = true;
      this.guiScreen = guiScreen2;
      if (GuiApiAltsUtil.guiApiDataHelper == null && GuiApiAltsUtil.alteningToken != null && !GuiApiAltsUtil.alteningToken.isEmpty()) {
         this.updateString2(GuiApiAltsUtil.alteningToken);
      }
   }

   private static final int resolveIndex(Object target) {
      return ((AltAccountManager)target).altAccountHelper == null ? 0 : ((AltAccountManager)target).altAccountHelper.entries.size();
   }

   private static final void handleChar(char charCode, int value, CustomGuiTextField customGuiTextField11) {
      
      if (customGuiTextField11.getVisible()) {
         customGuiTextField11.textboxKeyTyped(charCode, value);
      }
   }

   public void renderOverlay2() {
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
   }

   public void updateState() {
      
      
      this.expanded2 = false;

      for (AltAccountManager altAccountManager11 : this.empty) {
         altAccountManager11.added = Instant.now().getEpochSecond();
      }

      for (AltAccountManager altAccountManager12 : this.empty) {
         GuiApiAltsUtil.updateAltAccountManager(altAccountManager12);
      }

      GuiZeroCustomUtil.handleString2(
         "Alt Manager",
         "Imported " + this.empty.size() + " alt" + (this.empty.size() == 1 ? "" : "s"),
         GuiZeroModeType.CLIPBOARD,
         this.getClass()
      );
      this.empty = null;
      GuiApiAltsUtil.updateState();
   }

   @Override
   public void processFloat(float amountF) {
      
      if (this.guiScreen != null) {
         this.guiScreen.processFloat(amountF);
      }

      if (this.hasScaledHeight3 && this.animationTimer4.getOutput() < 0.05) {
         this.mc.currentScreen = this.guiScreen;
      }

      GuiZeroCustomUtil.updateGuiScreen(this);
      this.animationTimer4.interpolate(this.hasScaledHeight3 ? 0 : 1, 2.0F);
      this.guiSlideAnimationTimer.updateState2();
      this.entries.forEach((java.util.function.Consumer<intent.zeroday.ui.widget.CustomGuiTextField>) GuiApi::updateCustomGuiTextField);
      this.animationTimer3.interpolate(this.hasGuiSlideAnimationTimer2 ? 2 : 0, 2.0F);
      this.animationTimer.interpolate(!this.hasGuiSlideAnimationTimer2 && !this.hasScaledHeight ? 0 : 2, 1.5F);
      float amountF2 = 2.0F;
      float amountF3 = 22.0F;
      this.handleIndex2(this.offsetPx, this.offsetPx2, amountF2, amountF3 - this.guiSlideAnimationTimer.getAngle());
      this.animationTimer2.interpolate(GuiApiAltsUtil.guiApiModeType.ordinal(), 2.0F);
      switch (getIndexArray()[GuiApiAltsUtil.guiApiModeType.ordinal()]) {
         case 1:
            GuiApiAltsUtil.entries.sort(Comparator.<AltAccountManager>comparingLong((java.util.function.ToLongFunction<java.lang.Object>) GuiApi::resolveTime).reversed());
            break;
         case 2:
            GuiApiAltsUtil.entries.sort(Comparator.comparing((java.util.function.Function<intent.zeroday.alt.AltAccountManager, java.lang.String>) GuiApi::resolveString));
            break;
         case 3:
            GuiApiAltsUtil.entries.sort(Comparator.comparing((java.util.function.Function<intent.zeroday.alt.AltAccountManager, java.lang.String>) GuiApi::resolveString2));
            break;
         case 4:
            GuiApiAltsUtil.entries.sort(Comparator.<AltAccountManager>comparingInt((java.util.function.ToIntFunction<java.lang.Object>) GuiApi::resolveIndex).reversed());
            break;
         case 5:
            GuiApiAltsUtil.entries.sort(Comparator.<AltAccountManager>comparingLong((java.util.function.ToLongFunction<java.lang.Object>) GuiApi::resolveTime2).reversed());
      }
   }

   public void renderIndex5(int value, int value2) {
      
      
      
      
      
      
      this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/dialog.png"));
      Gui.processDouble10(
         this.offsetPx4 - 6, this.offsetPx3 - 20, 0.0, 0.0, 87.0, 60.0, 87.0, 60.0
      );

      for (int idx = 0; idx < 4; idx++) {
         if (checkFloat2(this.offsetPx4 + 7.5F, this.offsetPx3 - 10 + 10 * idx, 65.0F, 10.0F, value, value2)) {
            Gui.processFloat6(this.offsetPx4 + 7.5F, this.offsetPx3 - 10 + 10 * idx, 65.0F, 10.0F, -16731837);
         }
      }

      FontManager.customFontRenderer36.resolveIndex2("Delete Alt", (double)(this.offsetPx4 + 7.5F + 2.5F), (float)(this.offsetPx3 - 10 + 2), -1);
      FontManager.customFontRenderer36
         .resolveIndex2(
            "Save Alt",
            (double)(this.offsetPx4 + 7.5F + 2.5F),
            (float)(this.offsetPx3 - 10 + 2 + 10),
            GuiApiAltsUtil.resolveAltAccountManager(this.altAccountManager2.email) == null ? -1 : -1862270977
         );
      FontManager.customFontRenderer36.resolveIndex2("Reset Bans", (double)(this.offsetPx4 + 7.5F + 2.5F), (float)(this.offsetPx3 - 10 + 2 + 20), -1);
      FontManager.customFontRenderer36.resolveIndex2("New Session", (double)(this.offsetPx4 + 7.5F + 2.5F), (float)(this.offsetPx3 - 10 + 2 + 30), -1);
   }

   private static final void updateString3(String str) {
      
      GuiApiAuthAccount guiApiAuthAccount = new GuiApiAuthAccount(new GuiApiHelper(str));
      guiApiAuthAccount.syncStorage();
      if (guiApiAuthAccount.getGuiApiDataHelper() != null) {
         GuiApiAltsUtil.guiApiDataHelper = guiApiAuthAccount.getGuiApiDataHelper();
         GuiApiAltsUtil.alteningToken = str;
         GuiApiAltsUtil.updateState();
      }
   }
}
