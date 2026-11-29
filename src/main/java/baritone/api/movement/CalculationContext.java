package baritone.api.movement;
import baritone.api.utils.BaritoneEntityPlayerSP;
import baritone.api.utils.BaritoneWorldData;
import baritone.api.utils.IBaritone;


import baritone.pathing.BaritoneCore;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class CalculationContext {
   public transient boolean hasValue;
   public transient double coordVal;
   public transient int value;
   public transient boolean hasValue2;
   public transient double value2;
   public transient boolean hasValue3;
   public transient int value3;
   public transient boolean hasValue4;
   public transient BaritoneWorldData baritoneWorldData;
   public transient double value4;
   public transient double value5;
   public transient boolean hasBaritoneItemStackUtil;
   public transient boolean hasValue5;
   public transient PathFavoring pathFavoring;
   public transient boolean hasValue6;
   public transient boolean hasValue7;
   public transient IBaritone baritone;
   private static ItemStack itemStack = new ItemStack(Items.water_bucket);
   public transient boolean hasFoodLevel;
   public transient boolean active;
   public transient double value6;
   public transient BlockStateInterface blockStateInterface;
   public transient boolean isHellWorld;
   public transient World world;
   public transient double value7;
   public transient BaritoneEntityPlayerSP baritoneEntityPlayerSP;

   public CalculationContext(IBaritone baritone, boolean active) {
      
      
      EntityPlayerSP player;
      int value;
      label76: {
         label79: {
            
            
            
            this.active = active;
            
            this.baritone = baritone;
            player = baritone.getBaritoneApiUtil().player();
            this.world = baritone.getBaritoneApiUtil().world();
            this.baritoneWorldData = (BaritoneWorldData)baritone.getBaritoneWorldProvider2().getCachedWorldData();
            this.blockStateInterface = new BlockStateInterface(this.world, this.baritoneWorldData, active);
            this.baritoneEntityPlayerSP = new BaritoneEntityPlayerSP(player);
            value = (BaritoneCore.getBaritoneSettings().allowPlace.value ? 1 : 0);
            if (!((value) != 0)) {
                  break label79;
               }

               value = ((((BaritoneCore)baritone).getBaritoneItemStackUtil().isActive()) ? 1 : 0);

            

            if (((value)) != 0) {
               value = 1;
               break label76;
            }
         }

         value = 0;
      }

      label65: {
         label80: {
            this.hasBaritoneItemStackUtil = (boolean)((value) != 0);
            value = (BaritoneCore.getBaritoneSettings().allowWaterBucketFall.value ? 1 : 0);
            if (!((value) != 0)) {
                  break label80;
               }

               value = ((canAcceptIndex(player.inventory.getInventorySlotContainItem(itemStack.getItem()))) ? 1 : 0);

            if (!((value) != 0)) {
                  break label80;
               }

               value = ((this.world.provider.isHellWorld) ? 1 : 0);

            

            if (!((value) != 0)) {
               value = (((boolean)true) ? 1 : 0);
               break label65;
            }
         }

         value = (((boolean)false) ? 1 : 0);
      }

      label49: {
         label81: {
            this.isHellWorld = (((value) & 1) != 0);
            value = (BaritoneCore.getBaritoneSettings().allowSprint.value ? 1 : 0);
            if (value == 0) {
                  break label81;
               }

               value = player.getFoodStats().getFoodLevel();

            

            if (value > 6) {
               value = 1;
               break label49;
            }
         }

         value = 0;
      }

      this.hasFoodLevel = (boolean)((value) != 0);
      this.value2 = BaritoneCore.getBaritoneSettings().blockPlacementPenalty.value;
      this.hasValue6 = BaritoneCore.getBaritoneSettings().allowBreak.value;
      this.hasValue7 = BaritoneCore.getBaritoneSettings().allowParkour.value;
      this.hasValue4 = BaritoneCore.getBaritoneSettings().allowParkourPlace.value;
      this.hasValue2 = BaritoneCore.getBaritoneSettings().allowJumpAt256.value;
      this.hasValue5 = BaritoneCore.getBaritoneSettings().assumeWalkOnWater.value;
      this.hasValue3 = BaritoneCore.getBaritoneSettings().allowDiagonalDescend.value;
      this.hasValue = BaritoneCore.getBaritoneSettings().allowDownward.value;
      this.value = BaritoneCore.getBaritoneSettings().maxFallHeightNoWater.value;
      this.value3 = BaritoneCore.getBaritoneSettings().maxFallHeightBucket.value;
      byte byteData = 0;
      byte byteData2 = byteData;
      if (byteData > 3) {
            byteData = 3;
         }

         byteData2 = byteData;

      float amountF = byteData2 / 3.0F;
      this.coordVal = (9.09090909090909) * (1.0F - amountF) + (4.63284688441047) * amountF;
      this.value7 = BaritoneCore.getBaritoneSettings().blockBreakAdditionalPenalty.value;
      this.value5 = BaritoneCore.getBaritoneSettings().backtrackCostFavoringCoefficient.value;
      this.value4 = BaritoneCore.getBaritoneSettings().jumpPenalty.value;
      this.value6 = BaritoneCore.getBaritoneSettings().walkOnWaterOnePenalty.value;
      this.pathFavoring = new PathFavoring(this.world.getWorldBorder());
   }

   public double getValue2() {
      return this.value2;
   }

   public static final boolean canAcceptIndex(int value) {
      return value >= 0 && value < 9;
   }

   public boolean canAcceptIndex2(int value, int value2) {
      return this.blockStateInterface.canAcceptIndex(value, value2);
   }

   public double resolveDistance3(int posX, int posY, int posZ) {
      if (!this.hasBaritoneItemStackUtil) {
         return 1000000.0;
      } else if (this.canAcceptIndex3(posX, posY, posZ)) {
         return 1000000.0;
      } else {
         return !this.pathFavoring.canAcceptIndex2(posX, posZ) ? 1000000.0 : this.value2;
      }
   }

   public boolean canAcceptIndex3(int posX, int posY, int posZ) {
      return false;
   }

   public Block resolveBlock(int posX, int posY, int posZ) {
      
      
      return this.resolveBlockState(posX, posY, posZ).getBlock();
   }

   public final IBaritone getBaritone() {
      return this.baritone;
   }

   public IBlockState resolveBlockState(int posX, int posY, int posZ) {
      
      
      return this.blockStateInterface.resolveBlockState(posX, posY, posZ);
   }

   public double resolveDistance2(int posX, int posY, int posZ) {
      if (!this.hasValue6) {
         return 1000000.0;
      } else {
         return this.canAcceptIndex3(posX, posY, posZ) ? 1000000.0 : 1.0;
      }
   }

   public IBlockState resolveBlockState4(BlockPos pos) {
      
      
      return this.resolveBlockState(pos.getX(), pos.getY(), pos.getZ());
   }

   public CalculationContext(IBaritone baritone) {
      this(baritone, false);
      
      
   }
}
