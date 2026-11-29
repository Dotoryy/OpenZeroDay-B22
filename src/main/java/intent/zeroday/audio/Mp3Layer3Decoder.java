package intent.zeroday.audio;


public final class Mp3Layer3Decoder implements Mp3FrameDecoder {
   private transient int count;
   public static float[] floatValueArray = getAngleArray();
   private transient Mp3SubbandState[] mp3SubbandStateArray;
   private transient int mp3AudioDecoder2;
   public transient double coordVal;
   public transient Mp3ScaleFactors mp3ScaleFactors;
   private transient float[] floatValueArray2;
   private static float[] floatValueArray3 = new float[]{
      -0.51449573F, -0.47173196F, -0.31337744F, -0.1819132F, -0.09457419F, -0.040965583F, -0.014198569F, -0.0036999746F
   };
   private transient int count2;
   private transient Mp3SynthesisFilter mp3SynthesisFilter;
   private transient Mp3OutputBuffer mp3OutputBuffer;
   private static int[][] intValueArray;
   public transient int[] intValueArray2;
   private transient int mp3AudioDecoder3;
   private transient float[] floatValueArray4;
   private transient Mp3AudioDecoder mp3AudioDecoder;
   private transient Mp3ScaleFactorBand[] mp3ScaleFactorBandArray;
   public transient int[] intValueArray3;
   private transient Mp3SynthesisFilter mp3SynthesisFilter2;
   private transient int[] intValueArray13;
   public static int[][][] intValueArray4 = new int[][][]{
      {{6, 5, 5, 5}, {9, 9, 9, 9}, {6, 9, 9, 9}},
      {{6, 5, 7, 3}, {9, 9, 12, 6}, {6, 9, 12, 6}},
      {{11, 10, 0, 0}, {18, 18, 0, 0}, {15, 18, 0, 0}},
      {{7, 7, 7, 0}, {12, 12, 12, 0}, {6, 15, 12, 0}},
      {{6, 6, 6, 3}, {12, 9, 9, 6}, {6, 12, 9, 6}},
      {{8, 8, 5, 0}, {15, 12, 9, 0}, {6, 18, 9, 0}}
   };
   private static int[][] intValueArray5 = new int[][]{
      {0, 0, 0, 0, 3, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4}, {0, 1, 2, 3, 0, 1, 2, 3, 1, 2, 3, 1, 2, 3, 2, 3}
   };
   public transient float[] floatValueArray5;
   private transient int count3;
   private transient Mp3SubbandState[] mp3SubbandStateArray2;
   private transient float[][][] floatValueArray6;
   public transient int[] intValueArray6;
   private transient int mp3AudioDecoder4;
   public static int[] intValueArray7 = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 3, 3, 3, 2, 0};
   private transient int count4;
   private transient float[][][] floatValueArray7;
   public transient float[] floatValueArray8;
   private transient int floatValueArray42;
   private static int count5;
   private transient float[] floatValueArray9;
   private static float[] floatValueArray10 = new float[]{0.8574929F, 0.881742F, 0.94962865F, 0.9833146F, 0.9955178F, 0.9991606F, 0.9998992F, 0.99999315F};
   public static float[] floatValueArray11 = new float[]{
      0.0F,
      0.2679492F,
      0.57735026F,
      1.0F,
      1.7320508F,
      3.732051F,
      1.0E11F,
      -3.732051F,
      -1.7320508F,
      -1.0F,
      -0.57735026F,
      -0.2679492F,
      0.0F,
      0.2679492F,
      0.57735026F,
      1.0F
   };
   private static int count6;
   private transient Mp3BitstreamReader mp3BitstreamReader;
   private transient int[] intValueArray8;
   private transient int mp3AudioDecoder5;
   private transient int[] intValueArray9;
   public transient int[] intValueArray10;
   private transient float[][] floatValueArray12;
   public transient int[] intValueArray11;
   private transient float[][] floatValueArray13;
   public static float[][] floatValueArray14 = new float[][]{
      {
            -0.016141215F,
            -0.05360318F,
            -0.100707136F,
            -0.16280818F,
            -0.5F,
            -0.38388735F,
            -0.6206114F,
            -1.1659756F,
            -3.8720753F,
            -4.225629F,
            -1.519529F,
            -0.97416484F,
            -0.73744076F,
            -1.2071068F,
            -0.5163616F,
            -0.45426053F,
            -0.40715656F,
            -0.3696946F,
            -0.3387627F,
            -0.31242222F,
            -0.28939587F,
            -0.26880082F,
            -0.5F,
            -0.23251417F,
            -0.21596715F,
            -0.20004979F,
            -0.18449493F,
            -0.16905846F,
            -0.15350361F,
            -0.13758625F,
            -0.12103922F,
            -0.20710678F,
            -0.084752575F,
            -0.06415752F,
            -0.041131172F,
            -0.014790705F
      },
      {
            -0.016141215F,
            -0.05360318F,
            -0.100707136F,
            -0.16280818F,
            -0.5F,
            -0.38388735F,
            -0.6206114F,
            -1.1659756F,
            -3.8720753F,
            -4.225629F,
            -1.519529F,
            -0.97416484F,
            -0.73744076F,
            -1.2071068F,
            -0.5163616F,
            -0.45426053F,
            -0.40715656F,
            -0.3696946F,
            -0.33908543F,
            -0.3151181F,
            -0.29642227F,
            -0.28184548F,
            -0.5411961F,
            -0.2621323F,
            -0.25387916F,
            -0.2329629F,
            -0.19852729F,
            -0.15233535F,
            -0.0964964F,
            -0.03342383F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F
      },
      {
            -0.0483008F,
            -0.15715657F,
            -0.28325045F,
            -0.42953748F,
            -1.2071068F,
            -0.8242648F,
            -1.1451749F,
            -1.769529F,
            -4.5470223F,
            -3.489053F,
            -0.7329629F,
            -0.15076515F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F
      },
      {
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            0.0F,
            -0.15076514F,
            -0.7329629F,
            -3.489053F,
            -4.5470223F,
            -1.769529F,
            -1.1451749F,
            -0.8313774F,
            -1.306563F,
            -0.54142016F,
            -0.46528974F,
            -0.4106699F,
            -0.3700468F,
            -0.3387627F,
            -0.31242222F,
            -0.28939587F,
            -0.26880082F,
            -0.5F,
            -0.23251417F,
            -0.21596715F,
            -0.20004979F,
            -0.18449493F,
            -0.16905846F,
            -0.15350361F,
            -0.13758625F,
            -0.12103922F,
            -0.20710678F,
            -0.084752575F,
            -0.06415752F,
            -0.041131172F,
            -0.014790705F
      }
   };
   public static float[][] floatValueArray15 = new float[][]{
      {
            1.0F,
            0.8408964F,
            0.70710677F,
            0.59460354F,
            0.5F,
            0.4204482F,
            0.35355338F,
            0.29730177F,
            0.25F,
            0.2102241F,
            0.17677669F,
            0.14865088F,
            0.125F,
            0.10511205F,
            0.088388346F,
            0.07432544F,
            0.0625F,
            0.052556027F,
            0.044194173F,
            0.03716272F,
            0.03125F,
            0.026278013F,
            0.022097087F,
            0.01858136F,
            0.015625F,
            0.013139007F,
            0.011048543F,
            0.00929068F,
            0.0078125F,
            0.0065695033F,
            0.0055242716F,
            0.00464534F
      },
      {
            1.0F,
            0.70710677F,
            0.5F,
            0.35355338F,
            0.25F,
            0.17677669F,
            0.125F,
            0.088388346F,
            0.0625F,
            0.044194173F,
            0.03125F,
            0.022097087F,
            0.015625F,
            0.011048543F,
            0.0078125F,
            0.0055242716F,
            0.00390625F,
            0.0027621358F,
            0.001953125F,
            0.0013810679F,
            9.765625E-4F,
            6.9053395E-4F,
            4.8828125E-4F,
            3.4526698E-4F,
            2.4414062E-4F,
            1.7263349E-4F,
            1.2207031E-4F,
            8.6316744E-5F,
            6.1035156E-5F,
            4.3158372E-5F,
            3.0517578E-5F,
            2.1579186E-5F
      }
   };
   private transient Mp3SideInfo mp3SideInfo;
   private transient Mp3Temporals mp3Temporals;
   public transient float[] floatValueArray16;
   private transient int intValueArray32;
   public transient int[] intValueArray12;
   public static float[] floatValueArray17 = new float[]{
      1.0F,
      0.70710677F,
      0.5F,
      0.35355338F,
      0.25F,
      0.17677669F,
      0.125F,
      0.088388346F,
      0.0625F,
      0.044194173F,
      0.03125F,
      0.022097087F,
      0.015625F,
      0.011048543F,
      0.0078125F,
      0.0055242716F,
      0.00390625F,
      0.0027621358F,
      0.001953125F,
      0.0013810679F,
      9.765625E-4F,
      6.9053395E-4F,
      4.8828125E-4F,
      3.4526698E-4F,
      2.4414062E-4F,
      1.7263349E-4F,
      1.2207031E-4F,
      8.6316744E-5F,
      6.1035156E-5F,
      4.3158372E-5F,
      3.0517578E-5F,
      2.1579186E-5F,
      1.5258789E-5F,
      1.0789593E-5F,
      7.6293945E-6F,
      5.3947965E-6F,
      3.8146973E-6F,
      2.6973983E-6F,
      1.9073486E-6F,
      1.3486991E-6F,
      9.536743E-7F,
      6.7434956E-7F,
      4.7683716E-7F,
      3.3717478E-7F,
      2.3841858E-7F,
      1.6858739E-7F,
      1.1920929E-7F,
      8.4293696E-8F,
      5.9604645E-8F,
      4.2146848E-8F,
      2.9802322E-8F,
      2.1073424E-8F,
      1.4901161E-8F,
      1.0536712E-8F,
      7.450581E-9F,
      5.268356E-9F,
      3.7252903E-9F,
      2.634178E-9F,
      1.8626451E-9F,
      1.317089E-9F,
      9.313226E-10F,
      6.585445E-10F,
      4.656613E-10F,
      3.2927225E-10F
   };

   private void handleIndex(int value, int value2) {
      int count12 = this.mp3AudioDecoder.getCount12();
      byte byteData = 0;
      Mp3GranuleInfo mp3GranuleInfo = this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2];
      int count5 = mp3GranuleInfo.count5;
      byte byteData2;
      if (mp3GranuleInfo.count8 == 2) {
         if (mp3GranuleInfo.count9 == 0) {
            byteData2 = 1;
         } else if (mp3GranuleInfo.count9 == 1) {
            byteData2 = 2;
         } else {
            byteData2 = 0;
         }
      } else {
         byteData2 = 0;
      }

      if (count12 != 1 && count12 != 3 || value != 1) {
         if (count5 < 400) {
            this.intValueArray13[0] = (count5 >>> 4) / 5;
            this.intValueArray13[1] = (count5 >>> 4) % 5;
            this.intValueArray13[2] = (count5 & 15) >>> 2;
            this.intValueArray13[3] = count5 & 3;
            this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count4 = 0;
            byteData = 0;
         } else if (count5 < 500) {
            this.intValueArray13[0] = (count5 - 400 >>> 2) / 5;
            this.intValueArray13[1] = (count5 - 400 >>> 2) % 5;
            this.intValueArray13[2] = count5 - 400 & 3;
            this.intValueArray13[3] = 0;
            this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count4 = 0;
            byteData = 1;
         } else if (count5 < 512) {
            this.intValueArray13[0] = (count5 - 500) / 3;
            this.intValueArray13[1] = (count5 - 500) % 3;
            this.intValueArray13[2] = 0;
            this.intValueArray13[3] = 0;
            this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count4 = 1;
            byteData = 2;
         }
      }

      if ((count12 == 1 || count12 == 3) && value == 1) {
         int value3 = count5 >>> 1;
         if (value3 < 180) {
            this.intValueArray13[0] = value3 / 36;
            this.intValueArray13[1] = value3 % 36 / 6;
            this.intValueArray13[2] = value3 % 36 % 6;
            this.intValueArray13[3] = 0;
            this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count4 = 0;
            byteData = 3;
         } else if (value3 < 244) {
            this.intValueArray13[0] = (value3 - 180 & 63) >>> 4;
            this.intValueArray13[1] = (value3 - 180 & 15) >>> 2;
            this.intValueArray13[2] = value3 - 180 & 3;
            this.intValueArray13[3] = 0;
            this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count4 = 0;
            byteData = 4;
         } else if (value3 < 255) {
            this.intValueArray13[0] = (value3 - 244) / 3;
            this.intValueArray13[1] = (value3 - 244) % 3;
            this.intValueArray13[2] = 0;
            this.intValueArray13[3] = 0;
            this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count4 = 0;
            byteData = 5;
         }
      }

      for (int idx = 0; idx < 45; idx++) {
         this.intValueArray2[idx] = 0;
      }

      int value4 = 0;

      for (int idx2 = 0; idx2 < 4; idx2++) {
         for (int idx3 = 0; idx3 < intValueArray4[byteData][byteData2][idx2]; idx3++) {
            this.intValueArray2[value4] = this.intValueArray13[idx2] == 0 ? 0 : this.mp3Temporals.transformIndex(this.intValueArray13[idx2]);
            value4++;
         }
      }
   }

   private boolean isActive() {
      if (this.mp3AudioDecoder.getCount24() == 1) {
         this.mp3SideInfo.count = this.mp3BitstreamReader.transformIndex3(9);
         if (this.mp3AudioDecoder5 == 1) {
            this.mp3SideInfo.count2 = this.mp3BitstreamReader.transformIndex3(5);
         } else {
            this.mp3SideInfo.count2 = this.mp3BitstreamReader.transformIndex3(3);
         }

         for (int idx = 0; idx < this.mp3AudioDecoder5; idx++) {
            this.mp3SideInfo.mp3ChannelSideInfoArray[idx].intValueArray[0] = this.mp3BitstreamReader.transformIndex3(1);
            this.mp3SideInfo.mp3ChannelSideInfoArray[idx].intValueArray[1] = this.mp3BitstreamReader.transformIndex3(1);
            this.mp3SideInfo.mp3ChannelSideInfoArray[idx].intValueArray[2] = this.mp3BitstreamReader.transformIndex3(1);
            this.mp3SideInfo.mp3ChannelSideInfoArray[idx].intValueArray[3] = this.mp3BitstreamReader.transformIndex3(1);
         }

         for (int idx2 = 0; idx2 < 2; idx2++) {
            for (int idx3 = 0; idx3 < this.mp3AudioDecoder5; idx3++) {
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count3 = this.mp3BitstreamReader.transformIndex3(12);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count11 = this.mp3BitstreamReader.transformIndex3(9);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count10 = this.mp3BitstreamReader.transformIndex3(8);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count5 = this.mp3BitstreamReader.transformIndex3(4);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count6 = this.mp3BitstreamReader.transformIndex3(1);
               if (this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count6 != 0) {
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count8 = this.mp3BitstreamReader.transformIndex3(2);
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count9 = this.mp3BitstreamReader.transformIndex3(1);
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].intValueArray2[0] = this.mp3BitstreamReader.transformIndex3(5);
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].intValueArray2[1] = this.mp3BitstreamReader.transformIndex3(5);
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].intValueArray[0] = this.mp3BitstreamReader.transformIndex3(3);
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].intValueArray[1] = this.mp3BitstreamReader.transformIndex3(3);
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].intValueArray[2] = this.mp3BitstreamReader.transformIndex3(3);
                  if (this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count8 == 0) {
                     return false;
                  }

                  if (this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count8 == 2
                     && this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count9 == 0) {
                     this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count = 8;
                  } else {
                     this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count = 7;
                  }

                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count2 = 20
                     - this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count;
               } else {
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].intValueArray2[0] = this.mp3BitstreamReader.transformIndex3(5);
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].intValueArray2[1] = this.mp3BitstreamReader.transformIndex3(5);
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].intValueArray2[2] = this.mp3BitstreamReader.transformIndex3(5);
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count = this.mp3BitstreamReader.transformIndex3(4);
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count2 = this.mp3BitstreamReader.transformIndex3(3);
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count8 = 0;
               }

               this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count4 = this.mp3BitstreamReader.transformIndex3(1);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count12 = this.mp3BitstreamReader.transformIndex3(1);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx3].mp3GranuleInfoArray[idx2].count7 = this.mp3BitstreamReader.transformIndex3(1);
            }
         }
      } else {
         this.mp3SideInfo.count = this.mp3BitstreamReader.transformIndex3(8);
         if (this.mp3AudioDecoder5 == 1) {
            this.mp3SideInfo.count2 = this.mp3BitstreamReader.transformIndex3(1);
         } else {
            this.mp3SideInfo.count2 = this.mp3BitstreamReader.transformIndex3(2);
         }

         for (int idx4 = 0; idx4 < this.mp3AudioDecoder5; idx4++) {
            this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count3 = this.mp3BitstreamReader.transformIndex3(12);
            this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count11 = this.mp3BitstreamReader.transformIndex3(9);
            this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count10 = this.mp3BitstreamReader.transformIndex3(8);
            this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count5 = this.mp3BitstreamReader.transformIndex3(9);
            this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count6 = this.mp3BitstreamReader.transformIndex3(1);
            if (this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count6 != 0) {
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count8 = this.mp3BitstreamReader.transformIndex3(2);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count9 = this.mp3BitstreamReader.transformIndex3(1);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].intValueArray2[0] = this.mp3BitstreamReader.transformIndex3(5);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].intValueArray2[1] = this.mp3BitstreamReader.transformIndex3(5);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].intValueArray[0] = this.mp3BitstreamReader.transformIndex3(3);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].intValueArray[1] = this.mp3BitstreamReader.transformIndex3(3);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].intValueArray[2] = this.mp3BitstreamReader.transformIndex3(3);
               if (this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count8 == 0) {
                  return false;
               }

               if (this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count8 == 2
                  && this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count9 == 0) {
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count = 8;
               } else {
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count = 7;
                  this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count2 = 20
                     - this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count;
               }
            } else {
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].intValueArray2[0] = this.mp3BitstreamReader.transformIndex3(5);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].intValueArray2[1] = this.mp3BitstreamReader.transformIndex3(5);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].intValueArray2[2] = this.mp3BitstreamReader.transformIndex3(5);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count = this.mp3BitstreamReader.transformIndex3(4);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count2 = this.mp3BitstreamReader.transformIndex3(3);
               this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count8 = 0;
            }

            this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count12 = this.mp3BitstreamReader.transformIndex3(1);
            this.mp3SideInfo.mp3ChannelSideInfoArray[idx4].mp3GranuleInfoArray[0].count7 = this.mp3BitstreamReader.transformIndex3(1);
         }
      }

      return true;
   }

   public void updateState2() {
      int count21 = this.mp3AudioDecoder.getCount21();
      this.isActive();

      for (int idx = 0; idx < count21; idx++) {
         this.mp3Temporals.updateIndex(this.mp3BitstreamReader.transformIndex3(8));
      }

      int value = this.mp3Temporals.getCount() >>> 3;
      int value2;
      if ((value2 = this.mp3Temporals.getCount() & 7) != 0) {
         this.mp3Temporals.transformIndex(8 - value2);
         value++;
      }

      int value3 = this.mp3AudioDecoder2 - value - this.mp3SideInfo.count;
      this.mp3AudioDecoder2 += count21;
      if (value3 >= 0) {
         if (value > 4096) {
            this.mp3AudioDecoder2 -= 4096;
            this.mp3Temporals.updateIndex3(4096);
         }

         while (value3 > 0) {
            this.mp3Temporals.transformIndex(8);
            value3--;
         }

         for (int idx2 = 0; idx2 < this.mp3AudioDecoder4; idx2++) {
            for (int idx3 = 0; idx3 < this.mp3AudioDecoder5; idx3++) {
               this.count3 = this.mp3Temporals.getCount();
               if (this.mp3AudioDecoder.getCount24() == 1) {
                  this.handleIndex7(idx3, idx2);
               } else {
                  this.handleIndex4(idx3, idx2);
               }

               this.handleIndex3(idx3, idx2);
               this.handleAngleArray3(this.floatValueArray7[idx3], idx3, idx2);
            }

            this.updateIndex(idx2);
            if (this.count2 == 3 && this.mp3AudioDecoder5 > 1) {
               this.resetState();
            }

            for (int idx4 = this.count; idx4 <= this.count4; idx4++) {
               this.handleAngleArray(this.floatValueArray6[idx4], idx4, idx2);
               this.handleIndex6(idx4, idx2);
               this.handleIndex2(idx4, idx2);

               for (byte byteData = 18; byteData < 576; byteData += 36) {
                  for (byte byteData2 = 1; byteData2 < 18; byteData2 += 2) {
                     this.floatValueArray9[byteData + byteData2] = -this.floatValueArray9[byteData + byteData2];
                  }
               }

               if (idx4 != 0 && this.count2 != 2) {
                  for (int idx5 = 0; idx5 < 18; idx5++) {
                     int value4 = 0;

                     for (byte byteData3 = 0; byteData3 < 576; byteData3 += 18) {
                        this.floatValueArray2[value4] = this.floatValueArray9[byteData3 + idx5];
                        value4++;
                     }

                     this.mp3SynthesisFilter2.updateAngleArray2(this.floatValueArray2);
                     this.mp3SynthesisFilter2.updateMp3OutputBuffer4(this.mp3OutputBuffer);
                  }
               } else {
                  for (int idx6 = 0; idx6 < 18; idx6++) {
                     int value5 = 0;

                     for (byte byteData4 = 0; byteData4 < 576; byteData4 += 18) {
                        this.floatValueArray4[value5] = this.floatValueArray9[byteData4 + idx6];
                        value5++;
                     }

                     this.mp3SynthesisFilter.updateAngleArray2(this.floatValueArray4);
                     this.mp3SynthesisFilter.updateMp3OutputBuffer4(this.mp3OutputBuffer);
                  }
               }
            }
         }

         this.floatValueArray42++;
         this.mp3OutputBuffer.updateIndex(1);
      }
   }

   private void handleIndex2(int value, int value2) {
      Mp3GranuleInfo mp3GranuleInfo = this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2];

      for (byte byteData = 0; byteData < 576; byteData += 18) {
         int value3 = mp3GranuleInfo.count6 != 0 && mp3GranuleInfo.count9 != 0 && byteData < 36 ? 0 : mp3GranuleInfo.count8;
         float[] floatValArr = this.floatValueArray9;

         for (int idx = 0; idx < 18; idx++) {
            this.floatValueArray16[idx] = floatValArr[idx + byteData];
         }

         this.handleAngleArray2(this.floatValueArray16, this.floatValueArray8, value3);

         for (int idx2 = 0; idx2 < 18; idx2++) {
            floatValArr[idx2 + byteData] = this.floatValueArray16[idx2];
         }

         float[][] floatValArr2 = this.floatValueArray12;
         floatValArr[0 + byteData] = this.floatValueArray8[0] + floatValArr2[value][byteData + 0];
         floatValArr2[value][byteData + 0] = this.floatValueArray8[18];
         floatValArr[1 + byteData] = this.floatValueArray8[1] + floatValArr2[value][byteData + 1];
         floatValArr2[value][byteData + 1] = this.floatValueArray8[19];
         floatValArr[2 + byteData] = this.floatValueArray8[2] + floatValArr2[value][byteData + 2];
         floatValArr2[value][byteData + 2] = this.floatValueArray8[20];
         floatValArr[3 + byteData] = this.floatValueArray8[3] + floatValArr2[value][byteData + 3];
         floatValArr2[value][byteData + 3] = this.floatValueArray8[21];
         floatValArr[4 + byteData] = this.floatValueArray8[4] + floatValArr2[value][byteData + 4];
         floatValArr2[value][byteData + 4] = this.floatValueArray8[22];
         floatValArr[5 + byteData] = this.floatValueArray8[5] + floatValArr2[value][byteData + 5];
         floatValArr2[value][byteData + 5] = this.floatValueArray8[23];
         floatValArr[6 + byteData] = this.floatValueArray8[6] + floatValArr2[value][byteData + 6];
         floatValArr2[value][byteData + 6] = this.floatValueArray8[24];
         floatValArr[7 + byteData] = this.floatValueArray8[7] + floatValArr2[value][byteData + 7];
         floatValArr2[value][byteData + 7] = this.floatValueArray8[25];
         floatValArr[8 + byteData] = this.floatValueArray8[8] + floatValArr2[value][byteData + 8];
         floatValArr2[value][byteData + 8] = this.floatValueArray8[26];
         floatValArr[9 + byteData] = this.floatValueArray8[9] + floatValArr2[value][byteData + 9];
         floatValArr2[value][byteData + 9] = this.floatValueArray8[27];
         floatValArr[10 + byteData] = this.floatValueArray8[10] + floatValArr2[value][byteData + 10];
         floatValArr2[value][byteData + 10] = this.floatValueArray8[28];
         floatValArr[11 + byteData] = this.floatValueArray8[11] + floatValArr2[value][byteData + 11];
         floatValArr2[value][byteData + 11] = this.floatValueArray8[29];
         floatValArr[12 + byteData] = this.floatValueArray8[12] + floatValArr2[value][byteData + 12];
         floatValArr2[value][byteData + 12] = this.floatValueArray8[30];
         floatValArr[13 + byteData] = this.floatValueArray8[13] + floatValArr2[value][byteData + 13];
         floatValArr2[value][byteData + 13] = this.floatValueArray8[31];
         floatValArr[14 + byteData] = this.floatValueArray8[14] + floatValArr2[value][byteData + 14];
         floatValArr2[value][byteData + 14] = this.floatValueArray8[32];
         floatValArr[15 + byteData] = this.floatValueArray8[15] + floatValArr2[value][byteData + 15];
         floatValArr2[value][byteData + 15] = this.floatValueArray8[33];
         floatValArr[16 + byteData] = this.floatValueArray8[16] + floatValArr2[value][byteData + 16];
         floatValArr2[value][byteData + 16] = this.floatValueArray8[34];
         floatValArr[17 + byteData] = this.floatValueArray8[17] + floatValArr2[value][byteData + 17];
         floatValArr2[value][byteData + 17] = this.floatValueArray8[35];
      }
   }

   private void handleAngleArray(float[][] floatValArr3, int value, int value2) {
      Mp3GranuleInfo mp3GranuleInfo = this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2];
      float[][] floatValArr4 = floatValArr3;
      if (mp3GranuleInfo.count6 != 0 && mp3GranuleInfo.count8 == 2) {
         for (int idx = 0; idx < 576; idx++) {
            this.floatValueArray9[idx] = 0.0F;
         }

         if (mp3GranuleInfo.count9 != 0) {
            for (int idx2 = 0; idx2 < 36; idx2++) {
               int value3 = idx2 % 18;
               int value4 = (idx2 - value3) / 18;
               this.floatValueArray9[idx2] = floatValArr4[value4][value3];
            }

            for (int idx3 = 3; idx3 < 13; idx3++) {
               int value5 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[idx3];
               int value6 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[idx3 + 1] - value5;
               int value7 = (value5 << 2) - value5;
               int value8 = 0;

               for (byte byteData = 0; value8 < value6; byteData += 3) {
                  int value9 = value7 + value8;
                  int value10 = value7 + byteData;
                  int value11 = value9 % 18;
                  int value12 = (value9 - value11) / 18;
                  this.floatValueArray9[value10] = floatValArr4[value12][value11];
                  value9 += value6;
                  value10++;
                  value11 = value9 % 18;
                  value12 = (value9 - value11) / 18;
                  this.floatValueArray9[value10] = floatValArr4[value12][value11];
                  value9 += value6;
                  value10++;
                  value11 = value9 % 18;
                  value12 = (value9 - value11) / 18;
                  this.floatValueArray9[value10] = floatValArr4[value12][value11];
                  value8++;
               }
            }
         } else {
            for (int idx4 = 0; idx4 < 576; idx4++) {
               int value13 = intValueArray[this.mp3AudioDecoder3][idx4];
               int value14 = value13 % 18;
               int value15 = (value13 - value14) / 18;
               this.floatValueArray9[idx4] = floatValArr4[value15][value14];
            }
         }
      } else {
         for (int idx5 = 0; idx5 < 576; idx5++) {
            int value16 = idx5 % 18;
            int value17 = (idx5 - value16) / 18;
            this.floatValueArray9[idx5] = floatValArr4[value17][value16];
         }
      }
   }

   private void handleIndex3(int value, int value2) {
      this.intValueArray10[0] = 0;
      this.intValueArray3[0] = 0;
      this.intValueArray11[0] = 0;
      this.intValueArray6[0] = 0;
      int value3 = this.count3 + this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count3;
      int value4;
      int value5;
      if (this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count6 != 0
         && this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count8 == 2) {
         value4 = this.mp3AudioDecoder3 == 8 ? 72 : 36;
         value5 = 576;
      } else {
         int value6 = this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count + 1;
         int value7 = value6 + this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count2 + 1;
         if (value7 > this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray.length - 1) {
            value7 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray.length - 1;
         }

         value4 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[value6];
         value5 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[value7];
      }

      int value8 = 0;

      for (byte byteData = 0; byteData < this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count11 << 1; byteData += 2) {
         Mp3HuffmanTable mp3HuffmanTable;
         if (byteData < value4) {
            mp3HuffmanTable = Mp3HuffmanTable.mp3HuffmanTableArray[this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].intValueArray2[0]];
         } else if (byteData < value5) {
            mp3HuffmanTable = Mp3HuffmanTable.mp3HuffmanTableArray[this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].intValueArray2[1]];
         } else {
            mp3HuffmanTable = Mp3HuffmanTable.mp3HuffmanTableArray[this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].intValueArray2[2]];
         }

         Mp3HuffmanTable.resolveIndex(mp3HuffmanTable, this.intValueArray10, this.intValueArray3, this.intValueArray11, this.intValueArray6, this.mp3Temporals);
         this.intValueArray8[value8++] = this.intValueArray10[0];
         this.intValueArray8[value8++] = this.intValueArray3[0];
         this.intValueArray32 = this.intValueArray32 + this.intValueArray10[0] + this.intValueArray3[0];
      }

      Mp3HuffmanTable mp3HuffmanTable2 = Mp3HuffmanTable.mp3HuffmanTableArray[this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2].count7 + 32];

      int count;
      for (count = this.mp3Temporals.getCount(); count < value3 && value8 < 576; count = this.mp3Temporals.getCount()) {
         Mp3HuffmanTable.resolveIndex(mp3HuffmanTable2, this.intValueArray10, this.intValueArray3, this.intValueArray11, this.intValueArray6, this.mp3Temporals);
         this.intValueArray8[value8++] = this.intValueArray11[0];
         this.intValueArray8[value8++] = this.intValueArray6[0];
         this.intValueArray8[value8++] = this.intValueArray10[0];
         this.intValueArray8[value8++] = this.intValueArray3[0];
         this.intValueArray32 = this.intValueArray32 + this.intValueArray11[0] + this.intValueArray6[0] + this.intValueArray10[0] + this.intValueArray3[0];
      }

      if (count > value3) {
         this.mp3Temporals.updateIndex2(count - value3);
         value8 -= 4;
      }

      count = this.mp3Temporals.getCount();
      if (count < value3) {
         this.mp3Temporals.transformIndex(value3 - count);
      }

      if (value8 < 576) {
         this.intValueArray9[value] = value8;
      } else {
         this.intValueArray9[value] = 576;
      }

      if (value8 < 0) {
         value8 = 0;
      }

      while (value8 < 576) {
         this.intValueArray8[value8] = 0;
         value8++;
      }
   }

   public static final int[] transformIndexArray(int[] intValArr) {
      int value = 0;
      int[] intValArr2 = new int[576];

      for (int idx = 0; idx < 13; idx++) {
         int value2 = intValArr[idx];
         int value3 = intValArr[idx + 1];

         for (int idx2 = 0; idx2 < 3; idx2++) {
            for (int idx3 = value2; idx3 < value3; idx3++) {
               intValArr2[3 * idx3 + idx2] = value++;
            }
         }
      }

      return intValArr2;
   }

   private void handleIndex4(int value, int value2) {
      int value3 = 0;
      Mp3GranuleInfo mp3GranuleInfo = this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2];
      this.handleIndex(value, value2);
      if (mp3GranuleInfo.count6 == 0 || mp3GranuleInfo.count8 != 2) {
         for (int idx = 0; idx < 21; idx++) {
            this.mp3SubbandStateArray2[value].intValueArray[idx] = this.intValueArray2[value3];
            value3++;
         }

         this.mp3SubbandStateArray2[value].intValueArray[21] = 0;
         this.mp3SubbandStateArray2[value].intValueArray[22] = 0;
      } else if (mp3GranuleInfo.count9 != 0) {
         for (int idx2 = 0; idx2 < 8; idx2++) {
            this.mp3SubbandStateArray2[value].intValueArray[idx2] = this.intValueArray2[value3];
            value3++;
         }

         for (int idx3 = 3; idx3 < 12; idx3++) {
            for (int idx4 = 0; idx4 < 3; idx4++) {
               this.mp3SubbandStateArray2[value].intValueArray2[idx4][idx3] = this.intValueArray2[value3];
               value3++;
            }
         }

         for (int idx5 = 0; idx5 < 3; idx5++) {
            this.mp3SubbandStateArray2[value].intValueArray2[idx5][12] = 0;
         }
      } else {
         for (int idx6 = 0; idx6 < 12; idx6++) {
            for (int idx7 = 0; idx7 < 3; idx7++) {
               this.mp3SubbandStateArray2[value].intValueArray2[idx7][idx6] = this.intValueArray2[value3];
               value3++;
            }
         }

         for (int idx8 = 0; idx8 < 3; idx8++) {
            this.mp3SubbandStateArray2[value].intValueArray2[idx8][12] = 0;
         }
      }
   }

   private static final float[] getAngleArray() {
      float[] floatValArr5 = new float[8192];
      

      for (int idx = 0; idx < 8192; idx++) {
         floatValArr5[idx] = (float)Math.pow(idx, 1.3333333333333333);
      }

      return floatValArr5;
   }

   public void handleAngleArray2(float[] floatValArr6, float[] floatValArr7, int value) {
      float amountF = 0.0F;
      float amountF2 = 0.0F;
      float amountF3 = 0.0F;
      float amountF4 = 0.0F;
      float amountF5 = 0.0F;
      float amountF6 = 0.0F;
      float amountF7 = 0.0F;
      float amountF8 = 0.0F;
      float amountF9 = 0.0F;
      float amountF10 = 0.0F;
      float amountF11 = 0.0F;
      float amountF12 = 0.0F;
      float amountF13 = 0.0F;
      float amountF14 = 0.0F;
      float amountF15 = 0.0F;
      float amountF16 = 0.0F;
      float amountF17 = 0.0F;
      float amountF18 = 0.0F;
      if (value == 2) {
         floatValArr7[0] = 0.0F;
         floatValArr7[1] = 0.0F;
         floatValArr7[2] = 0.0F;
         floatValArr7[3] = 0.0F;
         floatValArr7[4] = 0.0F;
         floatValArr7[5] = 0.0F;
         floatValArr7[6] = 0.0F;
         floatValArr7[7] = 0.0F;
         floatValArr7[8] = 0.0F;
         floatValArr7[9] = 0.0F;
         floatValArr7[10] = 0.0F;
         floatValArr7[11] = 0.0F;
         floatValArr7[12] = 0.0F;
         floatValArr7[13] = 0.0F;
         floatValArr7[14] = 0.0F;
         floatValArr7[15] = 0.0F;
         floatValArr7[16] = 0.0F;
         floatValArr7[17] = 0.0F;
         floatValArr7[18] = 0.0F;
         floatValArr7[19] = 0.0F;
         floatValArr7[20] = 0.0F;
         floatValArr7[21] = 0.0F;
         floatValArr7[22] = 0.0F;
         floatValArr7[23] = 0.0F;
         floatValArr7[24] = 0.0F;
         floatValArr7[25] = 0.0F;
         floatValArr7[26] = 0.0F;
         floatValArr7[27] = 0.0F;
         floatValArr7[28] = 0.0F;
         floatValArr7[29] = 0.0F;
         floatValArr7[30] = 0.0F;
         floatValArr7[31] = 0.0F;
         floatValArr7[32] = 0.0F;
         floatValArr7[33] = 0.0F;
         floatValArr7[34] = 0.0F;
         floatValArr7[35] = 0.0F;
         byte byteData = 0;

         for (int idx = 0; idx < 3; idx++) {
            floatValArr6[15 + idx] = floatValArr6[15 + idx] + floatValArr6[12 + idx];
            floatValArr6[12 + idx] = floatValArr6[12 + idx] + floatValArr6[9 + idx];
            floatValArr6[9 + idx] = floatValArr6[9 + idx] + floatValArr6[6 + idx];
            floatValArr6[6 + idx] = floatValArr6[6 + idx] + floatValArr6[3 + idx];
            floatValArr6[3 + idx] = floatValArr6[3 + idx] + floatValArr6[0 + idx];
            floatValArr6[15 + idx] = floatValArr6[15 + idx] + floatValArr6[9 + idx];
            floatValArr6[9 + idx] = floatValArr6[9 + idx] + floatValArr6[3 + idx];
            float amountF19 = floatValArr6[12 + idx] * 0.5F;
            float amountF20 = floatValArr6[6 + idx] * 0.8660254F;
            float amountF21 = floatValArr6[0 + idx] + amountF19;
            amountF17 = floatValArr6[0 + idx] - floatValArr6[12 + idx];
            amountF18 = amountF21 + amountF20;
            amountF16 = amountF21 - amountF20;
            amountF19 = floatValArr6[15 + idx] * 0.5F;
            amountF20 = floatValArr6[9 + idx] * 0.8660254F;
            amountF21 = floatValArr6[3 + idx] + amountF19;
            amountF14 = floatValArr6[3 + idx] - floatValArr6[15 + idx];
            amountF13 = amountF21 + amountF20;
            amountF15 = amountF21 - amountF20;
            amountF15 *= 1.9318516F;
            amountF14 *= 0.70710677F;
            amountF13 *= 0.5176381F;
            float amountF22 = amountF18;
            amountF18 += amountF13;
            amountF13 = amountF22 - amountF13;
            amountF22 = amountF17;
            amountF17 += amountF14;
            amountF14 = amountF22 - amountF14;
            amountF22 = amountF16;
            amountF16 += amountF15;
            amountF15 = amountF22 - amountF15;
            amountF18 *= 0.5043145F;
            amountF17 *= 0.5411961F;
            amountF16 *= 0.6302362F;
            amountF15 *= 0.8213398F;
            amountF14 *= 1.306563F;
            amountF13 *= 3.830649F;
            amountF10 = -amountF18 * 0.7933533F;
            amountF9 = -amountF18 * 0.6087614F;
            amountF11 = -amountF17 * 0.9238795F;
            amountF8 = -amountF17 * 0.38268343F;
            amountF12 = -amountF16 * 0.9914449F;
            amountF7 = -amountF16 * 0.13052619F;
            amountF18 = amountF15;
            amountF17 = amountF14 * 0.38268343F;
            amountF16 = amountF13 * 0.6087614F;
            amountF15 = -amountF13 * 0.7933533F;
            amountF14 = -amountF14 * 0.9238795F;
            amountF13 = -amountF18 * 0.9914449F;
            amountF18 *= 0.13052619F;
            floatValArr7[byteData + 6] = floatValArr7[byteData + 6] + amountF18;
            floatValArr7[byteData + 7] = floatValArr7[byteData + 7] + amountF17;
            floatValArr7[byteData + 8] = floatValArr7[byteData + 8] + amountF16;
            floatValArr7[byteData + 9] = floatValArr7[byteData + 9] + amountF15;
            floatValArr7[byteData + 10] = floatValArr7[byteData + 10] + amountF14;
            floatValArr7[byteData + 11] = floatValArr7[byteData + 11] + amountF13;
            floatValArr7[byteData + 12] = floatValArr7[byteData + 12] + amountF12;
            floatValArr7[byteData + 13] = floatValArr7[byteData + 13] + amountF11;
            floatValArr7[byteData + 14] = floatValArr7[byteData + 14] + amountF10;
            floatValArr7[byteData + 15] = floatValArr7[byteData + 15] + amountF9;
            floatValArr7[byteData + 16] = floatValArr7[byteData + 16] + amountF8;
            floatValArr7[byteData + 17] = floatValArr7[byteData + 17] + amountF7;
            byteData += 6;
         }
      } else {
         floatValArr6[17] += floatValArr6[16];
         floatValArr6[16] += floatValArr6[15];
         floatValArr6[15] += floatValArr6[14];
         floatValArr6[14] += floatValArr6[13];
         floatValArr6[13] += floatValArr6[12];
         floatValArr6[12] += floatValArr6[11];
         floatValArr6[11] += floatValArr6[10];
         floatValArr6[10] += floatValArr6[9];
         floatValArr6[9] += floatValArr6[8];
         floatValArr6[8] += floatValArr6[7];
         floatValArr6[7] += floatValArr6[6];
         floatValArr6[6] += floatValArr6[5];
         floatValArr6[5] += floatValArr6[4];
         floatValArr6[4] += floatValArr6[3];
         floatValArr6[3] += floatValArr6[2];
         floatValArr6[2] += floatValArr6[1];
         floatValArr6[1] += floatValArr6[0];
         floatValArr6[17] += floatValArr6[15];
         floatValArr6[15] += floatValArr6[13];
         floatValArr6[13] += floatValArr6[11];
         floatValArr6[11] += floatValArr6[9];
         floatValArr6[9] += floatValArr6[7];
         floatValArr6[7] += floatValArr6[5];
         floatValArr6[5] += floatValArr6[3];
         floatValArr6[3] += floatValArr6[1];
         float amountF23 = floatValArr6[0] + floatValArr6[0];
         float amountF24 = amountF23 + floatValArr6[12];
         float amountF25 = amountF24 + floatValArr6[4] * 1.8793852F + floatValArr6[8] * 1.5320889F + floatValArr6[16] * 0.34729636F;
         float amountF26 = amountF23 + floatValArr6[4] - floatValArr6[8] - floatValArr6[12] - floatValArr6[12] - floatValArr6[16];
         float amountF27 = amountF24 - floatValArr6[4] * 0.34729636F - floatValArr6[8] * 1.8793852F + floatValArr6[16] * 1.5320889F;
         float amountF28 = amountF24 - floatValArr6[4] * 1.5320889F + floatValArr6[8] * 0.34729636F - floatValArr6[16] * 1.8793852F;
         float amountF29 = floatValArr6[0] - floatValArr6[4] + floatValArr6[8] - floatValArr6[12] + floatValArr6[16];
         float amountF30 = floatValArr6[6] * 1.7320508F;
         float amountF31 = floatValArr6[2] * 1.9696155F + amountF30 + floatValArr6[10] * 1.2855753F + floatValArr6[14] * 0.6840403F;
         float amountF32 = (floatValArr6[2] - floatValArr6[10] - floatValArr6[14]) * 1.7320508F;
         float amountF33 = floatValArr6[2] * 1.2855753F - amountF30 - floatValArr6[10] * 0.6840403F + floatValArr6[14] * 1.9696155F;
         float amountF34 = floatValArr6[2] * 0.6840403F - amountF30 + floatValArr6[10] * 1.9696155F - floatValArr6[14] * 1.2855753F;
         float amountF35 = floatValArr6[1] + floatValArr6[1];
         float amountF36 = amountF35 + floatValArr6[13];
         float amountF37 = amountF36 + floatValArr6[5] * 1.8793852F + floatValArr6[9] * 1.5320889F + floatValArr6[17] * 0.34729636F;
         float amountF38 = amountF35 + floatValArr6[5] - floatValArr6[9] - floatValArr6[13] - floatValArr6[13] - floatValArr6[17];
         float amountF39 = amountF36 - floatValArr6[5] * 0.34729636F - floatValArr6[9] * 1.8793852F + floatValArr6[17] * 1.5320889F;
         float amountF40 = amountF36 - floatValArr6[5] * 1.5320889F + floatValArr6[9] * 0.34729636F - floatValArr6[17] * 1.8793852F;
         float amountF41 = (floatValArr6[1] - floatValArr6[5] + floatValArr6[9] - floatValArr6[13] + floatValArr6[17]) * 0.70710677F;
         float amountF42 = floatValArr6[7] * 1.7320508F;
         float amountF43 = floatValArr6[3] * 1.9696155F + amountF42 + floatValArr6[11] * 1.2855753F + floatValArr6[15] * 0.6840403F;
         float amountF44 = (floatValArr6[3] - floatValArr6[11] - floatValArr6[15]) * 1.7320508F;
         float amountF45 = floatValArr6[3] * 1.2855753F - amountF42 - floatValArr6[11] * 0.6840403F + floatValArr6[15] * 1.9696155F;
         float amountF46 = floatValArr6[3] * 0.6840403F - amountF42 + floatValArr6[11] * 1.9696155F - floatValArr6[15] * 1.2855753F;
         float amountF47 = amountF25 + amountF31;
         float amountF48 = (amountF37 + amountF43) * 0.5019099F;
         amountF18 = amountF47 + amountF48;
         amountF = amountF47 - amountF48;
         amountF47 = amountF26 + amountF32;
         amountF48 = (amountF38 + amountF44) * 0.5176381F;
         amountF17 = amountF47 + amountF48;
         amountF2 = amountF47 - amountF48;
         amountF47 = amountF27 + amountF33;
         amountF48 = (amountF39 + amountF45) * 0.55168897F;
         amountF16 = amountF47 + amountF48;
         amountF3 = amountF47 - amountF48;
         amountF47 = amountF28 + amountF34;
         amountF48 = (amountF40 + amountF46) * 0.61038727F;
         amountF15 = amountF47 + amountF48;
         amountF4 = amountF47 - amountF48;
         amountF14 = amountF29 + amountF41;
         amountF5 = amountF29 - amountF41;
         amountF47 = amountF28 - amountF34;
         amountF48 = (amountF40 - amountF46) * 0.8717234F;
         amountF13 = amountF47 + amountF48;
         amountF6 = amountF47 - amountF48;
         amountF47 = amountF27 - amountF33;
         amountF48 = (amountF39 - amountF45) * 1.1831008F;
         amountF12 = amountF47 + amountF48;
         amountF7 = amountF47 - amountF48;
         amountF47 = amountF26 - amountF32;
         amountF48 = (amountF38 - amountF44) * 1.9318516F;
         amountF11 = amountF47 + amountF48;
         amountF8 = amountF47 - amountF48;
         amountF47 = amountF25 - amountF31;
         amountF48 = (amountF37 - amountF43) * 5.7368565F;
         amountF10 = amountF47 + amountF48;
         amountF9 = amountF47 - amountF48;
         float[] floatValArr8 = floatValueArray14[value];
         floatValArr7[0] = -amountF9 * floatValArr8[0];
         floatValArr7[1] = -amountF8 * floatValArr8[1];
         floatValArr7[2] = -amountF7 * floatValArr8[2];
         floatValArr7[3] = -amountF6 * floatValArr8[3];
         floatValArr7[4] = -amountF5 * floatValArr8[4];
         floatValArr7[5] = -amountF4 * floatValArr8[5];
         floatValArr7[6] = -amountF3 * floatValArr8[6];
         floatValArr7[7] = -amountF2 * floatValArr8[7];
         floatValArr7[8] = -amountF * floatValArr8[8];
         floatValArr7[9] = amountF * floatValArr8[9];
         floatValArr7[10] = amountF2 * floatValArr8[10];
         floatValArr7[11] = amountF3 * floatValArr8[11];
         floatValArr7[12] = amountF4 * floatValArr8[12];
         floatValArr7[13] = amountF5 * floatValArr8[13];
         floatValArr7[14] = amountF6 * floatValArr8[14];
         floatValArr7[15] = amountF7 * floatValArr8[15];
         floatValArr7[16] = amountF8 * floatValArr8[16];
         floatValArr7[17] = amountF9 * floatValArr8[17];
         floatValArr7[18] = amountF10 * floatValArr8[18];
         floatValArr7[19] = amountF11 * floatValArr8[19];
         floatValArr7[20] = amountF12 * floatValArr8[20];
         floatValArr7[21] = amountF13 * floatValArr8[21];
         floatValArr7[22] = amountF14 * floatValArr8[22];
         floatValArr7[23] = amountF15 * floatValArr8[23];
         floatValArr7[24] = amountF16 * floatValArr8[24];
         floatValArr7[25] = amountF17 * floatValArr8[25];
         floatValArr7[26] = amountF18 * floatValArr8[26];
         floatValArr7[27] = amountF18 * floatValArr8[27];
         floatValArr7[28] = amountF17 * floatValArr8[28];
         floatValArr7[29] = amountF16 * floatValArr8[29];
         floatValArr7[30] = amountF15 * floatValArr8[30];
         floatValArr7[31] = amountF14 * floatValArr8[31];
         floatValArr7[32] = amountF13 * floatValArr8[32];
         floatValArr7[33] = amountF12 * floatValArr8[33];
         floatValArr7[34] = amountF11 * floatValArr8[34];
         floatValArr7[35] = amountF10 * floatValArr8[35];
      }
   }

   private void updateIndex(int value) {
      if (this.mp3AudioDecoder5 == 1) {
         for (int idx = 0; idx < 32; idx++) {
            for (byte byteData = 0; byteData < 18; byteData += 3) {
               this.floatValueArray6[0][idx][byteData] = this.floatValueArray7[0][idx][byteData];
               this.floatValueArray6[0][idx][byteData + 1] = this.floatValueArray7[0][idx][byteData + 1];
               this.floatValueArray6[0][idx][byteData + 2] = this.floatValueArray7[0][idx][byteData + 2];
            }
         }
      } else {
         Mp3GranuleInfo mp3GranuleInfo = this.mp3SideInfo.mp3ChannelSideInfoArray[0].mp3GranuleInfoArray[value];
         int count12 = this.mp3AudioDecoder.getCount12();
         boolean condition = this.mp3AudioDecoder.getCount11() == 1 && (count12 & 2) != 0;
         boolean condition2 = this.mp3AudioDecoder.getCount11() == 1 && (count12 & 1) != 0;
         boolean condition3 = this.mp3AudioDecoder.getCount24() == 0 || this.mp3AudioDecoder.getCount24() == 2;
         int value2 = mp3GranuleInfo.count5 & 1;

         for (int idx2 = 0; idx2 < 576; idx2++) {
            this.intValueArray12[idx2] = 7;
            this.floatValueArray5[idx2] = 0.0F;
         }

         if (condition2) {
            if (mp3GranuleInfo.count6 != 0 && mp3GranuleInfo.count8 == 2) {
               if (mp3GranuleInfo.count9 != 0) {
                  int value3 = 0;

                  for (int idx3 = 0; idx3 < 3; idx3++) {
                     int value4 = 2;

                     for (int idx4 = 12; idx4 >= 3; idx4--) {
                        int value5 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[idx4];
                        int value6 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[idx4 + 1] - value5;

                        for (int idx5 = (value5 << 2) - value5 + (idx3 + 1) * value6 - 1; value6 > 0; idx5--) {
                           if (this.floatValueArray7[1][idx5 / 18][idx5 % 18] != 0.0F) {
                              value4 = idx4;
                              idx4 = -10;
                              value6 = -10;
                           }

                           value6--;
                        }
                     }

                     int value7 = value4 + 1;
                     if (value7 > value3) {
                        value3 = value7;
                     }

                     while (value7 < 12) {
                        int value8 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[value7];
                        int value9 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[value7 + 1] - value8;
                        int value10 = (value8 << 2) - value8 + idx3 * value9;

                        while (value9 > 0) {
                           this.intValueArray12[value10] = this.mp3SubbandStateArray2[1].intValueArray2[idx3][value7];
                           if (this.intValueArray12[value10] != 7) {
                              if (condition3) {
                                 this.handleIndex5(this.intValueArray12[value10], value2, value10);
                              } else {
                                 this.floatValueArray5[value10] = floatValueArray11[this.intValueArray12[value10]];
                              }
                           }

                           value10++;
                           value9--;
                        }

                        value7++;
                     }

                     value7 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[10];
                     int value11 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[11] - value7;
                     value7 = (value7 << 2) - value7 + idx3 * value11;
                     int value12 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[11];
                     value11 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[12] - value12;
                     int value13 = (value12 << 2) - value12 + idx3 * value11;

                     while (value11 > 0) {
                        this.intValueArray12[value13] = this.intValueArray12[value7];
                        if (condition3) {
                           this.floatValueArray13[0][value13] = this.floatValueArray13[0][value7];
                           this.floatValueArray13[1][value13] = this.floatValueArray13[1][value7];
                        } else {
                           this.floatValueArray5[value13] = this.floatValueArray5[value7];
                        }

                        value13++;
                        value11--;
                     }
                  }

                  if (value3 <= 3) {
                     int value14 = 2;
                     int value15 = 17;
                     int value16 = -1;

                     while (value14 >= 0) {
                        if (this.floatValueArray7[1][value14][value15] != 0.0F) {
                           value16 = (value14 << 4) + (value14 << 1) + value15;
                           value14 = -1;
                        } else if (--value15 < 0) {
                           value14--;
                           value15 = 17;
                        }
                     }

                     value14 = 0;

                     while (this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[value14] <= value16) {
                        value14++;
                     }

                     int value17 = value14;
                     value14 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[value14];

                     while (value17 < 8) {
                        for (int idx6 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[value17 + 1]
                              - this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[value17];
                           idx6 > 0;
                           idx6--
                        ) {
                           this.intValueArray12[value14] = this.mp3SubbandStateArray2[1].intValueArray[value17];
                           if (this.intValueArray12[value14] != 7) {
                              if (condition3) {
                                 this.handleIndex5(this.intValueArray12[value14], value2, value14);
                              } else {
                                 this.floatValueArray5[value14] = floatValueArray11[this.intValueArray12[value14]];
                              }
                           }

                           value14++;
                        }

                        value17++;
                     }
                  }
               } else {
                  for (int idx7 = 0; idx7 < 3; idx7++) {
                     int value18 = -1;

                     for (int idx8 = 12; idx8 >= 0; idx8--) {
                        int value19 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[idx8];
                        int value20 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[idx8 + 1] - value19;

                        for (int idx9 = (value19 << 2) - value19 + (idx7 + 1) * value20 - 1; value20 > 0; idx9--) {
                           if (this.floatValueArray7[1][idx9 / 18][idx9 % 18] != 0.0F) {
                              value18 = idx8;
                              idx8 = -10;
                              value20 = -10;
                           }

                           value20--;
                        }
                     }

                     for (int idx10 = value18 + 1; idx10 < 12; idx10++) {
                        int value21 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[idx10];
                        int value22 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[idx10 + 1] - value21;
                        int value23 = (value21 << 2) - value21 + idx7 * value22;

                        while (value22 > 0) {
                           this.intValueArray12[value23] = this.mp3SubbandStateArray2[1].intValueArray2[idx7][idx10];
                           if (this.intValueArray12[value23] != 7) {
                              if (condition3) {
                                 this.handleIndex5(this.intValueArray12[value23], value2, value23);
                              } else {
                                 this.floatValueArray5[value23] = floatValueArray11[this.intValueArray12[value23]];
                              }
                           }

                           value23++;
                           value22--;
                        }
                     }

                     int value24 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[10];
                     int value25 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[11];
                     int value26 = value25 - value24;
                     int value27 = (value24 << 2) - value24 + idx7 * value26;
                     value26 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[12] - value25;
                     int value28 = (value25 << 2) - value25 + idx7 * value26;

                     while (value26 > 0) {
                        this.intValueArray12[value28] = this.intValueArray12[value27];
                        if (condition3) {
                           this.floatValueArray13[0][value28] = this.floatValueArray13[0][value27];
                           this.floatValueArray13[1][value28] = this.floatValueArray13[1][value27];
                        } else {
                           this.floatValueArray5[value28] = this.floatValueArray5[value27];
                        }

                        value28++;
                        value26--;
                     }
                  }
               }
            } else {
               int value29 = 31;
               int value30 = 17;
               int value31 = 0;

               while (value29 >= 0) {
                  if (this.floatValueArray7[1][value29][value30] != 0.0F) {
                     value31 = (value29 << 4) + (value29 << 1) + value30;
                     value29 = -1;
                  } else if (--value30 < 0) {
                     value29--;
                     value30 = 17;
                  }
               }

               value29 = 0;

               while (this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[value29] <= value31) {
                  value29++;
               }

               int value32 = value29;
               value29 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[value29];

               while (value32 < 21) {
                  for (int idx11 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[value32 + 1]
                        - this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[value32];
                     idx11 > 0;
                     idx11--
                  ) {
                     this.intValueArray12[value29] = this.mp3SubbandStateArray2[1].intValueArray[value32];
                     if (this.intValueArray12[value29] != 7) {
                        if (condition3) {
                           this.handleIndex5(this.intValueArray12[value29], value2, value29);
                        } else {
                           this.floatValueArray5[value29] = floatValueArray11[this.intValueArray12[value29]];
                        }
                     }

                     value29++;
                  }

                  value32++;
               }

               value32 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[20];

               for (int idx12 = 576 - this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[21]; idx12 > 0 && value29 < 576; idx12--) {
                  this.intValueArray12[value29] = this.intValueArray12[value32];
                  if (condition3) {
                     this.floatValueArray13[0][value29] = this.floatValueArray13[0][value32];
                     this.floatValueArray13[1][value29] = this.floatValueArray13[1][value32];
                  } else {
                     this.floatValueArray5[value29] = this.floatValueArray5[value32];
                  }

                  value29++;
               }
            }
         }

         int value33 = 0;

         for (int idx13 = 0; idx13 < 32; idx13++) {
            for (int idx14 = 0; idx14 < 18; idx14++) {
               if (this.intValueArray12[value33] == 7) {
                  if (condition) {
                     this.floatValueArray6[0][idx13][idx14] = (this.floatValueArray7[0][idx13][idx14] + this.floatValueArray7[1][idx13][idx14]) * 0.70710677F;
                     this.floatValueArray6[1][idx13][idx14] = (this.floatValueArray7[0][idx13][idx14] - this.floatValueArray7[1][idx13][idx14]) * 0.70710677F;
                  } else {
                     this.floatValueArray6[0][idx13][idx14] = this.floatValueArray7[0][idx13][idx14];
                     this.floatValueArray6[1][idx13][idx14] = this.floatValueArray7[1][idx13][idx14];
                  }
               } else if (condition2) {
                  if (condition3) {
                     this.floatValueArray6[0][idx13][idx14] = this.floatValueArray7[0][idx13][idx14] * this.floatValueArray13[0][value33];
                     this.floatValueArray6[1][idx13][idx14] = this.floatValueArray7[0][idx13][idx14] * this.floatValueArray13[1][value33];
                  } else {
                     this.floatValueArray6[1][idx13][idx14] = this.floatValueArray7[0][idx13][idx14] / (1.0F + this.floatValueArray5[value33]);
                     this.floatValueArray6[0][idx13][idx14] = this.floatValueArray6[1][idx13][idx14] * this.floatValueArray5[value33];
                  }
               }

               value33++;
            }
         }
      }
   }

   public void updateState3() {
      this.mp3AudioDecoder2 = 0;

      for (int idx = 0; idx < 2; idx++) {
         for (int idx2 = 0; idx2 < 576; idx2++) {
            this.floatValueArray12[idx][idx2] = 0.0F;
         }
      }

      this.mp3Temporals = new Mp3Temporals();
   }

   private void handleIndex5(int posX, int posY, int posZ) {
      if (posX == 0) {
         this.floatValueArray13[0][posZ] = 1.0F;
         this.floatValueArray13[1][posZ] = 1.0F;
      } else if ((posX & 1) != 0) {
         this.floatValueArray13[0][posZ] = floatValueArray15[posY][posX + 1 >>> 1];
         this.floatValueArray13[1][posZ] = 1.0F;
      } else {
         this.floatValueArray13[0][posZ] = 1.0F;
         this.floatValueArray13[1][posZ] = floatValueArray15[posY][posX >>> 1];
      }
   }

   public Mp3Layer3Decoder(Mp3BitstreamReader mp3BitstreamReader, Mp3AudioDecoder mp3AudioDecoder2, Mp3SynthesisFilter mp3SynthesisFilter, Mp3SynthesisFilter mp3SynthesisFilter2, Mp3OutputBuffer mp3OutputBuffer, int count2) {
      
      
      this.coordVal = 1.3333333333333333;
      this.intValueArray32 = 0;
      this.floatValueArray4 = new float[32];
      this.floatValueArray2 = new float[32];
      this.intValueArray13 = new int[4];
      this.intValueArray10 = new int[1];
      this.intValueArray3 = new int[1];
      this.intValueArray11 = new int[1];
      this.intValueArray6 = new int[1];
      this.intValueArray12 = new int[576];
      this.floatValueArray5 = new float[576];
      this.floatValueArray16 = new float[18];
      this.floatValueArray8 = new float[36];
      this.floatValueArray42 = 0;
      Mp3HuffmanTable.updateState();
      this.intValueArray8 = new int[580];
      this.floatValueArray7 = new float[2][32][18];
      this.floatValueArray6 = new float[2][32][18];
      this.floatValueArray9 = new float[576];
      this.floatValueArray12 = new float[2][576];
      this.floatValueArray13 = new float[2][576];
      this.intValueArray9 = new int[2];
      
      this.mp3SubbandStateArray = new Mp3SubbandState[2];
      this.mp3SubbandStateArray[0] = new Mp3SubbandState();
      this.mp3SubbandStateArray[1] = new Mp3SubbandState();
      this.mp3SubbandStateArray2 = this.mp3SubbandStateArray;
      this.mp3ScaleFactorBandArray = new Mp3ScaleFactorBand[9];
      int[] intValArr3 = new int[]{0, 6, 12, 18, 24, 30, 36, 44, 54, 66, 80, 96, 116, 140, 168, 200, 238, 284, 336, 396, 464, 522, 576};
      int[] intValArr4 = new int[]{0, 4, 8, 12, 18, 24, 32, 42, 56, 74, 100, 132, 174, 192};
      int[] intValArr5 = new int[]{0, 6, 12, 18, 24, 30, 36, 44, 54, 66, 80, 96, 114, 136, 162, 194, 232, 278, 330, 394, 464, 540, 576};
      int[] intValArr6 = new int[]{0, 4, 8, 12, 18, 26, 36, 48, 62, 80, 104, 136, 180, 192};
      int[] intValArr7 = new int[]{0, 6, 12, 18, 24, 30, 36, 44, 54, 66, 80, 96, 116, 140, 168, 200, 238, 284, 336, 396, 464, 522, 576};
      int[] intValArr8 = new int[]{0, 4, 8, 12, 18, 26, 36, 48, 62, 80, 104, 134, 174, 192};
      int[] intValArr9 = new int[]{0, 4, 8, 12, 16, 20, 24, 30, 36, 44, 52, 62, 74, 90, 110, 134, 162, 196, 238, 288, 342, 418, 576};
      int[] intValArr10 = new int[]{0, 4, 8, 12, 16, 22, 30, 40, 52, 66, 84, 106, 136, 192};
      int[] intValArr11 = new int[]{0, 4, 8, 12, 16, 20, 24, 30, 36, 42, 50, 60, 72, 88, 106, 128, 156, 190, 230, 276, 330, 384, 576};
      int[] intValArr12 = new int[]{0, 4, 8, 12, 16, 22, 28, 38, 50, 64, 80, 100, 126, 192};
      int[] intValArr13 = new int[]{0, 4, 8, 12, 16, 20, 24, 30, 36, 44, 54, 66, 82, 102, 126, 156, 194, 240, 296, 364, 448, 550, 576};
      

      int[] intValArr14 = new int[]{0, 4, 8, 12, 16, 22, 30, 42, 58, 78, 104, 138, 180, 192};
      int[] intValArr15 = new int[]{0, 6, 12, 18, 24, 30, 36, 44, 54, 66, 80, 96, 116, 140, 168, 200, 238, 284, 336, 396, 464, 522, 576};
      int[] intValArr16 = new int[]{0, 4, 8, 12, 18, 26, 36, 48, 62, 80, 104, 134, 174, 192};
      int[] intValArr17 = new int[]{0, 6, 12, 18, 24, 30, 36, 44, 54, 66, 80, 96, 116, 140, 168, 200, 238, 284, 336, 396, 464, 522, 576};
      int[] intValArr18 = new int[]{0, 4, 8, 12, 18, 26, 36, 48, 62, 80, 104, 134, 174, 192};
      int[] intValArr19 = new int[]{0, 12, 24, 36, 48, 60, 72, 88, 108, 132, 160, 192, 232, 280, 336, 400, 476, 566, 568, 570, 572, 574, 576};
      int[] intValArr20 = new int[]{0, 8, 16, 24, 36, 52, 72, 96, 124, 160, 162, 164, 166, 192};
      this.mp3ScaleFactorBandArray[0] = new Mp3ScaleFactorBand(intValArr3, intValArr4);
      this.mp3ScaleFactorBandArray[1] = new Mp3ScaleFactorBand(intValArr5, intValArr6);
      this.mp3ScaleFactorBandArray[2] = new Mp3ScaleFactorBand(intValArr7, intValArr8);
      this.mp3ScaleFactorBandArray[3] = new Mp3ScaleFactorBand(intValArr9, intValArr10);
      this.mp3ScaleFactorBandArray[4] = new Mp3ScaleFactorBand(intValArr11, intValArr12);
      this.mp3ScaleFactorBandArray[5] = new Mp3ScaleFactorBand(intValArr13, intValArr14);
      this.mp3ScaleFactorBandArray[6] = new Mp3ScaleFactorBand(intValArr15, intValArr16);
      this.mp3ScaleFactorBandArray[7] = new Mp3ScaleFactorBand(intValArr17, intValArr18);
      this.mp3ScaleFactorBandArray[8] = new Mp3ScaleFactorBand(intValArr19, intValArr20);
      if (intValueArray == null) {
         intValueArray = new int[9][];

         for (int idx = 0; idx < 9; idx++) {
            intValueArray[idx] = transformIndexArray(this.mp3ScaleFactorBandArray[idx].intValueArray2);
         }
      }

      int[] intValArr21 = new int[]{0, 6, 11, 16, 21};
      int[] intValArr22 = new int[]{0, 6, 12};
      this.mp3ScaleFactors = new Mp3ScaleFactors(this, intValArr21, intValArr22);
      this.intValueArray2 = new int[54];
      this.mp3BitstreamReader = mp3BitstreamReader;
      this.mp3AudioDecoder = mp3AudioDecoder2;
      this.mp3SynthesisFilter = mp3SynthesisFilter;
      this.mp3SynthesisFilter2 = mp3SynthesisFilter2;
      this.mp3OutputBuffer = mp3OutputBuffer;
      this.count2 = count2;
      this.mp3AudioDecoder2 = 0;
      this.mp3AudioDecoder5 = this.mp3AudioDecoder.getCount11() == 3 ? 1 : 2;
      this.mp3AudioDecoder4 = this.mp3AudioDecoder.getCount24() == 1 ? 2 : 1;
      this.mp3AudioDecoder3 = this.mp3AudioDecoder.getCount9()
         + (this.mp3AudioDecoder.getCount24() == 1 ? 3 : (this.mp3AudioDecoder.getCount24() == 2 ? 6 : 0));
      if (this.mp3AudioDecoder5 == 2) {
         switch (this.count2) {
            case 0:
            default:
               this.count = 0;
               this.count4 = 1;
               break;
            case 1:
            case 3:
               this.count = this.count4 = 0;
               break;
            case 2:
               this.count = this.count4 = 1;
         }
      } else {
         this.count = this.count4 = 0;
      }

      for (int idx2 = 0; idx2 < 2; idx2++) {
         for (int idx3 = 0; idx3 < 576; idx3++) {
            this.floatValueArray12[idx2][idx3] = 0.0F;
         }
      }

      this.intValueArray9[0] = this.intValueArray9[1] = 576;
      this.mp3Temporals = new Mp3Temporals();
      this.mp3SideInfo = new Mp3SideInfo();
   }

   private void resetState() {
      for (int idx = 0; idx < 18; idx++) {
         for (byte byteData = 0; byteData < 18; byteData += 3) {
            this.floatValueArray6[0][idx][byteData] = (
                  this.floatValueArray6[0][idx][byteData] + this.floatValueArray6[1][idx][byteData]
               )
               * 0.5F;
            this.floatValueArray6[0][idx][byteData + 1] = (
                  this.floatValueArray6[0][idx][byteData + 1] + this.floatValueArray6[1][idx][byteData + 1]
               )
               * 0.5F;
            this.floatValueArray6[0][idx][byteData + 2] = (
                  this.floatValueArray6[0][idx][byteData + 2] + this.floatValueArray6[1][idx][byteData + 2]
               )
               * 0.5F;
         }
      }
   }

   private void handleAngleArray3(float[][] floatValArr9, int value, int value2) {
      Mp3GranuleInfo mp3GranuleInfo = this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2];
      int value3 = 0;
      int value4 = 0;
      int value5 = 0;
      int value6 = 0;
      float[][] floatValArr10 = floatValArr9;
      int value7;
      if (mp3GranuleInfo.count6 == 0 || mp3GranuleInfo.count8 != 2) {
         value7 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[1];
      } else if (mp3GranuleInfo.count9 != 0) {
         value7 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[1];
      } else {
         value5 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[1];
         value7 = (value5 << 2) - value5;
         value4 = 0;
      }

      float amountF = (float)Math.pow(2.0, (0.25) * (mp3GranuleInfo.count10 - (210.0)));

      for (int idx = 0; idx < this.intValueArray9[value]; idx++) {
         int value8 = idx % 18;
         int value9 = (idx - value8) / 18;
         if (this.intValueArray8[idx] == 0) {
            floatValArr10[value9][value8] = 0.0F;
         } else {
            int value10 = this.intValueArray8[idx];
            if (value10 < floatValueArray.length) {
               if (this.intValueArray8[idx] > 0) {
                  floatValArr10[value9][value8] = amountF * floatValueArray[value10];
               } else if (-value10 < floatValueArray.length) {
                  floatValArr10[value9][value8] = -amountF * floatValueArray[-value10];
               } else {
                  floatValArr10[value9][value8] = -amountF * (float)Math.pow(-value10, 1.3333333333333333);
               }
            } else if (this.intValueArray8[idx] > 0) {
               floatValArr10[value9][value8] = amountF * (float)Math.pow(value10, 1.3333333333333333);
            } else {
               floatValArr10[value9][value8] = -amountF * (float)Math.pow(-value10, 1.333333333333333);
            }
         }
      }

      for (int idx2 = 0; idx2 < this.intValueArray9[value]; idx2++) {
         int value11 = idx2 % 18;
         int value12 = (idx2 - value11) / 18;
         if (value6 == value7) {
            if (mp3GranuleInfo.count6 == 0 || mp3GranuleInfo.count8 != 2) {
               value7 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[++value3 + 1];
            } else if (mp3GranuleInfo.count9 != 0) {
               if (value6 == this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[8]) {
                  value7 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[4];
                  value7 = (value7 << 2) - value7;
                  value3 = 3;
                  value5 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[4]
                     - this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[3];
                  value4 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[3];
                  value4 = (value4 << 2) - value4;
               } else if (value6 < this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[8]) {
                  value7 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray[++value3 + 1];
               } else {
                  value7 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[++value3 + 1];
                  value7 = (value7 << 2) - value7;
                  value4 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[value3];
                  value5 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[value3 + 1] - value4;
                  value4 = (value4 << 2) - value4;
               }
            } else {
               value7 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[++value3 + 1];
               value7 = (value7 << 2) - value7;
               value4 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[value3];
               value5 = this.mp3ScaleFactorBandArray[this.mp3AudioDecoder3].intValueArray2[value3 + 1] - value4;
               value4 = (value4 << 2) - value4;
            }
         }

         if (mp3GranuleInfo.count6 == 0
            || (mp3GranuleInfo.count8 != 2 || mp3GranuleInfo.count9 != 0)
               && (mp3GranuleInfo.count8 != 2 || mp3GranuleInfo.count9 == 0 || idx2 < 36)) {
            int value13 = this.mp3SubbandStateArray2[value].intValueArray[value3];
            if (mp3GranuleInfo.count4 != 0) {
               value13 += intValueArray7[value3];
            }

            value13 <<= mp3GranuleInfo.count12;
            floatValArr10[value12][value11] = floatValArr10[value12][value11] * floatValueArray17[value13];
         } else {
            int value14 = (value6 - value4) / value5;
            int value15 = this.mp3SubbandStateArray2[value].intValueArray2[value14][value3] << mp3GranuleInfo.count12;
            value15 += mp3GranuleInfo.intValueArray[value14] << 2;
            floatValArr10[value12][value11] = floatValArr10[value12][value11] * floatValueArray17[value15];
         }

         value6++;
      }

      for (int idx3 = this.intValueArray9[value]; idx3 < 576; idx3++) {
         int value16 = idx3 % 18;
         int value17 = (idx3 - value16) / 18;
         if (value16 < 0) {
            value16 = 0;
         }

         if (value17 < 0) {
            value17 = 0;
         }

         floatValArr10[value17][value16] = 0.0F;
      }
   }

   private void handleIndex6(int value, int value2) {
      Mp3GranuleInfo mp3GranuleInfo = this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2];
      if (mp3GranuleInfo.count6 == 0 || mp3GranuleInfo.count8 != 2 || mp3GranuleInfo.count9 != 0) {
         short shortData;
         if (mp3GranuleInfo.count6 != 0 && mp3GranuleInfo.count9 != 0 && mp3GranuleInfo.count8 == 2) {
            shortData = 18;
         } else {
            shortData = 558;
         }

         for (byte byteData = 0; byteData < shortData; byteData += 18) {
            for (int idx = 0; idx < 8; idx++) {
               int value3 = byteData + 17 - idx;
               int value4 = byteData + 18 + idx;
               float amountF = this.floatValueArray9[value3];
               float amountF2 = this.floatValueArray9[value4];
               this.floatValueArray9[value3] = amountF * floatValueArray10[idx] - amountF2 * floatValueArray3[idx];
               this.floatValueArray9[value4] = amountF2 * floatValueArray10[idx] + amountF * floatValueArray3[idx];
            }
         }
      }
   }

   private void handleIndex7(int value, int value2) {
      Mp3GranuleInfo mp3GranuleInfo = this.mp3SideInfo.mp3ChannelSideInfoArray[value].mp3GranuleInfoArray[value2];
      int count5 = mp3GranuleInfo.count5;
      int value3 = intValueArray5[0][count5];
      int value4 = intValueArray5[1][count5];
      if (mp3GranuleInfo.count6 != 0 && mp3GranuleInfo.count8 == 2) {
         if (mp3GranuleInfo.count9 != 0) {
            for (int idx = 0; idx < 8; idx++) {
               this.mp3SubbandStateArray2[value].intValueArray[idx] = this.mp3Temporals.transformIndex(intValueArray5[0][mp3GranuleInfo.count5]);
            }

            for (int idx2 = 3; idx2 < 6; idx2++) {
               for (int idx3 = 0; idx3 < 3; idx3++) {
                  this.mp3SubbandStateArray2[value].intValueArray2[idx3][idx2] = this.mp3Temporals
                     .transformIndex(intValueArray5[0][mp3GranuleInfo.count5]);
               }
            }

            for (int idx4 = 6; idx4 < 12; idx4++) {
               for (int idx5 = 0; idx5 < 3; idx5++) {
                  this.mp3SubbandStateArray2[value].intValueArray2[idx5][idx4] = this.mp3Temporals
                     .transformIndex(intValueArray5[1][mp3GranuleInfo.count5]);
               }
            }

            byte byteData = 12;

            for (int idx6 = 0; idx6 < 3; idx6++) {
               this.mp3SubbandStateArray2[value].intValueArray2[idx6][byteData] = 0;
            }
         } else {
            this.mp3SubbandStateArray2[value].intValueArray2[0][0] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[1][0] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[2][0] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[0][1] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[1][1] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[2][1] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[0][2] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[1][2] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[2][2] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[0][3] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[1][3] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[2][3] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[0][4] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[1][4] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[2][4] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[0][5] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[1][5] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[2][5] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray2[0][6] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[1][6] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[2][6] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[0][7] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[1][7] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[2][7] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[0][8] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[1][8] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[2][8] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[0][9] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[1][9] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[2][9] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[0][10] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[1][10] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[2][10] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[0][11] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[1][11] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[2][11] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray2[0][12] = 0;
            this.mp3SubbandStateArray2[value].intValueArray2[1][12] = 0;
            this.mp3SubbandStateArray2[value].intValueArray2[2][12] = 0;
         }
      } else {
         if (this.mp3SideInfo.mp3ChannelSideInfoArray[value].intValueArray[0] == 0 || value2 == 0) {
            this.mp3SubbandStateArray2[value].intValueArray[0] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray[1] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray[2] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray[3] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray[4] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray[5] = this.mp3Temporals.transformIndex(value3);
         }

         if (this.mp3SideInfo.mp3ChannelSideInfoArray[value].intValueArray[1] == 0 || value2 == 0) {
            this.mp3SubbandStateArray2[value].intValueArray[6] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray[7] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray[8] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray[9] = this.mp3Temporals.transformIndex(value3);
            this.mp3SubbandStateArray2[value].intValueArray[10] = this.mp3Temporals.transformIndex(value3);
         }

         if (this.mp3SideInfo.mp3ChannelSideInfoArray[value].intValueArray[2] == 0 || value2 == 0) {
            this.mp3SubbandStateArray2[value].intValueArray[11] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray[12] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray[13] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray[14] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray[15] = this.mp3Temporals.transformIndex(value4);
         }

         if (this.mp3SideInfo.mp3ChannelSideInfoArray[value].intValueArray[3] == 0 || value2 == 0) {
            this.mp3SubbandStateArray2[value].intValueArray[16] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray[17] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray[18] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray[19] = this.mp3Temporals.transformIndex(value4);
            this.mp3SubbandStateArray2[value].intValueArray[20] = this.mp3Temporals.transformIndex(value4);
         }

         this.mp3SubbandStateArray2[value].intValueArray[21] = 0;
         this.mp3SubbandStateArray2[value].intValueArray[22] = 0;
      }
   }

   public void updateState() {
      this.updateState2();
   }
}
