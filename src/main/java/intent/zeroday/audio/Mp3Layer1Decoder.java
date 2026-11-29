package intent.zeroday.audio;


public class Mp3Layer1Decoder implements Mp3FrameDecoder {
   public transient Mp3SynthesisFilter mp3SynthesisFilter;
   public transient int count;
   public transient Mp3OutputBuffer mp3OutputBuffer;
   public transient Mp3BitstreamReader mp3BitstreamReader;
   public transient int mp3AudioDecoder2;
   public transient int mp3AudioDecoder3;
   public transient Mp3SynthesisFilter mp3SynthesisFilter2;
   public transient Mp3Crc16 mp3Crc16 = null;
   public transient Mp3AudioDecoderHelper[] mp3AudioDecoderHelperArray;
   public transient Mp3AudioDecoder mp3AudioDecoder;

   public void handleMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder2, Mp3SynthesisFilter mp3SynthesisFilter2, Mp3SynthesisFilter mp3SynthesisFilter, Mp3OutputBuffer mp3OutputBuffer, int count) {
      this.mp3BitstreamReader = mp3BitstreamReader;
      this.mp3AudioDecoder = mp3AudioDecoder2;
      this.mp3SynthesisFilter2 = mp3SynthesisFilter2;
      this.mp3SynthesisFilter = mp3SynthesisFilter;
      this.mp3OutputBuffer = mp3OutputBuffer;
      this.count = count;
   }

   protected void updateState4() {
      for (int idx = 0; idx < this.mp3AudioDecoder3; idx++) {
         this.mp3AudioDecoderHelperArray[idx].handleMp3BitstreamReader(this.mp3BitstreamReader, this.mp3AudioDecoder);
      }
   }

   protected void updateState3() {
   }

   public Mp3Layer1Decoder() {
      this.mp3Crc16 = new Mp3Crc16();
   }

   @Override
   public void updateState() throws DecoderHelper {
      
      this.mp3AudioDecoder3 = this.mp3AudioDecoder.getCount22();
      this.mp3AudioDecoderHelperArray = new Mp3AudioDecoderHelper[32];
      this.mp3AudioDecoder2 = this.mp3AudioDecoder.getCount11();
      this.updateState2();
      this.updateState6();
      this.updateState3();
      if (this.mp3Crc16 != null || this.mp3AudioDecoder.isActive()) {
         this.updateState4();
         this.updateState5();
      }
   }

   protected void updateState2() {
      
      if (this.mp3AudioDecoder2 == 3) {
         for (int idx = 0; idx < this.mp3AudioDecoder3; idx++) {
            this.mp3AudioDecoderHelperArray[idx] = new Mp3AudioDecoderHelperUtil(idx);
         }
      } else if (this.mp3AudioDecoder2 == 1) {
         int value;
         for (value = 0; value < this.mp3AudioDecoder.getCount7(); value++) {
            this.mp3AudioDecoderHelperArray[value] = new Mp3AudioDecoderHelperHelper(value);
         }

         while (value < this.mp3AudioDecoder3) {
            this.mp3AudioDecoderHelperArray[value] = new Mp3AudioDecoderHelperEntry(value);
            value++;
         }
      } else {
         for (int idx2 = 0; idx2 < this.mp3AudioDecoder3; idx2++) {
            this.mp3AudioDecoderHelperArray[idx2] = new Mp3AudioDecoderHelperHelper(idx2);
         }
      }
   }

   protected void updateState5() {
      boolean enabled = false;
      boolean enabled2 = false;
      int count11 = this.mp3AudioDecoder.getCount11();

      do {
         for (int idx = 0; idx < this.mp3AudioDecoder3; idx++) {
            enabled = this.mp3AudioDecoderHelperArray[idx].canAcceptMp3BitstreamReader(this.mp3BitstreamReader);
         }

         do {
            for (int idx2 = 0; idx2 < this.mp3AudioDecoder3; idx2++) {
               enabled2 = this.mp3AudioDecoderHelperArray[idx2].canAcceptIndex(this.count, this.mp3SynthesisFilter2, this.mp3SynthesisFilter);
            }

            this.mp3SynthesisFilter2.updateMp3OutputBuffer4(this.mp3OutputBuffer);
            if (this.count == 0 && count11 != 3) {
               this.mp3SynthesisFilter.updateMp3OutputBuffer4(this.mp3OutputBuffer);
            }
         } while (!enabled2);
      } while (!enabled);
   }

   protected void updateState6() throws DecoderHelper {
      
      

      for (int idx = 0; idx < this.mp3AudioDecoder3; idx++) {
         this.mp3AudioDecoderHelperArray[idx].handleMp3BitstreamReader2(this.mp3BitstreamReader, this.mp3AudioDecoder, this.mp3Crc16);
      }
   }
}
