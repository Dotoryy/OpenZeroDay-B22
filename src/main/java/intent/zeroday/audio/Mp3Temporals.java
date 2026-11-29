package intent.zeroday.audio;


public final class Mp3Temporals {
   private transient int count;
   private transient int[] intValueArray = new int[32768];
   private transient int count2;
   private transient int intValueArray2;
   private transient int intValueArray3 = 0;
   private static int count3;
   private static int count4;

   public int transformIndex(int value) {
      
      this.count += value;
      int value2 = 0;
      int intValueArray2 = this.intValueArray2;
      if (intValueArray2 + value < 32768) {
         while (value-- > 0) {
            value2 <<= 1;
            value2 |= this.intValueArray[intValueArray2++] != 0 ? 1 : 0;
         }
      } else {
         while (value-- > 0) {
            value2 <<= 1;
            value2 |= this.intValueArray[intValueArray2] != 0 ? 1 : 0;
            intValueArray2 = intValueArray2 + 1 & 32767;
         }
      }

      this.intValueArray2 = intValueArray2;
      return value2;
   }

   public void updateIndex(int value) {
      
      int intValueArray3 = this.intValueArray3;
      
      this.intValueArray[intValueArray3++] = value & 128;
      this.intValueArray[intValueArray3++] = value & 64;
      this.intValueArray[intValueArray3++] = value & 32;
      this.intValueArray[intValueArray3++] = value & 16;
      this.intValueArray[intValueArray3++] = value & 8;
      this.intValueArray[intValueArray3++] = value & 4;
      this.intValueArray[intValueArray3++] = value & 2;
      Mp3Temporals mp3Temporals = this;
      this.intValueArray[intValueArray3++] = value & 1;
         if (intValueArray3 == 32768) {
            this.intValueArray3 = 0;
            return;
         }

         mp3Temporals = this;

      mp3Temporals.intValueArray3 = intValueArray3;
   }

   public int getIndex() {
      this.count++;
      int value = this.intValueArray[this.intValueArray2];
      this.intValueArray2 = this.intValueArray2 + 1 & 32767;
      return value;
   }

   public Mp3Temporals() {
      this.count = 0;
      this.intValueArray2 = 0;
   }

   public void updateIndex2(int value) {
      this.count -= value;
      this.intValueArray2 -= value;
      if (this.intValueArray2 < 0) {
         this.intValueArray2 += 32768;
      }
   }

   public void updateIndex3(int value) {
      int value2 = value << 3;
      this.count -= value2;
      this.intValueArray2 -= value2;
      if (this.intValueArray2 < 0) {
         this.intValueArray2 += 32768;
      }
   }

   public int getCount() {
      return this.count;
   }
}
