package intent.zeroday.audio;
import intent.zeroday.audio.BitstreamHelper;
import intent.zeroday.audio.Mp3BitstreamReader;
import intent.zeroday.audio.Mp3Crc16;

public final class Mp3AudioDecoder {
   private transient byte stateByte;
   private transient int count;
   private transient int count2;
   public transient short sampleShort;
   public static int count3;
   public static int count4;
   public static int count5;
   public transient int intValueArray22;
   public static String[][][] forbiddenField = new String[][][]{
      {
            {
                  "free format",
                  "32 kbit/s",
                  "48 kbit/s",
                  "56 kbit/s",
                  "64 kbit/s",
                  "80 kbit/s",
                  "96 kbit/s",
                  "112 kbit/s",
                  "128 kbit/s",
                  "144 kbit/s",
                  "160 kbit/s",
                  "176 kbit/s",
                  "192 kbit/s",
                  "224 kbit/s",
                  "256 kbit/s",
                  "forbidden"
            },
            {
                  "free format",
                  "8 kbit/s",
                  "16 kbit/s",
                  "24 kbit/s",
                  "32 kbit/s",
                  "40 kbit/s",
                  "48 kbit/s",
                  "56 kbit/s",
                  "64 kbit/s",
                  "80 kbit/s",
                  "96 kbit/s",
                  "112 kbit/s",
                  "128 kbit/s",
                  "144 kbit/s",
                  "160 kbit/s",
                  "forbidden"
            },
            {
                  "free format",
                  "8 kbit/s",
                  "16 kbit/s",
                  "24 kbit/s",
                  "32 kbit/s",
                  "40 kbit/s",
                  "48 kbit/s",
                  "56 kbit/s",
                  "64 kbit/s",
                  "80 kbit/s",
                  "96 kbit/s",
                  "112 kbit/s",
                  "128 kbit/s",
                  "144 kbit/s",
                  "160 kbit/s",
                  "forbidden"
            }
      },
      {
            {
                  "free format",
                  "32 kbit/s",
                  "64 kbit/s",
                  "96 kbit/s",
                  "128 kbit/s",
                  "160 kbit/s",
                  "192 kbit/s",
                  "224 kbit/s",
                  "256 kbit/s",
                  "288 kbit/s",
                  "320 kbit/s",
                  "352 kbit/s",
                  "384 kbit/s",
                  "416 kbit/s",
                  "448 kbit/s",
                  "forbidden"
            },
            {
                  "free format",
                  "32 kbit/s",
                  "48 kbit/s",
                  "56 kbit/s",
                  "64 kbit/s",
                  "80 kbit/s",
                  "96 kbit/s",
                  "112 kbit/s",
                  "128 kbit/s",
                  "160 kbit/s",
                  "192 kbit/s",
                  "224 kbit/s",
                  "256 kbit/s",
                  "320 kbit/s",
                  "384 kbit/s",
                  "forbidden"
            },
            {
                  "free format",
                  "32 kbit/s",
                  "40 kbit/s",
                  "48 kbit/s",
                  "56 kbit/s",
                  "64 kbit/s",
                  "80 kbit/s",
                  "96 kbit/s",
                  "112 kbit/s",
                  "128 kbit/s",
                  "160 kbit/s",
                  "192 kbit/s",
                  "224 kbit/s",
                  "256 kbit/s",
                  "320 kbit/s",
                  "forbidden"
            }
      },
      {
            {
                  "free format",
                  "32 kbit/s",
                  "48 kbit/s",
                  "56 kbit/s",
                  "64 kbit/s",
                  "80 kbit/s",
                  "96 kbit/s",
                  "112 kbit/s",
                  "128 kbit/s",
                  "144 kbit/s",
                  "160 kbit/s",
                  "176 kbit/s",
                  "192 kbit/s",
                  "224 kbit/s",
                  "256 kbit/s",
                  "forbidden"
            },
            {
                  "free format",
                  "8 kbit/s",
                  "16 kbit/s",
                  "24 kbit/s",
                  "32 kbit/s",
                  "40 kbit/s",
                  "48 kbit/s",
                  "56 kbit/s",
                  "64 kbit/s",
                  "80 kbit/s",
                  "96 kbit/s",
                  "112 kbit/s",
                  "128 kbit/s",
                  "144 kbit/s",
                  "160 kbit/s",
                  "forbidden"
            },
            {
                  "free format",
                  "8 kbit/s",
                  "16 kbit/s",
                  "24 kbit/s",
                  "32 kbit/s",
                  "40 kbit/s",
                  "48 kbit/s",
                  "56 kbit/s",
                  "64 kbit/s",
                  "80 kbit/s",
                  "96 kbit/s",
                  "112 kbit/s",
                  "128 kbit/s",
                  "144 kbit/s",
                  "160 kbit/s",
                  "forbidden"
            }
      }
   };
   private transient int count6;
   private transient int byteValArray2;
   private transient boolean active;
   private transient int count7;
   public static int count8;
   private transient int count9;
   public static int count10;
   private transient int count11;
   private transient int count12;
   public static int count13;
   private transient boolean active2;
   public static int count14;
   public static int count15;
   private transient int count16;
   public static int[][][] intValueArray = new int[][][]{
      {
            {0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000, 0},
            {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0},
            {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0}
      },
      {
            {0, 32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000, 0},
            {0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000, 0},
            {0, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 0}
      },
      {
            {0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000, 0},
            {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0},
            {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0}
      }
   };
   private transient int count17;
   public static int count18;
   private transient byte[] byteValArray;
   private transient int count19;
   private transient int count20;
   public transient int count21;
   private transient boolean active3;
   private transient int count22;
   public static int[][] intValueArray2 = new int[][]{{22050, 24000, 16000, 1}, {44100, 48000, 32000, 1}, {11025, 12000, 8000, 1}};
   private transient Mp3Crc16 mp3Crc16;
   public static int count23;
   private transient int count24;
   private transient double[] doubleValueArray = new double[]{(-1.0), 384.0, 1152.0, 1152.0};

   public boolean isActive() {
      return this.sampleShort == this.mp3Crc16.getShort();
   }

   public int getIndex() {
      return this.active
         ? (int)(this.count17 * 8 / (this.getAngle() * this.count)) * 1000
         : intValueArray[this.count24][this.count19 - 1][this.count6];
   }

   public int getCount22() {
      return this.count22;
   }

   public int getCount9() {
      return this.count9;
   }

   public String getString() {
      
      switch (this.count19) {
         case 1:
            return "I";
         case 2:
            return "II";
         case 3:
            return "III";
         default:
            return null;
      }
   }

   public String getString2() {
      
      return this.active
         ? Integer.toString(this.getIndex() / 1000) + " kb/s"
         : forbiddenField[this.count24][this.count19 - 1][this.count6];
   }

   public int transformIndex(int value) {
      if (this.active) {
         return this.count;
      } else {
         return this.intValueArray22 + 5 - this.count2 == 0
            ? 0
            : value / (this.intValueArray22 + 5 - this.count2);
      }
   }

   public boolean isActive3() {
      return this.active3;
   }

   public boolean isActive2() {
      return this.active2;
   }

   public String getString3() {
      
      switch (this.count9) {
         case 0:
            if (this.count24 == 1) {
               return "44.1 kHz";
            } else {
               if (this.count24 == 0) {
                  return "22.05 kHz";
               }

               return "11.025 kHz";
            }
         case 1:
            if (this.count24 == 1) {
               return "48 kHz";
            } else {
               if (this.count24 == 0) {
                  return "24 kHz";
               }

               return "12 kHz";
            }
         case 2:
            if (this.count24 == 1) {
               return "32 kHz";
            } else {
               if (this.count24 == 0) {
                  return "16 kHz";
               }

               return "8 kHz";
            }
         default:
            return null;
      }
   }

   public String getString4() {
      
      switch (this.count24) {
         case 0:
            return "MPEG-2 LSF";
         case 1:
            return "MPEG-1";
         case 2:
            return "MPEG-2.5 LSF";
         default:
            return null;
      }
   }

   public int getCount21() {
      return this.count21;
   }

   public int getCount12() {
      return this.count12;
   }

   public int getCount20() {
      return this.count20;
   }

   public String getString5() {
      
      switch (this.count11) {
         case 0:
            return "Stereo";
         case 1:
            return "Joint stereo";
         case 2:
            return "Dual channel";
         case 3:
            return "Single channel";
         default:
            return null;
      }
   }

   public float resolveAngle(int value) {
      return this.transformIndex2(value) * this.getAngle();
   }

   public boolean isActive4() {
      return this.active;
   }

   public byte[] getByteValArray() {
      return this.byteValArray;
   }

   public int getCount11() {
      return this.count11;
   }

   public int transformIndex2(int value) {
      if (this.active) {
         return this.count;
      } else {
         return this.intValueArray22 + 4 - this.count2 == 0
            ? 0
            : value / (this.intValueArray22 + 4 - this.count2);
      }
   }

   public boolean isActive5() {
      return this.count2 != 0;
   }

   public int getCount7() {
      return this.count7;
   }

   public int getIndex2() {
      if (this.count19 == 1) {
         this.intValueArray22 = 12
            * intValueArray[this.count24][0][this.count6]
            / intValueArray2[this.count24][this.count9];
         if (this.count2 != 0) {
            this.intValueArray22++;
         }

         this.intValueArray22 <<= 2;
         this.count21 = 0;
      } else {
         this.intValueArray22 = 144
            * intValueArray[this.count24][this.count19 - 1][this.count6]
            / intValueArray2[this.count24][this.count9];
         if (this.count24 == 0 || this.count24 == 2) {
            this.intValueArray22 >>= 1;
         }

         if (this.count2 != 0) {
            this.intValueArray22++;
         }

         if (this.count19 == 3) {
            if (this.count24 == 1) {
               this.count21 = this.intValueArray22 - (this.count11 == 3 ? 17 : 32) - (this.count16 != 0 ? 0 : 2) - 4;
            } else {
               this.count21 = this.intValueArray22 - (this.count11 == 3 ? 9 : 17) - (this.count16 != 0 ? 0 : 2) - 4;
            }
         } else {
            this.count21 = 0;
         }
      }

      this.intValueArray22 -= 4;
      return this.intValueArray22;
   }

   public void updateByteArray(byte[] byArray) throws BitstreamHelper {
        int value;
        byte[] byArray2;
        block18: {
            byte[] byArray3;
            int value2;
            
            String str = "Xing";
            byArray2 = new byte[4];
            
            value = 0;
            value = this.count24 == 1 ? (this.count11 == 3 ? 17 : 32) : (this.count11 == 3 ? 9 : 17);
            try {
                System.arraycopy(byArray, value, byArray2, 0, 4);
                if (!str.equals(new String(byArray2))) break block18;
                this.active = true;
                this.count = -1;
                this.count17 = -1;
                this.byteValArray2 = -1;
                this.byteValArray = new byte[100];
                value2 = 4;
                byArray3 = new byte[4];
                System.arraycopy(byArray, value + value2, byArray3, 0, byArray3.length);
                value2 += byArray3.length;
            }
            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                throw new BitstreamHelper("XingVBRHeader Corrupted", arrayIndexOutOfBoundsException);
            }
            {
                if ((byArray3[3] & 1) != 0) {
                    System.arraycopy(byArray, value + value2, byArray2, 0, byArray2.length);
                    this.count = byArray2[0] << 24 & 0xFF000000 | byArray2[1] << 16 & 0xFF0000 | byArray2[2] << 8 & 0xFF00 | byArray2[3] & 0xFF;
                    value2 += 4;
                }
                if ((byArray3[3] & 2) != 0) {
                    System.arraycopy(byArray, value + value2, byArray2, 0, byArray2.length);
                    this.count17 = byArray2[0] << 24 & 0xFF000000 | byArray2[1] << 16 & 0xFF0000 | byArray2[2] << 8 & 0xFF00 | byArray2[3] & 0xFF;
                    value2 += 4;
                }
                if ((byArray3[3] & 4) != 0) {
                    System.arraycopy(byArray, value + value2, this.byteValArray, 0, this.byteValArray.length);
                    value2 += this.byteValArray.length;
                }
                if ((byArray3[3] & 8) == 0) break block18;
                System.arraycopy(byArray, value + value2, byArray2, 0, byArray2.length);
                this.byteValArray2 = byArray2[0] << 24 & 0xFF000000 | byArray2[1] << 16 & 0xFF0000 | byArray2[2] << 8 & 0xFF00 | byArray2[3] & 0xFF;
                value2 += 4;
            }
        }
        String str2 = "VBRI";
        value = 32;
        System.arraycopy(byArray, value, byArray2, 0, 4);
        try {
            if (!str2.equals(new String(byArray2))) return;
            this.active = true;
            this.count = -1;
            this.count17 = -1;
            this.byteValArray2 = -1;
            this.byteValArray = new byte[100];
            int value3 = 10;
            System.arraycopy(byArray, value + value3, byArray2, 0, byArray2.length);
            this.count17 = byArray2[0] << 24 & 0xFF000000 | byArray2[1] << 16 & 0xFF0000 | byArray2[2] << 8 & 0xFF00 | byArray2[3] & 0xFF;
            System.arraycopy(byArray, value + (value3 += 4), byArray2, 0, byArray2.length);
            this.count = byArray2[0] << 24 & 0xFF000000 | byArray2[1] << 16 & 0xFF0000 | byArray2[2] << 8 & 0xFF00 | byArray2[3] & 0xFF;
            value3 += 4;
            return;
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            throw new BitstreamHelper("VBRIVBRHeader Corrupted", arrayIndexOutOfBoundsException);
        }
    }

   public float getAngle() {
      if (!this.active) {
         float[][] floatValArr = new float[][]{{8.707483F, 8.0F, 12.0F}, {26.12245F, 24.0F, 36.0F}, {26.12245F, 24.0F, 36.0F}};
         return floatValArr[this.count19 - 1][this.count9];
      }

      double amountD = this.doubleValueArray[this.getCount19()] / this.getIndex4();
      if (this.count24 == 0 || this.count24 == 2) {
         amountD /= 2.0;
      }

      return (float)(amountD * (1000.0));
   }

   public int getIndex3() {
      return intValueArray[this.count24][this.count19 - 1][this.count6];
   }

   public boolean isActive6() {
      return this.count16 == 0;
   }

   public int getIndex4() {
      return intValueArray2[this.count24][this.count9];
   }

   public int getCount24() {
      return this.count24;
   }

   public int getCount6() {
      return this.count6;
   }

   @Override
   public String toString() {
      
      
      
      
      
      StringBuffer stringBuffer = new StringBuffer(200);
      stringBuffer.append("Layer ");
      stringBuffer.append(this.getString());
      stringBuffer.append(" frame ");
      stringBuffer.append(this.getString5());
      stringBuffer.append(' ');
      stringBuffer.append(this.getString4());
      if (!this.isActive6()) {
         stringBuffer.append(" no");
      }

      stringBuffer.append(" checksums");
      stringBuffer.append(' ');
      stringBuffer.append(this.getString3());
      stringBuffer.append(',');
      stringBuffer.append(' ');
      stringBuffer.append(this.getString2());
      return stringBuffer.toString();
   }

   public Mp3AudioDecoder() {
      this.stateByte = Mp3BitstreamReader.stateByte2;
      this.count20 = -1;
   }

   public int getCount19() {
      return this.count19;
   }

   public int getByteValArray2() {
      return this.byteValArray2;
   }

   public void handleMp3BitstreamReader(Mp3BitstreamReader mp3BitstreamReader, Mp3Crc16[] mp3Crc16Array) throws BitstreamHelper {
      
      
      
      
      
      
      boolean enabled = false;

      int count20;
      do {
         count20 = mp3BitstreamReader.resolveIndex(this.stateByte);
         this.count20 = count20;
         if (this.stateByte == Mp3BitstreamReader.stateByte2) {
            this.count24 = count20 >>> 19 & 1;
            if ((count20 >>> 20 & 1) == 0) {
               if (this.count24 != 0) {
                  throw mp3BitstreamReader.resolveBitstreamHelper(256);
               }

               this.count24 = 2;
            }

            if ((this.count9 = count20 >>> 10 & 3) == 3) {
               throw mp3BitstreamReader.resolveBitstreamHelper(256);
            }
         }

         this.count19 = 4 - (count20 >>> 17) & 3;
         this.count16 = count20 >>> 16 & 1;
         this.count6 = count20 >>> 12 & 15;
         this.count2 = count20 >>> 9 & 1;
         this.count11 = count20 >>> 6 & 3;
         this.count12 = count20 >>> 4 & 3;
         if (this.count11 == 1) {
            this.count7 = (this.count12 << 2) + 4;
         } else {
            this.count7 = 0;
         }

         if ((count20 >>> 3 & 1) == 1) {
            this.active3 = true;
         }

         if ((count20 >>> 2 & 1) == 1) {
            this.active2 = true;
         }

         if (this.count19 == 1) {
            this.count22 = 32;
         } else {
            int count6 = this.count6;
            if (this.count11 != 3) {
               if (count6 == 4) {
                  count6 = 1;
               } else {
                  count6 -= 4;
               }
            }

            if (count6 != 1 && count6 != 2) {
               if (this.count9 != 1 && (count6 < 3 || count6 > 5)) {
                  this.count22 = 30;
               } else {
                  this.count22 = 27;
               }
            } else if (this.count9 == 2) {
               this.count22 = 12;
            } else {
               this.count22 = 8;
            }
         }

         if (this.count7 > this.count22) {
            this.count7 = this.count22;
         }

         this.getIndex2();
         int value = mp3BitstreamReader.transformIndex2(this.intValueArray22);
         if (this.intValueArray22 >= 0 && value != this.intValueArray22) {
            throw mp3BitstreamReader.resolveBitstreamHelper(261);
         }

         if (mp3BitstreamReader.canAcceptIndex2((int)this.stateByte)) {
            if (this.stateByte == Mp3BitstreamReader.stateByte2) {
               this.stateByte = Mp3BitstreamReader.stateByte;
               mp3BitstreamReader.updateIndex(count20 & -521024);
            }

            enabled = true;
         } else {
            mp3BitstreamReader.syncStorage();
         }
      } while (!enabled);

      mp3BitstreamReader.resetState2();
      if (this.count16 == 0) {
         this.sampleShort = (short)mp3BitstreamReader.transformIndex3(16);
         if (this.mp3Crc16 == null) {
            this.mp3Crc16 = new Mp3Crc16();
         }

         this.mp3Crc16.handleIndex(count20, 16);
         mp3Crc16Array[0] = this.mp3Crc16;
      } else {
         mp3Crc16Array[0] = null;
      }
   }
}
