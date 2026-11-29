package intent.zeroday.module.impl.player;
import net.minecraft.util.Vec3i;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.Minecraft;
import intent.zeroday.module.impl.player.Scaffold$BlockPosEntry;
import intent.zeroday.module.impl.player.Scaffold$ScaffoldEntry;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.network.play.client.C03PacketPlayer;

import net.minecraft.util.Timer;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.EventState;
import intent.zeroday.event.EventTarget;
import intent.zeroday.event.impl.EventEntity;
import intent.zeroday.event.impl.EventPlayerLivingHelper;
import intent.zeroday.event.impl.EventPlayerLivingUtil;
import intent.zeroday.event.impl.EventWalkingPlayer;
import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.module.impl.movement.Speed;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.ESPEnumFacingUtil;
import intent.zeroday.ui.component.GuiBackCreatingUtil;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.util.module.BedNukerBlockPos;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.util.module.ScaffoldUtil;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAnvilBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;
import net.minecraft.inventory.Slot;

public final class Scaffold extends Module {
   private transient Scaffold$BlockPosEntry blockPosEntry;
   public static int blockPosEntry2;
   public transient BooleanSetting noSwingSetting;
   private transient float moveAngle;
   transient int inventory;
   public transient boolean active;
   transient double targetY;
   public transient BooleanSetting diagonalSetting;
   public transient boolean hasEnumFacing;
   public static List<Block> oakFence = Arrays.asList(
      Blocks.air,
      Blocks.water,
      Blocks.flowing_water,
      Blocks.lava,
      Blocks.flowing_lava,
      Blocks.enchanting_table,
      Blocks.carpet,
      Blocks.glass_pane,
      Blocks.stained_glass_pane,
      Blocks.iron_bars,
      Blocks.snow_layer,
      Blocks.ice,
      Blocks.packed_ice,
      Blocks.coal_ore,
      Blocks.diamond_ore,
      Blocks.emerald_ore,
      Blocks.chest,
      Blocks.trapped_chest,
      Blocks.torch,
      Blocks.anvil,
      Blocks.trapped_chest,
      Blocks.noteblock,
      Blocks.jukebox,
      Blocks.gold_ore,
      Blocks.iron_ore,
      Blocks.lapis_ore,
      Blocks.lit_redstone_ore,
      Blocks.quartz_ore,
      Blocks.redstone_ore,
      Blocks.wooden_pressure_plate,
      Blocks.stone_pressure_plate,
      Blocks.light_weighted_pressure_plate,
      Blocks.heavy_weighted_pressure_plate,
      Blocks.stone_button,
      Blocks.wooden_button,
      Blocks.lever,
      Blocks.tallgrass,
      Blocks.tripwire,
      Blocks.tripwire_hook,
      Blocks.rail,
      Blocks.waterlily,
      Blocks.red_flower,
      Blocks.red_mushroom,
      Blocks.brown_mushroom,
      Blocks.vine,
      Blocks.trapdoor,
      Blocks.yellow_flower,
      Blocks.ladder,
      Blocks.furnace,
      Blocks.ender_chest,
      Blocks.cactus,
      Blocks.dispenser,
      Blocks.noteblock,
      Blocks.dropper,
      Blocks.crafting_table,
      Blocks.web,
      Blocks.pumpkin,
      Blocks.sapling,
      Blocks.cobblestone_wall,
      Blocks.oak_fence
   );
   public transient BooleanSetting boostSetting;
   transient boolean active2;
   public transient BooleanSetting noSprintSetting;
   public transient ModeSetting offSetting;
   public transient BooleanSetting downwardSetting;
   public transient boolean active3;
   transient int item;
   public transient BooleanSetting safeWalkSetting;
   public transient BooleanSetting eagleSetting;
   public static boolean activeState;
   private transient Scaffold$ScaffoldEntry automaticallyplaceblocksbeneathyouScaffoldScaffoldEntry;
   public static float blockPos2;
   public transient TimerUtil timerUtil;
   public transient TimerUtil timerUtil2;
   private transient float moveAngle2;
   public transient ModeSetting hypixelSetting;
   public static boolean hasStackSize;
   public static int hotbarSlot;
   transient TimerUtil timerUtil3;
   public static boolean hasHotbarSlot = false;
   public transient NumberSetting msSetting;
   private transient TimerUtil timerUtil4;
   private transient TimerUtil timerUtil5;
   public static boolean activeState2;
   public transient int item2;
   transient int stackSize;
   private transient TimerUtil timerUtil6;
   public static float blockPos3;
   public transient int stackSize2;

   public Scaffold() {
      super("Scaffold", "Automatically place blocks beneath you.", 0, -13638656, Category.PLAYER);
      
      
      
      this.automaticallyplaceblocksbeneathyouScaffoldScaffoldEntry = new Scaffold$ScaffoldEntry(this);
      this.timerUtil3 = new TimerUtil();
      this.active = true;
      this.timerUtil4 = new TimerUtil();
      this.timerUtil6 = new TimerUtil();
      this.timerUtil5 = new TimerUtil();
      this.active3 = true;
      this.noSwingSetting = new BooleanSetting("NoSwing", true, this);
      this.offSetting = new ModeSetting("Tower", "Hypixel", this, "Normal", "Hypixel", "AAC", "Off");
      this.eagleSetting = new BooleanSetting("Eagle", false, this);
      this.diagonalSetting = new BooleanSetting("Diagonal", true, this);
      this.safeWalkSetting = new BooleanSetting("SafeWalk", true, this);
      this.noSprintSetting = new BooleanSetting("No Sprint", false, this);
      this.boostSetting = new BooleanSetting("Boost", true, this);
      this.downwardSetting = new BooleanSetting("Downward", true, this);
      this.hypixelSetting = new ModeSetting("Mode", this, "Normal", "Mineplex", "Hypixel");
      this.msSetting = new NumberSetting("Delay", 80.0, 50.0, 500.0, 5.0, "ms", this);
      this.targetY = 0.0;
      this.timerUtil = new TimerUtil();
      this.timerUtil2 = new TimerUtil();
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.GWEN, Module$StateType.NCP, Module$StateType.CUBECRAFT);
      this.updateState13();
   }

   public Scaffold$BlockPosEntry resolveScaffoldBlockPosEntry(BlockPos pos) {
      
      
      if (this.canAcceptBlockPos(pos.add(0, -1, 0))) {
         return new Scaffold$BlockPosEntry(pos.add(0, -1, 0), EnumFacing.UP);
      } else if (this.canAcceptBlockPos(pos.add(0, 1, 0))) {
         return new Scaffold$BlockPosEntry(pos.add(0, 1, 0), EnumFacing.DOWN);
      } else if (this.canAcceptBlockPos(pos.add(-1, 0, 0))) {
         return new Scaffold$BlockPosEntry(pos.add(-1, 0, 0), EnumFacing.EAST);
      } else if (this.canAcceptBlockPos(pos.add(1, 0, 0))) {
         return new Scaffold$BlockPosEntry(pos.add(1, 0, 0), EnumFacing.WEST);
      } else if (this.canAcceptBlockPos(pos.add(0, 0, 1))) {
         return new Scaffold$BlockPosEntry(pos.add(0, 0, 1), EnumFacing.NORTH);
      } else {
         return this.canAcceptBlockPos(pos.add(0, 0, -1)) ? new Scaffold$BlockPosEntry(pos.add(0, 0, -1), EnumFacing.SOUTH) : null;
      }
   }

   public static final void updateDistance(double amountD) {
      float amountF = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0);
      float yawDelta = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) - (float) (Math.PI * 3.0 / 2.0);
      float amountF2 = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) + (float) (Math.PI * 3.0 / 2.0);
      float amountF3 = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) + 0.5969026F;
      float amountF4 = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) + -0.5969026F;
      float yawDelta2 = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) - 2.3876104F;
      float yawDelta3 = mc.thePlayer.rotationYaw * (float) (Math.PI / 180.0) - -2.3876104F;
      if (mc.gameSettings.keyBindForward.pressed && !isActive2()) {
         if (mc.gameSettings.keyBindLeft.pressed && !mc.gameSettings.keyBindRight.pressed) {
            mc.thePlayer.motionX = mc.thePlayer.motionX - MathHelper.sin(amountF4) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ + MathHelper.cos(amountF4) * amountD;
         } else if (mc.gameSettings.keyBindRight.pressed && !mc.gameSettings.keyBindLeft.pressed) {
            mc.thePlayer.motionX = mc.thePlayer.motionX - MathHelper.sin(amountF3) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ + MathHelper.cos(amountF3) * amountD;
         } else {
            mc.thePlayer.motionX = mc.thePlayer.motionX - MathHelper.sin(amountF) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ + MathHelper.cos(amountF) * amountD;
         }
      } else if (mc.gameSettings.keyBindBack.pressed && !isActive2()) {
         if (mc.gameSettings.keyBindLeft.pressed && !mc.gameSettings.keyBindRight.pressed) {
            mc.thePlayer.motionX = mc.thePlayer.motionX - MathHelper.sin(yawDelta2) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ + MathHelper.cos(yawDelta2) * amountD;
         } else if (mc.gameSettings.keyBindRight.pressed && !mc.gameSettings.keyBindLeft.pressed) {
            mc.thePlayer.motionX = mc.thePlayer.motionX - MathHelper.sin(yawDelta3) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ + MathHelper.cos(yawDelta3) * amountD;
         } else {
            mc.thePlayer.motionX = mc.thePlayer.motionX + MathHelper.sin(amountF) * amountD;
            mc.thePlayer.motionZ = mc.thePlayer.motionZ - MathHelper.cos(amountF) * amountD;
         }
      } else if (mc.gameSettings.keyBindLeft.pressed
         && !mc.gameSettings.keyBindRight.pressed
         && !mc.gameSettings.keyBindForward.pressed
         && !mc.gameSettings.keyBindBack.pressed
         && !isActive2()) {
         mc.thePlayer.motionX = mc.thePlayer.motionX + MathHelper.sin(yawDelta) * amountD;
         mc.thePlayer.motionZ = mc.thePlayer.motionZ - MathHelper.cos(yawDelta) * amountD;
      } else if (mc.gameSettings.keyBindRight.pressed
         && !mc.gameSettings.keyBindLeft.pressed
         && !mc.gameSettings.keyBindForward.pressed
         && !mc.gameSettings.keyBindBack.pressed
         && !isActive2()) {
         mc.thePlayer.motionX = mc.thePlayer.motionX + MathHelper.sin(amountF2) * amountD;
         mc.thePlayer.motionZ = mc.thePlayer.motionZ - MathHelper.cos(amountF2) * amountD;
      }
   }

   @Override
   public void renderOverlay() {
      if (this.isEnabled()) {
         GL11.glPushMatrix();
         GL11.glRotatef(270.0F, 1.0F, 0.0F, 0.0F);
         GL11.glTranslatef(0.0F, 0.0F, 0.05F);
         GuiBackCreatingUtil.renderAngle(
            -0.6F,
            0.6F,
            0.6F,
            -0.6F,
            2.0F,
            mc.gameSettings.keyBindJump.isKeyDown() ? -28672 : (mc.gameSettings.keyBindSneak.isKeyDown() ? -16711792 : -16777216),
            -2135891738
         );
         GuiBackCreatingUtil.renderAngle(-0.5F, 0.5F, 0.5F, -0.5F, 2.0F, this.blockPosEntry != null ? -16740097 : -16777216, -2135891738);
         if (this.blockPosEntry != null) {
            blockPosEntry2 = 10;
         }

         if (blockPosEntry2 > 0) {
            blockPosEntry2--;
         }

         GL11.glPopMatrix();
      }
   }

   private int getIndex() {
      for (int idx = 36; idx < 45; idx++) {
         ItemStack stack = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack != null && stack.getItem() instanceof ItemBlock && !(stack.getItem() instanceof ItemAnvilBlock)) {
            return idx - 36;
         }
      }

      return -1;
   }

   public int getIndex2() {
      int value = 0;

      for (int idx = 0; idx < 36; idx++) {
         if (mc.thePlayer.inventory.mainInventory[idx] != null) {
            ItemStack stack2 = mc.thePlayer.inventory.mainInventory[idx];
            Item item2 = stack2.getItem();
            if (item2 instanceof ItemBlock) {
               value++;
            }
         }
      }

      return value;
   }

   public float[] transformAngleArray(float[] floatValArr, float[] floatValArr2) {
      float amountF = floatValArr[0];
      float amountF2 = floatValArr[1];
      float amountF3 = floatValArr2[0];
      float amountF4 = floatValArr2[1];
      float amountF5 = mc.gameSettings.mouseSensitivity * 0.6F + 0.2F;
      float amountF6 = amountF5 * amountF5 * amountF5 * 1.2F;
      float amountF7 = amountF - amountF3;
      float amountF8 = amountF2 - amountF4;
      float amountF9 = amountF7 - amountF7 % amountF6;
      float amountF10 = amountF8 - amountF8 % amountF6;
      float amountF11 = amountF3 + amountF9;
      float amountF12 = amountF4 + amountF10;
      return new float[]{amountF11, amountF12};
   }

   public static final double transformDistance(double amountD, double amountD2) {
      return Math.random() * (amountD - amountD2) + amountD2;
   }

   private boolean canAcceptBlockPos(BlockPos pos2) {
      
      
      Block block2 = mc.theWorld.getBlockState(pos2).getBlock();
      return (
            !oakFence.contains(block2) && block2.getMaterial().isSolid()
               || !block2.isTranslucent()
               || block2.isVisuallyOpaque()
               || block2 instanceof BlockLadder
               || block2 instanceof BlockCarpet
               || block2 instanceof BlockSnow
               || block2 instanceof BlockSkull
         )
         && !block2.getMaterial().isLiquid();
   }

   private Vec3 resolveVec3(Scaffold$BlockPosEntry blockPosEntry2) {
      BlockPos pos3 = blockPosEntry2.blockPos;
      EnumFacing enumFacing2 = blockPosEntry2.enumFacing;
      double amountD = pos3.getX() + (0.5);
      double amountD2 = pos3.getY() + (0.5);
      double amountD3 = pos3.getZ() + (0.5);
      amountD += enumFacing2.getFrontOffsetX() / (2.0);
      amountD3 += enumFacing2.getFrontOffsetZ() / (2.0);
      amountD2 += enumFacing2.getFrontOffsetY() / (2.0);
      if (enumFacing2 != EnumFacing.UP && enumFacing2 != EnumFacing.DOWN) {
         amountD2 += transformDistance(0.49, 0.5);
      } else {
         amountD += transformDistance(0.3, (-0.3));
         amountD3 += transformDistance(0.3, (-0.3));
      }

      if (enumFacing2 == EnumFacing.WEST || enumFacing2 == EnumFacing.EAST) {
         amountD3 += transformDistance(0.3, (-0.3));
      }

      if (enumFacing2 == EnumFacing.SOUTH || enumFacing2 == EnumFacing.NORTH) {
         amountD += transformDistance(0.3, (-0.3));
      }

      return new Vec3(amountD, amountD2, amountD3);
   }

   @Override
   public void updateState() {
        
        if (!this.isEnabled()) {
            return;
        }
        try {
            StringBuilder append = null;
            Object value = null;
            append = new StringBuilder("Scaffold §7").append(this.hypixelSetting.getMode()).append(" | ");
            if (this.getIndex() >= 0 && Scaffold.mc.thePlayer.inventory.getStackInSlot(this.getIndex()) != null) {
                value = Scaffold.mc.thePlayer.inventory.getStackInSlot(this.getIndex()).stackSize;
            } else {
                value = "0";
            }
            this.setDisplayName(append.append(value).toString());
        }
        catch (final Exception ex3) {}
        if (this.hypixelSetting.getMode().equals("NCP") || this.hypixelSetting.getMode().equals("CubeCraft")) {
            if (this.hypixelSetting.getMode().equals("CubeCraft")) {
                Scaffold.mc.thePlayer.setSprinting(false);
            }
            if (this.blockPosEntry == null) {
                return;
            }
            if (this.offSetting.getMode().equals("Off")) {
                return;
            }
            if (!Scaffold.mc.gameSettings.keyBindJump.isKeyDown()) {
                return;
            }
            if (Scaffold.mc.theWorld.getBlockState(new BlockPos(Scaffold.mc.thePlayer.posX, Scaffold.mc.thePlayer.posY - (2.0), Scaffold.mc.thePlayer.posZ)).getBlock() == Blocks.air) {
                if (!Scaffold.mc.thePlayer.onGround) {
                    return;
                }
                Scaffold.mc.thePlayer.jump();
                this.resetState2();
            }
            if (Scaffold.mc.thePlayer.onGround) {
                this.targetY = Scaffold.mc.thePlayer.posY;
                this.resetState();
                this.resetState2();
            }
            if (Scaffold.mc.thePlayer.posY > this.targetY + (0.9)) {
                Scaffold.mc.thePlayer.setPosition(Scaffold.mc.thePlayer.posX, (double)(int)Scaffold.mc.thePlayer.posY, Scaffold.mc.thePlayer.posZ);
                this.resetState();
                this.resetState2();
                this.targetY = Scaffold.mc.thePlayer.posY;
            }
        }
    }

   public static final float resolveAngle(Entity entity2) {
      double deltaX = entity2.posX - mc.thePlayer.posX;
      double deltaZ = entity2.posZ - mc.thePlayer.posZ;
      double deltaY = entity2.posY - (1.6) + entity2.getEyeHeight() - mc.thePlayer.posY;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      double amountD2 = -Math.toDegrees(Math.atan(deltaY / amountD));
      return -MathHelper.wrapAngleTo180_float(mc.thePlayer.rotationPitch - (float)amountD2);
   }

   private boolean canAcceptItem(Item item3) {
      if (!(item3 instanceof ItemBlock)) {
         return false;
      }

      ItemBlock itemBlock = (ItemBlock)item3;
      Block block3 = itemBlock.getBlock();
      return !oakFence.contains(block3);
   }


   public void resetState() {
      mc.thePlayer.motionY = 0.41999998688697815;
   }

   public static final float[] resolveAngleArray(double posX, double posY, double posZ, EnumFacing enumFacing3) {
      
      
      EntityEgg entityEgg = new EntityEgg(mc.theWorld);
      entityEgg.posX = posX + (0.5);
      entityEgg.posY = posY + (0.5);
      entityEgg.posZ = posZ + (0.5);
      entityEgg.posX = entityEgg.posX + enumFacing3.getDirectionVec().getX() * (0.25);
      entityEgg.posY = entityEgg.posY + enumFacing3.getDirectionVec().getY() * (0.25);
      entityEgg.posZ = entityEgg.posZ + enumFacing3.getDirectionVec().getZ() * (0.25);
      return new float[]{resolveAngle2(entityEgg) + mc.thePlayer.rotationYaw, resolveAngle(entityEgg) + mc.thePlayer.rotationPitch};
   }

   @EventTarget
   public void onMotion(EventMotion eventMotion) {
      
      
      BlockPos pos4 = new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - (1.0), mc.thePlayer.posZ);
      Block block4 = mc.theWorld.getBlockState(pos4).getBlock();
      Scaffold$BlockPosEntry blockPosEntry3 = resolveScaffoldBlockPosEntry2(pos4);
      if (this.canAcceptBlock(block4)) {
         if (blockPosEntry3 != null) {
            mc.thePlayer.motionY = 0.4196;
            mc.thePlayer.motionX *= 0.0;
            mc.thePlayer.motionZ *= 0.0;
            this.resetState2();
         }
      }
   }

   public Block resolveBlock(BlockPos pos5) {
      
      
      return this.resolveBlockState(pos5).getBlock();
   }

   public static final Block resolveBlock2(int posX, int posY, int posZ) {
      
      
      return mc.theWorld.getBlockState(new BlockPos(posX, posY, posZ)).getBlock();
   }

   public boolean canAcceptBlockPos2(BlockPos pos6) {
      
      
      
      
      return this.resolveBlock(pos6).canCollideCheck(this.resolveBlockState(pos6), false);
   }

   private boolean isActive() {
      for (int idx = 36; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            Item item4 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack().getItem();
            if (item4 instanceof ItemBlock && this.canAcceptItem2(item4)) {
               return false;
            }
         }
      }

      return true;
   }

   public void onEntity(EventEntity eventEntity) {
      if (this.safeWalkSetting.isActive() && (!this.diagonalSetting.isActive() || !mc.gameSettings.keyBindSneak.isKeyDown())) {
         eventEntity.setCancelled(true);
      }
   }

   public void onPacket(EventPacket eventPacket) {
      
      
      if (this.hypixelSetting.getMode().equals("Hypixel")) {
         Packet packet = eventPacket.getPacket();
         if (packet instanceof S08PacketPlayerPosLook) {
            net.minecraft.util.Timer.timerSpeed = 1.0F;
         }

         if (packet instanceof S2FPacketSetSlot) {
            eventPacket.setCancelled(true);
            this.resetState2();
            S2FPacketSetSlot s2FPacketSetSlot = (S2FPacketSetSlot)packet;
            int item = s2FPacketSetSlot.getSlot();
            ItemStack stack3 = s2FPacketSetSlot.getItem();
            if (item != -1) {
               this.item = item;
               if (stack3 != null) {
                  this.stackSize = stack3.stackSize;
               } else {
                  if (mc.thePlayer.inventoryContainer.getSlot(item).getStack() != null) {
                     new ItemStack(Item.getItemById(261));
                     mc.thePlayer.inventoryContainer.getSlot(item).putStack(null);
                  }

                  this.stackSize = 0;
               }

               mc.playerController.updateController();
            }
         }
      }

      if (eventPacket.getPacket() instanceof S2FPacketSetSlot) {
         if (!this.hypixelSetting.getMode().equals("Mineplex")) {
            return;
         }

         int item2 = 0;
         S2FPacketSetSlot s2FPacketSetSlot2 = (S2FPacketSetSlot)eventPacket.getPacket();
         item2 = s2FPacketSetSlot2.getSlot();
         ItemStack stack4 = s2FPacketSetSlot2.getItem();
         if (item2 != -1) {
            this.item2 = item2;
            if (stack4 != null) {
               this.stackSize2 = stack4.stackSize;
            } else {
               if (mc.thePlayer.inventoryContainer.getSlot(item2).getStack() != null) {
                  new ItemStack(Item.getItemById(261));
                  mc.thePlayer.inventoryContainer.getSlot(item2).putStack(null);
               }

               this.stackSize2 = 0;
            }

            mc.playerController.updateController();
         }
      }
   }

   public IBlockState resolveBlockState(BlockPos pos7) {
      
      
      return mc.theWorld.getBlockState(pos7);
   }

   public static final boolean canAcceptDistance(double amountD) {
      
      
      return !mc.theWorld.getCollidingBoundingBoxes(mc.thePlayer, mc.thePlayer.getEntityBoundingBox().offset(0.0, -amountD, 0.0)).isEmpty();
   }

   public boolean canAcceptBlock(Block block5) {
      if (!block5.getMaterial().isReplaceable()) {
         return false;
      } else {
         return !(block5 instanceof BlockSnow) ? true : block5.getBlockBoundsMaxY() <= 0.125;
      }
   }

   public static final boolean isActive2() {
      return !mc.gameSettings.keyBindForward.isPressed()
            && !mc.gameSettings.keyBindBack.isPressed()
            && !mc.gameSettings.keyBindLeft.isPressed()
            && !mc.gameSettings.keyBindRight.isPressed()
         ? false
         : false;
   }

   public void sendPacketUpdate() {
      
      
      
      
      
      BlockPos pos8 = new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - (2.0), mc.thePlayer.posZ);
      if (mc.theWorld.getBlockState(pos8.add(0, 1, 0)).getBlock() == Blocks.air) {
         mc.thePlayer.swingItem();
         IBlockState state2 = ((ItemBlock)mc.thePlayer.inventoryContainer.getSlot(36 + this.item2).getStack().getItem())
            .getBlock()
            .getDefaultState();
         mc.theWorld.setBlockState(pos8.add(0, 1, 0), state2);
         C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlac = new C08PacketPlayerBlockPlacement(
            pos8, 1, mc.thePlayer.inventoryContainer.getSlot(36 + this.item2).getStack(), 0.0F, 0.0F, 0.0F
         );
         mc.thePlayer.sendQueue.addToSendQueue(c08PacketPlayerBlockPlac);
      }
   }

   public static final Scaffold$BlockPosEntry resolveScaffoldBlockPosEntry2(BlockPos pos9) {
      
      
      if (!oakFence.contains(mc.theWorld.getBlockState(pos9.add(0, -1, 0)).getBlock())) {
         return new Scaffold$BlockPosEntry(pos9.add(0, -1, 0), EnumFacing.UP);
      } else if (!oakFence.contains(mc.theWorld.getBlockState(pos9.add(-1, 0, 0)).getBlock())) {
         return new Scaffold$BlockPosEntry(pos9.add(-1, 0, 0), EnumFacing.EAST);
      } else if (!oakFence.contains(mc.theWorld.getBlockState(pos9.add(1, 0, 0)).getBlock())) {
         return new Scaffold$BlockPosEntry(pos9.add(1, 0, 0), EnumFacing.WEST);
      } else if (!oakFence.contains(mc.theWorld.getBlockState(pos9.add(0, 0, -1)).getBlock())) {
         return new Scaffold$BlockPosEntry(pos9.add(0, 0, -1), EnumFacing.SOUTH);
      } else if (!oakFence.contains(mc.theWorld.getBlockState(pos9.add(0, 0, 1)).getBlock())) {
         return new Scaffold$BlockPosEntry(pos9.add(0, 0, 1), EnumFacing.NORTH);
      } else {
         BlockPos pos10 = pos9.add(-1, 0, 0);
         if (!oakFence.contains(mc.theWorld.getBlockState(pos10.add(-1, 0, 0)).getBlock())) {
            return new Scaffold$BlockPosEntry(pos10.add(-1, 0, 0), EnumFacing.EAST);
         } else if (!oakFence.contains(mc.theWorld.getBlockState(pos10.add(1, 0, 0)).getBlock())) {
            return new Scaffold$BlockPosEntry(pos10.add(1, 0, 0), EnumFacing.WEST);
         } else if (!oakFence.contains(mc.theWorld.getBlockState(pos10.add(0, 0, -1)).getBlock())) {
            return new Scaffold$BlockPosEntry(pos10.add(0, 0, -1), EnumFacing.SOUTH);
         } else if (!oakFence.contains(mc.theWorld.getBlockState(pos10.add(0, 0, 1)).getBlock())) {
            return new Scaffold$BlockPosEntry(pos10.add(0, 0, 1), EnumFacing.NORTH);
         } else {
            BlockPos pos11 = pos9.add(1, 0, 0);
            if (!oakFence.contains(mc.theWorld.getBlockState(pos11.add(-1, 0, 0)).getBlock())) {
               return new Scaffold$BlockPosEntry(pos11.add(-1, 0, 0), EnumFacing.EAST);
            } else if (!oakFence.contains(mc.theWorld.getBlockState(pos11.add(1, 0, 0)).getBlock())) {
               return new Scaffold$BlockPosEntry(pos11.add(1, 0, 0), EnumFacing.WEST);
            } else if (!oakFence.contains(mc.theWorld.getBlockState(pos11.add(0, 0, -1)).getBlock())) {
               return new Scaffold$BlockPosEntry(pos11.add(0, 0, -1), EnumFacing.SOUTH);
            } else if (!oakFence.contains(mc.theWorld.getBlockState(pos11.add(0, 0, 1)).getBlock())) {
               return new Scaffold$BlockPosEntry(pos11.add(0, 0, 1), EnumFacing.NORTH);
            } else {
               BlockPos pos12 = pos9.add(0, 0, -1);
               if (!oakFence.contains(mc.theWorld.getBlockState(pos12.add(-1, 0, 0)).getBlock())) {
                  return new Scaffold$BlockPosEntry(pos12.add(-1, 0, 0), EnumFacing.EAST);
               } else if (!oakFence.contains(mc.theWorld.getBlockState(pos12.add(1, 0, 0)).getBlock())) {
                  return new Scaffold$BlockPosEntry(pos12.add(1, 0, 0), EnumFacing.WEST);
               } else if (!oakFence.contains(mc.theWorld.getBlockState(pos12.add(0, 0, -1)).getBlock())) {
                  return new Scaffold$BlockPosEntry(pos12.add(0, 0, -1), EnumFacing.SOUTH);
               } else if (!oakFence.contains(mc.theWorld.getBlockState(pos12.add(0, 0, 1)).getBlock())) {
                  return new Scaffold$BlockPosEntry(pos12.add(0, 0, 1), EnumFacing.NORTH);
               } else {
                  BlockPos pos13 = pos9.add(0, 0, 1);
                  if (!oakFence.contains(mc.theWorld.getBlockState(pos13.add(-1, 0, 0)).getBlock())) {
                     return new Scaffold$BlockPosEntry(pos13.add(-1, 0, 0), EnumFacing.EAST);
                  } else if (!oakFence.contains(mc.theWorld.getBlockState(pos13.add(1, 0, 0)).getBlock())) {
                     return new Scaffold$BlockPosEntry(pos13.add(1, 0, 0), EnumFacing.WEST);
                  } else if (!oakFence.contains(mc.theWorld.getBlockState(pos13.add(0, 0, -1)).getBlock())) {
                     return new Scaffold$BlockPosEntry(pos13.add(0, 0, -1), EnumFacing.SOUTH);
                  } else {
                     return !oakFence.contains(mc.theWorld.getBlockState(pos13.add(0, 0, 1)).getBlock())
                        ? new Scaffold$BlockPosEntry(pos13.add(0, 0, 1), EnumFacing.NORTH)
                        : null;
                  }
               }
            }
         }
      }
   }

   private boolean isActive3() {
        int value = 36;
        while (value < 45) {
            try {
                ItemStack itemStack = Scaffold.mc.thePlayer.inventoryContainer.getSlot(value).getStack();
                if (itemStack != null && itemStack.getItem() != null && itemStack.getItem() instanceof ItemBlock && this.canAcceptItem(itemStack.getItem())) {
                    return true;
                }
                ++value;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return false;
    }

   public void onPlayerLivingHelper(EventPlayerLivingHelper eventPlayerLivingHelper) {
      
      
      
      if (this.hypixelSetting.getMode().equals("NCP") || this.hypixelSetting.getMode().equals("CubeCraft")) {
         if (this.blockPosEntry != null && this.item2 != -1) {
            if (this.hypixelSetting.getMode().equals("CubeCraft")) {
               if (!this.timerUtil5.hasTimeElapsed(220L, false)) {
                  return;
               }

               if (!mc.theWorld
                  .getCollidingBoundingBoxes(
                     mc.thePlayer, mc.thePlayer.getEntityBoundingBox().offset(mc.thePlayer.motionX, (-1.0), mc.thePlayer.motionZ)
                  )
                  .isEmpty()) {
                  return;
               }
            }

            mc.rightClickDelayTimer = 3;
            boolean condition = mc.thePlayer.inventory.currentItem != this.item2;
            if (condition && this.hypixelSetting.getMode().equals("NCP") || this.hypixelSetting.getMode().equals("CubeCraft")) {
               mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(this.item2));
               this.resetState2();
            }

            if (mc.playerController
               .onPlayerRightClick(
                  mc.thePlayer,
                  mc.theWorld,
                  mc.thePlayer.inventoryContainer.getSlot(36 + this.item2).getStack(),
                  this.blockPosEntry.blockPos,
                  this.blockPosEntry.enumFacing,
                  new Vec3(this.blockPosEntry.blockPos.getX(), this.blockPosEntry.blockPos.getY(), this.blockPosEntry.blockPos.getZ())
               )) {
               if (mc.thePlayer.inventoryContainer.getSlot(36 + this.item2).getStack().stackSize < 1) {
                  hasStackSize = true;
               } else {
                  hasStackSize = false;
               }

               mc.thePlayer.swingItem();
               this.resetState2();
               this.timerUtil5.reset();
            }

            if (this.offSetting.getMode().equals("Normal")) {
               ;
            }

            if (condition && this.hypixelSetting.getMode().equals("NCP") || this.hypixelSetting.getMode().equals("CubeCraft")) {
               mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(mc.thePlayer.inventory.currentItem));
               this.resetState2();
            }
         }

         if (hotbarSlot > 0) {
            hotbarSlot--;
         }
      }
   }

   private void sendPacketUpdate2() {
        ItemStack itemStack = new ItemStack(Item.getItemById((int)261));
        int value = 36;
        while (value < 45) {
            int inventory = value - 36;
            try {
                if (!Container.canAddItemToSlot((Slot)Scaffold.mc.thePlayer.inventoryContainer.getSlot(value), (ItemStack)itemStack, (boolean)true) && Scaffold.mc.thePlayer.inventoryContainer.getSlot(value).getStack().getItem() instanceof ItemBlock && Scaffold.mc.thePlayer.inventoryContainer.getSlot(value).getStack() != null && this.canAcceptItem2(Scaffold.mc.thePlayer.inventoryContainer.getSlot(value).getStack().getItem()) && Scaffold.mc.thePlayer.inventoryContainer.getSlot((int)value).getStack().stackSize != 0) {
                    if (this.item == inventory && this.stackSize == 0) {
                        this.stackSize = 120;
                        return;
                    }
                    if (Scaffold.mc.thePlayer.inventory.currentItem == inventory) break;
                    Scaffold.mc.thePlayer.inventory.currentItem = inventory;
                    this.inventory = inventory;
                    if (KillAuraCubecraftUtil.isActive5()) {
                        if (this.item2 != Scaffold.mc.thePlayer.inventory.currentItem) {
                            this.item2 = Scaffold.mc.thePlayer.inventory.currentItem;
                            mc.getNetHandler().addToSendQueue((Packet)new C09PacketHeldItemChange(Scaffold.mc.thePlayer.inventory.currentItem));
                        }
                    } else {
                        mc.getNetHandler().addToSendQueue((Packet)new C09PacketHeldItemChange(Scaffold.mc.thePlayer.inventory.currentItem));
                    }
                    Scaffold.mc.playerController.updateController();
                    break;
                }
                ++value;
            }
            catch (Exception exception) {
                // empty catch block
                break;
            }
        }
    }

   private Scaffold$BlockPosEntry resolveScaffoldBlockPosEntry3(BlockPos pos14) {
      
      
      if (this.resolveScaffoldBlockPosEntry(pos14) != null) {
         return this.resolveScaffoldBlockPosEntry(pos14);
      } else if (this.resolveScaffoldBlockPosEntry(pos14.add(-1, 0, 0)) != null) {
         return this.resolveScaffoldBlockPosEntry(pos14.add(-1, 0, 0));
      } else if (this.resolveScaffoldBlockPosEntry(pos14.add(1, 0, 0)) != null) {
         return this.resolveScaffoldBlockPosEntry(pos14.add(1, 0, 0));
      } else if (this.resolveScaffoldBlockPosEntry(pos14.add(0, 0, 1)) != null) {
         return this.resolveScaffoldBlockPosEntry(pos14.add(0, 0, 1));
      } else if (this.resolveScaffoldBlockPosEntry(pos14.add(0, 0, -1)) != null) {
         return this.resolveScaffoldBlockPosEntry(pos14.add(0, 0, -1));
      } else if (this.resolveScaffoldBlockPosEntry(pos14.add(0, -1, 0)) != null) {
         return this.resolveScaffoldBlockPosEntry(pos14.add(0, -1, 0));
      } else if (this.resolveScaffoldBlockPosEntry(pos14.add(0, -1, 0).add(1, 0, 0)) != null) {
         return this.resolveScaffoldBlockPosEntry(pos14.add(0, -1, 0).add(1, 0, 0));
      } else if (this.resolveScaffoldBlockPosEntry(pos14.add(0, -1, 0).add(-1, 0, 0)) != null) {
         return this.resolveScaffoldBlockPosEntry(pos14.add(0, -1, 0).add(-1, 0, 0));
      } else if (this.resolveScaffoldBlockPosEntry(pos14.add(0, -1, 0).add(0, 0, 1)) != null) {
         return this.resolveScaffoldBlockPosEntry(pos14.add(0, -1, 0).add(0, 0, 1));
      } else {
         return this.resolveScaffoldBlockPosEntry(pos14.add(0, -1, 0).add(0, 0, -1)) != null
            ? this.resolveScaffoldBlockPosEntry(pos14.add(0, -1, 0).add(0, 0, -1))
            : null;
      }
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      
      if (!eventNetworkPacket.isPost()) {
         if (eventNetworkPacket.getPacket() instanceof C09PacketHeldItemChange && KillAuraCubecraftUtil.isActive5()) {
            C09PacketHeldItemChange c09PacketHeldItemChange = (C09PacketHeldItemChange)eventNetworkPacket.getPacket();
            eventNetworkPacket.setCancelled(true);
         }

         if (this.hypixelSetting.is("Hypixel") && KillAuraCubecraftUtil.isActive5()) {
            Packet packet2 = eventNetworkPacket.getPacket();
            if (packet2 instanceof C0BPacketEntityAction) {
               if (((C0BPacketEntityAction)packet2).getAction().equals(Action.START_SPRINTING)) {
                  if (EntityPlayerSP.serverSprintState) {
                     mc.thePlayer.sendQueue.addToSendQueueSilent(new C0BPacketEntityAction(mc.thePlayer, Action.STOP_SPRINTING));
                     EntityPlayerSP.serverSprintState = false;
                  }

                  eventNetworkPacket.setCancelled(true);
               }

               if (((C0BPacketEntityAction)packet2).getAction().equals(Action.STOP_SPRINTING)) {
                  eventNetworkPacket.setCancelled(true);
               }
            }
         }
      }
   }

   private boolean isActive4() {
        int value = 36;
        while (true) {
            block10: {
                ItemStack itemStack;
                if (value >= 45) {
                    return false;
                }
                try {
                    itemStack = Scaffold.mc.thePlayer.inventoryContainer.getSlot(value).getStack();
                    if (itemStack == null || itemStack.getItem() == null) break block10;
                }
                catch (Exception exception) {
                    // empty catch block
                    continue;
                }
                if (itemStack.getItem() instanceof ItemBlock && this.canAcceptItem2(itemStack.getItem())) {
                    return true;
                }
            }
            ++value;
        }
    }

   public static final float[] resolveAngleArray2(BlockPos pos15, EnumFacing enumFacing4) {
      double amountD = pos15.getX() + (0.5) - mc.thePlayer.posX + enumFacing4.getFrontOffsetX() / (2.0);
      double amountD2 = pos15.getZ() + (0.5) - mc.thePlayer.posZ + enumFacing4.getFrontOffsetZ() / (2.0);
      double deltaY = mc.thePlayer.posY + mc.thePlayer.getEyeHeight() - (pos15.getY() + (0.5));
      double amountD3 = MathHelper.sqrt_double(amountD * amountD + amountD2 * amountD2);
      float amountF = (float)(Math.atan2(amountD2, amountD) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(Math.atan2(deltaY, amountD3) * (180.0) / (3.141592653589793));
      if (amountF >= 0.0F) {
         return new float[]{amountF, amountF2};
      }

      amountF += 360.0F;
      return new float[]{amountF, amountF2};
   }

   protected void handleIndex(int value, int value2) {
      
      
      mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, value, value2, 2, mc.thePlayer);
   }

   public static final float resolveAngle2(Entity entity3) {
      double deltaX = entity3.posX - mc.thePlayer.posX;
      double deltaZ = entity3.posZ - mc.thePlayer.posZ;
      double amountD;
      if (deltaZ < 0.0 && deltaX < 0.0) {
         amountD = 90.0 + Math.toDegrees(Math.atan(deltaZ / deltaX));
      } else if (deltaZ < 0.0 && deltaX > 0.0) {
         amountD = (-90.0) + Math.toDegrees(Math.atan(deltaZ / deltaX));
      } else {
         amountD = Math.toDegrees(-Math.atan(deltaX / deltaZ));
      }

      return MathHelper.wrapAngleTo180_float(-(mc.thePlayer.rotationYaw - (float)amountD));
   }

   private void sendPacketUpdate3() {
        int inventory;
        block6: {
            ItemStack itemStack = new ItemStack(Item.getItemById((int)261));
            int value = 36;
            while (value < 45) {
                inventory = value - 36;
                try {
                    if (!Container.canAddItemToSlot((Slot)Scaffold.mc.thePlayer.inventoryContainer.getSlot(value), (ItemStack)itemStack, (boolean)true) && Scaffold.mc.thePlayer.inventoryContainer.getSlot(value).getStack().getItem() instanceof ItemBlock && Scaffold.mc.thePlayer.inventoryContainer.getSlot(value).getStack() != null && this.canAcceptItem(Scaffold.mc.thePlayer.inventoryContainer.getSlot(value).getStack().getItem()) && Scaffold.mc.thePlayer.inventoryContainer.getSlot((int)value).getStack().stackSize != 0) {
                        if (this.item == inventory && this.stackSize == 0) {
                            this.stackSize = 120;
                            return;
                        }
                        break block6;
                    }
                    ++value;
                }
                catch (Exception exception) {
                    return;
                }
            }
            return;
        }
        if (Scaffold.mc.thePlayer.inventory.currentItem == inventory) {
            return;
        }
        Scaffold.mc.thePlayer.inventory.currentItem = inventory;
        this.inventory = inventory;
        mc.getNetHandler().addToSendQueue((Packet)new C09PacketHeldItemChange(Scaffold.mc.thePlayer.inventory.currentItem));
        Scaffold.mc.playerController.updateController();
    }

   public Scaffold$BlockPosEntry resolveScaffoldBlockPosEntry4(BlockPos pos16) {
      
      
      BlockPos pos17 = null;
      EnumFacing enumFacing5 = null;
      if (mc.theWorld.getBlockState(pos16.add(-1, 0, 0)).getBlock() != Blocks.air) {
         pos17 = pos16.add(-1, 0, 0);
         enumFacing5 = EnumFacing.EAST;
      } else if (mc.theWorld.getBlockState(pos16.add(1, 0, 0)).getBlock() != Blocks.air) {
         pos17 = pos16.add(1, 0, 0);
         enumFacing5 = EnumFacing.WEST;
      } else if (mc.theWorld.getBlockState(pos16.add(0, 0, -1)).getBlock() != Blocks.air) {
         pos17 = pos16.add(0, 0, -1);
         enumFacing5 = EnumFacing.SOUTH;
      } else if (mc.theWorld.getBlockState(pos16.add(0, 0, 1)).getBlock() != Blocks.air) {
         pos17 = pos16.add(0, 0, 1);
         enumFacing5 = EnumFacing.NORTH;
      } else if (mc.theWorld.getBlockState(pos16.add(0, -1, 0)).getBlock() == Blocks.air
         || ZeroDayClient.computeObjectFromClass(Speed.class).isActive6() && !mc.gameSettings.keyBindJump.isKeyDown()) {
         if (mc.theWorld.getBlockState(pos16.add(-1, -1, 0)).getBlock() != Blocks.air) {
            pos17 = pos16.add(-1, -1, 0);
            enumFacing5 = EnumFacing.EAST;
         } else if (mc.theWorld.getBlockState(pos16.add(1, -1, 0)).getBlock() != Blocks.air) {
            pos17 = pos16.add(1, -1, 0);
            enumFacing5 = EnumFacing.WEST;
         } else if (mc.theWorld.getBlockState(pos16.add(0, -1, -1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(0, -1, -1);
            enumFacing5 = EnumFacing.SOUTH;
         } else if (mc.theWorld.getBlockState(pos16.add(0, -1, 1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(0, -1, 1);
            enumFacing5 = EnumFacing.NORTH;
         } else if (mc.theWorld.getBlockState(pos16.add(-1, -1, 1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(-1, -1, 1);
            enumFacing5 = EnumFacing.NORTH;
         } else if (mc.theWorld.getBlockState(pos16.add(-1, 0, -1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(-1, 0, -1);
            enumFacing5 = EnumFacing.EAST;
         } else if (mc.theWorld.getBlockState(pos16.add(1, 0, 1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(1, 0, 1);
            enumFacing5 = EnumFacing.WEST;
         } else if (mc.theWorld.getBlockState(pos16.add(1, 0, -1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(1, 0, -1);
            enumFacing5 = EnumFacing.SOUTH;
         } else if (mc.theWorld.getBlockState(pos16.add(1, 0, -1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(1, 0, -1);
            enumFacing5 = EnumFacing.NORTH;
         } else if (mc.theWorld.getBlockState(pos16.add(-1, -1, -1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(-1, -1, -1);
            enumFacing5 = EnumFacing.EAST;
         } else if (mc.theWorld.getBlockState(pos16.add(1, -1, 1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(1, -1, 1);
            enumFacing5 = EnumFacing.WEST;
         } else if (mc.theWorld.getBlockState(pos16.add(1, -1, -1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(1, -1, -1);
            enumFacing5 = EnumFacing.SOUTH;
         } else if (mc.theWorld.getBlockState(pos16.add(1, -1, -1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(1, -1, -1);
            enumFacing5 = EnumFacing.NORTH;
         } else if (mc.theWorld.getBlockState(pos16.add(-1, 0, 1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(-1, 0, 1);
            enumFacing5 = EnumFacing.NORTH;
         } else if (mc.theWorld.getBlockState(pos16.add(-1, -2, -1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(-1, -2, -1);
            enumFacing5 = EnumFacing.EAST;
         } else if (mc.theWorld.getBlockState(pos16.add(1, -2, 1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(1, -2, 1);
            enumFacing5 = EnumFacing.WEST;
         } else if (mc.theWorld.getBlockState(pos16.add(1, -2, -1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(1, -2, -1);
            enumFacing5 = EnumFacing.SOUTH;
         } else if (mc.theWorld.getBlockState(pos16.add(1, -2, -1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(1, -2, -1);
            enumFacing5 = EnumFacing.NORTH;
         } else if (mc.theWorld.getBlockState(pos16.add(-1, 0, 1)).getBlock() != Blocks.air) {
            pos17 = pos16.add(-1, 0, 1);
            enumFacing5 = EnumFacing.NORTH;
         } else {
            pos17 = null;
            enumFacing5 = null;
         }
      } else {
         pos17 = pos16.add(0, -1, 0);
         enumFacing5 = EnumFacing.UP;
      }

      return new Scaffold$BlockPosEntry(pos17, enumFacing5);
   }

   private boolean isActive5() {
      for (int idx = 36; idx < 45; idx++) {
         Item item5;
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()
            && (item5 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack().getItem()) instanceof ItemBlock
            && this.canAcceptItem(item5)) {
            return false;
         }
      }

      return true;
   }

   @Override
   public void onEnable() {
      
      
      
      hasHotbarSlot = true;
      this.timerUtil4.reset();
      this.targetY = mc.thePlayer.posY;
      this.item2 = mc.thePlayer.inventory.currentItem;
      if (KillAuraCubecraftUtil.isActive5() && !this.hypixelSetting.getMode().equals("Hypixel")) {
         GuiZeroCustomUtil.handleString("WARNING", "Turn your Scaffold to Hypixel Mode Immediately!", 2000L, GuiZeroModeType.IMPORTANT);
      }

      this.timerUtil.reset();
      this.timerUtil2.reset();
      if (KillAuraCubecraftUtil.isActive5() && this.hypixelSetting.is("Hypixel") && EntityPlayerSP.serverSprintState) {
         mc.thePlayer.sendQueue.addToSendQueueSilent(new C0BPacketEntityAction(mc.thePlayer, Action.STOP_SPRINTING));
         EntityPlayerSP.serverSprintState = false;
      }
   }

   @Override
   public void onDisable() {
      
      
      this.hypixelSetting.getMode().equals("Hypixel");
      if (this.item2 != mc.thePlayer.inventory.currentItem && KillAuraCubecraftUtil.isActive5()) {
         this.item2 = mc.thePlayer.inventory.currentItem;
         mc.getNetHandler().addToSendQueueSilent(new C09PacketHeldItemChange(mc.thePlayer.inventory.currentItem));
      }

      net.minecraft.util.Timer.timerSpeed = 1.0F;
      hasHotbarSlot = false;
      if (this.eagleSetting.isEnabled()) {
         mc.gameSettings.keyBindSneak.pressed = false;
         this.resetState2();
      }

      this.timerUtil6.reset();
      if (mc.thePlayer.isSwingInProgress) {
         mc.thePlayer.swingProgress = 0.0F;
         mc.thePlayer.swingProgressInt = 0;
         mc.thePlayer.isSwingInProgress = false;
         this.resetState2();
      }
   }

   @EventTarget
   public void onMotion2(EventMotion eventMotion2) {
      double motionX = mc.thePlayer.motionX;
      double motionZ = mc.thePlayer.motionZ;
      if (!Speed.hasMotionZ) {
         if (this.hypixelSetting.getMode().equals("Mineplex")) {
            double amountD = 0.0;
            amountD = mc.thePlayer.onGround ? 1.0 - Math.abs(motionX * motionZ) * (80.0) : 0.8;
            mc.thePlayer.motionX *= amountD;
            mc.thePlayer.motionZ *= amountD;
            this.resetState2();
         }
      }
   }

   public void onWalkingPlayer(EventWalkingPlayer eventWalkingPlayer) {
      
      
      
      if (this.hypixelSetting.is("Hypixel")
         && mc.thePlayer.onGround
         && !mc.gameSettings.keyBindJump.isKeyDown()
         && !ZeroDayClient.computeObjectFromClass(Speed.class).isActive6()
         && mc.thePlayer.isMoving()
         && mc.thePlayer.getSpeed() > 0.1) {
         mc.thePlayer
            .sendQueue
            .addToSendQueue(
               new C04PacketPlayerPosition(
                  (mc.thePlayer.posX + mc.thePlayer.lastTickPosX) / (2.0),
                  (mc.thePlayer.posY + mc.thePlayer.lastTickPosY) / (2.0),
                  (mc.thePlayer.posZ + mc.thePlayer.lastTickPosZ) / (2.0),
                  false
               )
            );
      }

      if (this.hypixelSetting.getMode().equals("NCP") || this.hypixelSetting.getMode().equals("CubeCraft")) {
         if (this.hypixelSetting.getMode().equals("CubeCraft")) {
            mc.thePlayer.setSprinting(false);
         }

         int item2 = this.getIndex();
         this.blockPosEntry = null;
         this.item2 = -1;
         double sinVal;
         double cosVal;
         BlockPos pos18;
         if (!mc.thePlayer.isSneaking()
            && item2 != -1
            && mc.theWorld
                  .getBlockState(
                     pos18 = new BlockPos(
                        mc.thePlayer.posX
                           + (
                              MovementInput.moveForward * (0.4) * (cosVal = Math.cos(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F)))
                                 + MovementInput.moveStrafe * (0.4) * (sinVal = Math.sin(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F)))
                           ),
                        mc.thePlayer.posY - (1.0),
                        mc.thePlayer.posZ + (MovementInput.moveForward * (0.4) * sinVal - MovementInput.moveStrafe * (0.4) * cosVal)
                     )
                  )
                  .getBlock()
               == Blocks.air) {
            this.blockPosEntry = resolveScaffoldBlockPosEntry2(pos18);
            this.item2 = item2;
            if (this.blockPosEntry != null) {
               blockPos3 = ESPEnumFacingUtil.resolveAngleArray7(this.blockPosEntry.blockPos)[0];
               blockPos2 = ESPEnumFacingUtil.resolveAngleArray7(this.blockPosEntry.blockPos)[1];
               hotbarSlot = 2;
            }
         }

         if (this.offSetting.getMode().equals("Normal") && mc.thePlayer.onGround && !mc.gameSettings.keyBindJump.isKeyDown()) {
            this.timerUtil6.reset();
         }
      }
   }

   public void onPlayerLivingUtil(EventPlayerLivingUtil eventPlayerLivingUtil) {
      if (mc.thePlayer.swingProgress <= 0.0F
         && this.noSwingSetting.isEnabled()
         && !mc.thePlayer.isEating()
         && (!KillAura.hasAnimationTimer6 || !KillAura.hasEntityLivingBase2)) {
         mc.thePlayer.swingProgressInt = 5;
      }
   }

   @EventTarget
   public void onMotion3(EventMotion eventMotion3) {
      
      
      BlockPos pos19 = new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - (1.0), mc.thePlayer.posZ);
      Block block6 = mc.theWorld.getBlockState(pos19).getBlock();
      Scaffold$BlockPosEntry blockPosEntry4 = this.resolveScaffoldBlockPosEntry3(pos19);
      if (this.canAcceptBlock2(block6) && blockPosEntry4 != null) {
         if (this.offSetting.getMode().equals("Normal")) {
            mc.thePlayer.motionY = 0.4196;
         }

         mc.thePlayer.motionX *= 0.0;
         mc.thePlayer.motionZ *= 0.0;
      }
   }

   public Material resolveMaterial(BlockPos pos20) {
      
      
      return this.resolveBlock(pos20).getMaterial();
   }

   public boolean canAcceptBlockPos3(BlockPos pos21) {
      
      
      
      
      Vec3 vec = new Vec3(mc.thePlayer.posX, mc.thePlayer.posY + mc.thePlayer.getEyeHeight(), mc.thePlayer.posZ);

      for (EnumFacing enumFacing6 : EnumFacing.values()) {
         BlockPos pos22 = pos21.offset(enumFacing6);
         EnumFacing enumFacing7 = enumFacing6.getOpposite();
         Vec3 vec2;
         if (vec.squareDistanceTo(new Vec3(pos21).addVector(0.5, 0.5, 0.5))
               < vec.squareDistanceTo(new Vec3(pos22).addVector(0.5, 0.5, 0.5))
            && this.canAcceptBlockPos2(pos22)
            && vec.squareDistanceTo(
                  vec2 = new Vec3(pos22).addVector(0.5, 0.5, 0.5).add(new Vec3(enumFacing7.getDirectionVec()).computeVec3FromDouble(0.5))
               )
               <= 18.0625) {
            BedNukerBlockPos.updateVec3(vec2);
            mc.playerController
               .onPlayerRightClick(
                  mc.thePlayer, mc.theWorld, mc.thePlayer.inventoryContainer.getSlot(36 + this.item2).getStack(), pos22, enumFacing7, vec2
               );
            if (mc.gameSettings.keyBindJump.pressed) {
               mc.thePlayer.jump();
               mc.thePlayer.setSpeed(0.0F);
            } else if (mc.thePlayer.hurtTime == 0) {
               mc.thePlayer.motionY = (-0.28);
            }

            if (this.automaticallyplaceblocksbeneathyouScaffoldScaffoldEntry.canAcceptTime(1500L) && mc.gameSettings.keyBindJump.pressed) {
               mc.thePlayer.motionY = (-0.28);
               this.automaticallyplaceblocksbeneathyouScaffoldScaffoldEntry.updateState2();
            }

            if (!mc.gameSettings.keyBindJump.pressed) {
               this.automaticallyplaceblocksbeneathyouScaffoldScaffoldEntry.updateState2();
            }

            mc.thePlayer.swingItem();
            mc.rightClickDelayTimer = 4;
            return true;
         }
      }

      return false;
   }

   private boolean canAcceptItem2(Item item6) {
      if (!(item6 instanceof ItemBlock)) {
         return false;
      }

      ItemBlock itemBlock2 = (ItemBlock)item6;
      Block block7 = itemBlock2.getBlock();
      return !oakFence.contains(block7);
   }

   @EventTarget
   public void onMotion4(EventMotion eventMotion4) {
      
      if (!Speed.hasMotionZ) {
         double yaw = mc.thePlayer.rotationYaw;
         double amountD = (-180.0);
         double amountD2 = 180.0;
         double amountD3 = amountD2 - amountD;
         double amountD4 = yaw - amountD;
         double amountD5 = amountD4 - Math.floor(amountD4 / amountD3) * amountD3 + amountD;
         if (MovementInput.moveStrafe != 0.0F
            || !(MovementInput.moveForward > 0.0F)
            || (!(amountD5 > 170.0) || !(amountD5 < 180.0))
               && (!(amountD5 < (-170.0)) || !(amountD5 > (-180.0)))
               && (!(amountD5 > (-100.0)) || !(amountD5 < (-80.0)))
               && (!(amountD5 > 80.0) || !(amountD5 < 100.0))
               && (!(amountD5 > (-10.0)) || !(amountD5 < 0.0))
               && (!(amountD5 < 10.0) || !(amountD5 > 0.0))) {
            mc.thePlayer.motionX *= 0.0;
            mc.thePlayer.motionZ *= 0.0;
            if (mc.thePlayer.onGround && mc.thePlayer.isCollidedVertically && canAcceptDistance(0.01)) {
               updateDistance(0.14);
            } else {
               updateDistance(0.2);
            }
         }
      }
   }

   public boolean canAcceptBlock2(Block block8) {
      return block8.getMaterial().isReplaceable() ? !(block8 instanceof BlockSnow) || !(block8.getBlockBoundsMaxY() > 0.125) : false;
   }

   public static final float[] resolveAngleArray3(BlockPos pos23, EnumFacing enumFacing8) {
      double amountD = pos23.getX() + (0.5) - mc.thePlayer.posX + enumFacing8.getFrontOffsetX() / (2.0);
      double amountD2 = pos23.getZ() + (0.5) - mc.thePlayer.posZ + enumFacing8.getFrontOffsetZ() / (2.0);
      double deltaY = mc.thePlayer.posY + mc.thePlayer.getEyeHeight() - (pos23.getY() + (0.5));
      double amountD3 = MathHelper.sqrt_double(amountD * amountD + amountD2 * amountD2);
      float amountF = (float)(Math.atan2(amountD2, amountD) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(Math.atan2(deltaY, amountD3) * (180.0) / (Math.PI - 0.0));
      if (amountF < 0.0F) {
         amountF += 360.0F;
      }

      return new float[]{amountF, amountF2};
   }

   public void onMotion5(EventMotion eventMotion5) {
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      if (this.noSprintSetting.isActive()) {
         mc.thePlayer.setSprinting(false);
      }

      if (this.hypixelSetting.getMode().equals("Hypixel") || this.hypixelSetting.getMode().equals("Normal")) {
         int value = 0;
         if (this.isActive()) {
            ItemStack stack5 = new ItemStack(Item.getItemById(261));

            for (int idx = 9; idx < 36; idx++) {
               if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()
                  && mc.thePlayer.inventoryContainer.getSlot(idx).getStack().getItem() instanceof ItemBlock
                  && this.canAcceptItem2(mc.thePlayer.inventoryContainer.getSlot(idx).getStack().getItem())) {
                  for (int idx2 = 36; idx2 < 45; idx2++) {
                     if (Container.canAddItemToSlot(mc.thePlayer.inventoryContainer.getSlot(idx2), stack5, true)) {
                        this.handleIndex(idx, idx2 - 36);
                        this.resetState2();
                        value++;
                        break;
                     }
                  }

                  if (value == 0) {
                     this.handleIndex(idx, 7);
                     this.resetState2();
                  }
                  break;
               }
            }
         }

         
         if (this.hypixelSetting.getMode().equals("Hypixel")) {
            mc.thePlayer.lastReportedPitch = 999.0F;
         }

         boolean enabled = true;
         if (this.timerUtil.hasTimeElapsed(2000L, false) || this.timerUtil2.hasTimeElapsed(2000L, false)) {
            net.minecraft.util.Timer.timerSpeed = 1.0F;
            enabled = false;
         }

         if (!this.isActive4()) {
            return;
         }

         double posX = mc.thePlayer.posX;
         double posZ = mc.thePlayer.posZ;
         double moveForward = MovementInput.moveForward;
         double moveStrafe = MovementInput.moveStrafe;
         double amountD = (
               moveForward * (0.1) * Math.cos(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
                  + moveStrafe * (0.1) * Math.sin(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
            )
            * (5.0);
         double amountD2 = (
               moveForward * (0.1) * Math.sin(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
                  - moveStrafe * (0.1) * Math.cos(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
            )
            * (5.0);
         if (this.eagleSetting.isEnabled()) {
            mc.thePlayer.setSprinting(false);
            if (!mc.theWorld.checkBlockCollision(mc.thePlayer.boundingBox.offset(amountD, (-1.0), amountD2))) {
               mc.gameSettings.keyBindSneak.pressed = true;
               this.resetState2();
            }
         }

         if (this.offSetting.getMode().equals("AAC")
            && !mc.thePlayer.isMoving()
            && mc.gameSettings.keyBindJump.isKeyDown()
            && mc.thePlayer.onGround
            && this.timerUtil6.hasTimeElapsed(400L, true)) {
            mc.thePlayer.jump();
            this.resetState2();
         }

         if (!mc.thePlayer.isCollidedHorizontally) {
            if (!this.eagleSetting.isEnabled()) {
               posX += (
                     moveForward * (0.45) * Math.cos(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
                        + moveStrafe * (0.45) * Math.sin(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
                  )
                  * ((-0.2));
               posZ += (
                     moveForward * (0.45) * Math.sin(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
                        - moveStrafe * (0.45) * Math.cos(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
                  )
                  * ((-0.2));
            } else {
               posX += (
                     moveForward * (0.45) * Math.cos(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
                        + moveStrafe * (0.45) * Math.sin(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
                  )
                  * ((-0.7));
               posZ += (
                     moveForward * (0.45) * Math.sin(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
                        - moveStrafe * (0.45) * Math.cos(Math.toRadians(mc.thePlayer.rotationYaw + 90.0F))
                  )
                  * ((-0.7));
            }
         }

         Scaffold$BlockPosEntry blockPosEntry5;
         BlockPos pos24 = new BlockPos(
            mc.thePlayer.posX,
            mc.thePlayer.posY - (this.downwardSetting.isEnabled() && mc.thePlayer.movementInput.sneak ? 2 : 1),
            mc.thePlayer.posZ
         );
         blockPosEntry5 = this.diagonalSetting.isEnabled() ? this.resolveScaffoldBlockPosEntry4(pos24) : this.resolveScaffoldBlockPosEntry4(pos24);
         label300:
         if (eventMotion5.getState() == EventState.PRE) {
            if (this.hypixelSetting.getMode().equals("Hypixel")) {
               if (blockPosEntry5.blockPos == null) {
                  return;
               }

               float[] floatValArr3 = new float[]{blockPos3, blockPos2};
               float[] floatValArr4 = !KillAuraCubecraftUtil.isActive5()
                  ? resolveAngleArray(blockPosEntry5.blockPos.getX(), blockPosEntry5.blockPos.getY(), blockPosEntry5.blockPos.getZ(), blockPosEntry5.enumFacing)
                  : this.transformAngleArray(
                     resolveAngleArray(blockPosEntry5.blockPos.getX(), blockPosEntry5.blockPos.getY(), blockPosEntry5.blockPos.getZ(), blockPosEntry5.enumFacing), floatValArr3
                  );
               eventMotion5.setYaw(blockPos3 = floatValArr4[0]);
               eventMotion5.setPitch(blockPos2 = MathHelper.clamp_float(floatValArr4[1], -89.0F, 89.0F));
               hotbarSlot = 2;
               this.hasEnumFacing = true;
               this.resetState2();
               this.onMotion4(eventMotion5);
            }

            String mode;
            switch ((mode = this.offSetting.getMode()).hashCode()) {
               case -1955878649:
                  if (!mode.equals("Normal")) {
                     break label300;
                  }
                  break;
               case -1248403467:
                  if (mode.equals("Hypixel")
                     && mc.gameSettings.keyBindJump.isKeyDown()
                     && !mc.thePlayer.isPotionActive(Potion.jump)
                     && !mc.thePlayer.isMoving()) {
                     if (!KillAuraCubecraftUtil.isActive5()) {
                        mc.thePlayer.motionY = 0.41999998688697815;
                     } else {
                        double amountD3 = eventMotion5.getPosY() % (1.0);
                        double posY = (int)eventMotion5.getPosY();
                        double[] doubleValArr = new double[]{0.41999998688697815, 0.7532 - Math.random() / (2000.0)};
                        if (amountD3 > 0.419 && amountD3 < 0.753) {
                           eventMotion5.setPosY(posY + doubleValArr[0]);
                        } else if (amountD3 > 0.753) {
                           eventMotion5.setPosY(posY + doubleValArr[1]);
                        } else {
                           mc.thePlayer.motionY = 0.41999998688697815;
                           eventMotion5.setPosY(posY);
                           eventMotion5.setOnGround(true);
                        }

                        eventMotion5.posX = eventMotion5.posX
                           + (
                              mc.thePlayer.ticksExisted % 2 == 0
                                 ? ScaffoldUtil.resolveAngle(0.06, 0.07)
                                 : -ScaffoldUtil.resolveAngle(0.06, 0.07)
                           );
                        eventMotion5.posZ = eventMotion5.posZ
                           + (
                              mc.thePlayer.ticksExisted % 2 != 0
                                 ? ScaffoldUtil.resolveAngle(0.06, 0.07)
                                 : -ScaffoldUtil.resolveAngle(0.06, 0.07)
                           );
                     }

                     mc.thePlayer.motionX = mc.thePlayer.motionZ = 0.0;
                     break;
                  }
               default:
                  break label300;
            }

            if (mc.gameSettings.keyBindJump.isKeyDown() && mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F) {
               this.onMotion3(eventMotion5);
               this.resetState2();
            }
         }

         if (blockPosEntry5 != null) {
            if (eventMotion5.getState() == EventState.PRE) {
               if (this.hypixelSetting.getMode().equals("Normal")) {
                  float[] floatValArr5 = resolveAngleArray3(blockPosEntry5.blockPos, blockPosEntry5.enumFacing);
                  this.hasEnumFacing = true;
                  blockPos3 = floatValArr5[0];
                  blockPos2 = floatValArr5[1];
                  hotbarSlot = 2;
                  eventMotion5.setYaw(floatValArr5[0] + (this.hypixelSetting.getMode().equals("Hypixel") ? 0.0F : (float)transformDistance((-1.0), 1.0)));
                  eventMotion5.setPitch(floatValArr5[1] + (this.hypixelSetting.getMode().equals("Hypixel") ? 0.0F : (float)transformDistance((-1.0), 1.0)));
                  this.resetState2();
               }
            } else {
               if (!this.timerUtil3.hasTimeElapsed((long)(this.msSetting.getValue() + Math.random() * (4.0)), false)
                  && canAcceptDistance(0.01)
                  && !mc.gameSettings.keyBindJump.isKeyDown()) {
                  return;
               }

               if (blockPosEntry5.enumFacing == null || blockPosEntry5.blockPos == null) {
                  return;
               }

               this.timerUtil3.reset();
               int hotbarSlot2 = mc.thePlayer.inventory.currentItem;
               this.sendPacketUpdate2();
               mc.playerController
                  .onPlayerRightClick(
                     mc.thePlayer,
                     mc.theWorld,
                     mc.thePlayer.inventory.getCurrentItem(),
                     blockPosEntry5.blockPos,
                     blockPosEntry5.enumFacing,
                     this.resolveVec3(blockPosEntry5)
                  );
               this.resetState2();
               if (this.boostSetting.isEnabled()) {
                  if (mc.thePlayer.isMoving()) {
                     if (mc.thePlayer.onGround) {
                        mc.thePlayer.motionX *= 1.3;
                        mc.thePlayer.motionZ *= 1.3;
                        this.resetState2();
                     }
                  } else {
                     net.minecraft.util.Timer.timerSpeed = 1.0F;
                  }

                  if (enabled) {
                     net.minecraft.util.Timer.timerSpeed = ScaffoldUtil.resolveAngle(1.0, 1.7999999523162842);
                     this.resetState2();
                     this.timerUtil.reset();
                  } else {
                     net.minecraft.util.Timer.timerSpeed = 1.0F;
                  }
               }

               if (this.eagleSetting.isEnabled()) {
                  mc.gameSettings.keyBindSneak.pressed = false;
               }

               mc.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
               mc.thePlayer.inventory.currentItem = hotbarSlot2;
               if (!KillAuraCubecraftUtil.isActive5()) {
                  mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(hotbarSlot2));
               }

               mc.playerController.updateController();
               this.resetState2();
               this.hasEnumFacing = false;
               if (this.offSetting.getMode().equals("AAC")
                  && this.timerUtil6.hasTimeElapsed(400L, true)
                  && !mc.thePlayer.isMoving()
                  && mc.gameSettings.keyBindJump.isKeyDown()
                  && mc.theWorld.getBlockState(new BlockPos(mc.thePlayer).down()).getBlock() != Blocks.air) {
                  mc.thePlayer.motionY = 0.0;
                  this.resetState2();
               }

               this.timerUtil4.reset();
            }
         } else {
            this.hasEnumFacing = false;
            blockPos3 = mc.thePlayer.rotationYaw;
            blockPos2 = mc.thePlayer.rotationPitch;
         }
      } else if (this.hypixelSetting.getMode().equals("Mineplex")) {
         if (this.isActive5()) {
            ItemStack stack6 = new ItemStack(Item.getItemById(261));

            for (int idx3 = 9; idx3 < 36; idx3++) {
               if (mc.thePlayer.inventoryContainer.getSlot(idx3).getHasStack()) {
                  Item item7 = mc.thePlayer.inventoryContainer.getSlot(idx3).getStack().getItem();
                  int value2 = 0;
                  if (item7 instanceof ItemBlock && this.canAcceptItem(item7)) {
                     for (int idx4 = 36; idx4 < 45; idx4++) {
                        if (Container.canAddItemToSlot(mc.thePlayer.inventoryContainer.getSlot(idx4), stack6, true)) {
                           this.handleIndex(idx3, idx4 - 36);
                           this.resetState2();
                           value2++;
                           break;
                        }
                     }

                     if (value2 == 0) {
                        this.handleIndex(idx3, 7);
                        this.resetState2();
                     }
                     break;
                  }
               }
            }
         }

         mc.thePlayer.lastReportedPitch = 999.0F;
         if (!this.isActive3()) {
            return;
         }

         double posX2 = mc.thePlayer.posX;
         double posZ2 = mc.thePlayer.posZ;
         if (!mc.thePlayer.isCollidedHorizontally) {
            BlockPos pos25 = new BlockPos(posX2, mc.thePlayer.posY - (1.0), posZ2);
            Block block9 = mc.theWorld.getBlockState(pos25).getBlock();
            Scaffold$BlockPosEntry blockPosEntry6 = resolveScaffoldBlockPosEntry2(pos25);
            if (eventMotion5.getState() == EventState.PRE) {
               this.onMotion2(eventMotion5);
               this.resetState2();
               if (mc.gameSettings.keyBindJump.isKeyDown() && mc.thePlayer.moveForward == 0.0F && mc.thePlayer.moveStrafing == 0.0F) {
                  this.onMotion(eventMotion5);
                  this.resetState2();
               }
            }

            if (!this.canAcceptBlock(block9)) {
               return;
            }

            this.blockPosEntry = blockPosEntry6;
            if (blockPosEntry6 == null) {
               return;
            }

            if (eventMotion5.getState() == EventState.PRE) {
               return;
            }

            this.timerUtil3.reset();
            int hotbarSlot3 = mc.thePlayer.inventory.currentItem;
            this.sendPacketUpdate3();
            if (this.hypixelSetting.getMode().equals("Mineplex")) {
               if (mc.thePlayer.onGround) {
                  if (mc.thePlayer.isSprinting()) {
                     mc.thePlayer.motionX *= 0.5;
                     mc.thePlayer.motionZ *= 0.5;
                     this.resetState2();
                  }
               } else {
                  mc.thePlayer.motionX *= 0.9;
                  mc.thePlayer.motionZ *= 0.9;
                  this.resetState2();
               }
            }

            mc.playerController
               .onPlayerRightClick(
                  mc.thePlayer,
                  mc.theWorld,
                  mc.thePlayer.inventory.getCurrentItem(),
                  blockPosEntry6.blockPos,
                  blockPosEntry6.enumFacing,
                  this.resolveVec3(blockPosEntry6)
               );
            this.resetState2();
            if (this.noSwingSetting.isEnabled()) {
               mc.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
            } else {
               mc.thePlayer.swingItem();
            }

            this.resetState2();
            if (!this.hypixelSetting.getMode().equals("CubeCraft")) {
               mc.thePlayer.inventory.currentItem = hotbarSlot3;
               mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(hotbarSlot3));
               mc.playerController.updateController();
               this.resetState2();
            }

            this.timerUtil4.reset();
         }
      }
   }
}
