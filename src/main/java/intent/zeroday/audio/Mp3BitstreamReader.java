package intent.zeroday.audio;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

public final class Mp3BitstreamReader implements Mp3BitstreamErrorCodes {
   private transient byte[] byteValArray;
   private transient int[] intValueArray;
   private transient boolean active;
   private static int count;
   private transient int[] intValueArray2;
   private transient Mp3AudioDecoder mp3AudioDecoder;
   private transient byte[] byteValArray2;
   private transient int intValueArray3;
   private transient int intValueArray22;
   
   private transient Mp3Crc16[] mp3Crc16Array;
   private transient byte[] byteValArray3;
   private transient PushbackInputStream pushbackInputStream;
   public static byte stateByte;
   private transient boolean hasByteValArray3;
   public static byte stateByte2;
   private transient int count11;
   private transient int count12;
   private transient int byteValArray32;

   private Mp3AudioDecoder getMp3AudioDecoder() throws BitstreamHelper {
      
      
      if (this.byteValArray32 == -1) {
         this.updateState();
      }

      return this.mp3AudioDecoder;
   }

   public boolean canAcceptIndex(int posX, int posY, int posZ) {
      boolean enabled = false;
      if (posY == stateByte2) {
         enabled = (posX & -2097152) == -2097152;
      } else {
         enabled = (posX & -521216) == posZ && (posX & 192) == 192 == this.active;
      }

      if (enabled) {
         enabled = (posX >>> 10 & 3) != 3;
      }

      if (enabled) {
         enabled = (posX >>> 17 & 3) != 0;
      }

      if (enabled) {
         enabled = (posX >>> 19 & 3) != 1;
      }

      return enabled;
   }

   public int transformIndex(int value) {
      return this.transformIndex3(value);
   }

   

   protected BitstreamHelper resolveBitstreamHelper(int value) {
      
      
      return new BitstreamHelper(value, null);
   }

   public void updateIndex(int value) {
      this.count12 = value & -193;
      this.active = (value & 192) == 192;
   }

   public int getCount11() {
      return this.count11;
   }

   public InputStream getInputStream() {
      return this.byteValArray == null ? null : new ByteArrayInputStream(this.byteValArray);
   }

   public int resolveIndex(byte byteData) throws BitstreamHelper {
      
      
      
      int value = this.resolveIndex4(this.byteValArray2, 0, 3);
      if (value != 3) {
         throw this.resolveBitstreamHelper2(260, null);
      }

      int value2 = this.byteValArray2[0] << 16 & 0xFF0000 | this.byteValArray2[1] << 8 & 0xFF00 | this.byteValArray2[2] << 0 & 0xFF;

      boolean enabled;
      do {
         value2 <<= 8;
         if (this.resolveIndex4(this.byteValArray2, 3, 1) != 1) {
            throw this.resolveBitstreamHelper2(260, null);
         }

         value2 |= this.byteValArray2[3] & 255;
         enabled = this.canAcceptIndex(value2, byteData, this.count12);
      } while (!enabled);

      return value2;
   }

   protected BitstreamHelper resolveBitstreamHelper2(int value, Throwable throwable) {
      
      
      return new BitstreamHelper(value, throwable);
   }

   public void syncStorage() throws BitstreamHelper {
      
      
      if (this.intValueArray22 == -1 && this.intValueArray3 == -1 && this.byteValArray32 > 0) {
         try {
            this.pushbackInputStream.unread(this.byteValArray3, 0, this.byteValArray32);
         } catch (IOException ioException) {
            throw this.resolveBitstreamHelper(258);
         }
      }
   }

   private void writeInputStream(InputStream inputStream) {
      int count11 = -1;

      try {
         inputStream.mark(10);
         count11 = this.resolveIndex3(inputStream);
         this.count11 = count11;
      } catch (IOException ioException2) {
      } finally {
         try {
            inputStream.reset();
         } catch (IOException ioException3) {
         }
      }

      try {
         if (count11 > 0) {
            this.byteValArray = new byte[count11];
            inputStream.read(this.byteValArray, 0, this.byteValArray.length);
         }
      } catch (IOException ioException4) {
      }
   }

   public void resetState() {
      this.byteValArray32 = -1;
      this.intValueArray22 = -1;
      this.intValueArray3 = -1;
   }

   public void resetState2() throws BitstreamHelper {
      int value = 0;
      byte[] byteValArr = this.byteValArray3;
      int byteValArray32 = this.byteValArray32;

      for (byte byteData = 0; byteData < byteValArray32; byteData += 4) {
         byte byteData2 = 0;
         byte byteData3 = 0;
         byte byteData4 = 0;
         byte byteData5 = 0;
         byteData2 = byteValArr[byteData];
         if (byteData + 1 < byteValArray32) {
            byteData3 = byteValArr[byteData + 1];
         }

         if (byteData + 2 < byteValArray32) {
            byteData4 = byteValArr[byteData + 2];
         }

         if (byteData + 3 < byteValArray32) {
            byteData5 = byteValArr[byteData + 3];
         }

         this.intValueArray2[value++] = byteData2 << 24 & 0xFF000000 | byteData3 << 16 & 0xFF0000 | byteData4 << 8 & 0xFF00 | byteData5 & 255;
      }

      this.intValueArray22 = 0;
      this.intValueArray3 = 0;
   }

   public int transformIndex2(int byteValArray32) throws BitstreamHelper {
      
      
      int value = 0;
      value = this.resolveIndex2(this.byteValArray3, 0, byteValArray32);
      this.byteValArray32 = byteValArray32;
      this.intValueArray22 = -1;
      this.intValueArray3 = -1;
      return value;
   }

   public Mp3AudioDecoder getMp3AudioDecoder2() throws BitstreamHelper {
      
      
      
      
      Mp3AudioDecoder mp3AudioDecoder2 = null;

      try {
         mp3AudioDecoder2 = this.getMp3AudioDecoder();
         if (this.hasByteValArray3) {
            mp3AudioDecoder2.updateByteArray(this.byteValArray3);
            this.hasByteValArray3 = false;
         }
      } catch (BitstreamHelper bitstreamHelper) {
         if (bitstreamHelper.getCount() == 261) {
            try {
               this.resetState();
               mp3AudioDecoder2 = this.getMp3AudioDecoder();
            } catch (BitstreamHelper bitstreamHelper2) {
               if (bitstreamHelper2.getCount() != 260) {
                  throw this.resolveBitstreamHelper2(bitstreamHelper2.getCount(), bitstreamHelper2);
               }
            }
         } else if (bitstreamHelper.getCount() != 260) {
            throw this.resolveBitstreamHelper2(bitstreamHelper.getCount(), bitstreamHelper);
         }
      }

      return mp3AudioDecoder2;
   }

   public void syncStorage2() throws BitstreamHelper {
      
      

      try {
         this.pushbackInputStream.close();
      } catch (IOException ioException5) {
         throw this.resolveBitstreamHelper2(258, ioException5);
      }
   }

   public Mp3BitstreamReader(InputStream inputStream2) {
      
      this.intValueArray2 = new int[433];
      this.byteValArray3 = new byte[1732];
      this.count11 = 0;
      this.intValueArray = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 131071};
      this.mp3AudioDecoder = new Mp3AudioDecoder();
      this.byteValArray2 = new byte[4];
      this.mp3Crc16Array = new Mp3Crc16[1];
      this.byteValArray = null;
      this.hasByteValArray3 = true;
      if (inputStream2 == null) {
         throw new NullPointerException("in");
      }

      inputStream2 = new BufferedInputStream(inputStream2);
      this.writeInputStream(inputStream2);
      this.hasByteValArray3 = true;
      this.pushbackInputStream = new PushbackInputStream(inputStream2, 1732);
      this.resetState();
   }

   public int transformIndex3(int value) {
      
      int value2 = 0;
      
      int value3 = this.intValueArray3 + value;
      int intValueArray22 = this.intValueArray22;
      int value4;
      if (intValueArray22 < 0) {
            this.intValueArray22 = 0;
         }

         value4 = value3;

      byte byteData = 32;
      int value5 = value4;
      int value6;
      char charCode;
      if (value5 <= byteData) {
            value2 = this.intValueArray2[this.intValueArray22] >>> 32 - value3 & this.intValueArray[value];
            if ((this.intValueArray3 += value) == 32) {
               this.intValueArray3 = 0;
               this.intValueArray22++;
            }

            return value2;
         }

         value6 = this.intValueArray2[this.intValueArray22];
         charCode = '\uffff';

      int value7 = value6 & charCode;
      this.intValueArray22++;
      int value8 = this.intValueArray2[this.intValueArray22] & -65536;
      value2 = value7 << 16 & -65536 | value8 >>> 16 & 65535;
      value2 >>>= 48 - value3;
      value2 &= this.intValueArray[value];
      this.intValueArray3 = value3 - 32;
      return value2;
   }

   private void updateState() throws BitstreamHelper {
      
      
      this.mp3AudioDecoder.handleMp3BitstreamReader(this, this.mp3Crc16Array);
   }

   static {
      stateByte2 = 0;
      stateByte = 1;
   }

   private int resolveIndex2(byte[] byteValArr2, int value, int value2) throws BitstreamHelper {
      
      
      int value3 = 0;

      try {
         while (value2 > 0) {
            int value4 = this.pushbackInputStream.read(byteValArr2, value, value2);

            label34: {
               try {
                  if (value4 != -1) {
                     break label34;
                  }
               } catch (RuntimeException runtimeException) { throw runtimeException; }

               while (true) {
                  try {
                     if (value2-- <= 0) {
                        return value3;
                     }
                  } catch (RuntimeException runtimeException2) { throw runtimeException2; }

                  byteValArr2[value++] = 0;
               }
            }

            value3 += value4;
            value += value4;
            value2 -= value4;
         }

         return value3;
      } catch (IOException ioException6) {
         throw this.resolveBitstreamHelper2(258, ioException6);
      }
   }

   private int resolveIndex3(InputStream inputStream3) throws IOException {
      byte[] byteValArr3 = new byte[4];
      int value = -10;
      inputStream3.read(byteValArr3, 0, 3);
      if (byteValArr3[0] == 73 && byteValArr3[1] == 68 && byteValArr3[2] == 51) {
         inputStream3.read(byteValArr3, 0, 3);
         byte byteData = byteValArr3[0];
         byte byteData2 = byteValArr3[1];
         inputStream3.read(byteValArr3, 0, 4);
         value = (byteValArr3[0] << 21) + (byteValArr3[1] << 14) + (byteValArr3[2] << 7) + byteValArr3[3];
      }

      return value + 10;
   }

   public int transformIndex4(int value) {
      return this.transformIndex3(value);
   }

   private int resolveIndex4(byte[] byteValArr4, int value, int value2) throws BitstreamHelper {
      
      
      int value3 = 0;

      try {
         while (value2 > 0) {
            int value4 = this.pushbackInputStream.read(byteValArr4, value, value2);

            try {
               if (value4 == -1) {
                  break;
               }
            } catch (RuntimeException runtimeException3) { throw runtimeException3; }

            value3 += value4;
            value += value4;
            value2 -= value4;
         }

         return value3;
      } catch (IOException ioException7) {
         throw this.resolveBitstreamHelper2(258, ioException7);
      }
   }

   public boolean canAcceptIndex2(int value) throws BitstreamHelper {
      
      
      int value2 = this.resolveIndex4(this.byteValArray2, 0, 4);
      int value3 = this.byteValArray2[0] << 24 & 0xFF000000
         | this.byteValArray2[1] << 16 & 0xFF0000
         | this.byteValArray2[2] << 8 & 0xFF00
         | this.byteValArray2[3] << 0 & 0xFF;

      try {
         this.pushbackInputStream.unread(this.byteValArray2, 0, value2);
      } catch (IOException ioException8) {
      }

      boolean enabled = false;
      switch (value2) {
         case 0:
            enabled = true;
         case 1:
         case 2:
         case 3:
         default:
            break;
         case 4:
            enabled = this.canAcceptIndex(value3, value, this.count12);
      }

      return enabled;
   }
}
