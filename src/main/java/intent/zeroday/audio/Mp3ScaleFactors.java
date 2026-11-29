package intent.zeroday.audio;

public final class Mp3ScaleFactors {
   public transient int[] intValueArray;
   public transient int[] intValueArray2;
   public transient Mp3Layer3Decoder mp3Layer3Decoder;

   public Mp3ScaleFactors(Mp3Layer3Decoder mp3Layer3Decoder) {
      this.mp3Layer3Decoder = mp3Layer3Decoder;
      
      this.intValueArray2 = new int[5];
      this.intValueArray = new int[3];
   }

   public Mp3ScaleFactors(Mp3Layer3Decoder mp3Layer3Decoder, int[] intValArr, int[] intValArr2) {
      this.mp3Layer3Decoder = mp3Layer3Decoder;
      
      this.intValueArray2 = intValArr;
      this.intValueArray = intValArr2;
   }
}
