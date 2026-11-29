package intent.zeroday.util;

import net.minecraft.client.Minecraft;

public final class SuperheroFXHelper {
   public transient float factor;
   public transient float factor2;
   public transient float factor3;

   public float getAngle() {
      return this.factor2 * Minecraft.getMinecraft().timer.elapsedPartialTicks + this.factor * (1.0F - Minecraft.getMinecraft().timer.elapsedPartialTicks);
   }

   public void updateAngle(float factor3) {
      this.factor3 = factor3;
      this.factor = this.factor2 = factor3;
   }

   public void handleAngle(float factor3, float amountF) {
      this.factor3 = factor3;
      
      this.factor = this.factor2;
      if (this.factor2 < factor3) {
         this.factor2 += amountF;
         this.factor2 = Math.min(this.factor2, factor3);
      } else if (this.factor2 > factor3) {
         this.factor2 -= amountF;
         this.factor2 = Math.max(this.factor2, factor3);
      }
   }
}
