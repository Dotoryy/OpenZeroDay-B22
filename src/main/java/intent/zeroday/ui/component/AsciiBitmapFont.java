package intent.zeroday.ui.component;

import intent.zeroday.ZeroDayClient;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.ResourceLocation;

public final class AsciiBitmapFont {
   private static FontRenderer fontRenderer;
   public transient Minecraft minecraft = Minecraft.getMinecraft();
   

   public static final GameSettings getGameSettings() {
      return getMinecraft().gameSettings;
   }

   public static final Minecraft getMinecraft() {
      return Minecraft.getMinecraft();
   }

   public static final PlayerControllerMP getPlayerControllerMP() {
      return getMinecraft().playerController;
   }

   public static final void renderAngle(float amountF) {
      getEntityPlayerSP().rotationPitch = amountF;
   }

   public static final double getDistance() {
      return getEntityPlayerSP().posX;
   }

   public static final FontRenderer getFontRenderer() {
      return fontRenderer;
   }

   public static final void renderDistance(double amountD) {
      getEntityPlayerSP().posX = amountD;
   }

   

   private AsciiBitmapFont() {
   }

   public static final double getDistance2() {
      return getEntityPlayerSP().posZ;
   }

   public static final void renderDistance2(double amountD) {
      getEntityPlayerSP().posY = amountD;
   }

   public static final WorldClient getWorldClient() {
      return getMinecraft().theWorld;
   }

   public boolean isActive() {
      return ZeroDayClient.minecraft.gameSettings.keyBindForward.isKeyDown()
         || ZeroDayClient.minecraft.gameSettings.keyBindBack.isKeyDown()
         || ZeroDayClient.minecraft.gameSettings.keyBindLeft.isKeyDown()
         || ZeroDayClient.minecraft.gameSettings.keyBindRight.isKeyDown()
         || ZeroDayClient.minecraft.gameSettings.keyBindSneak.isKeyDown();
   }

   

   public static final void renderDistance3(double amountD) {
      getEntityPlayerSP().posZ = amountD;
   }

   public static final float[] resolveAngleArray(double posX, double posY, double posZ, EnumFacing enumFacing) {
      
      
      EntitySnowball entitySnowball = new EntitySnowball(ZeroDayClient.minecraft.theWorld);
      entitySnowball.posX = posX + (0.5);
      entitySnowball.posY = posY + (0.5);
      entitySnowball.posZ = posZ + (0.5);
      entitySnowball.posX = entitySnowball.posX + enumFacing.getDirectionVec().getX() * (0.25);
      entitySnowball.posY = entitySnowball.posY + enumFacing.getDirectionVec().getY() * (0.25);
      entitySnowball.posZ = entitySnowball.posZ + enumFacing.getDirectionVec().getZ() * (0.25);
      return resolveAngleArray2(entitySnowball.posX, entitySnowball.posY, entitySnowball.posZ);
   }

   public static final float[] resolveAngleArray2(double posX, double posY, double posZ) {
      double deltaX = posX - ZeroDayClient.minecraft.thePlayer.posX;
      double deltaY = posY - ZeroDayClient.minecraft.thePlayer.posY;
      double deltaZ = posZ - ZeroDayClient.minecraft.thePlayer.posZ;
      double amountD = MathHelper.sqrt_double(deltaX * deltaX + deltaZ * deltaZ);
      return new float[]{
         (float)(Math.atan2(deltaZ, deltaX) * (180.0) / (Math.PI + 0.0)) - 90.0F,
         (float)(-Math.atan2(deltaY, amountD) * (180.0) / (3.141592653589793))
      };
   }

   public static final float getAngle() {
      return getEntityPlayerSP().rotationYaw;
   }

   public static final void sendDistanceArray(double[] doubleValArr, BlockPos pos, double amountD, double[] doubleValArr2) {
      
      
      
      double amountD2 = doubleValArr[0];
      double amountD3 = doubleValArr[1];
      double amountD4 = doubleValArr[2];
      double amountD5 = pos.getX() + (0.5);
      double amountD6 = pos.getY() + (1.0);
      double amountD7 = pos.getZ() + (0.5);
      double amountD8 = Math.abs(amountD2 - amountD5) + Math.abs(amountD3 - amountD6) + Math.abs(amountD4 - amountD7);

      for (int idx = 0; amountD8 > amountD; idx++) {
         amountD8 = Math.abs(amountD2 - amountD5) + Math.abs(amountD3 - amountD6) + Math.abs(amountD4 - amountD7);
         if (idx > 120) {
            break;
         }

         double amountD9 = amountD2 - amountD5;
         double amountD10 = amountD3 - amountD6;
         double amountD11 = amountD4 - amountD7;
         double amountD12 = (idx & 1) == 0 ? doubleValArr2[0] : doubleValArr2[1];
         if (amountD9 < 0.0) {
            double amountD13;
            amountD2 = Math.abs(amountD9) > amountD12 ? (amountD13 = amountD2 + amountD12) : amountD2 + Math.abs(amountD9);
         }

         if (amountD9 > 0.0) {
            double amountD14;
            amountD2 = Math.abs(amountD9) > amountD12 ? (amountD14 = amountD2 - amountD12) : amountD2 - Math.abs(amountD9);
         }

         if (amountD10 < 0.0) {
            double amountD15;
            amountD3 = Math.abs(amountD10) > 0.25 ? (amountD15 = amountD3 + (0.25)) : amountD3 + Math.abs(amountD10);
         }

         if (amountD10 > 0.0) {
            double amountD16;
            amountD3 = Math.abs(amountD10) > 0.25 ? (amountD16 = amountD3 - (0.25)) : amountD3 - Math.abs(amountD10);
         }

         if (amountD11 < 0.0) {
            double amountD17;
            amountD4 = Math.abs(amountD11) > amountD12 ? (amountD17 = amountD4 + amountD12) : amountD4 + Math.abs(amountD11);
         }

         if (amountD11 > 0.0) {
            double amountD18;
            amountD4 = Math.abs(amountD11) > amountD12 ? (amountD18 = amountD4 - amountD12) : amountD4 - Math.abs(amountD11);
         }

         Minecraft.getMinecraft().getNetHandler().addToSendQueue(new C04PacketPlayerPosition(amountD2, amountD3, amountD4, true));
      }
   }

   public static final MovementInput getMovementInput() {
      return getEntityPlayerSP().movementInput;
   }

   public static final List<Entity> getList() {
      ArrayList list = new ArrayList<>(getWorldClient().loadedEntityList);
      list.remove(getEntityPlayerSP());
      return list;
   }

   public static final void renderAngle2(float amountF) {
      getEntityPlayerSP().rotationYaw = amountF;
   }

   public static final void renderDistance4(double amountD) {
      getMovementInput();
      double moveForward = MovementInput.moveForward;
      getMovementInput();
      double moveStrafe = MovementInput.moveStrafe;
      float angle = getAngle();
      if (moveForward != 0.0 || moveStrafe != 0.0) {
         if (moveForward != 0.0) {
            if (moveStrafe > 0.0) {
               angle += moveForward > 0.0 ? -45 : 45;
            } else if (moveStrafe < 0.0) {
               angle += moveForward > 0.0 ? 45 : -45;
            }

            moveStrafe = 0.0;
            if (moveForward > 0.0) {
               moveForward = 1.0;
            } else if (moveForward < 0.0) {
               moveForward = (-1.0);
            }
         }

         getEntityPlayerSP()
            .setPositionAndUpdate(
               getDistance() + (moveForward * amountD * Math.cos(Math.toRadians(angle + 90.0F)) + moveStrafe * amountD * Math.sin(Math.toRadians(angle + 90.0F))),
               getDistance3(),
               getDistance2() + (moveForward * amountD * Math.sin(Math.toRadians(angle + 90.0F)) - moveStrafe * amountD * Math.cos(Math.toRadians(angle + 90.0F)))
            );
      }
   }

   public static final float getAngle2() {
      return getEntityPlayerSP().rotationPitch;
   }

   public static final EntityPlayerSP getEntityPlayerSP() {
      return getMinecraft().thePlayer;
   }

   public static final void renderPacket(Packet packet) {
      
      
      getMinecraft().getNetHandler().addToSendQueue(packet);
   }

   public static final double getDistance3() {
      return getEntityPlayerSP().posY;
   }

   public static final void renderOverlay() {
      
      
      
      
      
      fontRenderer = new FontRenderer(getMinecraft().gameSettings, new ResourceLocation("client/font/ascii.png"), getMinecraft().renderEngine, false);
      if (getMinecraft().gameSettings.language != null) {
         getMinecraft().fontRendererObj.setUnicodeFlag(getMinecraft().isUnicode());
         getMinecraft().fontRendererObj.setBidiFlag(getMinecraft().mcLanguageManager.isCurrentLanguageBidirectional());
      }

      getMinecraft().mcResourceManager.registerReloadListener(fontRenderer);
   }
}
