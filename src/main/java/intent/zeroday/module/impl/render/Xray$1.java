package intent.zeroday.module.impl.render;

import net.minecraft.block.Block;
import net.minecraft.util.BlockPos;

// $VF: synthetic class
public final class Xray$1 implements Runnable {
   transient Xray xray;

   Xray$1(Xray xray2) {
      this.xray = xray2;
      
   }

   @Override
   public void run() {
      
      
      this.xray.active = true;
      this.xray.copyOnWriteArrayList2.clear();

         for (int idx = 0; idx < this.xray.horizontalRangeSetting.getValue(); idx++) {
            for (int idx2 = 0; idx2 < this.xray.verticalRangeSetting.getValue(); idx2++) {
               for (int idx3 = 0; idx3 < this.xray.horizontalRangeSetting.getValue(); idx3++) {
                  BlockPos pos = new BlockPos(
                     Xray.getMc().thePlayer.posX + idx - this.xray.horizontalRangeSetting.getValue() / (2.0),
                     Math.min(
                        255.0,
                        Math.max(0.0, Xray.getMc().thePlayer.posY + idx2 - this.xray.verticalRangeSetting.getValue() / (2.0))
                     ),
                     Xray.getMc().thePlayer.posZ + idx3 - this.xray.horizontalRangeSetting.getValue() / (2.0)
                  );
                  Block block2 = Xray.getMc().theWorld.getBlockState(pos).getBlock();
                  boolean enabled = this.xray.blocksSetting.isEnabled();
                  if (enabled) {
                     if (Block.getIdFromBlock(block2) == 56) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.DIAMOND_ORE));
                     }

                     if (Block.getIdFromBlock(block2) == 15) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.IRON_ORE));
                     }

                     if (Block.getIdFromBlock(block2) == 14) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.GOLD_ORE));
                     }

                     if (Block.getIdFromBlock(block2) == 16) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.COAL_ORE));
                     }

                     if (Block.getIdFromBlock(block2) == 73 || Block.getIdFromBlock(block2) == 74) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.REDSTONE_ORE));
                     }

                     if (Block.getIdFromBlock(block2) == 21) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.LAPIS_ORE));
                     }

                     if (Block.getIdFromBlock(block2) == 129) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.EMERALD_ORE));
                     }
                  }

                  boolean enabled2 = this.xray.coresSetting.isEnabled();
                  if (enabled2) {
                     if (Block.getIdFromBlock(block2) == 92) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.CAKE));
                     }

                     if (Block.getIdFromBlock(block2) == 355 || Block.getIdFromBlock(block2) == 26) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.BED));
                     }

                     if (Block.getIdFromBlock(block2) == 122) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.EGG));
                     }

                     if (Block.getIdFromBlock(block2) == 138) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.BEACON));
                     }
                  }

                  boolean enabled3 = this.xray.cratesSetting.isEnabled();
                  if (enabled3) {
                     int idFromBlock = Block.getIdFromBlock(block2);
                     if (idFromBlock == 166) {
                        this.xray.copyOnWriteArrayList2.add(new Xray$BlockPosEntry(this.xray, pos, Xray$StateType.HEAD));
                     }
                  }
               }
            }
         }

         this.xray.active = false;
   }
}
