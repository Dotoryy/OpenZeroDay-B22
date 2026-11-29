package intent.zeroday.audio;


public final class Mp3Equalizer {
   private static int count;
   public static float factor;
   private transient float[] floatValueArray = new float[32];
   public static Mp3Equalizer mp3Equalizer = new Mp3Equalizer();

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void updateAngleArray(float[] floatValArr) {
      
      int value;
      label20: {
         
         this.resetState();
         
         float[] floatValArr2 = floatValArr;
         if (floatValArr.length > 32) {
               value = 32;
               break label20;
            }

            floatValArr2 = floatValArr;

         value = floatValArr2.length;
      }

      int value2 = value;
      int value3 = 0;
      

      while (true) {
         while (value3 < value2) {
            this.floatValueArray[value3] = this.transformAngle(floatValArr[value3]);
            value3++;
         }

         return;

         
      }
   }

   public float[] getAngleArray() {
      float[] floatValArr3 = new float[32];

      for (int idx = 0; idx < 32; idx++) {
         floatValArr3[idx] = this.transformAngle2(this.floatValueArray[idx]);
      }

      return floatValArr3;
   }

   public Mp3Equalizer(float[] floatValArr4) {
      this.updateAngleArray(floatValArr4);
   }

   private float transformAngle(float amountF) {
      if (amountF == Float.NEGATIVE_INFINITY) {
         return amountF;
      } else if (amountF > 1.0F) {
         return 1.0F;
      } else {
         return amountF < -1.0F ? -1.0F : amountF;
      }
   }

   public Mp3Equalizer() {
   }

   public float resolveAngle(int value, float amountF) {
      float amountF2 = 0.0F;
      if (value >= 0 && value < 32) {
         amountF2 = this.floatValueArray[value];
         this.floatValueArray[value] = this.transformAngle(amountF);
      }

      return amountF2;
   }

   public void resetState() {
      for (int idx = 0; idx < 32; idx++) {
         this.floatValueArray[idx] = 0.0F;
      }
   }

   public void updateMp3EqualizerFunction(Mp3EqualizerFunction mp3EqualizerFunction) {
      this.resetState();

      for (int idx = 0; idx < 32; idx++) {
         this.floatValueArray[idx] = this.transformAngle(mp3EqualizerFunction.resolveAngle(idx));
      }
   }

   public float resolveAngle2(int value) {
      float amountF = 0.0F;
      if (value >= 0 && value < 32) {
         amountF = this.floatValueArray[value];
      }

      return amountF;
   }

   public Mp3Equalizer(Mp3EqualizerFunction mp3EqualizerFunction) {
      this.updateMp3EqualizerFunction(mp3EqualizerFunction);
   }

   public void updateMp3Equalizer(Mp3Equalizer mp3Equalizer) {
      if (mp3Equalizer != this) {
         this.updateAngleArray(mp3Equalizer.floatValueArray);
      }
   }

   public int getIndex() {
      return this.floatValueArray.length;
   }

   public float transformAngle2(float amountF) {
      return amountF == Float.NEGATIVE_INFINITY ? 0.0F : (float)Math.pow(2.0, amountF);
   }
}
