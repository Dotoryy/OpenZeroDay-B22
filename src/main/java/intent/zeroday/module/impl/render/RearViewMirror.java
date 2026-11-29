package intent.zeroday.module.impl.render;

import intent.zeroday.event.impl.EventGuiIngame;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.RearViewRenderGlobal;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.ARBFramebufferObject;
import org.lwjgl.opengl.GL11;

public final class RearViewMirror extends Module {
   public transient RearViewRenderGlobal rearViewRenderGlobal;
   public transient NumberSetting numberSetting;
   public transient int count;
   public transient int count2;
   public transient NumberSetting rearViewMirrorSetting;
   public transient Minecraft minecraft;
   public transient int count3;
   public transient int thePlayer;
   public static boolean activeState = false;

   public void renderOverlay2() {
      
      
      
      
      
      
      Minecraft mcClient = this.minecraft;
         if (mcClient.theWorld != null) {
            Minecraft mcClient2 = this.minecraft;
            if (mcClient2.gameSettings.thirdPersonView == 0 && this.minecraft.thePlayer != null) {
               int value = (int)(this.rearViewMirrorSetting.getValue() - 80 + 0);
               int value2 = (int)(this.numberSetting.getValue() + 0);
               Minecraft mcClient3 = this.minecraft;
               if (mcClient3.currentScreen instanceof GuiChat) {
                  net.minecraft.client.gui.Gui.processDouble9(
                     (double)(value - 0), (double)(value2 - 0), (double)(value + 160 + 0), (double)(value2 + 90 + 0), -1442840576
                  );
                  this.minecraft.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/rvmshadow.png"));
                  GlStateManager.enableBlend();
                  net.minecraft.client.gui.Gui.processDouble10(
                     value + 80 - 87.5F - 0, value2 - 0 + 45 - 52.0F, 0.0, 0.0, 176.5, 106.5, 176.5, 106.5
                  );
                  this.minecraft.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/leftclick.png"));
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  GlStateManager.enableBlend();
                  net.minecraft.client.gui.Gui.processDouble10(
                     value + 80 - 30 - 0, value2 - 0 + 45 - 30, 0.0, 0.0, 60.0, 60.0, 60.0, 60.0
                  );
               }

               Minecraft mcClient4 = this.minecraft;
               if (mcClient4.theWorld != null) {
                  Minecraft mcClient5 = this.minecraft;
                  if (mcClient5.currentScreen == null) {
                     Minecraft mcClient6 = this.minecraft;
                     if (mcClient6.gameSettings.thirdPersonView == 0 && this.minecraft.thePlayer != null) {
                        int value3 = this.thePlayer++ % 2;
                        byte byteData = 1;
                        int value4 = value3;
                        if (value4 == byteData) {
                           this.renderAngle(this.minecraft.timer.renderPartialTicks);
                        }

                        this.minecraft.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/rvmshadow.png"));
                        GlStateManager.enableBlend();
                        GlStateManager.disableAlpha();
                        net.minecraft.client.gui.Gui.processDouble10(
                           value + 80 - 87.5F - 0, value2 - 0 + 45 - 52.0F, 0.0, 0.0, 176.5, 106.5, 176.5, 106.5
                        );
                        GL11.glColor3ub((byte)-1, (byte)-1, (byte)-1);
                        GL11.glBindTexture(3553, this.count);
                        net.minecraft.client.gui.Gui.processDouble10(
                           value, value2, 0.0, 0.0, 160.0, 90.0, 160.0, (-90.0)
                        );
                        this.minecraft.entityRenderer.setupOverlayRendering();
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        return;
                     }
                  }
               }

               return;
            }
         }
   }

   public RearViewMirror() {
      super("RearViewMirror", "Puts an extra display on screen that shows your back.", 0, -597760, Category.RENDER);
      
      
      
      this.rearViewMirrorSetting = new NumberSetting("X", 100.0, 1.0, 1000.0, 0.5, this);
      this.numberSetting = new NumberSetting("Y", 10.0, 1.0, 1000.0, 0.5, this);
      this.active12 = true;
      this.updateState13();
   }

   private void updateState2() {
      ARBFramebufferObject.glBindFramebuffer(36009, this.count2);
      ARBFramebufferObject.glFramebufferTexture2D(36009, 36064, 3553, this.count, 0);
      ARBFramebufferObject.glFramebufferTexture2D(36009, 36096, 3553, this.count3, 0);
   }

   @Override
   public void onEnable() {
      
      this.minecraft = Minecraft.getMinecraft();
      this.count2 = ARBFramebufferObject.glGenFramebuffers();
      this.count = GL11.glGenTextures();
      this.count3 = GL11.glGenTextures();
      GL11.glBindTexture(3553, this.count);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexImage2D(3553, 0, 32849, 320, 180, 0, 6408, 5124, (java.nio.IntBuffer) null);
      GL11.glBindTexture(3553, this.count3);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexImage2D(3553, 0, 6402, 320, 180, 0, 6402, 5124, (java.nio.IntBuffer) null);
      GL11.glBindTexture(3553, 0);
      this.rearViewRenderGlobal = new RearViewRenderGlobal();
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   private void updateState3() {
      ARBFramebufferObject.glBindFramebuffer(36009, 0);
   }

   public void renderAngle(float amountF) {
      
      
      
      int displayWidth = this.minecraft.displayWidth;
      int displayHeight = this.minecraft.displayHeight;
      float yaw = this.minecraft.renderViewEntity.rotationYaw;
      float yaw2 = this.minecraft.renderViewEntity.prevRotationYaw;
      float pitch = this.minecraft.renderViewEntity.rotationPitch;
      float pitch2 = this.minecraft.renderViewEntity.prevRotationPitch;
      boolean hideGUI = this.minecraft.gameSettings.hideGUI;
      int thirdPersonView = this.minecraft.gameSettings.thirdPersonView;
      int limitFramerate = this.minecraft.gameSettings.limitFramerate;
      MovingObjectPosition movingObjectPosition = this.minecraft.objectMouseOver;
      this.updateState2();
      this.minecraft.displayHeight = 180;
      this.minecraft.displayWidth = 320;
      this.minecraft.gameSettings.hideGUI = true;
      this.minecraft.gameSettings.thirdPersonView = 0;
      this.minecraft.gameSettings.limitFramerate = 0;
      this.minecraft.renderViewEntity.rotationYaw += 180.0F;
      this.minecraft.renderViewEntity.prevRotationYaw += 180.0F;
      this.minecraft.renderViewEntity.rotationPitch = -pitch + 18.0F;
      this.minecraft.renderViewEntity.prevRotationPitch = -pitch2 + 18.0F;
      this.rearViewRenderGlobal.renderOverlay();
      GL11.glPushAttrib(272393);
      this.minecraft.entityRenderer.updateCameraAndRender(amountF, System.nanoTime());
      GL11.glPopAttrib();
      this.rearViewRenderGlobal.resetState();
      this.minecraft.objectMouseOver = movingObjectPosition;
      this.minecraft.renderViewEntity.rotationYaw = yaw;
      this.minecraft.renderViewEntity.prevRotationYaw = yaw2;
      this.minecraft.renderViewEntity.rotationPitch = pitch;
      this.minecraft.renderViewEntity.prevRotationPitch = pitch2;
      this.minecraft.gameSettings.limitFramerate = limitFramerate;
      this.minecraft.gameSettings.thirdPersonView = thirdPersonView;
      this.minecraft.gameSettings.hideGUI = hideGUI;
      this.minecraft.displayWidth = displayWidth;
      this.minecraft.displayHeight = displayHeight;
      this.updateState3();
   }

   public void onGuiIngame(EventGuiIngame eventGuiIngame) {
      
      this.renderOverlay2();
   }
}
