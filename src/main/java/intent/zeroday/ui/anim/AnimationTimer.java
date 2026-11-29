package intent.zeroday.ui.anim;

import net.minecraft.client.Minecraft;

public final class AnimationTimer {
   public transient float prevValue;
   public transient float targetValue;
   public transient float currentValue;

   public float getOutput() {
      return this.currentValue * Minecraft.getMinecraft().timer.elapsedPartialTicks + this.prevValue * (1.0F - Minecraft.getMinecraft().timer.elapsedPartialTicks);
   }

   public void interpolate(float targetValue, float amountF) {
      this.targetValue = targetValue;
      this.prevValue = this.currentValue;
      this.currentValue = this.currentValue + (targetValue - this.currentValue) / amountF;
   }

   public void setImmediate(float currentValue) {
      this.targetValue = this.prevValue = this.currentValue = currentValue;
   }
}
