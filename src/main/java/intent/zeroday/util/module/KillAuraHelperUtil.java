package intent.zeroday.util.module;

import java.util.Random;

public final class KillAuraHelperUtil {
   public transient float factor;
   public transient float factor2;
   public transient float factor3;
   public transient float factor4;
   public transient float factor5;
   public transient float factor6;
   public transient float factor7;
   public transient float factor8;
   public transient float factor9;
   public transient float factor10;
   public transient float factor11;
   public transient float factor12;
   public transient boolean active;
   public transient float factor13;

   public float getAngle() {
      
      float amountF = this.factor3 / this.factor13;
      
      float amountF2 = amountF;
      if (amountF >= 1.0F) {
            return this.factor5 * amountF;
         }

         amountF2 = this.factor5;

      return amountF2;
   }

   public void updateState() {
      if (!this.active) {
         this.factor3 = (float)(
            this.factor3 + ((this.factor13 - this.factor3) / (this.factor8 * 4.0F) + (0.5))
         );
         float amountF = this.factor3 / this.factor13;
         if (amountF >= 1.0F) {
            this.active = true;
         }

         this.factor10 = this.factor2;
         this.factor7 = this.factor12;
         this.factor11 = this.factor9;
         this.factor9 = this.getAngle();
         this.factor2 = (float)(amountF * this.factor13 * Math.cos(Math.toRadians(this.factor4)));
         this.factor12 = (float)(amountF * this.factor13 * Math.sin(Math.toRadians(this.factor4)));
      }
   }

   public KillAuraHelperUtil(float factor6, float amountF, float amountF2) {
      this.factor6 = factor6;
      this.factor = amountF / amountF2;
      this.factor4 = new Random().nextInt(180) + 90;
      this.factor5 = -15 + new Random().nextInt(30);
      this.factor8 = (1.0F - this.factor) * 5.0F + 1.0F;
      this.factor13 = 70.0F + (1.0F - this.factor) * 30.0F;
   }
}
