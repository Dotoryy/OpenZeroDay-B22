package intent.zeroday.audio;


public final class Mp3SampleBuffer extends Mp3OutputBuffer {
   private transient int count3;
   private transient short[] shortValArray = new short[2304];
   private transient int[] intValueArray = new int[2];
   private transient int count4;

   @Override
   public void handleIndex2(int value, short shortData) {
      this.shortValArray[this.intValueArray[value]] = shortData;
      this.intValueArray[value] = this.intValueArray[value] + this.count3;
   }

   public int getIndex() {
      return this.intValueArray[0];
   }

   public short[] getShortValArray() {
      return this.shortValArray;
   }

   @Override
   public void resetState3() {
      for (int idx = 0; idx < this.count3; idx++) {
         this.intValueArray[idx] = (short)idx;
      }
   }

   @Override
   public void resetState2() {
   }

   @Override
   public void resetState() {
   }

   @Override
   public void handleIndex(int value, float[] floatValArr) {
      
      int value2 = this.intValueArray[value];
      for (int idx = 0; idx < 32; value2 += this.count3) {
            float amountF = floatValArr[idx++];
            amountF = amountF > 32767.0F ? 32767.0F : (amountF < -32767.0F ? -32767.0F : amountF);
            short shortData = (short)amountF;
            this.shortValArray[value2] = shortData;
         }

         this.intValueArray[value] = value2;
   }

   public Mp3SampleBuffer(int count4, int count3) {
      this.count3 = count3;
      this.count4 = count4;

      for (int idx = 0; idx < count3; idx++) {
         this.intValueArray[idx] = (short)idx;
      }
   }

   public int getCount3() {
      return this.count3;
   }

   @Override
   public void updateIndex(int value) {
   }

   public int getCount4() {
      return this.count4;
   }
}
