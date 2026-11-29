package intent.zeroday.audio;


public final class Mp3AudioDecoderHelperEntry extends Mp3AudioDecoderHelperUtil {
   public transient float floatValueArray42;

   @Override
   public boolean canAcceptMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader) {
      return super.canAcceptMp3BitstreamReader(mp3BitstreamReader);
   }

   @Override
   public void handleMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder) {
      if (this.count4 != 0) {
         this.floatValueArray43 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
         this.floatValueArray42 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
      }
   }

   public Mp3AudioDecoderHelperEntry(int value) {
      super(value);
   }

   @Override
   public void handleMp3BitstreamReader2(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder2, Mp3Crc16 mp3Crc16) throws DecoderHelper {
      
      super.handleMp3BitstreamReader2(mp3BitstreamReader, mp3AudioDecoder2, mp3Crc16);
   }

   @Override
   public boolean canAcceptIndex(int value, Mp3SynthesisFilter mp3SynthesisFilter, Mp3SynthesisFilter mp3SynthesisFilter2) {
      
      if (this.count4 != 0) {
         this.factor2 = this.factor2 * this.floatValueArray5 + this.floatValueArray23;
         if (value == 0) {
            float amountF = this.factor2 * this.floatValueArray43;
            float amountF2 = this.factor2 * this.floatValueArray42;
            mp3SynthesisFilter.handleAngle(amountF, this.count3);
            mp3SynthesisFilter2.handleAngle(amountF2, this.count3);
         } else if (value == 1) {
            float amountF3 = this.factor2 * this.floatValueArray43;
            mp3SynthesisFilter.handleAngle(amountF3, this.count3);
         } else {
            float amountF4 = this.factor2 * this.floatValueArray42;
            mp3SynthesisFilter.handleAngle(amountF4, this.count3);
         }
      }

      return true;
   }
}
