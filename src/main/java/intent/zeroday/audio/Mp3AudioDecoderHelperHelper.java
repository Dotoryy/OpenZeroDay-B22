package intent.zeroday.audio;


public final class Mp3AudioDecoderHelperHelper extends Mp3AudioDecoderHelperUtil {
   public transient float floatValueArray42;
   public transient float floatValueArray22;
   public transient float floatValueArray3;
   public transient float factor;
   public transient int count;
   public transient int count2;

   @Override
   public boolean canAcceptIndex(int value, Mp3SynthesisFilter mp3SynthesisFilter, Mp3SynthesisFilter mp3SynthesisFilter2) {
      super.canAcceptIndex(value, mp3SynthesisFilter, mp3SynthesisFilter2);
      if (this.count != 0 && value != 1) {
         float amountF = (this.factor * this.floatValueArray3 + this.floatValueArray22) * this.floatValueArray42;
         if (value == 0) {
            mp3SynthesisFilter2.handleAngle(amountF, this.count3);
         } else {
            mp3SynthesisFilter.handleAngle(amountF, this.count3);
         }
      }

      return true;
   }

   @Override
   public boolean canAcceptMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader) {
      boolean enabled = super.canAcceptMp3BitstreamReader(mp3BitstreamReader);
      if (this.count != 0) {
         this.factor = mp3BitstreamReader.transformIndex3(this.count2);
      }

      return enabled;
   }

   public Mp3AudioDecoderHelperHelper(int value) {
      super(value);
   }

   @Override
   public void handleMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder) {
      if (this.count4 != 0) {
         this.floatValueArray43 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
      }

      if (this.count != 0) {
         this.floatValueArray42 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
      }
   }

   @Override
   public void handleMp3BitstreamReader2(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder2, Mp3Crc16 mp3Crc16) throws DecoderHelper {
      
      this.count4 = mp3BitstreamReader.transformIndex3(4);
      
      Mp3AudioDecoderHelperHelper mp3AudioDecoderHelperHel = this;
      Mp3AudioDecoderHelperHelper mp3AudioDecoderHelperHel2;
      mp3AudioDecoderHelperHel.count = mp3BitstreamReader.transformIndex3(4);
         if (mp3Crc16 != null) {
            mp3Crc16.handleIndex(this.count4, 4);
            mp3Crc16.handleIndex(this.count, 4);
         }

         mp3AudioDecoderHelperHel2 = this;

      int count4 = mp3AudioDecoderHelperHel2.count4;
      int count;
      if (count4 != 0) {
            this.count6 = this.count4 + 1;
            this.floatValueArray5 = floatValueArray[this.count4];
            this.floatValueArray23 = floatValueArray2[this.count4];
         }

         count = this.count;

      if (count != 0) {
         this.count2 = this.count + 1;
         this.floatValueArray3 = floatValueArray[this.count];
         this.floatValueArray22 = floatValueArray2[this.count];
      }
   }
}
