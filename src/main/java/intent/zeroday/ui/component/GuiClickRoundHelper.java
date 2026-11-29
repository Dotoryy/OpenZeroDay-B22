package intent.zeroday.ui.component;
import intent.zeroday.util.CategoryHelper;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.clickgui.GuiClickGui;
import intent.zeroday.ui.font.FontManager;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class GuiClickRoundHelper extends GuiClickAnimationTimer {
   public transient Category category;
   public transient CopyOnWriteArrayList<GuiClickHelper> copyOnWriteArrayList;
   private transient boolean expanded3;
   private transient int offsetPx13;
   public transient AnimationTimer animationTimer = new AnimationTimer();
   private transient int offsetPx14;
   public static int offsetPx15;
   public static boolean activeState3;
   private transient int minecraft;
   public transient int offsetPx16;
   private transient int offsetPx17;
   public transient int scrollableField;
   public transient double scrollableField2;
   private transient int offsetPx18;
   public transient int offsetPx19;
   private transient int offsetPx20;
   private transient int offsetPx21;
   public static boolean activeState4;

   @Override
   public void updateAngle(float amountF) {
      for (GuiClickHelper guiClickHelper : this.copyOnWriteArrayList) {
         guiClickHelper.updateAngle(amountF);
      }

      this.animationTimer.interpolate(this.scrollableField, 2.0F);
      int offsetPx17 = this.offsetPx17;
      this.animationTimer2.interpolate((float)(this.isExpanded() ? this.scrollableField2 : this.offsetPx17), 2.0F);
   }

   @Override
   public void setExpanded(boolean expanded3) {
      this.expanded3 = expanded3;
   }

   public GuiClickRoundHelper(Category category2) {
      this.copyOnWriteArrayList = new CopyOnWriteArrayList<>();
      this.category = category2;
      this.offsetPx20 = 90;
      this.offsetPx14 = 5;
      this.offsetPx21 = 5;
      this.offsetPx17 = 14;
      this.offsetPx16 = 0;
      this.expanded3 = false;
      this.expanded2 = false;
      int offsetPx17 = this.offsetPx17;

      for (Module module2 : ZeroDayClient.resolveArrayList(category2)) {
         if (ZeroDayClient.guiClickGui != null) {
            if (module2.entries3.isEmpty()
               || ZeroDayClient.guiClickGui.id == 5
               || module2.entries3
                  .contains(
                     ZeroDayClient.guiClickGui.id == 0
                        ? Module$StateType.WATCHDOG
                        : (
                           ZeroDayClient.guiClickGui.id == 1
                              ? Module$StateType.GWEN
                              : (
                                 ZeroDayClient.guiClickGui.id == 2
                                    ? Module$StateType.NCP
                                    : (ZeroDayClient.guiClickGui.id == 3 ? Module$StateType.AAC : Module$StateType.CUBECRAFT)
                              )
                        )
                  )) {
               GuiZeroClickGUI guiZeroClickGUI = new GuiZeroClickGUI(module2, this, offsetPx17);
               this.copyOnWriteArrayList.add(guiZeroClickGUI);
               offsetPx17 += 14;
            }
         } else {
            GuiZeroClickGUI guiZeroClickGUI2 = new GuiZeroClickGUI(module2, this, offsetPx17);
            this.copyOnWriteArrayList.add(guiZeroClickGUI2);
            offsetPx17 += 14;
         }
      }
   }

   @Override
   public int getOffsetPx92() {
      return this.offsetPx21;
   }

   @Override
   public void resetState() {
      int offsetPx17 = this.offsetPx17;

      for (GuiClickHelper guiClickHelper2 : this.copyOnWriteArrayList) {
         guiClickHelper2.updateIndex(offsetPx17);
         offsetPx17 += guiClickHelper2.getIndex() + (((GuiZeroClickGUI)guiClickHelper2).hasModule ? 2 : 0);
      }
   }

   @Override
   public boolean canAcceptIndex(int value, int value2) {
      return value >= this.offsetPx14
         && value <= this.offsetPx14 + this.offsetPx20
         && value2 >= this.offsetPx21
         && value2 <= this.offsetPx21 + this.offsetPx17;
   }

   @Override
   public int getOffsetPx9() {
      return this.offsetPx21;
   }

   @Override
   public int getOffsetPx() {
      return this.offsetPx20;
   }

   @Override
   public void handleIndex(int value, int value2) {
      if (value >= this.getOffsetPx8()
         && value2 >= this.getOffsetPx92() + this.offsetPx17
         && value <= this.getOffsetPx8() + this.getOffsetPx()
         && value2 <= this.getOffsetPx92() + 126
         && ZeroDayClient.guiClickGui.scrollableField) {
         if (Mouse.hasWheel()) {
            int dWheel = GuiClickGui.dWheel;
            if (dWheel < 0) {
               if (this.getAngle() >= this.scrollableField + 126) {
                  this.scrollableField += 14;
               }

               if (this.scrollableField < 0) {
                  this.scrollableField = 0;
               }
            } else if (dWheel > 0) {
               this.scrollableField -= 14;
               if (this.scrollableField < 0) {
                  this.scrollableField = 0;
               }
            }
         }

         if (Keyboard.isKeyDown(200)) {
            this.scrollableField -= 14;
            if (this.scrollableField < 0) {
               this.scrollableField = 0;
            }
         } else if (Keyboard.isKeyDown(208)) {
            if (this.getAngle() >= this.scrollableField + 126) {
               this.scrollableField += 14;
            }

            if (this.scrollableField < 0) {
               this.scrollableField = 0;
            }
         }
      }

      super.handleIndex(value, value2);
   }

   @Override
   public boolean isExpanded() {
      return this.expanded3;
   }

   @Override
   public int getOffsetPx8() {
      return this.offsetPx14;
   }

   @Override
   public void setOffsetPx8(int offsetPx14) {
      this.offsetPx14 = offsetPx14;
   }

   public void updateModule(Module module3) {
      GuiZeroClickGUI guiZeroClickGUI3 = new GuiZeroClickGUI(module3, this, this.offsetPx17);
      this.copyOnWriteArrayList.add(guiZeroClickGUI3);
   }

   public float getAngle() {
      float amountF = 0.0F;

      for (GuiClickHelper guiClickHelper3 : this.copyOnWriteArrayList) {
         if (guiClickHelper3 instanceof GuiZeroClickGUI) {
            GuiZeroClickGUI guiZeroClickGUI4 = (GuiZeroClickGUI)guiClickHelper3;
            if (guiZeroClickGUI4.hasModule) {
               amountF += 16.0F;
               amountF += guiZeroClickGUI4.animationTimer2.getOutput();
            } else {
               amountF += guiZeroClickGUI4.getIndex();
            }
         }
      }

      return amountF;
   }

   @Override
   public void updateFontRenderer(FontRenderer font2) {
      
      
      
      
      
      
      
      
      
      new ScaledResolution(Minecraft.getMinecraft());
      if (this.expanded2 && this.minecraft > 0) {
         this.minecraft--;
      } else if (!this.expanded2 && this.minecraft < 10) {
         this.minecraft++;
      }

      this.offsetPx20 = 90;
      GL11.glPushMatrix();
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/roundCGFBar.png"));
      GlStateManager.disableAlpha();
      int value = ZeroDayClient.getIndex();
      
      float amountF = value >> 16 & 0xFF;
      
      float amountF2 = value >> 8 & 0xFF;
      float amountF3 = value & 0xFF;
      amountF /= 255.0F;
      amountF2 /= 255.0F;
      amountF3 /= 255.0F;
      GlStateManager.color(amountF, amountF2, amountF3, 0.5F + this.minecraft * 0.05F);
      GlStateManager.enableBlend();
      Gui.processDouble10(this.offsetPx14, this.offsetPx21, 0.0, 0.0, 90.0, 14.0, 90.0, 14.0);
      GL11.glPopMatrix();
      GL11.glPushMatrix();
      GlStateManager.disableBlend();
      if (!((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.getMode().equals("Custom")) {
         font2.drawStringWithShadow(
            this.category.getNameText(),
            this.offsetPx14 + 3,
            this.offsetPx21 + 2.5F + (this.expanded3 ? 0.5F : 0.5F),
            -1
         );
      } else {
         FontManager.customFontRenderer15
            .resolveIndex9(
               this.category.getNameText(),
               this.offsetPx14 + 3,
               this.offsetPx21 + 2.5F + (this.expanded3 ? 0.5F : 0.5F),
               -1
            );
      }

      GL11.glPopMatrix();
      HudRendererMinecraftUtil.renderFlag2(false);
      Gui.processDouble9(
         this.getOffsetPx8(),
         this.getOffsetPx92() + 14,
         this.getOffsetPx8() + 90,
         this.getOffsetPx92() + this.animationTimer2.getOutput(),
         -1
      );
      HudRendererMinecraftUtil.renderFlag4(true);
      if (!this.copyOnWriteArrayList.isEmpty()) {
         for (GuiClickHelper guiClickHelper4 : this.copyOnWriteArrayList) {
            if (this.animationTimer2.getOutput() > 14.399999999999999) {
               guiClickHelper4.resetState();
            }
         }
      }

      HudRendererMinecraftUtil.renderOverlay2();
      if (ZeroDayClient.guiClickGui.scrollableField && this.scrollableField > 0) {
         GlStateManager.enableBlend();
         Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/clickguishadowtop.png"));
         Gui.processDouble10(this.offsetPx14, this.getOffsetPx92() + 14, 0.0, 0.0, 90.0, 14.0, 90.0, 14.0);
      }

      int scrollableField2 = this.offsetPx17;

      for (GuiClickHelper guiClickHelper5 : this.copyOnWriteArrayList) {
         guiClickHelper5.updateIndex(scrollableField2);
         scrollableField2 += guiClickHelper5.getIndex() + (((GuiZeroClickGUI)guiClickHelper5).hasModule ? 2 : 0);
      }

      if (ZeroDayClient.guiClickGui.scrollableField && scrollableField2 > 126) {
         scrollableField2 = 126;
      }

      this.scrollableField2 = scrollableField2;
      if (!Config.isFastRender()) {
         HudRendererMinecraftUtil.renderFlag2(false);
         Gui.processDouble9(
            this.getOffsetPx8(),
            this.getOffsetPx92() + 14,
            this.getOffsetPx8() + 90,
            this.getOffsetPx92() + this.animationTimer2.getOutput(),
            -1
         );
         HudRendererMinecraftUtil.renderFlag4(true);
         GlStateManager.disableAlpha();
         GlStateManager.enableBlend();

         for (CategoryHelper categoryHelper : GuiClickGui.entries2) {
            if (categoryHelper.isActive() && categoryHelper.getCategory() == this.category && this.isExpanded()) {
               categoryHelper.handleIndex(this.getOffsetPx8(), this.getOffsetPx92());
            }
         }

         HudRendererMinecraftUtil.renderOverlay2();
      }

      if (ZeroDayClient.guiClickGui.scrollableField && this.expanded3 && this.getAngle() >= this.scrollableField + 126) {
         GlStateManager.enableBlend();
         Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/clickguishadowbottom.png"));
         Gui.processDouble10(
            this.offsetPx14,
            this.getOffsetPx92() + this.animationTimer2.getOutput() - 14.0F,
            0.0,
            0.0,
            90.0,
            14.0,
            90.0,
            14.0
         );
      }

      GlStateManager.enableBlend();
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/roundCGFBarInvert.png"));
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.color(amountF, amountF2, amountF3, 0.5F + this.minecraft * 0.05F);
      Gui.processDouble10(
         this.offsetPx14,
         this.getOffsetPx92() + this.animationTimer2.getOutput(),
         0.0,
         0.0,
         90.0,
         14.0,
         90.0,
         14.0
      );
   }

   public CopyOnWriteArrayList<GuiClickHelper> getCopyOnWriteArrayList() {
      return this.copyOnWriteArrayList;
   }

   @Override
   public void setOffsetPx9(int offsetPx21) {
      this.offsetPx21 = offsetPx21;
   }
}
