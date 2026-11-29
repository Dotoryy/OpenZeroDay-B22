package intent.zeroday.util;

import com.google.common.collect.Multimap;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;

public final class AimbotMinecraftHelper {
   private static float factor;
   private static float factor2;
   private static Minecraft minecraft = Minecraft.getMinecraft();

   public static final float[] resolveAngleArray(EntityPlayer player2, Entity entity2) {
      double deltaX = entity2.posX - player2.posX;
      double deltaY = entity2.posY + entity2.getEyeHeight() - (player2.posY + player2.getEyeHeight() + (0.5));
      double deltaZ = entity2.posZ - player2.posZ;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(-(Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793)));
      return new float[]{amountF, amountF2};
   }

   public static final int resolveIndex(Entity entity3) {
      
      
      
      int hotbarSlot = minecraft.thePlayer.inventory.currentItem;
      byte byteData = -1;
      float amountF = 1.0F;

      for (byte byteData2 = 0; byteData2 < 9; byteData2++) {
         minecraft.thePlayer.inventory.currentItem = byteData2;
         ItemStack stack = minecraft.thePlayer.getHeldItem();
         if (stack != null) {
            float amountF2 = resolveAngle4(stack);
            amountF2 += EnchantmentHelper.getModifierForCreature(stack, EnumCreatureAttribute.UNDEFINED);
            if (amountF2 > amountF) {
               amountF = amountF2;
               byteData = byteData2;
            }
         }
      }

      return byteData != -1 ? byteData : hotbarSlot;
   }

   public static final float resolveAngle(Entity entity4) {
      double deltaX = entity4.posX - minecraft.thePlayer.posX;
      double deltaZ = entity4.posZ - minecraft.thePlayer.posZ;
      double amountD;
      if (deltaZ < 0.0 && deltaX < 0.0) {
         amountD = 90.0 + Math.toDegrees(Math.atan(deltaZ / deltaX));
      } else if (deltaZ < 0.0 && deltaX > 0.0) {
         amountD = (-90.0) + Math.toDegrees(Math.atan(deltaZ / deltaX));
      } else {
         amountD = Math.toDegrees(-Math.atan(deltaX / deltaZ));
      }

      return MathHelper.wrapAngleTo180_float(-(minecraft.thePlayer.rotationYaw - (float)amountD));
   }

   public static final float[] resolveAngleArray2(int posX, int posY, int posZ, EnumFacing enumFacing) {
      
      
      EntitySnowball entitySnowball = new EntitySnowball(minecraft.theWorld);
      entitySnowball.posX = posX + (0.5);
      entitySnowball.posY = posY + (0.5);
      entitySnowball.posZ = posZ + (0.5);
      EntitySnowball entitySnowball2 = entitySnowball;
      entitySnowball2.posX = entitySnowball2.posX + enumFacing.getDirectionVec().getX() * (0.25);
      EntitySnowball entitySnowball3 = entitySnowball;
      entitySnowball3.posY = entitySnowball3.posY + enumFacing.getDirectionVec().getY() * (0.25);
      EntitySnowball entitySnowball4 = entitySnowball;
      entitySnowball4.posZ = entitySnowball4.posZ + enumFacing.getDirectionVec().getZ() * (0.25);
      return resolveAngleArray5(entitySnowball);
   }

   public static final float resolveAngle2(Entity entity5) {
      
      
      

      EntityPlayerSP player3 = minecraft.thePlayer;
      if (player3.isCollidedVertically) {
         return 0.0F;
      }

      for (float posY = (float)entity5.posY; posY > 0.0F; posY--) {
         int[] intValArr = new int[]{53, 67, 108, 109, 114, 128, 134, 135, 136, 156, 163, 164, 180};
         int[] intValArr2 = new int[]{
            6,
            27,
            28,
            30,
            31,
            32,
            37,
            38,
            39,
            40,
            50,
            51,
            55,
            59,
            63,
            65,
            66,
            68,
            69,
            70,
            72,
            75,
            76,
            77,
            83,
            92,
            93,
            94,
            104,
            105,
            106,
            115,
            119,
            131,
            132,
            143,
            147,
            148,
            149,
            150,
            157,
            171,
            175,
            176,
            177
         };
         Block block2 = MinecraftUtilHelper.resolveBlock(new BlockPos(entity5.posX, posY - 1.0F, entity5.posZ));
         boolean matchesType = block2 instanceof BlockAir;
         if (!matchesType) {
            int idFromBlock = Block.getIdFromBlock(block2);
            if (idFromBlock != 44 && Block.getIdFromBlock(block2) != 126) {
               int[] intValArr3 = intValArr;
               int length = intValArr.length;

               for (int idx = 0; idx < length; idx++) {
                  int value = intValArr3[idx];
                  if (Block.getIdFromBlock(block2) == value) {
                     return (float)(entity5.posY - posY - (1.0)) < 0.0F ? 0.0F : (float)(entity5.posY - posY - (1.0));
                  }
               }

               int[] intValArr4 = intValArr2;
               int length2 = intValArr2.length;

               for (int idx2 = 0; idx2 < length2; idx2++) {
                  int value2 = intValArr4[idx2];
                  if (Block.getIdFromBlock(block2) == value2) {
                     return (float)(entity5.posY - posY) < 0.0F ? 0.0F : (float)(entity5.posY - posY);
                  }
               }

               return (float)(entity5.posY - posY + block2.getBlockBoundsMaxY() - (1.0));
            }

            return (float)(entity5.posY - posY - (0.5)) < 0.0F ? 0.0F : (float)(entity5.posY - posY - (0.5));
         }
      }

      return 0.0F;
   }

   public static final double[] transformDistanceArray(double[] doubleValArr, double[] doubleValArr2, double amountD, double amountD2, boolean enabled, boolean enabled2) {
      
      
      
      boolean enabled3 = false;
      if (minecraft.thePlayer.isSneaking()) {
         enabled3 = true;
      }

      double amountD3 = doubleValArr[0];
      double amountD4 = doubleValArr[1];
      double amountD5 = doubleValArr[2];
      double amountD6 = doubleValArr2[0];
      double amountD7 = doubleValArr2[1];
      double amountD8 = doubleValArr2[2];
      double amountD9 = Math.abs(amountD3 - amountD4) + Math.abs(amountD4 - amountD7) + Math.abs(amountD5 - amountD8);

      for (int idx = 0; amountD9 > amountD2; idx++) {
         amountD9 = Math.abs(amountD3 - amountD6) + Math.abs(amountD4 - amountD7) + Math.abs(amountD5 - amountD8);
         if (idx > 120) {
            break;
         }

         double amountD10 = enabled && (idx & 1) == 0 ? amountD + (0.15) : amountD;
         double amountD11 = amountD3 - amountD6;
         double amountD12 = amountD4 - amountD7;
         double amountD13 = amountD5 - amountD8;
         if (amountD11 < 0.0) {
            if (Math.abs(amountD11) > amountD10) {
               amountD3 += amountD10;
            } else {
               amountD3 += Math.abs(amountD11);
            }
         }

         if (amountD11 > 0.0) {
            if (Math.abs(amountD11) > amountD10) {
               amountD3 -= amountD10;
            } else {
               amountD3 -= Math.abs(amountD11);
            }
         }

         if (amountD12 < 0.0) {
            if (Math.abs(amountD12) > amountD10) {
               amountD4 += amountD10;
            } else {
               amountD4 += Math.abs(amountD12);
            }
         }

         if (amountD12 > 0.0) {
            if (Math.abs(amountD12) > amountD10) {
               amountD4 -= amountD10;
            } else {
               amountD4 -= Math.abs(amountD12);
            }
         }

         if (amountD13 < 0.0) {
            if (Math.abs(amountD13) > amountD10) {
               amountD5 += amountD10;
            } else {
               amountD5 += Math.abs(amountD13);
            }
         }

         if (amountD13 > 0.0) {
            if (Math.abs(amountD13) > amountD10) {
               amountD5 -= amountD10;
            } else {
               amountD5 -= Math.abs(amountD13);
            }
         }

         if (enabled3) {
            minecraft.getNetHandler().addToSendQueue(new C0BPacketEntityAction(minecraft.thePlayer, Action.STOP_SNEAKING));
         }

         minecraft.getNetHandler().getNetworkManager().sendPacket(new C04PacketPlayerPosition(amountD3, amountD4, amountD5, enabled2));
      }

      if (enabled3) {
         minecraft.getNetHandler().addToSendQueue(new C0BPacketEntityAction(minecraft.thePlayer, Action.START_SNEAKING));
      }

      return new double[]{amountD3, amountD4, amountD5};
   }

   private float[] resolveAngleArray3(int posX, int posY, int posZ) {
      double amountD = posX - minecraft.thePlayer.posX + (0.5);
      double amountD2 = posZ - minecraft.thePlayer.posZ + (0.5);
      double deltaY = posY - (minecraft.thePlayer.posY + minecraft.thePlayer.getEyeHeight() - (1.0));
      double amountD3 = MathHelper.sqrt_double(amountD * amountD + amountD2 * amountD2);
      float amountF = (float)(Math.atan2(amountD2, amountD) * (180.0) / (3.141592653589793)) - 90.0F;
      return new float[]{amountF, (float)(-(Math.atan2(deltaY, amountD3) * (180.0) / (3.141592653589793)))};
   }

   public static final float[] resolveAngleArray4(double posX, double posY, double posZ) {
      double deltaX = posX - Minecraft.getMinecraft().thePlayer.posX;
      double deltaZ = posY - Minecraft.getMinecraft().thePlayer.posZ;
      double amountD = posZ - Minecraft.getMinecraft().thePlayer.posY + Minecraft.getMinecraft().thePlayer.getEyeHeight();
      double amountD2 = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      float amountF = (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (3.141592653589793)) - 90.0F;
      float amountF2 = (float)(-(Math.atan2(amountD, amountD2) * (180.0) / (Math.PI + 0.0)));
      return new float[]{amountF, amountF2};
   }

   public static final void sendPacketUpdate() {
      
      
      

      for (int idx = 0; idx < 44; idx++) {
         try {
            byte byteData;
            label25: {
               try {
                  if (idx < 9) {
                     byteData = 36;
                     break label25;
                  }
               } catch (Exception ex) {
                  throw ex;
               }

               byteData = 0;
            }

            byte byteData2 = byteData;
            Minecraft.getMinecraft()
               .thePlayer
               .sendQueue
               .addToSendQueue(new C10PacketCreativeInventoryAction(idx + byteData2, Minecraft.getMinecraft().thePlayer.inventory.mainInventory[idx]));
         } catch (Exception ex2) {
         }
      }
   }

   public static final float resolveAngle3(Entity entity6) {
      double deltaX = entity6.posX - minecraft.thePlayer.posX;
      double deltaZ = entity6.posZ - minecraft.thePlayer.posZ;
      double deltaY = entity6.posY - (1.6) + entity6.getEyeHeight() / 1.4F - minecraft.thePlayer.posY;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      double amountD2 = -Math.toDegrees(Math.atan(deltaY / amountD));
      return -MathHelper.wrapAngleTo180_float(minecraft.thePlayer.rotationPitch - (float)amountD2);
   }

   public static final EventMotionBlockPos resolveEventMotionBlockPos(Entity entity7, double amountD) {
      if (entity7 == null) {
         return null;
      }

      if (entity7.posX == entity7.lastTickPosX && entity7.posY == entity7.lastTickPosY && entity7.posZ == entity7.lastTickPosZ) {
         return new EventMotionBlockPos(entity7.posX, entity7.posY, entity7.posZ);
      }

      double amountD2 = amountD / (1000.0);
      amountD2 *= 20.0;
      return transformEventMotionBlockPos(
         new EventMotionBlockPos(entity7.lastTickPosX, entity7.lastTickPosY, entity7.lastTickPosZ),
         new EventMotionBlockPos(entity7.posX + entity7.motionX, entity7.posY + entity7.motionY, entity7.posZ + entity7.motionZ),
         amountD2
      );
   }

   private static final float resolveAngle4(ItemStack stack2) {
      
      
      Multimap multimap = stack2.getAttributeModifiers();
      if (!multimap.isEmpty()) {
         Iterator iter = multimap.entries().iterator();
         if (iter.hasNext()) {
            Entry mapEntry = (Entry)iter.next();
            AttributeModifier attributeModifier = (AttributeModifier)mapEntry.getValue();
            double amount;
            if (attributeModifier.getOperation() != 1 && attributeModifier.getOperation() != 2) {
               amount = attributeModifier.getAmount();
            } else {
               amount = attributeModifier.getAmount() * (100.0);
            }

            if (attributeModifier.getAmount() > 1.0) {
               return 1.0F + (float)amount;
            }

            return 1.0F;
         }
      }

      return 1.0F;
   }

   public static final EventMotionBlockPos transformEventMotionBlockPos(EventMotionBlockPos eventMotionBlockPos, EventMotionBlockPos eventMotionBlockPos2, double amountD) {
      double amountD2 = eventMotionBlockPos.coordVal3 + (eventMotionBlockPos2.coordVal3 - eventMotionBlockPos.coordVal3) * amountD;
      double amountD3 = eventMotionBlockPos.coordVal + (eventMotionBlockPos2.coordVal - eventMotionBlockPos.coordVal) * amountD;
      double amountD4 = eventMotionBlockPos.coordVal2 + (eventMotionBlockPos2.coordVal2 - eventMotionBlockPos.coordVal2) * amountD;
      return new EventMotionBlockPos(amountD2, amountD3, amountD4);
   }

   public static final float[] resolveAngleArray5(Entity entity8) {
      return new float[]{resolveAngle(entity8) + minecraft.thePlayer.rotationYaw, resolveAngle3(entity8) + minecraft.thePlayer.rotationPitch};
   }
}
