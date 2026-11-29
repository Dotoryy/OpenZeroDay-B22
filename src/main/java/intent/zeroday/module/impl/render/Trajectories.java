package intent.zeroday.module.impl.render;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.ui.component.GuiBackCreatingUtil;
import intent.zeroday.util.module.KillAuraChestESP;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSnowball;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.opengl.GL11;

public final class Trajectories extends Module {
   public transient int index;
   public static boolean activeState = false;
   public transient float factor;
   public transient float factor2;
   public transient float factor3;
   public transient float factor4;

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void renderOverlay() {
      
      
      
      
      
      if (this.isEnabled()) {
         if (mc.thePlayer.getHeldItem() != null) {
            if (mc.thePlayer.getHeldItem().getItem() instanceof ItemBow
               || mc.thePlayer.getHeldItem().getItem() instanceof ItemSnowball
               || mc.thePlayer.getHeldItem().getItem() instanceof ItemFishingRod
               || mc.thePlayer.getHeldItem().getItem() instanceof ItemEnderPearl
               || mc.thePlayer.getHeldItem().getItem() instanceof ItemEgg
               || mc.thePlayer.getHeldItem().getItem() instanceof ItemPotion && ItemPotion.isSplash(mc.thePlayer.getHeldItem().getItemDamage())) {
               boolean matchesType = mc.thePlayer.getHeldItem().getItem() instanceof ItemBow;
               boolean matchesType2 = mc.thePlayer.getHeldItem().getItem() instanceof ItemPotion;
               boolean matchesType3 = mc.thePlayer.getHeldItem().getItem() instanceof ItemFishingRod;
               float yaw = mc.thePlayer.rotationYaw;
               float pitch = mc.thePlayer.rotationPitch;
               double amountD = RenderManager.renderPosX - MathHelper.wrapAngleTo180Double2(Math.toRadians(yaw)) * (0.1599999964237213);
               double amountD2 = RenderManager.renderPosY + mc.thePlayer.getEyeHeight() - (0.1000000014901161);
               double amountD3 = RenderManager.renderPosZ - MathHelper.wrapAngleTo180Double4(Math.toRadians(yaw)) * (0.1599999964237213);
               double amountD4 = -MathHelper.wrapAngleTo180Double4(Math.toRadians(yaw)) * MathHelper.wrapAngleTo180Double2(Math.toRadians(pitch));
               double amountD5;
               double amountD6;
               if (matchesType) {
                  amountD5 = amountD4;
                  amountD6 = 1.0;
               } else {
                  amountD5 = amountD4;
                  amountD6 = 0.4;
               }

               double amountD7 = amountD5 * amountD6;
               float amountF = pitch;
               float amountF2;
               byte byteData;
               if (matchesType2) {
                  amountF2 = amountF;
                  byteData = 20;
               } else {
                  amountF2 = amountF;
                  byteData = 0;
               }

               double amountD8 = -MathHelper.wrapAngleTo180Double4(Math.toRadians(amountF2 - byteData));
               if (matchesType) {
                  amountD5 = amountD8;
                  amountD6 = 1.0;
               } else {
                  amountD5 = amountD8;
                  amountD6 = 0.4;
               }

               double amountD9 = amountD5 * amountD6;
               double amountD10 = MathHelper.wrapAngleTo180Double2(Math.toRadians(yaw)) * MathHelper.wrapAngleTo180Double2(Math.toRadians(pitch));
               if (matchesType) {
                  amountD5 = amountD10;
                  amountD6 = 1.0;
               } else {
                  amountD5 = amountD10;
                  amountD6 = 0.4;
               }

               double amountD11 = amountD5 * amountD6;
               int value = 72000 - mc.thePlayer.getItemInUseCount();
               float amountF3 = value / 20.0F;
               amountF3 = (amountF3 * amountF3 + amountF3 * 2.0F) / 3.0F;
               if (!(amountF3 < 0.1)) {
                  if (amountF3 > 1.0F) {
                     amountF3 = 1.0F;
                  }

                  float amountF4 = MathHelper.sqrt_double(amountD7 * amountD7 + amountD9 * amountD9 + amountD11 * amountD11);
                  amountD7 /= amountF4;
                  amountD9 /= amountF4;
                  amountD11 /= amountF4;
                  double amountD12 = amountD7;
                  float amountF5;
                  if (matchesType) {
                     amountD5 = amountD12;
                     amountF5 = amountF3 * 2.0F;
                  } else {
                     amountD5 = amountD12;
                     amountF5 = 1.0F;
                  }

                  double amountD13 = amountF5;
                  double amountD14 = amountD5;
                  double amountD15;
                  if (matchesType2) {
                     amountD5 = amountD14;
                     amountD6 = amountD13;
                     amountD15 = 0.5;
                  } else {
                     amountD5 = amountD14;
                     amountD6 = amountD13;
                     amountD15 = 1.5;
                  }

                  amountD7 = amountD5 * (amountD6 * amountD15);
                  double amountD16 = amountD9;
                  float amountF6;
                  if (matchesType) {
                     amountD5 = amountD16;
                     amountF6 = amountF3 * 2.0F;
                  } else {
                     amountD5 = amountD16;
                     amountF6 = 1.0F;
                  }

                  double amountD17 = amountF6;
                  double amountD18 = amountD5;
                  if (matchesType2) {
                     amountD5 = amountD18;
                     amountD6 = amountD17;
                     amountD15 = 0.5;
                  } else {
                     amountD5 = amountD18;
                     amountD6 = amountD17;
                     amountD15 = 1.5;
                  }

                  amountD9 = amountD5 * (amountD6 * amountD15);
                  double amountD19 = amountD11;
                  float amountF7;
                  if (matchesType) {
                     amountD5 = amountD19;
                     amountF7 = amountF3 * 2.0F;
                  } else {
                     amountD5 = amountD19;
                     amountF7 = 1.0F;
                  }

                  double amountD20 = amountF7;
                  double amountD21 = amountD5;
                  if (matchesType2) {
                     amountD5 = amountD21;
                     amountD6 = amountD20;
                     amountD15 = 0.5;
                  } else {
                     amountD5 = amountD21;
                     amountD6 = amountD20;
                     amountD15 = 1.5;
                  }

                  amountD11 = amountD5 * (amountD6 * amountD15);
                  OpenGlHelper.setActiveTexture(OpenGlHelper.lightmapTexUnit);
                  OpenGlHelper.setActiveTexture(OpenGlHelper.defaultTexUnit);
                  OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 200.0F, 0.0F);
                  GL11.glDisable(2896);
                  GL11.glEnable(2848);
                  GL11.glDisable(2929);
                  GL11.glPushMatrix();
                  GL11.glColor4f(0.0F, 0.0F, 0.0F, 1.0F);
                  GL11.glDisable(3553);
                  GL11.glDepthMask(false);
                  GL11.glBlendFunc(770, 771);
                  GL11.glEnable(3042);
                  GL11.glLineWidth(2.0F);
                  GL11.glBegin(3);
                  boolean enabled = false;
                  MovingObjectPosition movingObjectPosition = null;

                  while (!enabled && amountD2 > 0.0) {
                     Vec3 vec = new Vec3(amountD, amountD2, amountD3);
                     Vec3 vec2 = new Vec3(amountD + amountD7, amountD2 + amountD9, amountD3 + amountD11);
                     MovingObjectPosition movingObjectPosition2 = mc.theWorld.rayTraceBlocks(vec, vec2, true, true, false);
                     if (matchesType3 && mc.theWorld.getBlockState(new BlockPos(vec2)).getBlock() == Blocks.water) {
                        movingObjectPosition = movingObjectPosition2;
                        enabled = true;
                     }

                     if (movingObjectPosition2 != null) {
                        if (movingObjectPosition2.typeOfHit != MovingObjectType.MISS) {
                           movingObjectPosition = movingObjectPosition2;
                           enabled = true;
                        }
                     } else {
                        Entity entity2 = this.resolveEntity(matchesType, vec, vec2);
                        if (entity2 != null) {
                           movingObjectPosition = new MovingObjectPosition(entity2);
                           enabled = true;
                        }
                     }

                     amountD += amountD7;
                     amountD2 += amountD9;
                     amountD3 += amountD11;
                     float amountF8 = matchesType3 ? 0.92F : 0.99F;
                     amountD7 *= amountF8;
                     amountD9 *= amountF8;
                     amountD11 *= amountF8;
                     double amountD22 = amountD9;
                     if (matchesType2) {
                        amountD5 = amountD22;
                        amountD6 = 0.05;
                     } else {
                        amountD5 = amountD22;
                        amountD6 = matchesType3 ? 0.04 : (matchesType ? 0.05 : 0.03);
                     }

                     amountD9 = amountD5 - amountD6;
                     GL11.glVertex3d(amountD - RenderManager.renderPosX, amountD2 - RenderManager.renderPosY, amountD3 - RenderManager.renderPosZ);
                  }

                  GL11.glEnd();
                  GL11.glPushMatrix();
                  GL11.glTranslated(amountD - RenderManager.renderPosX, amountD2 - RenderManager.renderPosY, amountD3 - RenderManager.renderPosZ);
                  if (movingObjectPosition == null ? matchesType3 : movingObjectPosition != null && movingObjectPosition.typeOfHit != MovingObjectType.ENTITY && movingObjectPosition.typeOfHit == MovingObjectType.BLOCK) {
                     Trajectories trajectories = this;
                     Trajectories trajectories2;
                     int value2;
                     if (movingObjectPosition == null) {
                        trajectories2 = trajectories;
                        value2 = 1;
                     } else {
                        trajectories2 = trajectories;
                        value2 = movingObjectPosition.sideHit.getIndex();
                     }

                     trajectories2.index = value2;
                     if (this.index == 1) {
                        GL11.glRotatef(270.0F, 1.0F, 0.0F, 0.0F);
                     } else if (this.index == 2) {
                        GL11.glRotatef(180.0F, 1.0F, 0.0F, 0.0F);
                     } else if (this.index == 3) {
                        GL11.glRotatef(360.0F, 1.0F, 0.0F, 0.0F);
                     } else if (this.index == 4) {
                        GL11.glRotatef(270.0F, 0.0F, 90.0F, 1.0F);
                     } else if (this.index == 5) {
                        GL11.glRotatef(90.0F, 0.0F, 90.0F, 1.0F);
                     }

                     float amountF9 = 1.0F;
                     float amountF10 = -0.5F;
                     float amountF11 = 0.5F;
                     float amountF12 = 0.5F;
                     float amountF13 = -0.5F;
                     float amountF14;
                     float amountF15;
                     float amountF16;
                     float amountF17;
                     float amountF18;
                     int value3;
                     if (movingObjectPosition == null) {
                        amountF14 = amountF13;
                        amountF15 = amountF12;
                        amountF16 = amountF11;
                        amountF17 = amountF10;
                        amountF18 = amountF9;
                        value3 = -1;
                     } else {
                        amountF14 = amountF13;
                        amountF15 = amountF12;
                        amountF16 = amountF11;
                        amountF17 = amountF10;
                        amountF18 = amountF9;
                        value3 = -16777216;
                     }

                     GuiBackCreatingUtil.renderAngle2(amountF14, amountF15, amountF16, amountF17, amountF18, value3, ZeroDayClient.getIndex2());
                     GL11.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
                  }

                  GL11.glPopMatrix();
                  if (movingObjectPosition != null && movingObjectPosition.typeOfHit == MovingObjectType.ENTITY) {
                     GL11.glRotatef(movingObjectPosition.entityHit.rotationYaw, 0.0F, 0.0F, 1.0F);
                     KillAuraChestESP.renderEntity3(movingObjectPosition.entityHit, 2);
                     double renderPosX = RenderManager.renderPosX;
                     double renderPosY = RenderManager.renderPosY;
                     GL11.glTranslated(renderPosX, renderPosY, RenderManager.renderPosZ);
                     GL11.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
                  }

                  GL11.glDisable(3042);
                  GL11.glDepthMask(true);
                  GL11.glEnable(3553);
                  GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
                  GL11.glEnable(2929);
                  GL11.glDisable(2848);
                  GL11.glPopMatrix();
               }
            }
         }
      }
   }

   public Trajectories() {
      super("Trajectories", "Render the path of projectiles to be thrown", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }

   private java.util.ArrayList<EntityLivingBase> getArrayList() {
      java.util.ArrayList list = new java.util.ArrayList();

      for (Entity entity3 : mc.theWorld.loadedEntityList) {
         if (entity3 != mc.thePlayer && entity3 instanceof EntityLivingBase) {
            list.add((EntityLivingBase)entity3);
         }
      }

      return list;
   }

   private Entity resolveEntity(boolean enabled, Vec3 vec3, Vec3 vec4) {
      for (EntityLivingBase living : this.getArrayList()) {
         if (living != mc.thePlayer) {
            float amountF = 0.2F;
            MovingObjectPosition movingObjectPosition3 = living.boundingBox.expand(amountF, amountF, amountF).calculateIntercept(vec3, vec4);
            if (movingObjectPosition3 != null) {
               return living;
            }
         }
      }

      return null;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
