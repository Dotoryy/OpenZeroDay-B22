package intent.zeroday.util;
import intent.zeroday.audio.Mp3AudioDecoder;
import intent.zeroday.audio.Mp3BitstreamReader;
import intent.zeroday.audio.Mp3Crc16;
import intent.zeroday.audio.Mp3SynthesisFilter;


import intent.zeroday.audio.Mp3LayerIIDecoder;

public final class GuiShadersWidgetHelper extends Mp3LayerIIDecoder {
   public transient int offsetPx;
   public transient int offsetPx2;
   public transient int[] intValueArray = new int[1];
   public transient float[] floatValueArray;
   public transient float[] floatValueArray31 = new float[]{0.0F};
   public transient float floatValueArray42;
   public transient float floatValueArray43;
   public transient float[] floatValueArray2;
   public transient float floatValueArray44;
   public transient float[] floatValueArray3 = new float[]{0.0F};

   public GuiShadersWidgetHelper(int value) {
      super(value);
      this.floatValueArray2 = new float[]{0.0F};
      this.floatValueArray = new float[3];
   }

   @Override
   public void handleMp3BitstreamReader2(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder, Mp3Crc16 mp3Crc16) {
      int value = this.resolveIndex(mp3AudioDecoder);
      this.count3 = mp3BitstreamReader.transformIndex3(value);
      this.offsetPx = mp3BitstreamReader.transformIndex3(value);
      if (mp3Crc16 != null) {
         mp3Crc16.handleIndex(this.count3, value);
         mp3Crc16.handleIndex(this.offsetPx, value);
      }
   }

   @Override
   public void handleMp3BitstreamReader3(Mp3BitstreamReader mp3BitstreamReader, Mp3Crc16 mp3Crc16) {
      if (this.count3 != 0) {
         this.count2 = mp3BitstreamReader.transformIndex3(2);
         if (mp3Crc16 != null) {
            mp3Crc16.handleIndex(this.count2, 2);
         }
      }

      if (this.offsetPx != 0) {
         this.offsetPx2 = mp3BitstreamReader.transformIndex3(2);
         if (mp3Crc16 != null) {
            mp3Crc16.handleIndex(this.offsetPx2, 2);
         }
      }
   }

   @Override
   public void handleMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder2) {
      
      super.handleMp3BitstreamReader(mp3BitstreamReader, mp3AudioDecoder2);
      if (this.offsetPx != 0) {
         switch (this.offsetPx2) {
            case 0:
               this.floatValueArray44 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               this.floatValueArray43 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               this.floatValueArray42 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               break;
            case 1:
               this.floatValueArray44 = this.floatValueArray43 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               this.floatValueArray42 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               break;
            case 2:
               this.floatValueArray44 = this.floatValueArray43 = this.floatValueArray42 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               break;
            case 3:
               this.floatValueArray44 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
               this.floatValueArray43 = this.floatValueArray42 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
         }

         this.handleMp3AudioDecoder(mp3AudioDecoder2, this.offsetPx, 1, this.floatValueArray31, this.intValueArray, this.floatValueArray3, this.floatValueArray2);
      }
   }

   @Override
   public boolean canAcceptMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader) {
      boolean enabled = super.canAcceptMp3BitstreamReader(mp3BitstreamReader);
      if (this.offsetPx != 0) {
         if (this.floatValueArray7[1] != null) {
            int value = mp3BitstreamReader.transformIndex3(this.intValueArray[0]);
            value += value << 1;
            float[] floatValArr = this.floatValueArray;
            float[] floatValArr2 = this.floatValueArray7[1];
            int value2 = 0;
            int value3 = value;
            floatValArr[value2] = floatValArr2[value3];
            value3++;
            floatValArr[++value2] = floatValArr2[value3];
            value3++;
            floatValArr[++value2] = floatValArr2[value3];
         } else {
            this.floatValueArray[0] = (float)(mp3BitstreamReader.transformIndex3(this.intValueArray[0]) * this.floatValueArray31[0] - (1.0));
            this.floatValueArray[1] = (float)(mp3BitstreamReader.transformIndex3(this.intValueArray[0]) * this.floatValueArray31[0] - (1.0));
            this.floatValueArray[2] = (float)(mp3BitstreamReader.transformIndex3(this.intValueArray[0]) * this.floatValueArray31[0] - (1.0));
         }
      }

      return enabled;
   }

   @Override
   public boolean canAcceptIndex(int value, Mp3SynthesisFilter mp3SynthesisFilter, Mp3SynthesisFilter mp3SynthesisFilter2) {
      boolean enabled = super.canAcceptIndex(value, mp3SynthesisFilter, mp3SynthesisFilter2);
      if (this.offsetPx != 0 && value != 1) {
         float amountF = this.floatValueArray[this.floatValueArray242 - 1];
         if (this.floatValueArray7[1] == null) {
            amountF = (amountF + this.floatValueArray2[0]) * this.floatValueArray3[0];
         }

         if (this.count <= 4) {
            amountF *= this.floatValueArray44;
         } else if (this.count <= 8) {
            amountF *= this.floatValueArray43;
         } else {
            amountF *= this.floatValueArray42;
         }

         if (value == 0) {
            mp3SynthesisFilter2.handleAngle(amountF, this.count4);
         } else {
            mp3SynthesisFilter.handleAngle(amountF, this.count4);
         }
      }

      return enabled;
   }
}
