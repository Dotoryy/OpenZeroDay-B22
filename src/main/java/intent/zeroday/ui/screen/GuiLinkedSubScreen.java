package intent.zeroday.ui.screen;

import intent.zeroday.wdl.WDLManager;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public abstract class GuiLinkedSubScreen extends GuiScreen {
   private transient EntityPlayer.EnumChatVisibility enumChatVisibility;
   private transient Entity entity;
   private transient int thirdPersonView;
   private transient EntityPlayerSP entityPlayerSP;
   private transient boolean hasShowDebugInfo;
   private transient boolean expanded = false;
   private static float renderPos;
   private transient float targetYaw;
   private transient boolean hasShowDebugProfilerChart;
   private static float renderPos2;
   private transient float renderPos3;

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      if (this.entityPlayerSP != null) {
         float amountF = this.renderPos3 + (this.targetYaw - this.renderPos3) * partialTicks;
         this.entityPlayerSP.prevRotationPitch = this.entityPlayerSP.rotationPitch = 0.0F;
         this.entityPlayerSP.prevRotationYaw = this.entityPlayerSP.rotationYaw = amountF;
         double cosVal = Math.cos(amountF / (180.0) * (3.141592653589793));
         double sinVal = Math.sin((amountF - 90.0F) / (180.0) * (3.141592653589793));
         double amountD = this.transformDistance(cosVal, sinVal, 0.5);
         this.entityPlayerSP.lastTickPosY = this.entityPlayerSP.prevPosY = this.entityPlayerSP.posY = WDLManager.entityPlayerSP.posY;
         this.entityPlayerSP.lastTickPosX = this.entityPlayerSP.prevPosX = this.entityPlayerSP.posX = WDLManager.entityPlayerSP.posX - amountD * cosVal;
         this.entityPlayerSP.lastTickPosZ = this.entityPlayerSP.prevPosZ = this.entityPlayerSP.posZ = WDLManager.entityPlayerSP.posZ + amountD * sinVal;
      }

      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   private double transformDistance(double posX, double posY, double posZ) {
      
      
      
      Vec3 vec = WDLManager.entityPlayerSP.getPositionVector().addVector(0.0, WDLManager.entityPlayerSP.getEyeHeight(), 0.0);
      Vec3 vec2 = new Vec3(
         WDLManager.entityPlayerSP.posX - posZ * posX,
         WDLManager.entityPlayerSP.posY + WDLManager.entityPlayerSP.getEyeHeight(),
         WDLManager.entityPlayerSP.posZ + posY
      );

      for (int idx = 0; idx < 9; idx++) {
         float amountF = (idx & 1) != 0 ? -0.1F : 0.1F;
         float amountF2 = (idx & 2) != 0 ? -0.1F : 0.1F;
         float amountF3 = (idx & 4) != 0 ? -0.1F : 0.1F;
         if (idx == 8) {
            amountF = 0.0F;
            amountF2 = 0.0F;
            amountF3 = 0.0F;
         }

         Vec3 vec3 = vec.addVector(amountF, amountF2, amountF3);
         Vec3 vec4 = vec2.addVector(amountF, amountF2, amountF3);
         MovingObjectPosition movingObjectPosition = this.mc.theWorld.rayTraceBlocks(vec3, vec4);
         if (movingObjectPosition != null) {
            double amountD = movingObjectPosition.hitVec.distanceTo(vec);
            if (amountD < posZ && amountD > 0.0) {
               posZ = amountD;
            }
         }
      }

      return posZ - (0.25);
   }

   @Override
   public void updateScreen() {
      this.renderPos3 = this.targetYaw;
      this.targetYaw = this.renderPos3
         + 1.0F * (float)(1.0 + (0.699999988079071) * Math.cos((this.renderPos3 + 45.0F) / (45.0) * (3.141592653589793)));
   }

   @Override
   public void initGui() {
      
      
      if (!this.expanded) {
         this.entityPlayerSP = new EntityPlayerSP(
            WDLManager.minecraft, WDLManager.worldClient, WDLManager.entityPlayerSP.sendQueue, WDLManager.entityPlayerSP.getStatFileWriter()
         );
         this.entityPlayerSP
            .setLocationAndAngles(
               WDLManager.entityPlayerSP.posX,
               WDLManager.entityPlayerSP.posY - WDLManager.entityPlayerSP.getYOffset(),
               WDLManager.entityPlayerSP.posZ,
               WDLManager.entityPlayerSP.rotationYaw,
               0.0F
            );
         this.renderPos3 = this.targetYaw = WDLManager.entityPlayerSP.rotationYaw;
         this.hasShowDebugInfo = WDLManager.minecraft.gameSettings.showDebugInfo;
         this.thirdPersonView = WDLManager.minecraft.gameSettings.thirdPersonView;
         this.hasShowDebugProfilerChart = WDLManager.minecraft.gameSettings.showDebugProfilerChart;
         this.enumChatVisibility = WDLManager.minecraft.gameSettings.chatVisibility;
         WDLManager.minecraft.gameSettings.showDebugInfo = false;
         WDLManager.minecraft.gameSettings.thirdPersonView = 1;
         WDLManager.minecraft.gameSettings.showDebugProfilerChart = false;
         WDLManager.minecraft.gameSettings.chatVisibility = EntityPlayer.EnumChatVisibility.HIDDEN;
         this.entity = WDLManager.minecraft.getRenderViewEntity();
         this.expanded = true;
      }

      WDLManager.minecraft.setRenderViewEntity(this.entityPlayerSP);
   }

   @Override
   public void onGuiClosed() {
      
      
      super.onGuiClosed();
      WDLManager.minecraft.gameSettings.showDebugInfo = this.hasShowDebugInfo;
      WDLManager.minecraft.gameSettings.thirdPersonView = this.thirdPersonView;
      WDLManager.minecraft.gameSettings.showDebugProfilerChart = this.hasShowDebugProfilerChart;
      WDLManager.minecraft.gameSettings.chatVisibility = this.enumChatVisibility;
      WDLManager.minecraft.setRenderViewEntity(this.entity);
   }
}
