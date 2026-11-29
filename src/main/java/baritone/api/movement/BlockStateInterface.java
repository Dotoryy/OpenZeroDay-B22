package baritone.api.movement;
import baritone.api.utils.BaritoneBitSetHelper;
import baritone.api.utils.BaritoneWorldData;
import baritone.api.utils.IPlayerContext;
import intent.zeroday.util.LongHashMapApi;


import baritone.pathing.BaritoneCore;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.LongHashMap;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public final class BlockStateInterface {
   private transient Chunk chunk = null;
   private transient LongHashMap longHashMap;
   private static IBlockState iBlockState = Blocks.air.getDefaultState();
   private transient BaritoneWorldData baritoneWorldData;
   private transient boolean hasValue;
   private transient BaritoneBitSetHelper baritoneBitSetHelper = null;

   public IBlockState resolveBlockState(int posX, int posY, int posZ) {
      
      
      
      int value = posY;
      int value2;
      if (value < 0) {
            return iBlockState;
         }

         value2 = posY;

      int value3 = value2;
      if (value3 >= 256) {
            return iBlockState;
         }

         value2 = ((this.hasValue) ? 1 : 0);

      if (value2 != 0) {
         Chunk chunk2 = this.chunk;
         Chunk chunk3 = chunk2;
         Chunk chunk4;
         if (chunk3 != null && chunk2.xPosition == posX >> 4 && chunk2.zPosition == posZ >> 4) {
               return chunk2.getBlockState(new BlockPos(posX, posY, posZ));
            }

            chunk4 = (Chunk)this.longHashMap.getValueByKey(ChunkCoordIntPair.chunkXZ2Int(posX >> 4, posZ >> 4));

         Chunk chunk5 = chunk4;
         if (chunk5 != null) {
            Chunk chunk6 = chunk5;
            

            if (chunk6.isLoaded()) {
               this.chunk = chunk5;
               return chunk5.getBlockState(new BlockPos(posX, posY, posZ));
            }
         }
      }

      BaritoneBitSetHelper baritoneBitSetHelper2;
      label106: {
         label107: {
            baritoneBitSetHelper2 = this.baritoneBitSetHelper;
            BaritoneBitSetHelper baritoneBitSetHelper3 = baritoneBitSetHelper2;
            BaritoneBitSetHelper baritoneBitSetHelper4;
            if (baritoneBitSetHelper3 == null) {
                  break label107;
               }

               baritoneBitSetHelper4 = baritoneBitSetHelper2;

            value2 = baritoneBitSetHelper4.getCount2();
            int value4 = posX >> 9;
            int value5 = value2;
            int value6;
            if (value5 != value4) {
                  break label107;
               }

               value2 = baritoneBitSetHelper2.getCount3();
               value6 = posZ >> 9;

            if (value2 == value6) {
               break label106;
            }
         }

         BaritoneWorldData baritoneBaritoneComponen = this.baritoneWorldData;
         BaritoneWorldData baritoneBaritoneComponen2;
         if (baritoneBaritoneComponen == null) {
               return iBlockState;
            }

            baritoneBaritoneComponen2 = this.baritoneWorldData;

         BaritoneBitSetHelper baritoneBitSetHelper5 = baritoneBaritoneComponen2.cachedWorld.resolveBaritoneBitSetHelper(posX >> 9, posZ >> 9);
         BaritoneBitSetHelper baritoneBitSetHelper6 = baritoneBitSetHelper5;
         BaritoneBitSetHelper baritoneBitSetHelper7;
         if (baritoneBitSetHelper6 == null) {
               return iBlockState;
            }

            this.baritoneBitSetHelper = baritoneBitSetHelper5;
            baritoneBitSetHelper7 = baritoneBitSetHelper5;

         baritoneBitSetHelper2 = baritoneBitSetHelper7;
      }

      IBlockState state2 = baritoneBitSetHelper2.resolveBlockState(posX & 511, posY, posZ & 511);
      IBlockState state3 = state2;
      IBlockState state4;
      if (state3 == null) {
            return iBlockState;
         }

         state4 = state2;

      return state4;
   }

   public BlockStateInterface(IPlayerContext playerContext, boolean enabled) {
      this(playerContext.world(), (BaritoneWorldData)playerContext.getCachedWorldData(), enabled);
   }

   public IBlockState resolveBlockState2(BlockPos pos) {
      
      
      return this.resolveBlockState(pos.getX(), pos.getY(), pos.getZ());
   }

   public boolean canAcceptIndex(int value, int value2) {
      Chunk chunk7 = this.chunk;
      if (chunk7 != null && chunk7.xPosition == value >> 4 && chunk7.zPosition == value2 >> 4) {
         return true;
      }

      chunk7 = (Chunk)this.longHashMap.getValueByKey(ChunkCoordIntPair.chunkXZ2Int(value >> 4, value2 >> 4));
      if (chunk7 != null && chunk7.isLoaded()) {
         this.chunk = chunk7;
         return true;
      }

      BaritoneBitSetHelper baritoneBitSetHelper8 = this.baritoneBitSetHelper;
      if (baritoneBitSetHelper8 != null && baritoneBitSetHelper8.getCount2() == value >> 9 && baritoneBitSetHelper8.getCount3() == value2 >> 9) {
         return baritoneBitSetHelper8.canAcceptIndex(value & 511, value2 & 511);
      }

      if (this.baritoneWorldData == null) {
         return false;
      }

      baritoneBitSetHelper8 = this.baritoneWorldData.cachedWorld.resolveBaritoneBitSetHelper(value >> 9, value2 >> 9);
      if (baritoneBitSetHelper8 == null) {
         return false;
      }

      this.baritoneBitSetHelper = baritoneBitSetHelper8;
      return baritoneBitSetHelper8.canAcceptIndex(value & 511, value2 & 511);
   }

   public static final IBlockState resolveBlockState3(IPlayerContext playerContext, BlockPos pos2) {
      
      
      return new BlockStateInterface(playerContext).resolveBlockState(pos2.getX(), pos2.getY(), pos2.getZ());
   }

   public BlockStateInterface(IPlayerContext playerContext) {
      this(playerContext, false);
   }

   public BlockStateInterface(World world2, BaritoneWorldData baritoneBaritoneComponen3, boolean enabled) {
      this.baritoneWorldData = baritoneBaritoneComponen3;
      LongHashMap longHashMap2 = ((LongHashMapApi)world2.getChunkProvider()).fetchLongHashMap();
      if (enabled) {
         this.longHashMap = longHashMap2;
      } else {
         this.longHashMap = longHashMap2;
      }

      this.hasValue = !BaritoneCore.getBaritoneSettings().pathThroughCachedOnly.value;
      if (!Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
         throw new IllegalStateException();
      }
   }

   public boolean canAcceptIndex2(int value, int value2) {
      return this.longHashMap.containsItem(ChunkCoordIntPair.chunkXZ2Int(value >> 4, value2 >> 4));
   }

   public static final Block resolveBlock(IPlayerContext playerContext, BlockPos pos3) {
      
      
      return resolveBlockState3(playerContext, pos3).getBlock();
   }
}
