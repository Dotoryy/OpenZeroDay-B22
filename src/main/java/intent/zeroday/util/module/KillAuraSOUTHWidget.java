package intent.zeroday.util.module;
import intent.zeroday.ui.component.GuiZeroGuiZero;


import intent.zeroday.module.impl.combat.AntiBot;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.module.impl.combat.Team;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.Gui;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.potion.Potion;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public final class KillAuraSOUTHWidget extends Gui {
   
   public transient Minecraft minecraft = Minecraft.getMinecraft();
   public transient float playerRelativeBlockHardness;
   public transient int count;
   public transient float factor;
   public transient ArrayList<Entity> entries = new ArrayList<>();
   
   public transient float targetPitch;
   public transient float factor2;
   public transient float targetYaw;
   

   public int resolveIndex(Container container) {
      int value = 0;

      for (int idx = container.inventorySlots.size() == 90 ? 54 : 27; value < idx; value++) {
         if (container.getInventory().get(value) != null) {
            return value;
         }
      }

      return -1;
   }

   public EnumFacing resolveEnumFacing(float amountF, float amountF2, float amountF3) {
      return EnumFacing.getFacingFromVector(amountF, amountF2, amountF3);
   }

   public void sendDistance(double posX, double posY, double posZ) {
      
      
      this.minecraft
         .thePlayer
         .sendQueue
         .addToSendQueue(
            new C07PacketPlayerDigging(
               Action.START_DESTROY_BLOCK, this.resolveBlockPos(posX, posY, posZ), this.resolveEnumFacing((int)posX, (int)posY, (int)posZ)
            )
         );
      this.minecraft
         .thePlayer
         .sendQueue
         .addToSendQueue(
            new C07PacketPlayerDigging(
               Action.STOP_DESTROY_BLOCK, this.resolveBlockPos(posX, posY, posZ), this.resolveEnumFacing((int)posX, (int)posY, (int)posZ)
            )
         );
   }

   public void updateState() {
      this.entries.clear();
   }

   public boolean canAcceptEntity(Entity entity2, float amountF) {
      double deltaX = entity2.posX - this.minecraft.thePlayer.posX;
      double deltaY = entity2.posY - this.minecraft.thePlayer.posY;
      double deltaZ = entity2.posZ - this.minecraft.thePlayer.posZ;
      double deltaY2 = this.minecraft.thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight() - (entity2.posY + entity2.getEyeHeight());
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF2 = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF3 = (float)(Math.atan2(deltaY2, amountD) * (180.0) / (3.141592653589793));
      amountF2 = MathHelper.wrapAngleTo180_float(amountF2);
      amountF3 = MathHelper.wrapAngleTo180_float(amountF3);
      amountF2 -= MathHelper.wrapAngleTo180_float(this.minecraft.thePlayer.rotationYaw);
      amountF3 -= MathHelper.wrapAngleTo180_float(this.minecraft.thePlayer.rotationPitch);
      boolean condition = amountF2 < amountF && amountF3 < amountF && amountF2 > -amountF && amountF3 > -amountF;
      if (amountF2 > 0.0F) {
         amountF2 = MathHelper.clamp_float(amountF2, 0.0F, amountF);
      } else if (amountF2 < 0.0F) {
         amountF2 = MathHelper.clamp_float(amountF2, -amountF, 0.0F);
      }

      if (amountF3 > 0.0F) {
         amountF3 = MathHelper.clamp_float(amountF3, 0.0F, amountF);
      } else if (amountF3 < 0.0F) {
         amountF3 = MathHelper.clamp_float(amountF3, -amountF, 0.0F);
      }

      this.minecraft.thePlayer.rotationYaw += amountF2;
      this.minecraft.thePlayer.rotationPitch += amountF3;
      return condition;
   }

   public float resolveAngle(double posX, double posY, double posZ) {
      float deltaX = (float)(this.minecraft.thePlayer.posX - posX);
      float deltaY = (float)(this.minecraft.thePlayer.posY - posY);
      float deltaZ = (float)(this.minecraft.thePlayer.posZ - posZ);
      return MathHelper.sqrt_float(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ);
   }

   public boolean canAcceptEntityLivingBase(EntityLivingBase living) {
      
      
      
      String unformattedText = KillAura.mc.thePlayer.getDisplayName().getUnformattedText();
      String replace = unformattedText.replace(KillAura.mc.thePlayer.getName(), "");
      String unformattedText2 = living.getDisplayName().getUnformattedText();
      String replace2 = unformattedText2.replace(living.getName(), "");
      return living.isEntityAlive()
         && !GuiZeroGuiZero.canAcceptString(living.getName())
         && (!Team.activeState || replace == "" || !replace.equalsIgnoreCase(replace2));
   }

   public TileEntityChest resolveTileEntityChest(double amountD) {
      TileEntityChest tileEntityChest = null;
      double amountD2 = amountD;

      for (Object target : this.minecraft.theWorld.loadedEntityList) {
         TileEntityChest tileEntityChest2 = (TileEntityChest)target;
         if (this.resolveAngle3(tileEntityChest2) <= 6.0F) {
            double amountD3 = this.resolveAngle3(tileEntityChest2);
            if (!(amountD3 > amountD2)) {
               amountD2 = amountD3;
               tileEntityChest = tileEntityChest2;
            }
         }
      }

      return tileEntityChest;
   }

   public EntityLivingBase resolveEntityLivingBase(
      float amountF, double amountD, float amountF2, boolean enabled, int srcX, int srcY, int srcZ, int destX, int destY, int destZ
   ) {
      
      
      float amountF3 = amountF;
      EntityLivingBase living2 = null;

      for (Object target : this.minecraft.theWorld.loadedEntityList) {
         Entity entity3 = (Entity)target;
         if (entity3 instanceof EntityLivingBase) {
            EntityLivingBase living3 = (EntityLivingBase)entity3;
            if (this.canAcceptEntity3(entity3, amountD, amountF2, enabled, srcX, srcY, srcZ, destX, destY, destZ)) {
               Float[] floatValArr = this.resolveFloatArray(living3);
               float amountF4 = this.transformAngle(this.minecraft.thePlayer.rotationYawHead, floatValArr[0]);
               float amountF5 = this.transformAngle(this.minecraft.thePlayer.rotationPitch, floatValArr[1]);
               if (!(amountF4 > amountF) && !(amountF5 > amountF)) {
                  float amountF6 = (amountF4 + amountF5) / 2.0F;
                  if (!(amountF6 > amountF3)) {
                     amountF3 = amountF6;
                     living2 = living3;
                  }
               }
            }
         }
      }

      return living2;
   }

   public void resetState() {
      this.minecraft.gameSettings.keyBindForward.pressed = false;
      this.minecraft.gameSettings.keyBindLeft.pressed = false;
      this.minecraft.gameSettings.keyBindRight.pressed = false;
      this.minecraft.gameSettings.keyBindBack.pressed = false;
   }

   public boolean isActive() {
      
      
      return !this.minecraft.thePlayer.isInWater() && this.minecraft.thePlayer.onGround;
   }

   public Entity resolveEntity(double amountD, float amountF, boolean enabled, int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      
      
      Entity entity4 = null;
      double amountD2 = amountD;

      for (Object target : this.minecraft.theWorld.loadedEntityList) {
         String unformattedText = this.minecraft.thePlayer.getDisplayName().getUnformattedText();
         String replace = unformattedText.replace(this.minecraft.thePlayer.getName(), "");
         String unformattedText2 = ((Entity)target).getDisplayName().getUnformattedText();
         String replace2 = unformattedText2.replace(((Entity)target).getName(), "");
         boolean condition = !AntiBot.entries.contains((Entity)target)
            && (!Team.activeState || replace == "" || !replace.equalsIgnoreCase(replace2))
            && (
               destX == 1
                     && target instanceof EntityMob
                     && !((Entity)target).isInvisible()
                     && !(target instanceof EntityAnimal)
                     && !(target instanceof EntityPlayer)
                  || destZ == 1 && KillAura.canAcceptObject(target) && !((Entity)target).isInvisible()
                  || destY == 1
                     && target instanceof EntityAnimal
                     && !((Entity)target).isInvisible()
                     && !(target instanceof EntityMob)
                     && !(target instanceof EntityPlayer)
                  || srcZ == 1
                     && target instanceof EntityPlayer
                     && !((Entity)target).isInvisible()
                     && !(target instanceof EntityAnimal)
                     && !(target instanceof EntityMob)
                     && !GuiZeroGuiZero.canAcceptString(((Entity)target).getName())
                  || srcY == 1 && ((Entity)target).isInvisible() && !GuiZeroGuiZero.canAcceptString(((Entity)target).getName())
            );
         if (condition) {
            Entity entity5 = (Entity)target;
            if (this.canAcceptEntity3(entity5, amountD, amountF, enabled, srcX, srcY, srcZ, destX, destY, destZ)) {
               double distance = this.minecraft.thePlayer.getDistanceToEntity(entity5);
               if (!(distance > amountD2)) {
                  amountD2 = distance;
                  entity4 = entity5;
               }
            }
         }
      }

      return entity4;
   }

   public boolean canAcceptTileEntity(TileEntity tileEntity, EntityPlayerSP player2, int value) {
      return (
            Math.abs(this.resolveFloatArray2(tileEntity)[0] - player2.rotationYaw) % 360.0F > 180.0F
               ? 360.0F - Math.abs(this.resolveFloatArray2(tileEntity)[0] - player2.rotationYaw) % 360.0F
               : Math.abs(this.resolveFloatArray2(tileEntity)[0] - player2.rotationYaw) % 360.0F
         )
         <= value;
   }

   public boolean canAcceptContainer(Container container2) {
      int value = 0;

      for (int idx = container2.inventorySlots.size() == 90 ? 54 : 27; value < idx; value++) {
         if (container2.getSlot(value).getHasStack()) {
            return false;
         }
      }

      return true;
   }

   private Float[] resolveFloatArray(Entity entity6) {
      double deltaX = entity6.posX - this.minecraft.thePlayer.posX;
      double deltaZ = entity6.posZ - this.minecraft.thePlayer.posZ;
      double amountD = entity6.posY
         + entity6.getEyeHeight()
         - this.minecraft.thePlayer.posY
         + this.minecraft.thePlayer.getEyeHeight();
      double amountD2 = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float angleDeg = (float)Math.toDegrees(-Math.atan(deltaX / deltaZ));
      float amountF = (float)(-Math.toDegrees(Math.atan(amountD / amountD2)));
      if (deltaZ < 0.0 && deltaX < 0.0) {
         angleDeg = (float)(90.0 + Math.toDegrees(Math.atan(deltaZ / deltaX)));
      } else if (deltaZ < 0.0 && deltaX > 0.0) {
         angleDeg = (float)((-90.0) + Math.toDegrees(Math.atan(deltaZ / deltaX)));
      }

      return new Float[]{angleDeg, amountF};
   }

   public boolean canAcceptIndex(int posX, int posY, int posZ, double amountD) {
      
      
      
      Block block2 = this.resolveBlock((double)posX, (double)posY, (double)posZ);
      boolean enabled = !(block2 instanceof BlockLiquid);
      boolean enabled2 = this.canAcceptIndex2(posX, posY, posZ);
      return enabled && enabled2;
   }

   public void sendIndex(int posX, int posY, int posZ) {
      
      
      
      this.minecraft
         .thePlayer
         .sendQueue
         .addToSendQueue(
            new C08PacketPlayerBlockPlacement(
               this.resolveBlockPos(posX, posY, posZ),
               this.resolveEnumFacing(posX, posY, posZ).getIndex(),
               this.minecraft.thePlayer.getHeldItem(),
               0.0F,
               0.0F,
               0.0F
            )
         );
   }

   public float resolveAngle2(Entity entity7) {
      double deltaX = entity7.posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = entity7.posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double deltaY = entity7.posY - (2.2) + entity7.getEyeHeight() - Minecraft.getMinecraft().thePlayer.posY;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      double amountD2 = -Math.toDegrees(Math.atan(deltaY / amountD));
      return -MathHelper.wrapAngleTo180_float(Minecraft.getMinecraft().thePlayer.rotationPitch - (float)amountD2) - 2.5F;
   }

   public boolean isActive2() {
      
      
      
      return this.minecraft.thePlayer.isBurning()
            && !this.minecraft.thePlayer.isUsingItem()
            && !this.minecraft.thePlayer.isPotionActive(Potion.fireResistance)
            && !this.minecraft.thePlayer.isImmuneToFire()
            && this.minecraft.thePlayer.onGround
            && !this.minecraft.thePlayer.isInWater()
            && !this.minecraft.thePlayer.isInsideOfMaterial(Material.lava)
            && !this.minecraft.thePlayer.isInsideOfMaterial(Material.fire)
         || this.minecraft.thePlayer.isPotionActive(Potion.digSlowdown)
         || this.minecraft.thePlayer.isPotionActive(Potion.poison)
         || this.minecraft.thePlayer.isPotionActive(Potion.weakness)
         || this.minecraft.thePlayer.isPotionActive(Potion.moveSlowdown);
   }

   public void resetState2() {
      this.targetPitch = this.minecraft.thePlayer.rotationPitch;
      this.targetYaw = this.minecraft.thePlayer.rotationYaw;
   }

   public BlockPos resolveBlockPos(double posX, double posY, double posZ) {
      return new BlockPos(posX, posY, posZ);
   }

   public void resetState3() {
      this.minecraft.gameSettings.keyBindLeft.pressed = true;
   }

   public void resetState4() {
      this.minecraft.thePlayer.rotationPitch = this.targetPitch;
      this.minecraft.thePlayer.rotationYaw = this.targetYaw;
   }

   public boolean canAcceptEntity2(Entity entity8) {
      return this.minecraft.objectMouseOver.entityHit == entity8;
   }

   public void resetState5() {
      this.minecraft.gameSettings.keyBindRight.pressed = true;
   }

   public MovingObjectPosition resolveMovingObjectPosition(int posX, int posY, int posZ) {
      
      
      Vec3 vec = new Vec3(
         this.minecraft.thePlayer.posX,
         this.minecraft.thePlayer.posY + this.minecraft.thePlayer.getEyeHeight(),
         this.minecraft.thePlayer.posZ
      );
      Vec3 vec2 = new Vec3(posX + 0.5F, posY + 0.5F, posZ + 0.5F);
      return this.minecraft.theWorld.rayTraceBlocks(vec, vec2);
   }

   public boolean canAcceptIndex2(int posX, int posY, int posZ) {
      
      
      MovingObjectPosition movingObjectPosition = this.resolveMovingObjectPosition(posX, posY, posZ);
      return movingObjectPosition == null || movingObjectPosition.getBlockPos() != this.resolveBlockPos(posX, posY, posZ) || movingObjectPosition.typeOfHit != null;
   }

   public String resolveString(EntityLivingBase living4) {
      
      EnumFacing enumFacing = EnumFacing.getHorizontal(MathHelper.floor_double(living4.rotationYaw * 4.0F / 360.0F + (0.5)) & 3);
      int horizontalIndex = enumFacing.getHorizontalIndex();
      if (this.minecraft.thePlayer.moveForward < 0.0F) {
         horizontalIndex = enumFacing.getOpposite().getHorizontalIndex();
      }

      if (horizontalIndex == 0) {
         return "SOUTH";
      } else if (horizontalIndex == 1) {
         return "WEST";
      } else if (horizontalIndex == 2) {
         return "NORTH";
      } else {
         return horizontalIndex == 3 ? "EAST" : null;
      }
   }

   public void sendEntity(Entity entity9) {
      
      
      this.minecraft
         .thePlayer
         .sendQueue
         .addToSendQueue(new C02PacketUseEntity(entity9, net.minecraft.network.play.client.C02PacketUseEntity.Action.ATTACK));
   }

   public boolean canAcceptEntity3(Entity entity10, double amountD, float amountF, boolean enabled, int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      boolean condition = entity10 != this.minecraft.thePlayer;
      boolean condition2 = entity10 != null;
      boolean condition3 = this.minecraft.thePlayer.getDistanceToEntity(entity10) <= amountD;
      boolean enabled2 = this.canAcceptEntity5(entity10, this.minecraft.thePlayer, amountF);
      boolean enabled3 = this.minecraft.thePlayer.canEntityBeSeen(entity10);
      boolean condition4 = entity10.ticksExisted >= srcX;
      boolean condition5 = entity10.getName() != this.minecraft.thePlayer.getName();
      return enabled ? condition5 && enabled3 && condition4 && enabled2 && condition && condition2 && condition3 : condition5 && condition4 && enabled2 && condition && condition2 && condition3;
   }

   public void sendEntityLivingBase(EntityLivingBase living5) {
      
      
      
      float modifierForCreature = EnchantmentHelper.getModifierForCreature(this.minecraft.thePlayer.getHeldItem(), living5.getCreatureAttribute());
      this.minecraft.thePlayer.swingItem();
      this.minecraft
         .thePlayer
         .sendQueue
         .addToSendQueue(new C02PacketUseEntity(living5, net.minecraft.network.play.client.C02PacketUseEntity.Action.ATTACK));
   }

   public boolean canAcceptDistance(double posX, double posY, double posZ, float amountF) {
      double amountD = this.resolveAngle(posX, posY, posZ);
      return amountD < amountF && amountD > -amountF;
   }

   public void handleDistance(double posX, double posY, double posZ) {
      double deltaX = posX - this.minecraft.thePlayer.posX;
      double deltaZ = posZ - this.minecraft.thePlayer.posZ;
      double deltaY = posY - (this.minecraft.thePlayer.posY + this.minecraft.thePlayer.getEyeHeight());
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(-(Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793)));
      EntityPlayerSP player3 = this.minecraft.thePlayer;
      player3.rotationPitch = player3.rotationPitch + MathHelper.wrapAngleTo180_float(amountF2 - this.minecraft.thePlayer.rotationPitch);
      EntityPlayerSP player4 = this.minecraft.thePlayer;
      player4.rotationYaw = player4.rotationYaw + MathHelper.wrapAngleTo180_float(amountF - this.minecraft.thePlayer.rotationYaw);
   }

   public boolean isActive3() {
      
      
      return this.minecraft.thePlayer.getHealth() <= 20.0F;
   }

   public Block resolveBlock(double posX, double posY, double posZ) {
      
      
      
      posX = MathHelper.floor_double(posX);
      posY = MathHelper.floor_double(posY);
      posZ = MathHelper.floor_double(posZ);
      return this.minecraft
         .theWorld
         .getChunkFromBlockCoords(new BlockPos(posX, posY, posZ))
         .getBlock(new BlockPos(posX, posY, posZ));
   }

   

   public boolean canAcceptTileEntity2(TileEntity tileEntity2, Entity entity11, float amountF) {
      return (
            Math.abs(this.resolveFloatArray2(tileEntity2)[0] - entity11.rotationYaw) % 360.0F > 180.0F
               ? 360.0F - Math.abs(this.resolveFloatArray2(tileEntity2)[0] - entity11.rotationYaw) % 360.0F
               : Math.abs(this.resolveFloatArray2(tileEntity2)[0] - entity11.rotationYaw) % 360.0F
         )
         <= amountF;
   }

   public void sendPacketUpdate() {
      
      
      double[] doubleValArr = new double[]{0.2, 0.26};

      for (int idx = 0; idx < 60; idx++) {
         for (int idx2 = 0; idx2 < doubleValArr.length; idx2++) {
            this.minecraft
               .thePlayer
               .sendQueue
               .addToSendQueue(
                  new C04PacketPlayerPosition(
                     this.minecraft.thePlayer.posX,
                     this.minecraft.thePlayer.posY + doubleValArr[idx2],
                     this.minecraft.thePlayer.posZ,
                     false
                  )
               );
         }
      }
   }

   public float resolveAngle3(TileEntity tileEntity3) {
      float deltaX = (float)(this.minecraft.thePlayer.posX - tileEntity3.getPos().getX());
      deltaX = (float)(this.minecraft.thePlayer.posY - tileEntity3.getPos().getY());
      float deltaZ = (float)(this.minecraft.thePlayer.posZ - tileEntity3.getPos().getZ());
      return MathHelper.sqrt_float(deltaX * deltaX + deltaX * deltaX + deltaZ * deltaZ);
   }

   public int resolveIndex2(BlockPos pos) {
      
      
      Block block3 = this.minecraft.theWorld.getBlockState(pos).getBlock();
      int value = 0;
      float amountF = 0.1F;

      for (int idx = 36; idx < 45; idx++) {
         ItemStack stack = this.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack != null && block3 != null && stack.getItem().getStrVsBlock(stack, block3) > amountF) {
            value = idx - 36;
            amountF = stack.getItem().getStrVsBlock(stack, block3);
         }
      }

      return amountF > 0.1F ? value : this.minecraft.thePlayer.inventory.currentItem;
   }

   public void resetState6() {
      this.minecraft.gameSettings.keyBindForward.pressed = true;
   }

   public void resetState7() {
      this.minecraft.gameSettings.keyBindBack.pressed = true;
   }

   public void updateEntity(Entity entity12) {
      double deltaX = entity12.posX - this.minecraft.thePlayer.posX;
      double deltaZ = entity12.posZ - this.minecraft.thePlayer.posZ;
      double amountD = entity12.posY
         + entity12.getEyeHeight()
         - this.minecraft.thePlayer.posY
         + this.minecraft.thePlayer.getEyeHeight() * -2.0F
         + (1.2999999523162842);
      double amountD2 = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(-(Math.atan2(amountD, amountD2) * (180.0) / (Math.PI - 0.0)));
      EntityPlayerSP player5 = this.minecraft.thePlayer;
      player5.rotationPitch = player5.rotationPitch + MathHelper.wrapAngleTo180_float(amountF2 - this.minecraft.thePlayer.rotationPitch);
      EntityPlayerSP player6 = this.minecraft.thePlayer;
      player6.rotationYaw = player6.rotationYaw + MathHelper.wrapAngleTo180_float(amountF - this.minecraft.thePlayer.rotationYaw);
   }

   

   public boolean canAcceptEntity4(Entity entity13) {
      if (entity13 == null) {
         return false;
      }

      boolean condition = entity13 != this.minecraft.thePlayer;
      boolean condition2 = this.minecraft.thePlayer.getDistanceToEntity(entity13) <= 6.0F;
      boolean condition3 = entity13 instanceof EntityLivingBase && !entity13.isDead;
      return condition && condition2 && condition3;
   }

   public boolean canAcceptEntity5(Entity entity14, Entity entity15, float amountF) {
      return (
            Math.abs(this.resolveFloatArray(entity14)[0] - entity15.rotationYaw) % 360.0F > 180.0F
               ? 360.0F - Math.abs(this.resolveFloatArray(entity14)[0] - entity15.rotationYaw) % 360.0F
               : Math.abs(this.resolveFloatArray(entity14)[0] - entity15.rotationYaw) % 360.0F
         )
         <= amountF;
   }

   private Float[] resolveFloatArray2(TileEntity tileEntity4) {
      double deltaX = tileEntity4.getPos().getX() - this.minecraft.thePlayer.posX;
      double deltaY = tileEntity4.getPos().getY() - this.minecraft.thePlayer.posZ;
      double amountD = tileEntity4.getPos().getZ() + 1 - this.minecraft.thePlayer.posY + this.minecraft.thePlayer.getEyeHeight();
      double amountD2 = MathHelper.sqrt_double(deltaX * deltaX + deltaY * deltaY);
      float angleDeg = (float)Math.toDegrees(-Math.atan(deltaX / deltaY));
      float amountF = (float)(-Math.toDegrees(Math.atan(amountD / amountD2)));
      if (deltaY < 0.0 && deltaX < 0.0) {
         angleDeg = (float)(90.0 + Math.toDegrees(Math.atan(deltaY / deltaX)));
      } else if (deltaY < 0.0 && deltaX > 0.0) {
         angleDeg = (float)((-90.0) + Math.toDegrees(Math.atan(deltaY / deltaX)));
      }

      return new Float[]{angleDeg, amountF};
   }

   public void sendIndex2(int value, int value2, int value3, int value4) {
      
      
      
      
      
      
      this.factor++;
      this.minecraft.thePlayer.swingItem();
      if (this.playerRelativeBlockHardness == 0.0F) {
         this.minecraft
            .thePlayer
            .sendQueue
            .addToSendQueue(
               new C07PacketPlayerDigging(Action.START_DESTROY_BLOCK, this.resolveBlockPos(value, value2, value3), this.resolveEnumFacing(value, value2, value3))
            );
      }

      if (this.factor >= value4) {
         this.playerRelativeBlockHardness = this.playerRelativeBlockHardness
            + this.resolveBlock((double)value, (double)value2, (double)value3)
               .getPlayerRelativeBlockHardness(
                  this.minecraft.thePlayer, this.minecraft.theWorld, new BlockPos(value, value2, value3)
               );
         this.minecraft
            .theWorld
            .sendBlockBreakProgress(this.minecraft.thePlayer.getEntityId(), new BlockPos(value, value2, value3), (int)(this.playerRelativeBlockHardness * 10.0F) - 1);
         if (this.playerRelativeBlockHardness >= (this.minecraft.playerController.isInCreativeMode() ? 0.0F : 1.0F)) {
            this.minecraft
               .thePlayer
               .sendQueue
               .addToSendQueue(
                  new C07PacketPlayerDigging(Action.STOP_DESTROY_BLOCK, this.resolveBlockPos(value, value2, value3), this.resolveEnumFacing(value, value2, value3))
               );
            this.minecraft
               .playerController
               .clickBlock(this.resolveBlockPos(value, value2, value3), this.resolveEnumFacing(value, value2, value3));
            this.playerRelativeBlockHardness = 0.0F;
            this.factor = 0.0F;
         }
      }
   }

   public float transformAngle(float amountF, float amountF2) {
      return Math.abs(((amountF - amountF2 + 180.0F) % 360.0F + 360.0F) % 360.0F - 180.0F);
   }

   public float resolveAngle4(double srcX, double srcY, double srcZ, double destX, double destY, double destZ) {
      float amountF = (float)(srcX - destX);
      float amountF2 = (float)(srcY - destY);
      float amountF3 = (float)(srcZ - destZ);
      return MathHelper.sqrt_float(amountF * amountF + amountF2 * amountF2 + amountF3 * amountF3);
   }

   public float resolveAngle5(Entity entity16) {
      double deltaX = entity16.posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = entity16.posZ - Minecraft.getMinecraft().thePlayer.posZ;
      double amountD = 0.0;
      if (deltaZ < 0.0 && deltaX < 0.0) {
         amountD = 90.0 + Math.toDegrees(Math.atan(deltaZ / deltaX));
      } else if (deltaZ < 0.0 && deltaX > 0.0) {
         amountD = (-90.0) + Math.toDegrees(Math.atan(deltaZ / deltaX));
      } else {
         amountD = Math.toDegrees(-Math.atan(deltaX / deltaZ));
      }

      return MathHelper.wrapAngleTo180_float(-(Minecraft.getMinecraft().thePlayer.rotationYaw - (float)amountD));
   }

   
}
