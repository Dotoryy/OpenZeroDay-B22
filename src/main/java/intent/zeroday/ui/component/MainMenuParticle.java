package intent.zeroday.ui.component;
import intent.zeroday.util.TimeRangeTracker;
import intent.zeroday.util.module.KillAuraChestESP;


import java.awt.Color;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public final class MainMenuParticle {
   private transient Random random = new Random();
   private transient int count;
   private transient Color color;
   private transient boolean hasScaledHeightDouble;
   private transient double coordVal;
   private transient int count2;
   private transient float factor;
   private transient float factor2;
   private transient TimeRangeTracker timeRangeTracker = new TimeRangeTracker();
   private transient int count3;
   private transient float factor3;
   private transient int buttonDown;
   public static int count4;

   public float getFactor2() {
      return this.factor2;
   }

   private double resolveDistance(MainMenuParticle mainMenuParticle) {
      return Math.abs(this.getFactor2() - mainMenuParticle.getFactor2()) + Math.abs(this.getFactor3() - mainMenuParticle.getFactor3());
   }

   public void renderArrayList(ArrayList<MainMenuParticle> list, int value, int value2) {
      ScaledResolution scaledRes = new ScaledResolution(Minecraft.getMinecraft());
      
      float amountF = 10.0F;
      float amountF2 = 10.0F;
      MainMenuParticle mainMenuParticle = this;
         if (!(mainMenuParticle.factor2 < -1.0F) && !(this.factor3 < -1.0F)) {
            MainMenuParticle mainMenuParticle2 = this;
            if (mainMenuParticle2.factor2 > scaledRes.getScaledWidth_double() + (1.0)
               || this.factor3 > scaledRes.getScaledHeight_double() + (1.0)) {
               this.hasScaledHeightDouble = true;
            }
         } else {
            this.hasScaledHeightDouble = true;
         }

         amountF = (float)(Math.cos((this.count3 + 90.0F) * (Math.PI + 0.0) / (180.0)) * this.coordVal * (0.6));
         amountF2 = (float)(Math.sin((this.count3 + 90.0F) * (3.141592653589793) / (180.0)) * this.coordVal * (0.6));
         this.timeRangeTracker.updateState();
         boolean enabled = this.timeRangeTracker.canAcceptTime2(20L);
         if (enabled) {
            this.coordVal += 1.0;
            this.timeRangeTracker.updateState3();
         }

         boolean buttonDown = Mouse.isButtonDown(0);
         if (buttonDown || Mouse.isButtonDown(1)) {
            boolean buttonDown2 = Mouse.isButtonDown(0);
            int value3;
            if (buttonDown2) {
               value3 = 1;
            } else {
               boolean buttonDown3 = Mouse.isButtonDown(1);
               value3 = buttonDown3 ? -1 : 0;
            }

            double amountD = value3;
            float amountF3;
            int value4 = (amountF3 = this.factor2 - value) == 0.0F ? 0 : (amountF3 < 0.0F ? -1 : 1);
            if (value4 > 0) {
               this.buttonDown = (int)(this.buttonDown - amountD);
            } else {
               float amountF4;
               int value5 = (amountF4 = this.factor2 - value) == 0.0F ? 0 : (amountF4 < 0.0F ? -1 : 1);
               if (value5 < 0) {
                  this.buttonDown = (int)(this.buttonDown + amountD);
               }
            }

            float amountF5;
            int value6 = (amountF5 = this.factor3 - value2) == 0.0F ? 0 : (amountF5 < 0.0F ? -1 : 1);
            if (value6 > 0) {
               this.count2 = (int)(this.count2 - amountD);
            } else {
               float amountF6;
               int value7 = (amountF6 = this.factor3 - value2) == 0.0F ? 0 : (amountF6 < 0.0F ? -1 : 1);
               if (value7 < 0) {
                  this.count2 = (int)(this.count2 + amountD);
               }
            }
         }

         float factor2 = this.buttonDown + amountF;
         float factor3 = this.count2 + amountF2;
         this.factor2 = factor2;
         this.factor3 = factor3;
         if (list != null) {
            for (MainMenuParticle mainMenuParticle3 : list) {
               if (!mainMenuParticle3.equals(this) && this.resolveDistance(mainMenuParticle3) < 60.0 && mainMenuParticle3 != null) {
                  GL11.glPushMatrix();
                  GL11.glEnable(3042);
                  GL11.glEnable(2848);
                  GL11.glDisable(3553);
                  GL11.glColor4f(0.9F, 0.9F, 0.9F, 0.4F);
                  GL11.glBegin(2);
                  GL11.glVertex2d(factor2, factor3);
                  GL11.glVertex2d(mainMenuParticle3.getFactor2(), mainMenuParticle3.getFactor3());
                  GL11.glEnd();
                  GL11.glEnable(3553);
                  GL11.glDisable(2848);
                  GL11.glDisable(3042);
                  GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                  GL11.glPopMatrix();
               }
            }
         }

         KillAuraChestESP.renderDistance(this.factor2, this.factor3, this.factor, this.color.getRGB());
   }

   private float transformAngle(float amountF, float amountF2) {
      return (float)(amountF + Math.random() * (amountF2 - amountF + 1.0F));
   }

   public boolean isHasScaledHeightDouble() {
      return this.hasScaledHeightDouble;
   }

   public int getCount() {
      return this.count;
   }

   public MainMenuParticle(int buttonDown, int count2, int count) {
      this.buttonDown = buttonDown;
      this.count2 = count2;
      this.factor2 = buttonDown;
      this.factor3 = count2;
      this.count = count;
      this.color = new Color(0.9F, 0.9F, 0.9F, 1.0F);
      this.count3 = (int)this.transformAngle(0.0F, 360.0F);
      this.factor = 1.0F;
   }

   public float getFactor3() {
      return this.factor3;
   }
}
