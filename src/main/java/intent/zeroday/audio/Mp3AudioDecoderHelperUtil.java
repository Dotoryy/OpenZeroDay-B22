package intent.zeroday.audio;


public class Mp3AudioDecoderHelperUtil extends Mp3AudioDecoderHelper {
   public transient float floatValueArray43;
   public transient int count3;
   public transient int count4;
   public static float[] floatValueArray = new float[]{
      0.0F,
      0.6666667F,
      0.2857143F,
      0.13333334F,
      0.06451613F,
      0.031746034F,
      0.015748031F,
      0.007843138F,
      0.0039138943F,
      0.0019550342F,
      9.770396E-4F,
      4.884005E-4F,
      2.4417043E-4F,
      1.2207776E-4F,
      6.103702E-5F
   };
   public transient int count5;
   public transient int count6;
   public transient float floatValueArray5;
   public static float[] floatValueArray2 = new float[]{
      0.0F,
      -0.6666667F,
      -0.8571429F,
      -0.9333334F,
      -0.9677419F,
      -0.98412704F,
      -0.992126F,
      -0.9960785F,
      -0.99804306F,
      -0.9990225F,
      -0.9995115F,
      -0.99975586F,
      -0.9998779F,
      -0.99993896F,
      -0.9999695F
   };
   public transient float floatValueArray23;
   public transient float factor2;

   public Mp3AudioDecoderHelperUtil(int count3) {
      this.count3 = count3;
      this.count5 = 0;
   }

   @Override
   public boolean canAcceptIndex(int value, Mp3SynthesisFilter mp3SynthesisFilter, Mp3SynthesisFilter mp3SynthesisFilter2) {
      
      int count4 = this.count4;
      if (this.count4 != 0 && value != 2) {
            float amountF = (this.factor2 * this.floatValueArray5 + this.floatValueArray23) * this.floatValueArray43;
            mp3SynthesisFilter.handleAngle(amountF, this.count3);
         }

         count4 = 1;

      return (((count4) & 1) != 0);
   }

   @Override
   public boolean canAcceptMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader) {
      if (this.count4 != 0) {
         this.factor2 = mp3BitstreamReader.transformIndex3(this.count6);
      }

      if (++this.count5 == 12) {
         this.count5 = 0;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void handleMp3BitstreamReader2(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder, Mp3Crc16 mp3Crc16) throws DecoderHelper {
      
      
      if ((this.count4 = mp3BitstreamReader.transformIndex3(4)) == 15) {
         throw new DecoderHelper(514, null);
      }

      label28: {
         Mp3Crc16 mp3Crc2 = mp3Crc16;
         Mp3Crc16 mp3Crc3;
         if (mp3Crc2 == null) {
               break label28;
            }

            mp3Crc3 = mp3Crc16;

         mp3Crc3.handleIndex(this.count4, 4);
      }

      Mp3AudioDecoderHelperUtil mp3AudioDecoderHelperUti = this;
      Mp3AudioDecoderHelperUtil mp3AudioDecoderHelperUti2;
      if (mp3AudioDecoderHelperUti.count4 == 0) {
            return;
         }

         this.count6 = this.count4 + 1;
         this.floatValueArray5 = floatValueArray[this.count4];
         mp3AudioDecoderHelperUti2 = this;

      mp3AudioDecoderHelperUti2.floatValueArray23 = floatValueArray2[this.count4];
   }

   @Override
   public void handleMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder2) {
      if (this.count4 != 0) {
         this.floatValueArray43 = floatValueArray4[mp3BitstreamReader.transformIndex3(6)];
      }
   }
}
