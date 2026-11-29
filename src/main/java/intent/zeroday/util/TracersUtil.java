package intent.zeroday.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;

public final class TracersUtil {
   public static final void handleIndex(int value, int value2, int value3, int value4, int value5, int value6, int value7) {
      
      
      Gui.processInt14(value + value7, value2 + value7, value3 - value7, value4 - value7, value6);
      Gui.processInt14(value, value2, value + value7, value4, value5);
      Gui.processInt14(value + value7, value2, value3, value2 + value7, value5);
      Gui.processInt14(value + value7, value4 - value7, value3, value4, value5);
      Gui.processInt14(value3 - value7, value2 + value7, value3, value4 - value7, value5);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final void renderIndex(int value, int value2, double amountD, int value3) {
      float amountF = (value3 >> 24 & 0xFF) / 255.0F;
      Entity[] entityArr = null;
      float amountF2 = (value3 >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value3 >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value3 & 0xFF) / 255.0F;
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glEnable(2848);
      Entity[] entityArr2 = entityArr;
      GL11.glBlendFunc(770, 771);
      GL11.glColor4f(amountF2, amountF3, amountF4, amountF);
      GL11.glBegin(6);
      int value4 = 0;
      int value5;
      if (value4 > 360) {
         GL11.glEnd();
         GL11.glDisable(2848);
         GL11.glEnable(3553);
         value5 = 3042;
         if (entityArr2 == null) {
            GL11.glDisable(3042);
            return;
         }
      } else {
         value5 = value4;
      }

      while (true) {
         double amountD2 = Math.sin(value5 * (3.141592653589793) / (180.0)) * amountD;
         double amountD3 = Math.cos(value4 * (3.141592653589793) / (180.0)) * amountD;
         GL11.glVertex2d(value + amountD2, value2 + amountD3);
         if (++value4 > 360) {
            GL11.glEnd();
            GL11.glDisable(2848);
            GL11.glEnable(3553);
            value5 = 3042;
            GL11.glDisable(3042);
               return;
         } else {
            value5 = value4;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final void renderIndex2(int value, int value2, double amountD, int value3) {
      float amountF = (value3 >> 24 & 0xFF) / 255.0F;
      Entity[] entityArr3 = null;
      float amountF2 = (value3 >> 16 & 0xFF) / 255.0F;
      Entity[] entityArr4 = entityArr3;
      float amountF3 = (value3 >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value3 & 0xFF) / 255.0F;
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glEnable(2848);
      GL11.glBlendFunc(770, 771);
      GL11.glColor4f(amountF2, amountF3, amountF4, amountF);
      GL11.glBegin(2);
      int value4 = 0;
      int value5;
      if (value4 > 360) {
         GL11.glEnd();
         GL11.glDisable(2848);
         GL11.glEnable(3553);
         value5 = 3042;
         if (entityArr4 == null) {
            GL11.glDisable(3042);
            return;
         }
      } else {
         value5 = value4;
      }

      while (true) {
         double amountD2 = Math.sin(value5 * (3.141592653589793) / (180.0)) * amountD;
         double amountD3 = Math.cos(value4 * (3.141592653589793) / (180.0)) * amountD;
         GL11.glVertex2d(value + amountD2, value2 + amountD3);
         if (++value4 > 360) {
            GL11.glEnd();
            GL11.glDisable(2848);
            GL11.glEnable(3553);
            value5 = 3042;
            GL11.glDisable(3042);
               return;
         } else {
            value5 = value4;
         }
      }
   }

   public static final void renderDistance(double posX, double posY, double posZ, float left, float top, float right, float bottom, float amountF) {
      GL11.glPushMatrix();
      GL11.glEnable(3042);
      GL11.glEnable(2848);
      GL11.glDisable(2929);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(amountF);
      GL11.glColor4f(left, top, right, bottom);
      GL11.glBegin(2);
      GL11.glVertex3d(0.0, 0.0 + Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0);
      GL11.glVertex3d(posX, posY, posZ);
      GL11.glEnd();
      GL11.glDisable(3042);
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDisable(2848);
      GL11.glDisable(3042);
      GL11.glPopMatrix();
   }
}
