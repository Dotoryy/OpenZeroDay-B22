package intent.zeroday.ui.clickgui;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.render.XTurtle;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.EntityRendererExt;
import intent.zeroday.ui.component.GuiClickHelper;
import intent.zeroday.ui.component.GuiClickRoundCGF;
import intent.zeroday.ui.component.GuiClickAnimationTimer;
import intent.zeroday.util.GuiFalseZeroDevelop;
import intent.zeroday.ui.component.GuiClickRoundHelper;
import intent.zeroday.util.CategoryHelper;
import intent.zeroday.ui.component.GuiClickHelperUtil;
import intent.zeroday.ui.component.GuiClickHelperEntry;
import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;

public final class GuiClickGui extends GuiScreen {
   public static Module module;
   public static int dWheel;
   public static ArrayList<GuiClickAnimationTimer> entries;
   public transient boolean scrollableField;
   public static GuiButton guiButton;
   public static GuiTextField guiTextField;
   public transient int id;
   public static List<CategoryHelper> entries2 = new ArrayList<>();
   transient int offsetPx;
   public static int offsetPx2 = -10110371;
   public transient GuiClickRoundCGF guiClickRoundCGF;
   public transient GuiClickHelperEntry guiClickHelperEntry;
   transient int offsetPx3;
   public static GuiButton guiButton2;

   public GuiClickGui() {
      super();
      
      this.offsetPx = 5;
      this.offsetPx3 = 5;
      this.id = 5;
      this.guiClickHelperEntry = new GuiClickHelperEntry();
      entries = new ArrayList<>();

      for (String str : ZeroDayClient.entries3) {
         String[] textArr = str.split(":");
         String str2 = textArr[0];
         int value = Integer.valueOf(textArr[1]);
         int value2 = Integer.valueOf(textArr[2]);
         String str3 = textArr[3];
         if (str2.contains("SCROLLABLE")) {
            this.scrollableField = value == 1;
         }
      }

      for (Category category2 : Category.values()) {
         this.offsetPx = 100;
         this.offsetPx3 += 20;
         GuiClickRoundHelper guiClickRoundHelper = new GuiClickRoundHelper(category2);
         if (ZeroDayClient.entries3.isEmpty()) {
            guiClickRoundHelper.setOffsetPx8(this.offsetPx);
            guiClickRoundHelper.setOffsetPx9(this.offsetPx3);
         } else {
            for (String str4 : ZeroDayClient.entries3) {
               String[] textArr2 = str4.split(":");
               String str5 = textArr2[0];
               int value3 = Integer.valueOf(textArr2[1]);
               int value4 = Integer.valueOf(textArr2[2]);
               String str6 = textArr2[3];
               if (str5.contains("ZERODAYS") && String.valueOf(guiClickRoundHelper.category).contains("ZERODAYS")) {
                  guiClickRoundHelper.setOffsetPx8(value3);
                  guiClickRoundHelper.setOffsetPx9(value4);
                  if (str6.contains("true")) {
                     guiClickRoundHelper.setExpanded(true);
                  }
               }

               if (str5.contains("COMBAT") && String.valueOf(guiClickRoundHelper.category).contains("COMBAT")) {
                  guiClickRoundHelper.setOffsetPx8(value3);
                  guiClickRoundHelper.setOffsetPx9(value4);
                  if (str6.contains("true")) {
                     guiClickRoundHelper.setExpanded(true);
                  }
               }

               if (str5.contains("GHOST") && String.valueOf(guiClickRoundHelper.category).contains("GHOST")) {
                  guiClickRoundHelper.setOffsetPx8(value3);
                  guiClickRoundHelper.setOffsetPx9(value4);
                  if (str6.contains("true")) {
                     guiClickRoundHelper.setExpanded(true);
                  }
               }

               if (str5.contains("RENDER") && String.valueOf(guiClickRoundHelper.category).contains("RENDER")) {
                  guiClickRoundHelper.setOffsetPx8(value3);
                  guiClickRoundHelper.setOffsetPx9(value4);
                  if (str6.contains("true")) {
                     guiClickRoundHelper.setExpanded(true);
                  }
               }

               if (str5.contains("MOVEMENT") && String.valueOf(guiClickRoundHelper.category).contains("MOVEMENT")) {
                  guiClickRoundHelper.setOffsetPx8(value3);
                  guiClickRoundHelper.setOffsetPx9(value4);
                  if (str6.contains("true")) {
                     guiClickRoundHelper.setExpanded(true);
                  }
               }

               if (str5.contains("MEME") && String.valueOf(guiClickRoundHelper.category).contains("MEME")) {
                  guiClickRoundHelper.setOffsetPx8(value3);
                  guiClickRoundHelper.setOffsetPx9(value4);
                  if (str6.contains("true")) {
                     guiClickRoundHelper.setExpanded(true);
                  }
               }

               if (str5.contains("PLAYER") && String.valueOf(guiClickRoundHelper.category).contains("PLAYER")) {
                  guiClickRoundHelper.setOffsetPx8(value3);
                  guiClickRoundHelper.setOffsetPx9(value4);
                  if (str6.contains("true")) {
                     guiClickRoundHelper.setExpanded(true);
                  }
               }

               if (str5.contains("DEVELOP") && String.valueOf(guiClickRoundHelper.category).contains("DEVELOP")) {
                  guiClickRoundHelper.setOffsetPx8(value3);
                  guiClickRoundHelper.setOffsetPx9(value4);
                  if (str6.contains("true")) {
                     guiClickRoundHelper.setExpanded(true);
                  }
               }
            }
         }

         entries.add(guiClickRoundHelper);
         this.offsetPx = this.offsetPx + guiClickRoundHelper.getOffsetPx() + 5;
      }

      this.guiClickRoundCGF = new GuiClickRoundCGF();

      for (String str7 : ZeroDayClient.entries3) {
         String[] textArr3 = str7.split(":");
         String str8 = textArr3[0];
         int value5 = Integer.valueOf(textArr3[1]);
         int value6 = Integer.valueOf(textArr3[2]);
         String str9 = textArr3[3];
         if (str8.contains("PROFILES")) {
            this.guiClickRoundCGF.setOffsetPx8(value5);
            this.guiClickRoundCGF.setOffsetPx9(value6);
            if (str9.contains("true")) {
               this.guiClickRoundCGF.setExpanded(true);
            }
         }
      }

      entries.add(this.guiClickRoundCGF);
      this.offsetPx = this.offsetPx + this.guiClickRoundCGF.getOffsetPx() + 5;
   }

   @Override
   public void keyTyped(char typedChar, int keyCode) {
      
      

      for (GuiClickAnimationTimer guiClickAnimationTimer : entries) {
         if (guiClickAnimationTimer instanceof GuiClickRoundHelper && guiClickAnimationTimer.isExpanded() && keyCode != 1 && !((GuiClickRoundHelper)guiClickAnimationTimer).getCopyOnWriteArrayList().isEmpty()) {
            for (GuiClickHelper guiClickHelper : ((GuiClickRoundHelper)guiClickAnimationTimer).getCopyOnWriteArrayList()) {
               guiClickHelper.handleChar(typedChar, keyCode);
            }
         }
      }

      if (keyCode == 1) {
         this.mc.displayGuiScreen(null);
      }

      if (guiTextField.isFocused()) {
         guiTextField.textboxKeyTyped(typedChar, keyCode);
      }

      if (keyCode == 33 && GuiScreen.isCtrlKeyDown()) {
         guiTextField.setFocused(true);
      }
   }

   @Override
   public void onGuiClosed() {
      this.mc.entityRenderer.theShaderGroup = null;
      entries2.clear();
   }

   @Override
   public void updateScreen() {
      guiTextField.updateCursorCounter();
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      for (GuiClickAnimationTimer guiClickAnimationTimer2 : entries) {
         if (state == 0) {
            guiClickAnimationTimer2.setExpanded2(false);
         }
      }

      for (GuiClickAnimationTimer guiClickAnimationTimer3 : entries) {
         if (guiClickAnimationTimer3 instanceof GuiClickRoundHelper && guiClickAnimationTimer3.isExpanded() && !((GuiClickRoundHelper)guiClickAnimationTimer3).getCopyOnWriteArrayList().isEmpty()) {
            for (GuiClickHelper guiClickHelper2 : ((GuiClickRoundHelper)guiClickAnimationTimer3).getCopyOnWriteArrayList()) {
               guiClickHelper2.handleIndex3(mouseX, mouseY, state);
            }
         }
      }
   }

   public static final int getIndex() {
      if (Mouse.hasWheel()) {
         dWheel = Mouse.getDWheel();
         return dWheel;
      } else {
         dWheel = 0;
         return 0;
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      if (((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).menuHueSetting.isEnabled()) {
         this.drawGradientRect(0, 0, this.width, this.height, 0, ZeroDayClient.getIndex3());
      }

      getIndex();
      ScaledResolution scaledRes = new ScaledResolution(Minecraft.getMinecraft());
      if (XTurtle.activeState2) {
         if (this.guiClickHelperEntry.entries.size() < scaledRes.getScaledWidth() / 25) {
            Random random = new Random();
            this.guiClickHelperEntry
               .entries
               .add(
                  new GuiClickHelperUtil(
                     random.nextInt(scaledRes.getScaledWidth() - 0 + 1) + 0, random.nextInt(scaledRes.getScaledHeight() - 0 + 1) + 0, 0.25F, random.nextInt(361) + 0
                  )
               );
         }

         ArrayList list = new ArrayList();

         for (GuiClickHelperUtil guiClickHelperUtil : this.guiClickHelperEntry.entries) {
            GlStateManager.pushMatrix();
            if (guiClickHelperUtil.expanded) {
               break;
            }

            if (guiClickHelperUtil.renderPos5 > scaledRes.getScaledWidth() + 90
               || guiClickHelperUtil.renderPos5 < -90.0F
               || guiClickHelperUtil.renderPos3 > scaledRes.getScaledHeight() + (40.5)
               || guiClickHelperUtil.renderPos3 < (-40.5)) {
               guiClickHelperUtil.expanded = true;
               list.add(guiClickHelperUtil);
            }

            if (guiClickHelperUtil.renderPos2 < 60.0F) {
               guiClickHelperUtil.renderPos2++;
            }

            double cosVal = Math.cos(Math.toRadians(guiClickHelperUtil.renderPos4 + 90.0F));
            double sinVal = Math.sin(Math.toRadians(guiClickHelperUtil.renderPos4 + 90.0F));
            guiClickHelperUtil.renderPos5 = (float)(guiClickHelperUtil.renderPos5 + guiClickHelperUtil.renderPos * cosVal);
            guiClickHelperUtil.renderPos3 = (float)(guiClickHelperUtil.renderPos3 + guiClickHelperUtil.renderPos * sinVal);
            GlStateManager.translate(guiClickHelperUtil.renderPos5 + 45.0F, guiClickHelperUtil.renderPos3 + (20.25), 0.0);
            GlStateManager.rotate(guiClickHelperUtil.renderPos4, 0.0F, 0.0F, 1.0F);
            GlStateManager.scale(1.0F * (guiClickHelperUtil.renderPos2 / 60.0F), 1.0F * (guiClickHelperUtil.renderPos2 / 60.0F), 0.0F);
            GlStateManager.translate(-(guiClickHelperUtil.renderPos5 + 45.0F), -(guiClickHelperUtil.renderPos3 + (20.25)), 0.0);
            GlStateManager.color(255.0F, 255.0F, 255.0F);
            GlStateManager.enableBlend();
            this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/xturtle.png"));
            Gui.processDouble10(guiClickHelperUtil.renderPos5, guiClickHelperUtil.renderPos3, 0.0, 0.0, 90.0, 40.5, 90.0, 40.5);
            Color color2 = new Color(ZeroDayClient.getIndex());
            if (!((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).chillSetting.getMode().equals("Green")) {
               GlStateManager.color(color2.getRed() / 255.0F, color2.getGreen() / 255.0F, color2.getBlue() / 255.0F);
               GlStateManager.enableBlend();
               this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/xturtlecolor.png"));
               Gui.processDouble10(guiClickHelperUtil.renderPos5, guiClickHelperUtil.renderPos3, 0.0, 0.0, 90.0, 41.0, 90.0, 41.0);
            }

            GlStateManager.translate(guiClickHelperUtil.renderPos5 + 45.0F, guiClickHelperUtil.renderPos3 + (20.25), 0.0);
            GlStateManager.rotate(-guiClickHelperUtil.renderPos4, 0.0F, 0.0F, 1.0F);
            GlStateManager.scale(1.0F, 1.0F, 1.0F);
            GlStateManager.translate(-(guiClickHelperUtil.renderPos5 + 45.0F), -(guiClickHelperUtil.renderPos3 + (20.25)), 0.0);
            GlStateManager.popMatrix();
         }

         if (!list.isEmpty()) {
            this.guiClickHelperEntry.updateList(list);
         }
      }

      guiButton.drawButton(this.mc, mouseX, mouseY);
      guiButton2.drawButton(this.mc, mouseX, mouseY);
      guiTextField.drawTextBox();
      if (!guiTextField.isFocused() && guiTextField.getText().isEmpty()) {
         this.mc
            .fontRendererObj
            .computeIntFromString("Search ZeroDay for Modules", 5.0F, scaledRes.getScaledHeight() - this.mc.fontRendererObj.FONT_HEIGHT - 5 - 22, -5592406);
      }

      module = null;

      for (GuiClickAnimationTimer guiClickAnimationTimer4 : entries) {
         float amountF = (mouseX - (float)(guiClickAnimationTimer4.debugFPS + guiClickAnimationTimer4.offsetPx6)) / 3.0F;
         if (!Double.isFinite(guiClickAnimationTimer4.coordVal4)) {
            guiClickAnimationTimer4.coordVal4 = 0.0;
         }

         if (!Double.isFinite(guiClickAnimationTimer4.coordVal3)) {
            guiClickAnimationTimer4.coordVal3 = 0.0;
         }

         if (!Double.isFinite(guiClickAnimationTimer4.coordVal)) {
            guiClickAnimationTimer4.coordVal = 0.0;
         }

         if (guiClickAnimationTimer4.expanded2) {
            guiClickAnimationTimer4.coordVal4 = amountF;
            guiClickAnimationTimer4.coordVal3 = guiClickAnimationTimer4.debugFPS;
            guiClickAnimationTimer4.coordVal = guiClickAnimationTimer4.debugFPS2;
            GlStateManager.translate(guiClickAnimationTimer4.debugFPS + guiClickAnimationTimer4.getOffsetPx() / 2, guiClickAnimationTimer4.debugFPS2 + (8.0), 0.0);
            GlStateManager.rotate(amountF, 0.0F, 0.0F, 1.0F);
            GlStateManager.translate(-(guiClickAnimationTimer4.debugFPS + guiClickAnimationTimer4.getOffsetPx() / 2), -(guiClickAnimationTimer4.debugFPS2 + (8.0)), 0.0);
         } else {
            if (guiClickAnimationTimer4.coordVal4 < 0.0) {
               Minecraft.getMinecraft();
               guiClickAnimationTimer4.coordVal4 = guiClickAnimationTimer4.coordVal4
                  + ((0.0 - guiClickAnimationTimer4.coordVal4) / (3 * Minecraft.getDebugFPS() * (0.04)) + (0.01));
            } else if (guiClickAnimationTimer4.coordVal4 > 0.0) {
               Minecraft.getMinecraft();
               guiClickAnimationTimer4.coordVal4 = guiClickAnimationTimer4.coordVal4
                  - (guiClickAnimationTimer4.coordVal4 / (3 * Minecraft.getDebugFPS() * (0.04)) + (0.01));
            }

            GlStateManager.translate(guiClickAnimationTimer4.coordVal3 + guiClickAnimationTimer4.getOffsetPx() / 2, guiClickAnimationTimer4.coordVal + (8.0), 0.0);
            GlStateManager.rotate(
               (float)(
                  guiClickAnimationTimer4.coordVal4 > (-0.009999999776482582) && guiClickAnimationTimer4.coordVal4 < 0.009999999776482582 ? 0.0 : guiClickAnimationTimer4.coordVal4
               ),
               0.0F,
               0.0F,
               1.0F
            );
            GlStateManager.translate(-(guiClickAnimationTimer4.coordVal3 + guiClickAnimationTimer4.getOffsetPx() / 2), -(guiClickAnimationTimer4.coordVal + (8.0)), 0.0);
         }

         if (guiClickAnimationTimer4 instanceof GuiClickRoundHelper) {
            guiClickAnimationTimer4.updateFontRenderer(this.fontRendererObj);
         } else {
            ((GuiClickRoundCGF)guiClickAnimationTimer4).renderFontRenderer(this.fontRendererObj, mouseX, mouseY);
         }

         if (guiClickAnimationTimer4.expanded2) {
            GlStateManager.translate(guiClickAnimationTimer4.debugFPS + guiClickAnimationTimer4.getOffsetPx() / 2, guiClickAnimationTimer4.debugFPS2 + (8.0), 0.0);
            GlStateManager.rotate(-amountF, 0.0F, 0.0F, 1.0F);
            GlStateManager.translate(-(guiClickAnimationTimer4.debugFPS + guiClickAnimationTimer4.getOffsetPx() / 2), -(guiClickAnimationTimer4.debugFPS2 + (8.0)), 0.0);
         } else {
            GlStateManager.translate(guiClickAnimationTimer4.coordVal3 + guiClickAnimationTimer4.getOffsetPx() / 2, guiClickAnimationTimer4.coordVal + (8.0), 0.0);
            GlStateManager.rotate(
               (float)(
                  -(
                     guiClickAnimationTimer4.coordVal4 > (-0.009999999776482582) && guiClickAnimationTimer4.coordVal4 < 0.009999999776482582
                        ? 0.0
                        : guiClickAnimationTimer4.coordVal4
                  )
               ),
               0.0F,
               0.0F,
               1.0F
            );
            GlStateManager.translate(-(guiClickAnimationTimer4.coordVal3 + guiClickAnimationTimer4.getOffsetPx() / 2), -(guiClickAnimationTimer4.coordVal + (8.0)), 0.0);
         }

         guiClickAnimationTimer4.handleIndex(mouseX, mouseY);
         if (guiClickAnimationTimer4 instanceof GuiClickRoundHelper) {
            for (GuiClickHelper guiClickHelper3 : ((GuiClickRoundHelper)guiClickAnimationTimer4).getCopyOnWriteArrayList()) {
               guiClickHelper3.handleIndex2(mouseX, mouseY);
            }
         }
      }

      if (module != null
         && (
            !this.scrollableField
               || mouseY >= this.resolveGuiClickRoundHelper(module.getCategory()).getOffsetPx92() + 14
                  && mouseY <= this.resolveGuiClickRoundHelper(module.getCategory()).getOffsetPx92() + 126 - 1
         )) {
         if (!((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.getMode().equals("Custom")) {
            if (CommandManager.helpCommandBlurHelper.blurBooleanSetting.isEnabled() && !Config.isFastRender()) {
               EntityRendererExt.renderIndex2(
                  mouseX + 8,
                  mouseY - 7,
                  4 + FontManager.minecraft.fontRendererObj.getStringWidth(module.getDescription()),
                  13,
                  10.0F,
                  0.0F,
                  1.0F
               );
            }

            Gui.processDouble9(
               (double)(mouseX + 8),
               (double)(mouseY - 7),
               (double)(mouseX + 12 + FontManager.minecraft.fontRendererObj.getStringWidth(module.getDescription())),
               (double)(mouseY + 6),
               -1895825408
            );
            Minecraft.getMinecraft()
               .fontRendererObj
               .drawStringWithShadow(
                  module.getDescription(), mouseX + 10, mouseY - 5, module.isEnabled() ? ZeroDayClient.getIndex2() : -1
               );
         } else {
            if (CommandManager.helpCommandBlurHelper.blurBooleanSetting.isEnabled() && !Config.isFastRender()) {
               EntityRendererExt.renderIndex2(
                  mouseX + 8, mouseY - 7, 4 + FontManager.customFontRenderer15.resolveIndex4(module.getDescription()), 13, 10.0F, 0.0F, 1.0F
               );
            }

            Gui.processDouble9(
               (double)(mouseX + 8),
               (double)(mouseY - 7),
               (double)(mouseX + 12 + FontManager.customFontRenderer15.resolveIndex4(module.getDescription())),
               (double)(mouseY + 6),
               -1895825408
            );
            FontManager.customFontRenderer15.resolveIndex9(module.getDescription(), mouseX + 10, mouseY - 5, -1);
         }
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   public static final void updateState() {
      
      ArrayList list = new ArrayList();
      list.add("SCROLLABLE:" + (ZeroDayClient.guiClickGui.scrollableField ? "1" : "0") + ":1:true");

      for (GuiClickAnimationTimer guiClickAnimationTimer5 : entries) {
         if (guiClickAnimationTimer5 instanceof GuiClickRoundHelper) {
            GuiClickRoundHelper guiClickRoundHelper2 = (GuiClickRoundHelper)guiClickAnimationTimer5;
            list.add(guiClickRoundHelper2.category + ":" + guiClickAnimationTimer5.getOffsetPx8() + ":" + guiClickAnimationTimer5.getOffsetPx92() + ":" + guiClickAnimationTimer5.isExpanded());
         } else {
            list.add("PROFILES:" + guiClickAnimationTimer5.getOffsetPx8() + ":" + guiClickAnimationTimer5.getOffsetPx92() + ":" + guiClickAnimationTimer5.isExpanded());
         }
      }

      GuiFalseZeroDevelop.writeFile(ZeroDayClient.configFile3, list, true);
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      
      
      if (XTurtle.activeState2) {
         new ArrayList();

         for (GuiClickHelperUtil guiClickHelperUtil2 : this.guiClickHelperEntry.entries) {
            if (mouseX >= guiClickHelperUtil2.renderPos5
               && mouseX <= guiClickHelperUtil2.renderPos5 + 90.0F
               && mouseY >= guiClickHelperUtil2.renderPos3
               && mouseY <= guiClickHelperUtil2.renderPos3 + 41.0F) {
               guiClickHelperUtil2.renderPos4 -= 180.0F;
            }
         }
      }

      for (GuiClickAnimationTimer guiClickAnimationTimer6 : entries) {
         if (guiClickAnimationTimer6.canAcceptIndex(mouseX, mouseY) && mouseButton == 0) {
            guiClickAnimationTimer6.setExpanded2(true);
            guiClickAnimationTimer6.offsetPx3 = mouseX - guiClickAnimationTimer6.getOffsetPx8();
            guiClickAnimationTimer6.offsetPx12 = mouseY - guiClickAnimationTimer6.getOffsetPx92();
            guiClickAnimationTimer6.offsetPx6 = guiClickAnimationTimer6.offsetPx3;
            guiClickAnimationTimer6.offsetPx2 = guiClickAnimationTimer6.offsetPx12;
            int elapsedMs = mouseX - guiClickAnimationTimer6.offsetPx3;
            int elapsedMs2 = mouseY - guiClickAnimationTimer6.offsetPx12;
            guiClickAnimationTimer6.debugFPS = elapsedMs;
            guiClickAnimationTimer6.debugFPS2 = elapsedMs2;
            return;
         }

         if (guiClickAnimationTimer6.canAcceptIndex(mouseX, mouseY) && mouseButton == 1) {
            guiClickAnimationTimer6.setExpanded(!guiClickAnimationTimer6.isExpanded());
            return;
         }

         if (guiClickAnimationTimer6 instanceof GuiClickRoundHelper) {
            if (guiClickAnimationTimer6.isExpanded() && !((GuiClickRoundHelper)guiClickAnimationTimer6).getCopyOnWriteArrayList().isEmpty()) {
               for (GuiClickHelper guiClickHelper4 : ((GuiClickRoundHelper)guiClickAnimationTimer6).getCopyOnWriteArrayList()) {
                  if (!this.scrollableField || mouseY >= guiClickAnimationTimer6.getOffsetPx92() + 15 && mouseY <= guiClickAnimationTimer6.getOffsetPx92() + 126 - 1) {
                     guiClickHelper4.handleIndex(mouseX, mouseY, mouseButton);
                  }
               }
            }
         } else if (guiClickAnimationTimer6.isExpanded()) {
            ((GuiClickRoundCGF)guiClickAnimationTimer6).handleIndex2(mouseX, mouseY, mouseButton);
         }
      }

      guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }

   @Override
   public void initGui() {
      
      this.guiClickHelperEntry.entries.clear();
      if (((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).hudBlurSetting.isEnabled()
         && OpenGlHelper.shadersSupported
         && this.mc.getRenderViewEntity() instanceof EntityPlayer) {
         if (this.mc.entityRenderer.theShaderGroup != null) {
            this.mc.entityRenderer.theShaderGroup.deleteShaderGroup();
         }

         this.mc.entityRenderer.loadShader(EntityRenderer.shaderResourceLocations[18]);
      }

      ScaledResolution scaledRes2 = new ScaledResolution(Minecraft.getMinecraft());
      guiTextField = new GuiTextField(1, this.fontRendererObj, 1, scaledRes2.getScaledHeight() - 43, 150, 20);
      guiTextField.setMaxStringLength(65);
      this.buttonList.clear();
      guiButton = new GuiButton(
         1,
         1,
         scaledRes2.getScaledHeight() - 66,
         148,
         20,
         this.id == 5
            ? "Showing All Modules"
            : "Filter: "
               + (
                  this.id == 0
                     ? "Watchdog"
                     : (this.id == 1 ? "Gwen" : (this.id == 2 ? "NCP" : (ZeroDayClient.guiClickGui.id == 3 ? "AAC" : "CubeCraft")))
               )
      );
      this.buttonList.add(guiButton);
      guiButton2 = new GuiButton(2, 1, scaledRes2.getScaledHeight() - 88, 148, 20, "Scrollable ClickGui: " + (this.scrollableField ? "On" : "Off"));
      this.buttonList.add(guiButton2);
   }

   @Override
   public void processFloat(float amountF) {
      for (GuiClickAnimationTimer guiClickAnimationTimer7 : entries) {
         guiClickAnimationTimer7.updateAngle(amountF);
      }
   }

   public GuiClickRoundHelper resolveGuiClickRoundHelper(Category category3) {
      for (GuiClickAnimationTimer guiClickAnimationTimer8 : entries) {
         if (guiClickAnimationTimer8 instanceof GuiClickRoundHelper && ((GuiClickRoundHelper)guiClickAnimationTimer8).category == category3) {
            return (GuiClickRoundHelper)guiClickAnimationTimer8;
         }
      }

      return null;
   }

   @Override
   public void actionPerformed(GuiButton guiButton3) throws IOException {
      
      
      
      
      if (guiButton3.id == 1) {
         if (this.id < 5) {
            this.id++;
         } else {
            this.id = 0;
         }

         updateState();
         ZeroDayClient.entries3.clear();
         ZeroDayClient.initialize2();
         ZeroDayClient.guiClickGui = new GuiClickGui();
         ZeroDayClient.guiClickGui.id = this.id;
         this.mc.displayGuiScreen(ZeroDayClient.guiClickGui);
      }

      if (guiButton3.id == 2) {
         this.scrollableField = !this.scrollableField;
         if (!this.scrollableField) {
            for (GuiClickAnimationTimer guiClickAnimationTimer9 : entries) {
               if (guiClickAnimationTimer9 instanceof GuiClickRoundHelper) {
                  ((GuiClickRoundHelper)guiClickAnimationTimer9).scrollableField = 0;
               }
            }
         }

         updateState();
         this.initGui();
      }
   }
}
