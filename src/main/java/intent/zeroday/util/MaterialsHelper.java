package intent.zeroday.util;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;

public class MaterialsHelper implements EnumFacingAxisApi {
   public transient int heightField;
   public transient int lengthField;
   public transient IBlockState[][][] addblocksField;
   public transient int widthField;

   @Override
   public int getIndex2() {
      return this.widthField;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public MaterialsHelper(NBTTagCompound nbtTagCompound) {
      
      
      
      
      String str = nbtTagCompound.getString("Materials");
      
      if (!str.equals("Alpha")) {
            throw new IllegalStateException("bad schematic " + str);
         }

         this.widthField = nbtTagCompound.getInteger("Width");
         this.heightField = nbtTagCompound.getInteger("Height");
         this.lengthField = nbtTagCompound.getInteger("Length");

      byte[] byteValArr;
      byte[] byteValArr2;
      byte[] byteValArr3;
      label78: {
         byteValArr = nbtTagCompound.getByteArray("Blocks");
         byteValArr2 = nbtTagCompound.getByteArray("Data");
         byteValArr3 = null;
         NBTTagCompound nbtTagCompound2 = nbtTagCompound;
         String str2 = "AddBlocks";
         if (!nbtTagCompound.hasKey("AddBlocks")) {
               break label78;
            }

            nbtTagCompound2 = nbtTagCompound;
            str2 = "AddBlocks";

         byte[] byteValArr4 = nbtTagCompound2.getByteArray(str2);
         byteValArr3 = new byte[byteValArr4.length * 2];
         int value = 0;
         if ((value < byteValArr4.length)) {
            do {
               byteValArr3[value * 2 + 0] = (byte)(byteValArr4[value] >> 4 & 15);
               byteValArr3[value * 2 + 1] = (byte)(byteValArr4[value] >> 0 & 15);
            } while (++value < byteValArr4.length);
         }
      }

      this.addblocksField = new IBlockState[this.widthField][this.lengthField][this.heightField];
      int value2 = 0;
      if ((value2 < this.heightField)) {
         do {
            int value3 = 0;
            if ((value3 < this.lengthField)) {
               do {
                  int value4 = 0;
                  if ((value4 < this.widthField)) {
                     do {
                        int value5 = (value2 * this.lengthField + value3) * this.widthField + value4;
                        int value6 = byteValArr[value5] & 255;
                        Object target = byteValArr3;
                        if (byteValArr3 != null) {
                              value6 |= byteValArr3[value5] << 8;
                           }

                           target = Block.blockRegistry.getObjectById(value6);

                        Block block2 = (Block)target;
                        int value7 = byteValArr2[value5] & 255;
                        this.addblocksField[value4][value3][value2] = block2.getStateFromMeta(value7);
                     } while (++value4 < this.widthField);
                  }
               } while (++value3 < this.lengthField);
            }
         } while (++value2 < this.heightField);
      }
   }

   @Override
   public IBlockState resolveBlockState(int posX, int posY, int posZ) {
      return this.addblocksField[posX][posZ][posY];
   }

   @Override
   public int getIndex3() {
      return this.heightField;
   }

   public MaterialsHelper(int widthField, int heightField, int lengthField, IBlockState[][][] stateArr) {
      this.widthField = widthField;
      this.heightField = heightField;
      this.lengthField = lengthField;
      this.addblocksField = stateArr;
   }

   @Override
   public int getIndex() {
      return this.lengthField;
   }
}
