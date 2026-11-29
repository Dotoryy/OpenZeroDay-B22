package intent.zeroday.audio;

import net.minecraft.entity.Entity;

public final class Mp3Crc16 {
   private static short sampleShort = -32763;
   private transient short sampleShort2 = -1;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void handleIndex(int value, int value2) {
      Entity[] entityArr = null;
      int value3 = 1 << value2 - 1;
      Entity[] entityArr2 = entityArr;

      label39:
      while (true) {
         int value4 = (this.sampleShort2 & '\u8000') == 0 ? 1 : 0;
         int value5 = value & value3;
         value5 = value5 == 0 ? 1 : 0;

         if ((value4 ^ value5) != 0) {
            this.sampleShort2 = (short)(this.sampleShort2 << 1);
            this.sampleShort2 = (short)(this.sampleShort2 ^ sampleShort);
            if ((value3 >>>= 1) != 0) {
                  continue;
               }

               if (entityArr2 == null) {
                  return;
               }
         }

         do {
            this.sampleShort2 = (short)(this.sampleShort2 << 1);
            if ((value3 >>>= 1) != 0) {
               continue label39;
            }
         } while (false);

         return;
      }
   }

   public short getShort() {
      short sampleShort2 = this.sampleShort2;
      this.sampleShort2 = -1;
      return sampleShort2;
   }
}
