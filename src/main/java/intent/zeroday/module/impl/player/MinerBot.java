package intent.zeroday.module.impl.player;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.combat.AutoPot;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ToggleableNumberSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.ChestStealEntityHelper;
import intent.zeroday.util.module.AutoEatBlockHelper;
import java.util.Random;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus.EnumState;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.movement.Speed;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockOre;
import net.minecraft.block.BlockStone;
import net.minecraft.block.BlockTallGrass;

public final class MinerBot extends Module {
   public transient NumberSetting knowledgeRadiusSetting;
   public transient AutoEatBlockHelper fellsCraftsAutoEatBlockHelper;
   public transient BooleanSetting stoneOresSetting;
   public transient Vec3 vec3;
   public transient float horseJumpPower;
   public transient boolean hasKeyBindAttack;
   public transient float targetYaw;
   public transient BooleanSetting stopAtLavaSetting;
   public transient BooleanSetting dirtGrassSetting;
   public transient boolean hasRadiusSetting;
   public transient float targetYaw2;
   public static boolean activeState = false;
   public transient BooleanSetting woodSetting;
   public transient float targetPitch;
   public transient NumberSetting reachSetting;
   public transient NumberSetting stopAtYSetting;
   public transient ToggleableNumberSetting radiusSetting;
   public transient BooleanSetting plantsSetting;
   public transient BooleanSetting smartWalkSetting;

   private void sendIndex(int value, int value2) {
      
      
      
      if (!(mc.currentScreen instanceof GuiInventory)) {
         mc.getNetHandler().addToSendQueue(new C16PacketClientStatus(EnumState.OPEN_INVENTORY_ACHIEVEMENT));
      }

      mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, value, value2, 2, mc.thePlayer);
      if (!(mc.currentScreen instanceof GuiInventory)) {
         mc.thePlayer.sendQueue.addToSendQueue(new C0DPacketCloseWindow(mc.thePlayer.openContainer.windowId));
      }
   }

   public boolean isActive() {
      
      
      if (this.fellsCraftsAutoEatBlockHelper.isActive2()) {
         mc.thePlayer.inventory.currentItem = this.transformIndex4(36, 45) - 36;
         this.resetState2();
         return true;
      } else if (this.fellsCraftsAutoEatBlockHelper.isActive11()) {
         this.sendIndex(this.transformIndex4(9, 36), 0);
         this.resetState2();
         mc.thePlayer.inventory.currentItem = this.transformIndex4(36, 45) - 36;
         return true;
      } else {
         return false;
      }
   }

   public MinerBot() {
      super("MinerBot", "Fells, crafts, and mines, automatically.", 0, -16640, Category.PLAYER);
      
      
      
      this.fellsCraftsAutoEatBlockHelper = new AutoEatBlockHelper();
      this.stopAtLavaSetting = new BooleanSetting("Stop at Lava", true, this);
      this.woodSetting = new BooleanSetting("Wood", false, this);
      this.stoneOresSetting = new BooleanSetting("Stone / Ores", true, this);
      this.dirtGrassSetting = new BooleanSetting("Dirt / Grass", true, this);
      this.plantsSetting = new BooleanSetting("Plants", false, this);
      this.smartWalkSetting = new BooleanSetting("Smart Walk", true, this);
      this.radiusSetting = new ToggleableNumberSetting("Return", "Radius", true, 20.0, 10.0, 100.0, 1.0, this);
      this.stopAtYSetting = new NumberSetting("Stop at Y", 12.0, 0.0, 100.0, 1.0, this);
      this.knowledgeRadiusSetting = new NumberSetting("Knowledge Radius", 10.0, 1.0, 20.0, 0.5, this);
      this.reachSetting = new NumberSetting("Reach", 4.0, 1.0, 6.0, 0.1, this);
      this.updateModuleStateTypeArray(Module$StateType.NCP);
      this.updateState13();
   }

   public static final void handleBlockPos(BlockPos pos, boolean enabled) {
      
      
      float[] floatValArr = resolveAngleArray(pos, enabled);
      mc.thePlayer.rotationYaw = (float)transformDistance(-floatValArr[0] + (new Random().nextFloat() * 2.0F - 1.0F), (-180.0), 180.0);
      mc.thePlayer.rotationPitch = (float)transformDistance(floatValArr[1] + (new Random().nextFloat() * 2.0F - 1.0F), (-180.0), 180.0);
   }

   public int transformIndex(int value, int value2) {
      int value3 = value;
      ItemStack stack = null;
      int value4 = -1;

      while (value3 < value2) {
         ItemStack stack2 = AutoPot.mc.thePlayer.inventoryContainer.getSlot(value3).getStack();
         if (stack2 != null && stack2.getItem() instanceof ItemSpade) {
            if (stack == null) {
               stack = stack2;
               value4 = value3;
            } else if (stack2.getStrVsBlock(Blocks.stone) > stack.getStrVsBlock(Blocks.stone)) {
               stack = stack2;
               value4 = value3;
            }
         }

         value3++;
      }

      return value4;
   }

   public int transformIndex2(int value, int value2) {
      for (int idx = value; idx < value2; idx++) {
         ItemStack stack3 = AutoPot.mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack3 == null || stack3.getItem() instanceof ItemBlock || !(stack3.getItem() instanceof ItemTool)) {
            return idx;
         }
      }

      return -1;
   }

   public int transformIndex3(int value, int value2) {
      int value3 = value;
      ItemStack stack4 = null;
      int value4 = -1;

      while (value3 < value2) {
         ItemStack stack5 = AutoPot.mc.thePlayer.inventoryContainer.getSlot(value3).getStack();
         if (stack5 != null && stack5.getItem() instanceof ItemPickaxe) {
            if (stack4 == null) {
               stack4 = stack5;
               value4 = value3;
            } else if (stack5.getStrVsBlock(Blocks.stone) > stack4.getStrVsBlock(Blocks.stone)) {
               stack4 = stack5;
               value4 = value3;
            }
         }

         value3++;
      }

      return value4;
   }

   public static final double transformDistance(double posX, double posY, double posZ) {
      double amountD = posZ - posY;
      double amountD2 = posX - posY;
      return amountD2 - Math.floor(amountD2 / amountD) * amountD + posY;
   }

   @Override
   public void onDisable() {
      
      activeState = false;
      this.hasRadiusSetting = false;
      super.onDisable();
      mc.gameSettings.keyBindAttack.pressed = false;
   }

   @Override
   public void updateState() {
        if (!this.isEnabled()) {
            return;
        }
        boolean enabled = false;
        try {
            if (this.stopAtLavaSetting.isEnabled() && (MinerBot.mc.theWorld.getBlockState(new BlockPos(MinerBot.mc.thePlayer.posX, MinerBot.mc.thePlayer.posY - 2.0, MinerBot.mc.thePlayer.posZ)).getBlock() == Blocks.lava || MinerBot.mc.theWorld.getBlockState(new BlockPos(MinerBot.mc.thePlayer.posX, MinerBot.mc.thePlayer.posY - 1.0, MinerBot.mc.thePlayer.posZ)).getBlock() == Blocks.lava || MinerBot.mc.theWorld.getBlockState(new BlockPos(MinerBot.mc.thePlayer.posX, MinerBot.mc.thePlayer.posY - 1.0, MinerBot.mc.thePlayer.posZ)).getBlock() == Blocks.flowing_lava)) {
                if (this.hasKeyBindAttack && !enabled) {
                    MinerBot.mc.gameSettings.keyBindAttack.pressed = false;
                    this.hasKeyBindAttack = false;
                }
                return;
            }
            if (MinerBot.mc.thePlayer.getDistance(this.vec3.xCoord, this.vec3.yCoord, this.vec3.zCoord) >= this.radiusSetting.getDistance() && this.radiusSetting.isActive() && !this.hasRadiusSetting) {
                ZeroDayClient.updateString2((String)"Returning Home");
                this.hasRadiusSetting = true;
                MinerBot.handleBlockPos(new BlockPos(this.vec3.xCoord, this.vec3.yCoord, this.vec3.zCoord), false);
            }
            if (this.hasRadiusSetting && MinerBot.mc.thePlayer.getDistance(this.vec3.xCoord, this.vec3.yCoord, this.vec3.zCoord) >= 1.0) {
                MinerBot.mc.thePlayer.setSprinting(true);
                MinerBot.mc.thePlayer.setSpeed((float)Speed.getDistance());
                this.resetState2();
            } else if (this.hasRadiusSetting) {
                Class[] classArray = new Class[]{};
                GuiZeroCustomUtil.handleString((String)this.getName(), (String)"Returned Home", (long)2000L, (GuiZeroModeType)GuiZeroModeType.INFO, (Class[])classArray);
                MinerBot.mc.thePlayer.rotationYaw = this.targetYaw2;
                MinerBot.mc.thePlayer.horseJumpPower = this.targetPitch;
                this.resetState2();
                this.toggle();
            }
            boolean enabled2 = true;
            BlockPos blockPos = null;
            if (!this.hasRadiusSetting) {
                int value = 0;
                while ((double)value < this.knowledgeRadiusSetting.getValue() * 2.0) {
                    int value2 = 0;
                    while ((double)value2 < this.knowledgeRadiusSetting.getValue()) {
                        int value3 = 0;
                        while ((double)value3 < this.knowledgeRadiusSetting.getValue() * 2.0) {
                            BlockPos blockPos2 = new BlockPos(MinerBot.mc.thePlayer.posX + (double)value - this.knowledgeRadiusSetting.getValue(), Math.min(255.0, Math.max(0.0, MinerBot.mc.thePlayer.posY + (double)value2 - this.knowledgeRadiusSetting.getValue() / 2.0)), MinerBot.mc.thePlayer.posZ + (double)value3 - this.knowledgeRadiusSetting.getValue());
                            Block block = MinerBot.mc.theWorld.getBlockState(blockPos2).getBlock();
                            if (enabled) break;
                            if (!((double)blockPos2.getY() <= this.stopAtYSetting.getValue())) {
                                if (this.plantsSetting.isEnabled() && (block instanceof BlockFlower || block instanceof BlockBush || block instanceof BlockTallGrass) || this.woodSetting.isEnabled() && block instanceof BlockLog || this.dirtGrassSetting.isEnabled() && (block instanceof BlockDirt || block instanceof BlockGrass) || this.stoneOresSetting.isEnabled() && (block instanceof BlockStone || block instanceof BlockOre)) {
                                    if (blockPos == null) {
                                        blockPos = blockPos2;
                                    } else if (MinerBot.mc.thePlayer.getDistanceSqToCenter(blockPos) > MinerBot.mc.thePlayer.getDistanceSqToCenter(blockPos2)) {
                                        blockPos = blockPos2;
                                    }
                                }
                                if (!(Math.sqrt(MinerBot.mc.thePlayer.getDistanceSq(blockPos2)) >= this.reachSetting.getValue())) {
                                    if (this.woodSetting.isEnabled() && block instanceof BlockLog) {
                                        MinerBot.handleBlockPos(blockPos2, false);
                                        this.hasKeyBindAttack = true;
                                        MinerBot.mc.gameSettings.keyBindAttack.pressed = true;
                                        if (MinerBot.mc.playerController.isInCreativeMode()) {
                                            mc.clickMouse();
                                            this.resetState2();
                                        }
                                        enabled = true;
                                        enabled2 = false;
                                    }
                                    if (this.plantsSetting.isEnabled() && (block instanceof BlockFlower || block instanceof BlockBush || block instanceof BlockTallGrass)) {
                                        MinerBot.handleBlockPos(blockPos2, block instanceof BlockFlower);
                                        if (MinerBot.mc.playerController.isInCreativeMode()) {
                                            this.hasKeyBindAttack = true;
                                            MinerBot.mc.gameSettings.keyBindAttack.pressed = true;
                                        } else {
                                            mc.clickMouse();
                                            this.resetState2();
                                        }
                                        enabled = true;
                                        enabled2 = false;
                                    }
                                    if (this.dirtGrassSetting.isEnabled() && (block instanceof BlockDirt || block instanceof BlockGrass)) {
                                        MinerBot.handleBlockPos(blockPos2, false);
                                        this.hasKeyBindAttack = true;
                                        if (MinerBot.mc.playerController.isInCreativeMode()) {
                                            mc.clickMouse();
                                            this.resetState2();
                                        }
                                        MinerBot.mc.gameSettings.keyBindAttack.pressed = true;
                                        enabled = true;
                                        enabled2 = false;
                                    }
                                    if (this.stoneOresSetting.isEnabled() && (block instanceof BlockStone || block instanceof BlockOre)) {
                                        MinerBot.handleBlockPos(blockPos2, false);
                                        this.hasKeyBindAttack = true;
                                        if (MinerBot.mc.playerController.isInCreativeMode()) {
                                            mc.clickMouse();
                                            this.resetState2();
                                        }
                                        MinerBot.mc.gameSettings.keyBindAttack.pressed = true;
                                        enabled = true;
                                        enabled2 = false;
                                    }
                                }
                            }
                            ++value3;
                        }
                        ++value2;
                    }
                    ++value;
                }
            }
            if (enabled2 && this.smartWalkSetting.isEnabled() && MinerBot.mc.thePlayer.onGround && !this.hasRadiusSetting && blockPos != null) {
                if (!enabled) {
                    MinerBot.handleBlockPos(blockPos, false);
                }
                MinerBot.mc.thePlayer.setSprinting(true);
                MinerBot.mc.thePlayer.setSpeed((float)Speed.getDistance());
                this.resetState2();
            }
            if (blockPos == null && this.radiusSetting.isActive() && !this.hasRadiusSetting && MinerBot.mc.thePlayer.getDistance(this.vec3.xCoord, this.vec3.yCoord, this.vec3.zCoord) >= 2.0 && !MinerBot.mc.gameSettings.keyBindForward.isKeyDown()) {
                Class[] classArray = new Class[]{};
                GuiZeroCustomUtil.handleString((String)this.getName(), (String)"Returning Home", (long)2000L, (GuiZeroModeType)GuiZeroModeType.INFO, (Class[])classArray);
                this.hasRadiusSetting = true;
                MinerBot.handleBlockPos(new BlockPos(this.vec3.xCoord, this.vec3.yCoord, this.vec3.zCoord), false);
                this.resetState2();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (this.hasKeyBindAttack && !enabled) {
            MinerBot.mc.gameSettings.keyBindAttack.pressed = false;
            this.hasKeyBindAttack = false;
        }
        if (!enabled) {
            this.targetYaw = MinerBot.mc.thePlayer.rotationYaw;
            this.horseJumpPower = MinerBot.mc.thePlayer.horseJumpPower;
        }
    }

   public boolean isActive2() {
      mc.thePlayer.inventory.currentItem = this.transformIndex2(36, 45) - 36;
      this.resetState2();
      return false;
   }

   @Override
   public void onEnable() {
      activeState = true;
      this.hasRadiusSetting = false;
      this.vec3 = mc.thePlayer.getPositionVector();
      this.targetYaw2 = (float)transformDistance(mc.thePlayer.rotationYaw + (new Random().nextFloat() * 2.0F - 1.0F), (-180.0), 180.0);
      this.targetPitch = (float)transformDistance(mc.thePlayer.rotationPitch + (new Random().nextFloat() * 2.0F - 1.0F), (-180.0), 180.0);
   }

   public static final float[] resolveAngleArray(BlockPos pos2, boolean enabled) {
      
      
      return ChestStealEntityHelper.resolveAngleArray2(pos2.getX(), pos2.getY(), pos2.getZ(), enabled ? 2 : 0, null);
   }

   public boolean isActive3() {
      
      
      if (this.fellsCraftsAutoEatBlockHelper.isActive7()) {
         mc.thePlayer.inventory.currentItem = this.transformIndex3(36, 45) - 36;
         this.resetState2();
         return true;
      } else if (this.fellsCraftsAutoEatBlockHelper.isActive5()) {
         this.sendIndex(this.transformIndex3(9, 36), 0);
         this.resetState2();
         mc.thePlayer.inventory.currentItem = this.transformIndex3(36, 45) - 36;
         return true;
      } else {
         return false;
      }
   }

   public boolean isActive4() {
      
      
      if (this.fellsCraftsAutoEatBlockHelper.isActive3()) {
         mc.thePlayer.inventory.currentItem = this.transformIndex(36, 45) - 36;
         this.resetState2();
         return true;
      } else if (this.fellsCraftsAutoEatBlockHelper.isActive()) {
         this.sendIndex(this.transformIndex4(9, 36), 0);
         this.resetState2();
         mc.thePlayer.inventory.currentItem = this.transformIndex(36, 45) - 36;
         return true;
      } else {
         return false;
      }
   }

   public int transformIndex4(int value, int value2) {
      int value3 = value;
      ItemStack stack6 = null;
      int value4 = -1;

      while (value3 < value2) {
         ItemStack stack7 = AutoPot.mc.thePlayer.inventoryContainer.getSlot(value3).getStack();
         if (stack7 != null && stack7.getItem() instanceof ItemAxe) {
            if (stack6 == null) {
               stack6 = stack7;
               value4 = value3;
            } else if (stack7.getStrVsBlock(Blocks.log) > stack6.getStrVsBlock(Blocks.log)) {
               stack6 = stack7;
               value4 = value3;
            }
         }

         value3++;
      }

      return value4;
   }
}
