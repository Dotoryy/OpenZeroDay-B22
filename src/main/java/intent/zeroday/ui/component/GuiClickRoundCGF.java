package intent.zeroday.ui.component;
import intent.zeroday.audio.GuiMusicEntityLiving;
import intent.zeroday.util.AutoSettingsConfigurationUtil;
import intent.zeroday.util.CategoryHelper;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.ConfigCommand;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.clickgui.GuiClickGui;
import intent.zeroday.ui.font.FontManager;
import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class GuiClickRoundCGF extends GuiClickAnimationTimer {
   public static boolean activeState3;
   public static boolean activeState4;
   public transient double coordVal5;
   public transient double coordVal6;
   private transient int offsetPx13;
   public transient int offsetPx14;
   public transient double coordVal7;
   public transient int offsetPx15;
   public transient double animationTimer3;
   public transient int offsetPx16;
   public transient double coordVal8;
   public transient double coordVal9;
   public static int offsetPx17;
   public transient int offsetPx18;
   public transient AnimationTimer animationTimer = new AnimationTimer();
   private transient int minecraft;
   public transient ArrayList<GuiClickHelper> entries = new ArrayList<>();
   private transient int offsetPx19;
   private transient int offsetPx20 = 90;
   private transient boolean expanded3;
   private transient int offsetPx21;

   public GuiClickRoundCGF() {
      this.offsetPx13 = 5;
      this.offsetPx21 = 5;
      this.offsetPx19 = 14;
      this.offsetPx16 = 0;
      this.expanded3 = false;
   }

   @Override
   public void setOffsetPx8(int offsetPx13) {
      this.offsetPx13 = offsetPx13;
   }

   @Override
   public int getOffsetPx() {
      return this.offsetPx20;
   }

   public void renderFontRenderer(FontRenderer font2, int value, int value2) {
      
      
      
      
      
      
      
      
      
      
      ScaledResolution scaledRes = new ScaledResolution(Minecraft.getMinecraft());
      if (this.expanded2 && this.minecraft > 0) {
         this.minecraft--;
      } else if (!this.expanded2 && this.minecraft < 10) {
         this.minecraft++;
      }

      this.offsetPx20 = 90;
      GL11.glPushMatrix();
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/roundCGFBar.png"));
      GlStateManager.disableAlpha();
      int value3 = ZeroDayClient.getIndex();
      
      float amountF = value3 >> 16 & 0xFF;
      
      float amountF2 = value3 >> 8 & 0xFF;
      float amountF3 = value3 & 0xFF;
      amountF /= 255.0F;
      amountF2 /= 255.0F;
      amountF3 /= 255.0F;
      GlStateManager.color(amountF, amountF2, amountF3, 0.5F + this.minecraft * 0.05F);
      GlStateManager.enableBlend();
      Gui.processDouble10(this.offsetPx13, this.offsetPx21, 0.0, 0.0, 90.0, 14.0, 90.0, 14.0);
      GL11.glPopMatrix();
      GL11.glPushMatrix();
      GlStateManager.disableBlend();
      if (!((intent.zeroday.module.impl.render.Gui)ZeroDayClient.resolveModule("Gui")).defaultSetting.getMode().equals("Custom")) {
         font2.drawStringWithShadow("Configurations", this.offsetPx13 + 3, this.offsetPx21 + 2.5F + (this.expanded3 ? 0.5F : 0.5F), -1);
      } else {
         FontManager.customFontRenderer15
            .resolveIndex9("Configurations", this.offsetPx13 + 3, this.offsetPx21 + 2.5F + (this.expanded3 ? 0.5F : 0.5F), -1);
      }

      GL11.glPopMatrix();
      float amountF4 = 0.0F;

      for (String str : Arrays.asList("Hypixel", "Mineplex", "CubeCraft")) {
         if (!str.equals("LF4Kt7xGH20vB")) {
            amountF4++;
            if ((int)(this.animationTimer.getOutput() + (0.1)) != (int)this.animationTimer3) {
               HudRendererMinecraftUtil.renderFlag2(false);
               Gui.processDouble9(
                  this.getOffsetPx8(),
                  this.getOffsetPx92() + 14,
                  this.getOffsetPx8() + 90,
                  this.getOffsetPx92() + this.animationTimer.getOutput(),
                  -1
               );
               HudRendererMinecraftUtil.renderFlag4(true);
            }

            if (this.animationTimer.getOutput() > 14.4) {
               Gui.processDouble9(
                  this.getOffsetPx8(),
                  this.getOffsetPx92() + amountF4 * 14.0F,
                  this.getOffsetPx8() + this.getOffsetPx(),
                  this.getOffsetPx92() + 12 + (this.expanded3 ? 2 : 2) + amountF4 * 14.0F,
                  -1728053248
               );
               if (value >= this.getOffsetPx8()
                  && value2 >= this.getOffsetPx92() + amountF4 * 14.0F
                  && value <= this.getOffsetPx8() + this.getOffsetPx()
                  && value2 < this.getOffsetPx92() + 12 + (this.expanded3 ? 2 : 2) + amountF4 * 14.0F) {
                  Gui.processDouble9(
                     this.getOffsetPx8(),
                     this.getOffsetPx92() + amountF4 * 14.0F,
                     this.getOffsetPx8() + this.getOffsetPx(),
                     this.getOffsetPx92() + 12 + (this.expanded3 ? 2 : 2) + amountF4 * 14.0F,
                     -1728053248
                  );
               }

               HudRendererMinecraftHelper.renderString4(
                  str,
                  this.offsetPx13 + 3,
                  this.offsetPx21 + 2.5F + (this.expanded3 ? 0.5F : 0.5F) + amountF4 * 14.0F,
                  ConfigCommand.nameText != null
                     ? (str.toLowerCase().equals(ConfigCommand.nameText.toLowerCase()) ? ZeroDayClient.getIndex() : -1)
                     : -1,
                  FontManager.customFontRenderer15,
                  ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).defaultSetting.getMode().equals("Custom")
               );
            }

            if (amountF4 == 3.0F) {
               Gui.processDouble9(
                  this.offsetPx13,
                  this.offsetPx21 + amountF4 * 14.0F + 14.0F,
                  this.offsetPx13 + 90,
                  this.offsetPx21 + amountF4 * 14.0F + 1.5F + 14.0F,
                  value3
               );
               amountF4 += 0.1F;
            }

            if ((int)(this.animationTimer.getOutput() + (0.1)) != (int)this.animationTimer3) {
               HudRendererMinecraftUtil.renderOverlay2();
            }
         }
      }

      for (String str2 : ZeroDayClient.entries) {
         if (!str2.equals("LF4Kt7xGH20vB")) {
            amountF4++;
            if ((int)(this.animationTimer.getOutput() + (0.1)) != (int)this.animationTimer3) {
               HudRendererMinecraftUtil.renderFlag2(false);
               Gui.processDouble9(
                  this.getOffsetPx8(),
                  this.getOffsetPx92() + 14,
                  this.getOffsetPx8() + 90,
                  this.getOffsetPx92() + this.animationTimer.getOutput(),
                  -1
               );
               HudRendererMinecraftUtil.renderFlag4(true);
            }

            if (this.animationTimer.getOutput() > 14.399999999999999) {
               Gui.processDouble9(
                  this.getOffsetPx8(),
                  this.getOffsetPx92() + amountF4 * 14.0F,
                  this.getOffsetPx8() + this.getOffsetPx(),
                  this.getOffsetPx92() + 12 + (this.expanded3 ? 2 : 2) + amountF4 * 14.0F,
                  -1728053248
               );
               if (value >= this.getOffsetPx8()
                  && value2 >= this.getOffsetPx92() + amountF4 * 14.0F
                  && value <= this.getOffsetPx8() + this.getOffsetPx()
                  && value2 < this.getOffsetPx92() + 12 + (this.expanded3 ? 2 : 2) + amountF4 * 14.0F) {
                  Gui.processDouble9(
                     this.getOffsetPx8(),
                     this.getOffsetPx92() + amountF4 * 14.0F,
                     this.getOffsetPx8() + this.getOffsetPx(),
                     this.getOffsetPx92() + 12 + (this.expanded3 ? 2 : 2) + amountF4 * 14.0F,
                     -1728053248
                  );
               }

               HudRendererMinecraftHelper.renderString4(
                  str2,
                  this.offsetPx13 + 3,
                  this.offsetPx21 + 2.5F + (this.expanded3 ? 0.5F : 0.5F) + amountF4 * 14.0F,
                  ConfigCommand.nameText != null
                     ? (str2.toLowerCase().equals(ConfigCommand.nameText.toLowerCase()) ? ZeroDayClient.getIndex() : -1)
                     : -1,
                  FontManager.customFontRenderer15,
                  ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).defaultSetting.getMode().equals("Custom")
               );
            }

            if ((int)(this.animationTimer.getOutput() + (0.1)) != (int)this.animationTimer3) {
               HudRendererMinecraftUtil.renderOverlay2();
            }
         }
      }

      int animationTimer3 = this.offsetPx19;
      animationTimer3 = (int)(animationTimer3 + 43.5F);

      for (String str3 : ZeroDayClient.entries) {
         if (!str3.equals("LF4Kt7xGH20vB")) {
            animationTimer3 += 14;
         }
      }

      this.animationTimer3 = animationTimer3;
      if (!Config.isFastRender()) {
         GuiMusicEntityLiving.renderAngle4(
            (float)(this.getOffsetPx8() * scaledRes.getScaleFactor()),
            (float)(this.getOffsetPx92() * scaledRes.getScaleFactor() + 28),
            (float)((this.getOffsetPx8() + this.getOffsetPx()) * scaledRes.getScaleFactor()),
            (float)((this.getOffsetPx92() + (this.expanded3 ? animationTimer3 : this.offsetPx19)) * scaledRes.getScaleFactor())
         );
         GlStateManager.disableAlpha();

         for (CategoryHelper categoryHelper : GuiClickGui.entries2) {
            if (categoryHelper.isActive() && this.isExpanded() && !(categoryHelper.getCategory() instanceof Category)) {
               categoryHelper.handleIndex(this.getOffsetPx8(), this.getOffsetPx92());
            }
         }

         GuiMusicEntityLiving.renderOverlay();
      }

      GlStateManager.enableBlend();
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/roundCGFBarInvert.png"));
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.color(amountF, amountF2, amountF3, 0.5F + this.minecraft * 0.05F);
      Gui.processDouble10(
         this.offsetPx13,
         this.getOffsetPx92() + this.animationTimer.getOutput(),
         0.0,
         0.0,
         90.0,
         14.0,
         90.0,
         14.0
      );
   }

   public ArrayList<GuiClickHelper> getEntries() {
      return this.entries;
   }

   @Override
   public boolean canAcceptIndex(int value, int value2) {
      return value >= this.offsetPx13
         && value <= this.offsetPx13 + this.offsetPx20
         && value2 >= this.offsetPx21
         && value2 <= this.offsetPx21 + this.offsetPx19;
   }

   @Override
   public int getOffsetPx9() {
      return this.offsetPx21;
   }

   public void handleIndex2(int posX, int posY, int posZ) {
      
      
      
      
      
      
      if (posZ == 0) {
         int value = 0;

         for (String str : Arrays.asList("Hypixel", "Mineplex", "CubeCraft")) {
            value++;
            if (this.animationTimer.getOutput() > 14.4
               && posX >= this.getOffsetPx8()
               && posY >= this.getOffsetPx92() + value * 14
               && posX <= this.getOffsetPx8() + this.getOffsetPx()
               && posY < this.getOffsetPx92() + 12 + (this.expanded3 ? 2 : 2) + value * 14) {
               AutoSettingsConfigurationUtil.updateString("https://intent.store/zeroday/ZeroDayProfiles/" + str.toLowerCase());
               GuiClickGui.updateState();
               ZeroDayClient.entries3.clear();
               ZeroDayClient.initialize2();
               ZeroDayClient.guiClickGui = new GuiClickGui();
               ZeroDayClient.guiClickGui.id = str.equals("Hypixel") ? 0 : (str.equals("Mineplex") ? 1 : 4);
               ZeroDayClient.minecraft.displayGuiScreen(ZeroDayClient.guiClickGui);

               for (Module module2 : ZeroDayClient.getModules()) {
                  if (!module2.entries3
                        .contains(
                           str.equals("Hypixel")
                              ? Module$StateType.WATCHDOG
                              : (str.equals("Mineplex") ? Module$StateType.GWEN : Module$StateType.CUBECRAFT)
                        )
                     && !module2.entries3.isEmpty()
                     && module2.isEnabled()) {
                     module2.toggle();
                  }
               }
            }

            if (value == 3) {
               value = (int)(value + 0.1F);
            }
         }

         for (String str2 : ZeroDayClient.entries) {
            if (!str2.equals("LF4Kt7xGH20vB")) {
               value++;
               if (this.animationTimer.getOutput() > 14.399999999999999
                  && posX >= this.getOffsetPx8()
                  && posY >= this.getOffsetPx92() + value * 14
                  && posX <= this.getOffsetPx8() + this.getOffsetPx()
                  && posY < this.getOffsetPx92() + 12 + (this.expanded3 ? 2 : 2) + value * 14) {
                  ConfigCommand.writeString(str2);
                  GuiClickGui.entries2.add(new CategoryHelper(null, posX, posY, this.getOffsetPx8(), this.getOffsetPx92()));
               }
            }
         }
      }
   }

   @Override
   public void resetState() {
      int offsetPx19 = this.offsetPx19;

      for (GuiClickHelper guiClickHelper : this.entries) {
         guiClickHelper.updateIndex(offsetPx19);
         offsetPx19 += guiClickHelper.getIndex() + (((GuiZeroClickGUI)guiClickHelper).hasModule ? 2 : 0);
      }
   }

   @Override
   public int getOffsetPx92() {
      return this.offsetPx21;
   }

   @Override
   public boolean isExpanded() {
      return this.expanded3;
   }

   @Override
   public void updateAngle(float amountF) {
      this.animationTimer.interpolate((float)(this.isExpanded() ? this.animationTimer3 : this.offsetPx19), 2.0F);
   }

   @Override
   public int getOffsetPx8() {
      return this.offsetPx13;
   }

   @Override
   public void setExpanded(boolean expanded3) {
      this.expanded3 = expanded3;
   }

   @Override
   public void setOffsetPx9(int offsetPx21) {
      this.offsetPx21 = offsetPx21;
   }
}
