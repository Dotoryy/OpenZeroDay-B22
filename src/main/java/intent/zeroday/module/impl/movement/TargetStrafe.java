package intent.zeroday.module.impl.movement;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventEntityMoveFlying;
import intent.zeroday.event.impl.EventPlayerMove;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.combat.Team;
import intent.zeroday.module.impl.player.NoFall;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.MultiBooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.module.KillAuraMapEntry;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import intent.zeroday.util.module.KillAuraEntityUtil;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public final class TargetStrafe extends Module {
   public static boolean activeState;
   public transient int stageTicks;
   private transient NumberSetting rangeSetting;
   public transient NumberSetting distanceSetting;
   public transient MultiBooleanSetting animalsSetting;
   public static int value;
   public transient NumberSetting thicknessSetting;
   public static EntityLivingBase entityLivingBase;
   public static boolean activeState2 = false;
   public transient BooleanSetting spinSetting;
   public transient BooleanSetting invisiblesSetting;
   public transient BooleanSetting backgroundSetting;
   public transient BooleanSetting withSpeedSetting;
   private transient List<EntityLivingBase> automaticallyorbitattacktargetsList;
   public static Vec3 vec3;

   public void onPlayerMove(EventPlayerMove eventPlayerMove) {
      if (activeState && (!Speed.hasMotionZ || !ZeroDayClient.computeObjectFromClass(Speed.class).lowHopSetting.is("Hypixel"))) {
         this.handleEventPlayerMove(eventPlayerMove, mc.thePlayer.getBaseMoveSpeed());
         this.resetState2();
      }
   }

   private static final double resolveDistance(EntityLivingBase living) {
      return mc.thePlayer.getDistanceToEntity(living);
   }

   public void renderEntity(Entity entity2, boolean enabled) {
      
      
      
      GL11.glPushMatrix();
      GL11.glDisable(3553);
         GL11.glEnable(3042);
         GL11.glDepthMask(false);
         GL11.glBlendFunc(770, 771);
         GL11.glEnable(2848);
         double deltaX = entity2.lastTickPosX + (entity2.posX - entity2.lastTickPosX) * mc.timer.renderPartialTicks - RenderManager.renderPosX;
         double amountD = entity2.lastTickPosY + (entity2.posY - entity2.lastTickPosY) * mc.timer.renderPartialTicks - RenderManager.renderPosY + (0.20000000298023224);
         double deltaZ = entity2.lastTickPosZ + (entity2.posZ - entity2.lastTickPosZ) * mc.timer.renderPartialTicks - RenderManager.renderPosZ;
         ArrayList list = new ArrayList();
         float amountF = 0.0F;

         while (true) {
            double amountD2 = amountF;
            double amountD3 = 3.141592653589793;
            double amountD4;
            if (this.spinSetting.isActive()) {
               double amountD5 = 1.0;
               double amountD6 = amountD3;
               double amountD7 = amountD2;
               amountD2 = amountD7;
               amountD3 = amountD6;
               amountD4 = amountD5;
            } else {
               amountD4 = 2.01;
            }

            double amountD8;
            int value = (amountD8 = amountD2 - amountD3 * amountD4) == 0.0 ? 0 : (amountD8 < 0.0 ? -1 : 1);
            if (value >= 0) {
               boolean active = this.spinSetting.isActive();
               if (active) {
                  amountF = (float)this.distanceSetting.getValue();
                  float amountF2 = (float)(System.currentTimeMillis() % (int)(1000.0F * amountF)) / (1000.0F * amountF);
                  GL11.glTranslated(deltaX, amountD, deltaZ);
                  GlStateManager.rotate((Speed.activeState3 ? -1 : 1) * amountF2 * 360.0F, 0.0F, 1.0F, 0.0F);
                  GL11.glTranslated(-deltaX, -amountD, -deltaZ);
               }

               int value2 = 0;
               boolean active2 = this.backgroundSetting.isActive();
               if (active2) {
                  GL11.glLineWidth((float)(this.thicknessSetting.getValue() + (2.0)));
                  GL11.glBegin(3);
                  float amountF3 = 0.0F;
                  float amountF4 = 0.0F;
                  float amountF5 = 0.0F;
                  float amountF6;
                  float amountF7;
                  float amountF8;
                  float amountF9;
                  if (enabled) {
                     amountF6 = amountF5;
                     amountF7 = amountF4;
                     amountF8 = amountF3;
                     amountF9 = 1.0F;
                  } else {
                     amountF6 = amountF5;
                     amountF7 = amountF4;
                     amountF8 = amountF3;
                     amountF9 = 0.5F;
                  }

                  GlStateManager.color(amountF6, amountF7, amountF8, amountF9);

                  for (Vec3 vec : (java.lang.Iterable<net.minecraft.util.Vec3>) (java.lang.Iterable<?>) (list)) {
                     GL11.glVertex3d(vec.xCoord, vec.yCoord, vec.zCoord);
                     value2++;
                  }

                  GL11.glEnd();
               }

               GL11.glLineWidth((float)this.thicknessSetting.getValue());
               GL11.glBegin(3);
               int value3 = 0;
               String mode = ZeroDayClient.computeObjectFromClass(intent.zeroday.module.impl.render.Gui.class).chillSetting.getMode();
               boolean enabled2 = mode.equals("Chill");
               if (mode.equals("Rainbow")) {
                  for (Vec3 vec2 : (java.lang.Iterable<net.minecraft.util.Vec3>) (java.lang.Iterable<?>) (list)) {
                     boolean enabled3 = enabled2;
                     if (!enabled3) {
                     }

                     float amountF10 = value3;
                     int count = list.size();
                     boolean active3 = this.spinSetting.isActive();
                     int value4 = count;
                     float amountF11 = amountF10;
                     int value5 = value4;
                     float amountF12 = amountF11;
                     float amountF13;
                     int value6;
                     byte byteData;
                     if (active3) {
                        amountF13 = amountF12;
                        value6 = value5;
                        byteData = 2;
                     } else {
                        amountF13 = amountF12;
                        value6 = value5;
                        byteData = 1;
                     }

                     float amountF14 = value6 * byteData;
                     float amountF15 = amountF13;
                     Color color2 = Color.getHSBColor(amountF15 / amountF14, 1.0F, 1.0F);
                     float amountF16 = color2.getRed() / 255.0F;
                     float amountF17 = color2.getGreen() / 255.0F;
                     float blue = color2.getBlue();
                     float amountF18 = 255.0F;
                     float amountF19 = blue;
                     float amountF20 = amountF17;
                     float amountF21 = amountF16;
                     float amountF22 = amountF19 / amountF18;
                     float amountF23 = amountF20;
                     float amountF24 = amountF21;
                     float amountF25;
                     float amountF26;
                     float amountF27;
                     float amountF28;
                     if (enabled) {
                        amountF25 = amountF24;
                        amountF26 = amountF23;
                        amountF27 = amountF22;
                        amountF28 = 1.0F;
                     } else {
                        amountF25 = amountF24;
                        amountF26 = amountF23;
                        amountF27 = amountF22;
                        amountF28 = 0.5F;
                     }

                     GlStateManager.color(amountF25, amountF26, amountF27, amountF28);
                     GL11.glVertex3d(vec2.xCoord, vec2.yCoord, vec2.zCoord);
                     value3++;
                  }

                  GL11.glEnd();
                  GL11.glDepthMask(true);
                  GL11.glDisable(2848);
                  GL11.glDisable(3042);
                  GL11.glEnable(3553);
                  GL11.glLineWidth(1.0F);
                  GL11.glPopMatrix();
                  return;
               }

               for (Vec3 vec4 : (java.lang.Iterable<net.minecraft.util.Vec3>) (java.lang.Iterable<?>) (list)) {
                  boolean enabled4 = enabled2;
                  Color color3;
                  if (!enabled4) {
                     color3 = new Color(ZeroDayClient.getIndex());
                  } else {
                     float amountF29 = value3;
                     int count2 = list.size();
                     boolean active4 = this.spinSetting.isActive();
                     int value7 = count2;
                     float amountF30 = amountF29;
                     int value8 = value7;
                     float amountF31 = amountF30;
                     float amountF32;
                     int value9;
                     byte byteData2;
                     if (active4) {
                        amountF32 = amountF31;
                        value9 = value8;
                        byteData2 = 2;
                     } else {
                        amountF32 = amountF31;
                        value9 = value8;
                        byteData2 = 1;
                     }

                     float amountF33 = value9 * byteData2;
                     float amountF34 = amountF32;
                     color3 = Color.getHSBColor(amountF34 / amountF33, 0.6F, 1.0F);
                  }

                  Color color4 = color3;
                  float amountF35 = color4.getRed() / 255.0F;
                  float amountF36 = color4.getGreen() / 255.0F;
                  float blue2 = color4.getBlue();
                  float amountF37 = 255.0F;
                  float amountF38 = blue2;
                  float amountF39 = amountF36;
                  float amountF40 = amountF35;
                  float amountF41 = amountF38 / amountF37;
                  float amountF42 = amountF39;
                  float amountF43 = amountF40;
                  float amountF44;
                  float amountF45;
                  float amountF46;
                  float amountF47;
                  if (enabled) {
                     amountF44 = amountF43;
                     amountF45 = amountF42;
                     amountF46 = amountF41;
                     amountF47 = 1.0F;
                  } else {
                     amountF44 = amountF43;
                     amountF45 = amountF42;
                     amountF46 = amountF41;
                     amountF47 = 0.5F;
                  }

                  GlStateManager.color(amountF44, amountF45, amountF46, amountF47);
                  GL11.glVertex3d(vec4.xCoord, vec4.yCoord, vec4.zCoord);
                  value3++;
               }

               GL11.glEnd();
               GL11.glDepthMask(true);
               GL11.glDisable(2848);
               GL11.glDisable(3042);
               GL11.glEnable(3553);
               GL11.glLineWidth(1.0F);
               GL11.glPopMatrix();
               return;
            }

            list.add(new Vec3(this.distanceSetting.getValue() * Math.cos(amountF) + deltaX, amountD, this.distanceSetting.getValue() * Math.sin(amountF) + deltaZ));
            double amountD9 = amountF;
            amountD3 = 6.283185307179586;
            amountD4 = this.distanceSetting.getValue();
            boolean active5 = this.spinSetting.isActive();
            double amountD10 = amountD4;
            double amountD11 = amountD3;
            double amountD12 = amountD9;
            amountF = (float)(amountD12 + amountD11 / (amountD10 * (active5 ? 40 : 80)));
         }
   }

   public boolean canAcceptEntityLivingBase(EntityLivingBase living2, EntityPlayerSP player2) {
      
      
      
      
      boolean condition = living2.getUniqueID() == player2.getUniqueID();
      boolean condition2 = living2 instanceof EntityPlayer && Team.activeState && KillAuraEntityUtil.canAcceptEntity((EntityPlayer)living2);
      boolean enabled = GuiZeroGuiZero.canAcceptString(living2.getName());
      boolean condition3 = !living2.isInvisible() || this.invisiblesSetting.isActive();
      boolean condition4 = player2.getDistanceToEntity(living2) <= this.rangeSetting.getValue();
      boolean condition5 = living2 instanceof EntityPlayer && this.animalsSetting.canAcceptString3("Players")
         || (living2 instanceof EntityMob || living2 instanceof EntityGolem) && this.animalsSetting.canAcceptString3("Monsters")
         || living2 instanceof EntityAnimal && this.animalsSetting.canAcceptString3("Animals");
      boolean condition6 = living2.onGround || NoFall.resolveAngle(living2) < 4.0F;
      return !condition && !condition2 && !enabled && condition3 && condition4 && condition5 && condition6;
   }

   public boolean canAcceptVec3(Vec3 vec5) {
      
      
      Block block2 = mc.theWorld.getBlockState(new BlockPos(vec5.xCoord, vec5.yCoord - (1.100000023841858), vec5.zCoord)).getBlock();
      Block block3 = mc.theWorld.getBlockState(new BlockPos(vec5.xCoord, vec5.yCoord + (0.10000000149011612), vec5.zCoord)).getBlock();
      return block2 == Blocks.air
         || block2 == Blocks.water
         || block2 == Blocks.lava
         || block2 == Blocks.flowing_lava
         || block2 == Blocks.flowing_water
         || block3 == Blocks.water
         || block3 == Blocks.lava
         || block3 == Blocks.flowing_lava
         || block3 == Blocks.flowing_water;
   }

   public void handleEventPlayerMove(EventPlayerMove eventPlayerMove2, double amountD) {
      boolean condition = vec3 != null && entityLivingBase != null && mc.gameSettings.keyBindJump.isKeyDown();
      double amountD2 = condition
         ? (!(Math.abs(MovementInput.moveForward) > 0.0F) && !(Math.abs(MovementInput.moveStrafe) > 0.0F) ? 0 : 1)
         : MovementInput.moveForward;
      double amountD3 = condition ? 0.0 : MovementInput.moveStrafe;
      float amountF = condition ? resolveAngle(vec3.xCoord, vec3.zCoord) : mc.thePlayer.rotationYaw;
      if (amountD2 == 0.0 && amountD3 == 0.0) {
         eventPlayerMove2.setX(0.0);
         eventPlayerMove2.setZ(0.0);
      } else {
         if (amountD2 != 0.0) {
            if (amountD3 > 0.0) {
               amountF += amountD2 > 0.0 ? -45 : 45;
            } else if (amountD3 < 0.0) {
               amountF += amountD2 > 0.0 ? 45 : -45;
            }

            amountD3 = 0.0;
            if (amountD2 > 0.0) {
               amountD2 = 1.0;
            } else if (amountD2 < 0.0) {
               amountD2 = (-1.0);
            }
         }

         eventPlayerMove2.setX(amountD2 * amountD * -Math.sin(Math.toRadians(amountF)) + amountD3 * amountD * Math.cos(Math.toRadians(amountF)));
         eventPlayerMove2.setZ(amountD2 * amountD * Math.cos(Math.toRadians(amountF)) - amountD3 * amountD * -Math.sin(Math.toRadians(amountF)));
      }
   }

   @Override
   public void updateState() {
      
      
      if (this.enabled) {
         if (mc.gameSettings.keyBindJump.isKeyDown() && !mc.gameSettings.keyBindSneak.isKeyDown()) {
            entityLivingBase = this.getEntityLivingBase();
            if (entityLivingBase != null) {
               ArrayList list = new ArrayList();
               Vec3 vec6 = null;
               Vec3 vec7 = null;

               for (float amountF = 0.0F;
                  amountF < 6.283185307179586;
                  amountF = (float)(
                     amountF
                        + (6.283185307179586)
                           / (
                              this.distanceSetting.getValue()
                                 * (Speed.hasMotionZ ? 15.0F - LongJump.getIndex() / 3.0F : 20 - LongJump.getIndex() * 2)
                           )
                  )
               ) {
                  Vec3 vec8 = new Vec3(
                     this.distanceSetting.getValue() * Math.cos(amountF) + entityLivingBase.posX,
                     entityLivingBase.posY,
                     this.distanceSetting.getValue() * Math.sin(amountF) + entityLivingBase.posZ
                  );
                  list.add(vec8);
                  if (vec6 != null
                     && mc.thePlayer.getDistance(vec8.xCoord, vec8.yCoord, vec8.zCoord) < mc.thePlayer.getDistance(vec6.xCoord, vec6.yCoord, vec6.zCoord)) {
                     vec6 = vec8;
                  } else if (vec6 == null) {
                     vec6 = vec8;
                  }
               }

               if (Speed.activeState3) {
                  if (value < list.size() - 1) {
                     value++;
                  } else {
                     value = 0;
                  }
               } else if (value > 0) {
                  value--;
               } else {
                  value = list.size() - 1;
               }

               if (value >= list.size()) {
                  value = 0;
               }

               int value2 = Speed.activeState3 ? value + 1 : value - 1;
               vec7 = value2 >= 0 && value2 < list.size() ? (Vec3)list.get(value2) : null;
               if ((this.canAcceptVec3(vec6) || vec7 != null && this.canAcceptVec3(vec7)) && this.stageTicks > 4) {
                  Speed.activeState3 = !Speed.activeState3;
                  vec3 = (Vec3)list.get(list.indexOf(vec6));
                  this.stageTicks = 0;
               }

               vec3 = (Vec3)list.get(!activeState ? (value = list.indexOf(vec6)) : value);
               activeState = true;
               if (mc.thePlayer.isCollidedHorizontally && this.stageTicks > 4) {
                  Speed.activeState3 = !Speed.activeState3;
                  vec3 = (Vec3)list.get(list.indexOf(vec6));
                  this.stageTicks = 0;
               }

               this.stageTicks++;
            } else {
               activeState = false;
               value = 0;
               vec3 = null;
            }
         } else {
            entityLivingBase = null;
            activeState = false;
         }
      }
   }

   @Override
   public void onEnable() {
      activeState2 = true;
   }

   public void onEntityMoveFlying(EventEntityMoveFlying eventEntityMoveFlying) {
      if (activeState && Speed.hasMotionZ && ZeroDayClient.computeObjectFromClass(Speed.class).lowHopSetting.is("Hypixel")) {
         boolean condition = vec3 != null && entityLivingBase != null && mc.gameSettings.keyBindJump.isKeyDown();
         if (condition) {
            double amountD = !(Math.abs(MovementInput.moveForward) > 0.0F) && !(Math.abs(MovementInput.moveStrafe) > 0.0F) ? 0 : 1;
            double amountD2 = 0.0;
            float amountF = resolveAngle(vec3.xCoord, vec3.zCoord);
            eventEntityMoveFlying.setYaw(amountF);
            eventEntityMoveFlying.setStrafe((float)amountD);
            eventEntityMoveFlying.setForward((float)amountD2);
            this.resetState2();
         }
      }
   }

   public EntityLivingBase getEntityLivingBase() {
      
      
      this.automaticallyorbitattacktargetsList.clear();
      if (mc.theWorld != null) {
         for (Entity entity3 : mc.theWorld.loadedEntityList) {
            if (entity3 instanceof EntityLivingBase) {
               EntityLivingBase living3 = (EntityLivingBase)entity3;
               if (!(mc.thePlayer.getDistanceToEntity(living3) >= (Double.MAX_VALUE) + 3.75918187E8) && this.canAcceptEntityLivingBase(living3, mc.thePlayer)) {
                  this.automaticallyorbitattacktargetsList.add(living3);
               }
            }
         }
      }

      if (this.automaticallyorbitattacktargetsList.isEmpty()) {
         return null;
      }

      this.automaticallyorbitattacktargetsList.sort(Comparator.comparingDouble((java.util.function.ToDoubleFunction<net.minecraft.entity.EntityLivingBase>) TargetStrafe::resolveDistance));
      return this.automaticallyorbitattacktargetsList.get(0);
   }

   public TargetStrafe() {
      super("TargetStrafe", "Automatically orbit attack targets.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.automaticallyorbitattacktargetsList = new ArrayList<>();
      this.animalsSetting = new MultiBooleanSetting(
         "Entities", this, new KillAuraMapEntry<>("Players", true), new KillAuraMapEntry<>("Monsters", false), new KillAuraMapEntry<>("Animals", false)
      );
      this.invisiblesSetting = new BooleanSetting("Invisibles", false, this);
      this.withSpeedSetting = new BooleanSetting("With Speed", true, this);
      this.rangeSetting = new NumberSetting("Range", 5.199999809265137, 1.0, 7.0, 0.10000000149011612, this);
      this.distanceSetting = new NumberSetting("Distance", 3.0, 0.10000000149011612, 5.0, 0.10000000149011612, this);
      this.thicknessSetting = new NumberSetting("Thickness", 3.0, 1.0, 6.0, 1.0, this);
      this.backgroundSetting = new BooleanSetting("Background", true, this);
      this.spinSetting = new BooleanSetting("Spin", true, this);
      this.updateState13();
   }

   public static final float resolveAngle(double amountD, double amountD2) {
      return (float)(Math.atan2(amountD2 - mc.thePlayer.posZ, amountD - mc.thePlayer.posX) * (180.0) / (3.141592653589793)) - 90.0F;
   }

   private static final double resolveDistance2(Entity entity4) {
      return mc.thePlayer.getDistanceToEntity(entity4);
   }

   @Override
   public void renderOverlay() {
      
      
      if (this.enabled) {
         if (mc.theWorld != null && mc.thePlayer != null) {
            if (entityLivingBase != null) {
               this.renderEntity(entityLivingBase, true);
            } else {
               ArrayList list = new ArrayList<>(mc.theWorld.getLoadedEntityList());
               list.sort(Comparator.comparingDouble((java.util.function.ToDoubleFunction<net.minecraft.entity.Entity>) TargetStrafe::resolveDistance2));

               for (Entity entity5 : (java.lang.Iterable<net.minecraft.entity.Entity>) (java.lang.Iterable<?>) (list)) {
                  if (entity5 instanceof EntityLivingBase) {
                     EntityLivingBase living4 = (EntityLivingBase)entity5;
                     if (!living4.isDead && living4 != mc.thePlayer && this.canAcceptEntityLivingBase(living4, mc.thePlayer)) {
                        this.renderEntity(entity5, entityLivingBase != null && entity5 == entityLivingBase);
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      activeState2 = false;
   }
}
