package intent.zeroday.audio;

public final class Mp3ScaleFactorBand {
   public transient int[] intValueArray;
   public transient int[] intValueArray2;

   public Mp3ScaleFactorBand(int[] intValArr, int[] intValArr2) {
      this.intValueArray = intValArr;
      this.intValueArray2 = intValArr2;
   }

   public Mp3ScaleFactorBand() {
      this.intValueArray = new int[23];
      this.intValueArray2 = new int[14];
   }
}
