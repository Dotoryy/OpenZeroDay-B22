package baritone.api.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.multiplayer.ChunkProviderClient;
import net.minecraft.util.BlockPos;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;

public enum BaritoneType implements BaritoneApiUtilApi {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") INSTANCE;

   private static int[] intValueArray;

   public List resolveList2(IPlayerContext playerContext, List list, int posX, int posY, int posZ) {
      
      if (list.contains(null)) {
            return new ArrayList();
         }

         ArrayList list2 = new ArrayList();
         if (list.isEmpty()) {
            return list2;
         }

         ChunkProviderClient chunkProviderClient = (ChunkProviderClient)playerContext.world().getChunkProvider();
         int value = posZ * posZ;
         int value2 = playerContext.playerFeet().getX() >> 4;
         int value3 = playerContext.playerFeet().getZ() >> 4;
         int posY2 = playerContext.playerFeet().getY();
         int value4 = posY2 >> 4;
         int[] intValArr = IntStream.range(0, 16).boxed().sorted(Comparator.comparingInt((Integer integer3) -> BaritoneType.transformIndex(value4, integer3))).mapToInt(BaritoneType::resolveIndex).toArray();
         int value5 = 0;
         boolean enabled = false;

         while (true) {
            boolean enabled2 = true;
            boolean enabled3 = false;

            for (int idx = -value5; idx <= value5; idx++) {
               for (int idx2 = -value5; idx2 <= value5; idx2++) {
                  int value6 = idx * idx + idx2 * idx2;
                  int value7 = value5;
                  int value8 = value6;
                  if (value8 == value7) {
                     enabled3 = true;
                     int value9 = idx + value2;
                     int value10 = idx2 + value3;
                     Chunk chunk2 = (Chunk)chunkProviderClient.chunkMapping.getValueByKey(ChunkCoordIntPair.chunkXZ2Int(value9, value10));
                     if (chunk2 != null) {
                        enabled2 = false;
                        boolean enabled4 = this.canAcceptIndex(value9 << 4, value10 << 4, chunk2, list, list2, posX, posY, posY2, intValArr);
                        if (enabled4) {
                           enabled = true;
                        }
                     }
                  }
               }
            }

            boolean enabled5 = enabled2;
            if (enabled5 && enabled3 || list2.size() >= posX && (value5 > value || value5 > 1 && enabled)) {
               return list2;
            }

            value5++;
         }
   }

   private static final String a(byte[] byteValArr) {
      int value = 0;
      int length;
      char[] charValArr = new char[length = byteValArr.length];

      for (int idx = 0; idx < length; idx++) {
         int value2;
         if ((value2 = 255 & byteValArr[idx]) < 192) {
            charValArr[value++] = (char)value2;
         } else if (value2 < 224) {
            char charCode = (char)((char)(value2 & 31) << 6);
            byte byteData = byteValArr[++idx];
            charCode = (char)(charCode | (char)(byteData & 63));
            charValArr[value++] = charCode;
         } else if (idx < length - 2) {
            char charCode2 = (char)((char)(value2 & 15) << '\f');
            byte byteData2 = byteValArr[++idx];
            charCode2 = (char)(charCode2 | (char)(byteData2 & 63) << 6);
            byteData2 = byteValArr[++idx];
            charCode2 = (char)(charCode2 | (char)(byteData2 & 63));
            charValArr[value++] = charCode2;
         }
      }

      return new String(charValArr, 0, value);
   }

   private boolean canAcceptIndex(int value, int value2, Chunk chunk3, List<Block> list2, Collection<BlockPos> collection, int posX, int posY, int posZ, int[] intValArr2) {
      ExtendedBlockStorage[] extendedBlockStorageArr = chunk3.getBlockStorageArray();
      boolean enabled = false;

      for (int idx = 0; idx < 16; idx++) {
         int value3 = intValArr2[idx];
         ExtendedBlockStorage extendedBlockStorage = extendedBlockStorageArr[value3];
         if (extendedBlockStorage != null && extendedBlockStorage.getData() != null) {
            int value4 = value3 << 4;

            for (int idx2 = 0; idx2 < 16; idx2++) {
               for (int idx3 = 0; idx3 < 16; idx3++) {
                  for (int idx4 = 0; idx4 < 16; idx4++) {
                     IBlockState state2 = extendedBlockStorage.get(idx4, idx2, idx3);
                     if (list2.contains(state2.getBlock())) {
                        int value5 = value4 | idx2;
                        if (collection.size() >= posX) {
                           if (Math.abs(value5 - posZ) < posY) {
                              enabled = true;
                           } else if (enabled) {
                              return true;
                           }
                        }

                        collection.add(new BlockPos(value | idx4, value5, value2 | idx3));
                     }
                  }
               }
            }
         }
      }

      return enabled;
   }

   private static final int resolveIndex(Integer integer) {
      return integer;
   }

   private static final int transformIndex(int value, Integer integer2) {
      return Math.abs(integer2 - value);
   }

   static {
      intValueArray = IntStream.range(0, 16).toArray();
   }


   public List resolveList(IPlayerContext playerContext, List list3, ChunkCoordIntPair chunkCoordIntPair, int value, int value2) {
      
      if (list3.isEmpty()) {
         return Collections.emptyList();
      } else {
         ChunkProviderClient chunkProviderClient2 = (ChunkProviderClient)playerContext.world().getChunkProvider();
         Chunk chunk4 = (Chunk)chunkProviderClient2.chunkMapping.getValueByKey(ChunkCoordIntPair.chunkXZ2Int(chunkCoordIntPair.chunkXPos, chunkCoordIntPair.chunkZPos));
         int posY = playerContext.playerFeet().getY();
         if (chunk4 != null && !chunk4.isEmpty()) {
            ArrayList list = new ArrayList();
            this.canAcceptIndex(chunkCoordIntPair.chunkXPos << 4, chunkCoordIntPair.chunkZPos << 4, chunk4, list3, list, value, value2, posY, intValueArray);
            return list;
         } else {
            return Collections.emptyList();
         }
      }
   }
}
