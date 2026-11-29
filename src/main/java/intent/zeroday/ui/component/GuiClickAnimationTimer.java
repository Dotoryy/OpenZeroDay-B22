package intent.zeroday.ui.component;

import intent.zeroday.ui.anim.AnimationTimer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;

public class GuiClickAnimationTimer {
   private transient int offsetPx;
   public transient double coordVal;
   public transient double debugFPS;
   public transient int offsetPx2;
   public transient int offsetPx3;
   public transient double coordVal2;
   private transient int offsetPx4;
   private transient int offsetPx5;
   public transient int offsetPx6;
   private transient boolean expanded;
   private transient int offsetPx7;
   public transient AnimationTimer animationTimer2 = new AnimationTimer();
   public static boolean activeState;
   private transient int offsetPx8;
   public transient double coordVal3;
   public static boolean activeState2;
   private transient int offsetPx9;
   public transient boolean expanded2;
   public static int offsetPx10;
   public transient double debugFPS2;
   public transient double coordVal4;
   private transient int offsetPx11;
   public transient int offsetPx12;

   public void updateFontRenderer(FontRenderer font) {
   }

   public int getOffsetPx() {
      return this.offsetPx;
   }

   public boolean isExpanded() {
      return this.expanded;
   }

   public int getOffsetPx9() {
      return this.offsetPx9;
   }

   public void setExpanded(boolean expanded) {
      this.expanded = expanded;
   }

   public void updateAngle(float amountF) {
   }

   public void resetState() {
   }

   public void setOffsetPx8(int offsetPx8) {
      this.offsetPx8 = offsetPx8;
   }

   public void setExpanded2(boolean expanded2) {
      this.expanded2 = expanded2;
   }

   public void handleIndex(int value, int value2) {
      
      int value3 = ((this.expanded2) ? 1 : 0);
      if (!this.expanded2) {
            return;
         }

         value3 = value - this.offsetPx3;

      int value4 = value3;
      int value5 = value2 - this.offsetPx12;
      double debugFPS = this.debugFPS;
      double amountD = value4 - this.debugFPS;
      Minecraft.getMinecraft();
      this.debugFPS = debugFPS + (amountD / (4 * Minecraft.getDebugFPS() * (0.04)) + (0.001));
      debugFPS = this.debugFPS2;
      amountD = value5 - this.debugFPS2;
      Minecraft.getMinecraft();
      this.debugFPS2 = debugFPS + (amountD / (4 * Minecraft.getDebugFPS() * (0.04)) + (0.001));
      this.setOffsetPx8((int)this.debugFPS);
      this.setOffsetPx9((int)this.debugFPS2);
   }

   public int getOffsetPx92() {
      return this.offsetPx9;
   }

   public boolean canAcceptIndex(int value, int value2) {
      
      int value3 = value;
      if (value >= this.offsetPx8
            && value <= this.offsetPx8 + this.offsetPx
            && value2 >= this.offsetPx9
            && value2 <= this.offsetPx9 + this.offsetPx11) {
            return true;
         }

         value3 = 0;

      return (((value3) & 1) != 0);
   }

   public void setOffsetPx9(int offsetPx9) {
      this.offsetPx9 = offsetPx9;
   }

   public int getOffsetPx8() {
      return this.offsetPx8;
   }
}
