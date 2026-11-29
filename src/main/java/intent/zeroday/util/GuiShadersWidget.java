package intent.zeroday.util;
import intent.zeroday.audio.Mp3AudioDecoder;
import intent.zeroday.audio.Mp3BitstreamReader;
import intent.zeroday.audio.Mp3Crc16;
import intent.zeroday.audio.Mp3SynthesisFilter;


import intent.zeroday.audio.Mp3LayerIIDecoder;

public final class GuiShadersWidget extends Mp3LayerIIDecoder {
   public transient float floatValueArray42;
   public transient int offsetPx;
   public transient float floatValueArray43;
   public transient float floatValueArray44;

   @Override
   public void handleMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder) {
      if (this.count3 != 0) {
         super.handleMp3BitstreamReader(mp3BitstreamReader, mp3AudioDecoder);
         switch (this.offsetPx) {
            case 0:
               this.floatValueArray43 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               this.floatValueArray42 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               this.floatValueArray44 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               break;
            case 1:
               this.floatValueArray43 = this.floatValueArray42 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               this.floatValueArray44 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               break;
            case 2:
               this.floatValueArray43 = this.floatValueArray42 = this.floatValueArray44 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               break;
            case 3:
               this.floatValueArray43 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               this.floatValueArray42 = this.floatValueArray44 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
         }
      }
   }

   @Override
   public void handleMp3BitstreamReader2(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder2, Mp3Crc16 mp3Crc16) {
      
      super.handleMp3BitstreamReader2(mp3BitstreamReader, mp3AudioDecoder2, mp3Crc16);
   }

   @Override
   public void handleMp3BitstreamReader3(Mp3BitstreamReader mp3BitstreamReader, Mp3Crc16 mp3Crc16) {
      if (this.count3 != 0) {
         this.count2 = mp3BitstreamReader.transformIndex3(2);
         this.offsetPx = mp3BitstreamReader.transformIndex3(2);
         if (mp3Crc16 != null) {
            mp3Crc16.handleIndex(this.count2, 2);
            mp3Crc16.handleIndex(this.offsetPx, 2);
         }
      }
   }

   @Override
   public boolean canAcceptMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader) {
      return super.canAcceptMp3BitstreamReader(mp3BitstreamReader);
   }

   @Override
   public boolean canAcceptIndex(int value, Mp3SynthesisFilter mp3SynthesisFilter, Mp3SynthesisFilter mp3SynthesisFilter2) {
      
      if (this.count3 != 0) {
         float amountF = this.floatValueArray9[this.floatValueArray242];
         if (this.floatValueArray7[0] == null) {
            amountF = (amountF + this.floatValueArray23[0]) * this.floatValueArray17[0];
         }

         if (value == 0) {
            float amountF2 = amountF;
            if (this.count <= 4) {
               amountF *= this.floatValueArray45;
               amountF2 *= this.floatValueArray43;
            } else if (this.count <= 8) {
               amountF *= this.floatValueArray46;
               amountF2 *= this.floatValueArray42;
            } else {
               amountF *= this.floatValueArray47;
               amountF2 *= this.floatValueArray44;
            }

            mp3SynthesisFilter.handleAngle(amountF, this.count4);
            mp3SynthesisFilter2.handleAngle(amountF2, this.count4);
         } else if (value == 1) {
            if (this.count <= 4) {
               amountF *= this.floatValueArray45;
            } else if (this.count <= 8) {
               amountF *= this.floatValueArray46;
            } else {
               amountF *= this.floatValueArray47;
            }

            mp3SynthesisFilter.handleAngle(amountF, this.count4);
         } else {
            if (this.count <= 4) {
               amountF *= this.floatValueArray43;
            } else if (this.count <= 8) {
               amountF *= this.floatValueArray42;
            } else {
               amountF *= this.floatValueArray44;
            }

            mp3SynthesisFilter.handleAngle(amountF, this.count4);
         }
      }

      return ++this.floatValueArray242 == 3;
   }

   public GuiShadersWidget(int value) {
      super(value);
   }
}
