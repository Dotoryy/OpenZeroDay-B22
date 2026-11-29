package intent.zeroday.module.impl.render;

import intent.zeroday.event.impl.EventRenderWorld;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.ESPEnumFacingUtil;
import intent.zeroday.util.module.KillAuraChestESP;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public final class Skeletons extends Module {
   public static boolean activeState = false;
   static Map<EntityPlayer, float[][]> lookupMap = new HashMap<>();
   public transient NumberSetting thicknessSetting;
   public transient ModeSetting blackSetting;

   public static final Vec3 resolveVec3(EntityPlayer player2) {
      float partialTicks = Minecraft.getMinecraft().timer.renderPartialTicks;
      return new Vec3(
         player2.lastTickPosX + (player2.posX - player2.lastTickPosX) * partialTicks,
         player2.lastTickPosY + (player2.posY - player2.lastTickPosY) * partialTicks,
         player2.lastTickPosZ + (player2.posZ - player2.lastTickPosZ) * partialTicks
      );
   }

   public void onRenderWorld(EventRenderWorld eventRenderWorld) {
      
      
      this.setDisplayName(this.name + " \u00a77" + this.blackSetting.getMode());
      renderFlag(true);
      GL11.glDisable(2848);
      GlStateManager.disableLighting();
      KillAuraChestESP.renderOverlay3();
      lookupMap.keySet().removeIf(Skeletons::canAcceptEntityPlayer);
      boolean enabled = this.blackSetting.getMode().equals("Black");
      float value = (float)this.thicknessSetting.getValue();

      for (EntityPlayer player3 : mc.theWorld.playerEntities) {
         if (this.canAcceptEntity2((Entity)player3) && !player3.isDead) {
            this.renderEntityPlayer(player3, enabled, value);
         }
      }

      GlStateManager.enableLighting();
      renderFlag(false);
   }

   public Skeletons() {
      super("Skeletons", "Lets you see the bones you're about to be breaking with that aura.", 0, -597760, Category.RENDER);
      
      
      
      this.blackSetting = new ModeSetting("Color", this, "White", "Black");
      this.thicknessSetting = new NumberSetting("Thickness", 1.0, 1.0, 2.0, 0.5, this);
      this.updateState13();
   }

   public static final float transformAngle(float amountF, float amountF2) {
      float amountF3 = Math.abs(amountF2 - amountF) % 360.0F;
      return amountF3 > 180.0F ? 360.0F - amountF3 : amountF3;
   }

   public boolean canAcceptEntity(Entity entity2, double amountD) {
      double amountD2 = KillAura.transformAngle(mc.thePlayer.rotationYaw, ESPEnumFacingUtil.resolveAngleArray4(entity2)[0]);
      double amountD3;
      return amountD2 > 0.0 && amountD2 < amountD || -(amountD3 = amountD * (0.5)) < amountD2 && amountD2 < 0.0;
   }

   public boolean canAcceptEntity2(Entity entity3) {
      return mc.gameSettings.thirdPersonView != 0 || this.canAcceptEntity(entity3, mc.gameSettings.fovSetting);
   }

   static final boolean canAcceptEntityPlayer(EntityPlayer player4) {
      return !mc.theWorld.playerEntities.contains(player4);
   }

   public static final void renderFlag(boolean enabled) {
      
      
      if (enabled) {
         GlStateManager.enableBlend();
         GL11.glEnable(2848);
         GlStateManager.disableDepth();
         GlStateManager.disableTexture2D();
         GlStateManager.blendFunc(770, 771);
         GL11.glHint(3154, 4354);
      } else {
         GlStateManager.disableBlend();
         GlStateManager.enableTexture2D();
         GL11.glDisable(2848);
         GlStateManager.enableDepth();
      }

      GlStateManager.depthMask(!enabled);
   }

   public void renderEntityPlayer(EntityPlayer player5, boolean enabled, float amountF) {
      
      
      
      if (player5 != mc.thePlayer && !player5.isInvisible()) {
         float[][] floatValArr = lookupMap.get(player5);
         if (floatValArr != null) {
            GL11.glPushMatrix();
            GL11.glLineWidth(amountF);
            if (enabled) {
               GL11.glColor4f(0.0F, 0.0F, 0.0F, 1.0F);
            } else {
               GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            }

            Vec3 vec = resolveVec3(player5);
            GL11.glTranslated(vec.xCoord - RenderManager.renderPosX, vec.yCoord - RenderManager.renderPosY, vec.zCoord - RenderManager.renderPosZ);
            float amountF2 = player5.prevRenderYawOffset + (player5.renderYawOffset - player5.prevRenderYawOffset) * mc.timer.renderPartialTicks;
            GL11.glRotatef(-amountF2, 0.0F, 1.0F, 0.0F);
            GL11.glTranslated(0.0, 0.0, player5.isSneaking() ? (-0.235) : 0.0);
            float amountF3 = player5.isSneaking() ? 0.6F : 0.75F;
            GL11.glPushMatrix();
            GL11.glTranslated((-0.125), amountF3, 0.0);
            if (floatValArr[3][0] != 0.0F) {
               GL11.glRotatef(floatValArr[3][0] * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
            }

            if (floatValArr[3][1] != 0.0F) {
               GL11.glRotatef(floatValArr[3][1] * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
            }

            if (floatValArr[3][2] != 0.0F) {
               GL11.glRotatef(floatValArr[3][2] * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
            }

            GL11.glBegin(3);
            GL11.glVertex3d(0.0, 0.0, 0.0);
            GL11.glVertex3d(0.0, -amountF3, 0.0);
            GL11.glEnd();
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glTranslated(0.125, amountF3, 0.0);
            if (floatValArr[4][0] != 0.0F) {
               GL11.glRotatef(floatValArr[4][0] * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
            }

            if (floatValArr[4][1] != 0.0F) {
               GL11.glRotatef(floatValArr[4][1] * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
            }

            if (floatValArr[4][2] != 0.0F) {
               GL11.glRotatef(floatValArr[4][2] * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
            }

            GL11.glBegin(3);
            GL11.glVertex3d(0.0, 0.0, 0.0);
            GL11.glVertex3d(0.0, -amountF3, 0.0);
            GL11.glEnd();
            GL11.glPopMatrix();
            GL11.glTranslated(0.0, 0.0, player5.isSneaking() ? 0.25 : 0.0);
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, player5.isSneaking() ? -5 : 0, player5.isSneaking() ? -981 : 0);
            GL11.glPushMatrix();
            GL11.glTranslated((-0.375), amountF3 + (0.55), 0.0);
            if (floatValArr[1][0] != 0.0F) {
               GL11.glRotatef(floatValArr[1][0] * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
            }

            if (floatValArr[1][1] != 0.0F) {
               GL11.glRotatef(floatValArr[1][1] * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
            }

            if (floatValArr[1][2] != 0.0F) {
               GL11.glRotatef(-floatValArr[1][2] * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
            }

            GL11.glBegin(3);
            GL11.glVertex3d(0.0, 0.0, 0.0);
            GL11.glVertex3d(0.0, (-0.5), 0.0);
            GL11.glEnd();
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glTranslated(0.375, amountF3 + (0.55), 0.0);
            if (floatValArr[2][0] != 0.0F) {
               GL11.glRotatef(floatValArr[2][0] * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
            }

            if (floatValArr[2][1] != 0.0F) {
               GL11.glRotatef(floatValArr[2][1] * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
            }

            if (floatValArr[2][2] != 0.0F) {
               GL11.glRotatef(-floatValArr[2][2] * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
            }

            GL11.glBegin(3);
            GL11.glVertex3d(0.0, 0.0, 0.0);
            GL11.glVertex3d(0.0, (-0.5), 0.0);
            GL11.glEnd();
            GL11.glPopMatrix();
            GL11.glRotatef(amountF2 - player5.rotationYawHead, 0.0F, 1.0F, 0.0F);
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, amountF3 + (0.55), 0.0);
            if (floatValArr[0][0] != 0.0F) {
               GL11.glRotatef(floatValArr[0][0] * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
            }

            GL11.glBegin(3);
            GL11.glVertex3d(0.0, 0.0, 0.0);
            GL11.glVertex3d(0.0, 0.3, 0.0);
            GL11.glEnd();
            GL11.glPopMatrix();
            GL11.glPopMatrix();
            GL11.glRotatef(player5.isSneaking() ? 25.0F : 0.0F, 1.0F, 0.0F, 0.0F);
            GL11.glTranslated(0.0, player5.isSneaking() ? (-0.16175) : 0.0, player5.isSneaking() ? (-0.48025) : 0.0);
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, amountF3, 0.0);
            GL11.glBegin(3);
            GL11.glVertex3d((-0.125), 0.0, 0.0);
            GL11.glVertex3d(0.125, 0.0, 0.0);
            GL11.glEnd();
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, amountF3, 0.0);
            GL11.glBegin(3);
            GL11.glVertex3d(0.0, 0.0, 0.0);
            GL11.glVertex3d(0.0, 0.55, 0.0);
            GL11.glEnd();
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, amountF3 + (0.55), 0.0);
            GL11.glBegin(3);
            GL11.glVertex3d((-0.375), 0.0, 0.0);
            GL11.glVertex3d(0.375, 0.0, 0.0);
            GL11.glEnd();
            GL11.glPopMatrix();
            GL11.glPopMatrix();
         }
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public static final void handleEntityPlayer(EntityPlayer player6, ModelPlayer modelPlayer) {
      lookupMap.put(
         player6,
         new float[][]{
            {modelPlayer.bipedHead.rotateAngleX, modelPlayer.bipedHead.rotateAngleY, modelPlayer.bipedHead.rotateAngleZ},
            {modelPlayer.bipedRightArm.rotateAngleX, modelPlayer.bipedRightArm.rotateAngleY, modelPlayer.bipedRightArm.rotateAngleZ},
            {modelPlayer.bipedLeftArm.rotateAngleX, modelPlayer.bipedLeftArm.rotateAngleY, modelPlayer.bipedLeftArm.rotateAngleZ},
            {modelPlayer.bipedRightLeg.rotateAngleX, modelPlayer.bipedRightLeg.rotateAngleY, modelPlayer.bipedRightLeg.rotateAngleZ},
            {modelPlayer.bipedLeftLeg.rotateAngleX, modelPlayer.bipedLeftLeg.rotateAngleY, modelPlayer.bipedLeftLeg.rotateAngleZ}
         }
      );
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
