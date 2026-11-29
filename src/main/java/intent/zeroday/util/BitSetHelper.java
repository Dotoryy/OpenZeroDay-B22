package intent.zeroday.util;
import baritone.api.utils.BaritoneUtil;


import com.google.common.collect.ImmutableSet;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;

public final class BitSetHelper {
   public static ImmutableSet<Block> immutableSet;
   private transient Int2ObjectOpenHashMap<String> int2ObjectOpenHashMap;
   public transient int count;
   private transient int[] intValueArray;
   private transient IBlockState[] iBlockStateArray;
   public static int count2;
   public transient long lastTimeMs;
   
   public static int count3;
   private transient Map<String, List<BlockPos>> lookupMap;
   private transient BitSet bitSet;
   public transient int count4;

   public final ArrayList<BlockPos> resolveArrayList(String str) {
      if (this.lookupMap.get(str) == null) {
         return null;
      }

      ArrayList list = new ArrayList();

      for (BlockPos pos : this.lookupMap.get(str)) {
         list.add(new BlockPos(pos.getX() + this.count * 16, pos.getY(), pos.getZ() + this.count4 * 16));
      }

      return list;
   }

   public final Map<String, List<BlockPos>> getLookupMap() {
      return this.lookupMap;
   }

   

   public final IBlockState resolveBlockState(int value, int value2, int value3, int value4) {
      int value5 = transformIndex(value, value2, value3);
      
      ChunkFaceMask chunkFaceMask = this.resolveChunkFaceMask(value5);
      
      int value6 = value3 << 4 | value;
      BitSetHelper bitSetHelper = this;
      BitSetHelper bitSetHelper2;
      if (bitSetHelper.intValueArray[value6] == value2 && chunkFaceMask != ChunkFaceMask.AVOID) {
            return this.iBlockStateArray[value6];
         }

         bitSetHelper2 = this;

      Int2ObjectOpenHashMap int2ObjectOpenHashMap2 = bitSetHelper2.int2ObjectOpenHashMap;
      Object int2ObjectOpenHashMap;
      if (int2ObjectOpenHashMap2 == null) {
            return chunkFaceMask == ChunkFaceMask.SOLID && value2 == 127 && value4 == -1
               ? Blocks.bedrock.getDefaultState()
               : BaritoneUtil.resolveBlockState(chunkFaceMask, value4);
         }

         int2ObjectOpenHashMap = this.int2ObjectOpenHashMap.get(value5);

      String str = (String)int2ObjectOpenHashMap;
      String str2 = str;
      if (str2 != null) {
         return BlockUtilHelper.resolveBlock2(str).getDefaultState();
      } else {
         return chunkFaceMask == ChunkFaceMask.SOLID && value2 == 127 && value4 == -1
            ? Blocks.bedrock.getDefaultState()
            : BaritoneUtil.resolveBlockState(chunkFaceMask, value4);
      }
   }

   private final void updateState() {
      for (Entry mapEntry : this.lookupMap.entrySet()) {
         for (BlockPos pos2 : (java.lang.Iterable<net.minecraft.util.BlockPos>) (java.lang.Iterable<?>) ((List)mapEntry.getValue())) {
            this.int2ObjectOpenHashMap.put(transformIndex(pos2.getX(), pos2.getY(), pos2.getZ()), (String)mapEntry.getKey());
         }
      }
   }

   public BitSetHelper(int count, int count4, BitSet bitSet2, IBlockState[] stateArr, Map map, long lastTimeMs) {
      
      
      updateBitSet(bitSet2);
      this.count = count;
      this.count4 = count4;
      this.bitSet = bitSet2;
      this.iBlockStateArray = stateArr;
      this.intValueArray = new int[256];
      this.lookupMap = map;
      this.lastTimeMs = lastTimeMs;
      if (map.isEmpty()) {
         this.int2ObjectOpenHashMap = null;
      } else {
         this.int2ObjectOpenHashMap = new Int2ObjectOpenHashMap();
         this.updateState();
      }

      this.updateState2();
   }

   public static final int transformIndex(int posX, int posY, int posZ) {
      return posX << 1 | posZ << 5 | posY << 9;
   }

   public final byte[] getByteArray() {
      return this.bitSet.toByteArray();
   }

   private ChunkFaceMask resolveChunkFaceMask(int value) {
      return ChunkFaceMask.resolveChunkFaceMask(this.bitSet.get(value), this.bitSet.get(value + 1));
   }

   static {
      immutableSet = ImmutableSet.of(
            Blocks.diamond_block,
            Blocks.coal_block,
            Blocks.iron_block,
            Blocks.gold_block,
            Blocks.emerald_ore,
            Blocks.emerald_block,
            new Block[]{
               Blocks.ender_chest,
               Blocks.furnace,
               Blocks.chest,
               Blocks.trapped_chest,
               Blocks.end_portal,
               Blocks.end_portal_frame,
               Blocks.mob_spawner,
               Blocks.barrier,
               Blocks.portal,
               Blocks.hopper,
               Blocks.beacon,
               Blocks.brewing_stand,
               Blocks.skull,
               Blocks.enchanting_table,
               Blocks.anvil,
               Blocks.lit_furnace,
               Blocks.bed,
               Blocks.dragon_egg,
               Blocks.jukebox,
               Blocks.web,
               Blocks.nether_wart,
               Blocks.ladder,
               Blocks.vine
            }
         );
   }

   public final IBlockState[] getIBlockStateArray() {
      return this.iBlockStateArray;
   }

   private static final void updateBitSet(BitSet bitSet3) {
      
      if (bitSet3.size() > 131072) {
         throw new IllegalArgumentException("BitSet of invalid length provided");
      }
   }

   private void updateState2() {
      for (int idx = 0; idx < 16; idx++) {
         for (int idx2 = 0; idx2 < 16; idx2++) {
            int value = idx << 4 | idx2;
            this.intValueArray[value] = 0;

            for (int idx3 = 256; idx3 >= 0; idx3--) {
               int value2 = transformIndex(idx2, idx3, idx);
               if (this.bitSet.get(value2) || this.bitSet.get(value2 + 1)) {
                  this.intValueArray[value] = idx3;
                  break;
               }
            }
         }
      }
   }
}
