package intent.zeroday.audio;


public abstract class Mp3OutputBuffer {
   public static int count;
   public static int count2;

   public abstract void resetState();

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void handleIndex(int value, float[] floatValArr) {
      
      int value2 = 0;
      if ((value2 < 32)) {
         do {
            short shortData = this.resolveShort(floatValArr[value2++]);
            this.handleIndex2(value, shortData);
         } while (value2 < 32);
      }
   }

   public abstract void handleIndex2(int value, short shortData);

   public abstract void resetState2();

   private final short resolveShort(float amountF) {
      

      float amountF2;
      int value = (amountF2 = amountF - 32767.0F) == 0.0F ? 0 : (amountF2 < 0.0F ? -1 : 1);
      short shortData;
      if (value > 0) {
         shortData = 32767;
      } else {
         float amountF3;
         int value2 = (amountF3 = amountF - -32768.0F) == 0.0F ? 0 : (amountF3 < 0.0F ? -1 : 1);
         shortData = value2 < 0 ? -32768 : (short)amountF;
      }

      return shortData;
   }

   public abstract void resetState3();

   public abstract void updateIndex(int value);
}
