package baritone.api.utils;
import intent.zeroday.util.BitSetHelper;
import intent.zeroday.util.BlockUtilHelper;
import intent.zeroday.util.ChunkFaceMask;


import baritone.pathing.MovementHelper;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;

public final class BaritoneUtil {
   private static int[] intValueArray;

   public static final IBlockState resolveBlockState(ChunkFaceMask chunkFaceMask, int value) {
      switch (getIndexArray()[chunkFaceMask.ordinal()]) {
         case 1:
            return Blocks.air.getDefaultState();
         case 2:
            return Blocks.water.getDefaultState();
         case 3:
            return Blocks.lava.getDefaultState();
         case 4:
            switch (value) {
               case -1:
                  return Blocks.netherrack.getDefaultState();
               case 0:
               default:
                  return Blocks.stone.getDefaultState();
               case 1:
                  return Blocks.end_stone.getDefaultState();
            }
         default:
            return null;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final BitSetHelper resolveBitSetHelper(Chunk chunk2) {
      
      
      
      
      Entity[] entityArr = null;
      HashMap map = new HashMap();
      BitSet bitSet = new BitSet(131072);
      Entity[] entityArr2 = entityArr;

      try {
         ExtendedBlockStorage[] extendedBlockStorageArr = chunk2.getBlockStorageArray();
         int value = 0;
         if ((value < 16)) {
            do {
               ExtendedBlockStorage extendedBlockStorage = extendedBlockStorageArr[value];
               if ((extendedBlockStorage == null)) {
                  value++;
               } else {
                  int value2 = value << 4;
                  int value3 = 0;
                  if ((value3 >= 16)) {
                     value++;
                  } else {
                     do {
                        int value4 = value3 | value2;
                        int value5 = 0;
                        if ((value5 < 16)) {
                           do {
                              int value6 = 0;
                              if ((value6 < 16)) {
                                 do {
                                    int value7 = BitSetHelper.transformIndex(value6, value4, value5);
                                    IBlockState state2 = extendedBlockStorage.get(value6, value3, value5);
                                    boolean[] booleanValArr = resolveChunkFaceMask(state2, chunk2, value6, value4, value5).getEnabledFlagArray();
                                    bitSet.set(value7, booleanValArr[0]);
                                    bitSet.set(value7 + 1, booleanValArr[1]);
                                    Block block2 = state2.getBlock();
                                    if (BitSetHelper.immutableSet.contains(block2)) {
                                       String str = BlockUtilHelper.resolveString(block2);
                                       ((java.util.List) map.computeIfAbsent(str, (java.util.function.Function<java.lang.String, java.util.List>) BaritoneUtil::resolveList)).add(new BlockPos(value6, value4, value5));
                                    }
                                 } while (++value6 < 16);
                              }
                           } while (++value5 < 16);
                        }
                     } while (++value3 < 16);

                     value++;
                  }
               }
            } while (value < 16);
         }
      } catch (Exception ex) {
         ex.printStackTrace();
      }

      IBlockState[] stateArr = new IBlockState[256];
      int value8 = 0;
      if ((value8 >= 16)) {
         return new BitSetHelper(chunk2.xPosition, chunk2.zPosition, bitSet, stateArr, map, System.currentTimeMillis());
      }

      do {
         int value9 = 0;
         if ((value9 < 16)) {
            label134:
            do {
               int value10 = 255;
               if ((value10 < 0)) {
                  stateArr[value8 << 4 | value9] = Blocks.air.getDefaultState();

                  value9++;
               } else {
                  do {
                     int value11 = BitSetHelper.transformIndex(value9, value10, value8);
                     if (!bitSet.get(value11)) {
                           if (bitSet.get(value11 + 1)) {
                              stateArr[value8 << 4 | value9] = chunk2.getBlockState(new BlockPos(value9, value10, value8));
                              if (entityArr2 == null) {
                                 value9++;
                                 continue label134;
                              }

                              value10--;
                           } else {
                              value10--;
                           }
                        } else {
                           stateArr[value8 << 4 | value9] = chunk2.getBlockState(new BlockPos(value9, value10, value8));
                           if (entityArr2 == null) {
                              value9++;
                              continue label134;
                           }

                           value10--;
                        }
                  } while (value10 >= 0);

                  stateArr[value8 << 4 | value9] = Blocks.air.getDefaultState();

                  value9++;
               }
            } while (value9 < 16);
         }
      } while (++value8 < 16);

      return new BitSetHelper(chunk2.xPosition, chunk2.zPosition, bitSet, stateArr, map, System.currentTimeMillis());
   }

   private static final List resolveList(String str) {
      return new ArrayList<>();
   }

   private static final ChunkFaceMask resolveChunkFaceMask(IBlockState state3, Chunk chunk3, int posX, int posY, int posZ) {
      
      
      
      
      
      Block block3 = state3.getBlock();
      if (block3 != Blocks.water && block3 != Blocks.flowing_water) {
         if (MovementHelper.canAcceptBlock2(block3) || MovementHelper.canAcceptBlockState3(state3)) {
            return ChunkFaceMask.AVOID;
         } else {
            return block3 != Blocks.air
                  && !(block3 instanceof BlockTallGrass)
                  && !(block3 instanceof BlockDoublePlant)
                  && !(block3 instanceof BlockFlower)
               ? ChunkFaceMask.SOLID
               : ChunkFaceMask.AIR;
         }
      } else {
         if (MovementHelper.canAcceptBlockState4(state3)) {
            return ChunkFaceMask.AVOID;
         }

         if ((posX == 15 || !MovementHelper.canAcceptBlockState4(chunk3.getBlockState(new BlockPos(posX + 1, posY, posZ))))
            && (posX == 0 || !MovementHelper.canAcceptBlockState4(chunk3.getBlockState(new BlockPos(posX - 1, posY, posZ))))
            && (posZ == 15 || !MovementHelper.canAcceptBlockState4(chunk3.getBlockState(new BlockPos(posX, posY, posZ + 1))))
            && (posZ == 0 || !MovementHelper.canAcceptBlockState4(chunk3.getBlockState(new BlockPos(posX, posY, posZ - 1))))) {
            if (posX != 0 && posX != 15 && posZ != 0 && posZ != 15) {
               return ChunkFaceMask.WATER;
            } else {
               return BlockLiquid.getFlowDirection(
                        chunk3.getWorld(), new BlockPos(posX + chunk3.xPosition << 4, posY, posZ + chunk3.zPosition << 4), state3.getBlock().getMaterial()
                     )
                     == (-1000.0)
                  ? ChunkFaceMask.WATER
                  : ChunkFaceMask.AVOID;
            }
         } else {
            return ChunkFaceMask.AVOID;
         }
      }
   }

   private BaritoneUtil() {
   }

   public static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }

      int[] intValArr = new int[ChunkFaceMask.values().length];

      try {
         intValArr[ChunkFaceMask.AIR.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[ChunkFaceMask.AVOID.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[ChunkFaceMask.SOLID.ordinal()] = 4;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      try {
         intValArr[ChunkFaceMask.WATER.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError4) {
      }

      intValueArray = intValArr;
      return intValArr;
   }
}
