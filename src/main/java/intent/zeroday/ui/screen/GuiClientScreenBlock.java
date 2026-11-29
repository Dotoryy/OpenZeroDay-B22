package intent.zeroday.ui.screen;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.GoalBlock;
import baritone.pathing.PathRenderer;
import baritone.pathing.BaritoneCore;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.pathing.goals.GoalTwoBlocks;
import java.awt.Color;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Collections;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.BufferUtils;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

public final class GuiClientScreenBlock extends GuiScreen {
   private transient BlockPos blockPos;
   private transient FloatBuffer floatBuffer;
   private transient BlockPos blockPos2;
   private transient FloatBuffer floatBuffer2;
   private transient IntBuffer intBuffer;
   private transient FloatBuffer floatBuffer3 = BufferUtils.createFloatBuffer(16);

   public GuiClientScreenBlock() {
      this.floatBuffer = BufferUtils.createFloatBuffer(16);
      this.intBuffer = BufferUtils.createIntBuffer(16);
      this.floatBuffer2 = BufferUtils.createFloatBuffer(3);
   }

   public void renderOverlay() {
      
      
      
      
      
      GlStateManager.getFloat(2982, (FloatBuffer)((Buffer)this.floatBuffer3).clear());
      GlStateManager.getFloat(2983, (FloatBuffer)((Buffer)this.floatBuffer).clear());
         GL11.glGetInteger(2978, (IntBuffer)((Buffer)this.intBuffer).clear());
         GuiClientScreenBlock guiClientScreenBlock = this;
         if (guiClientScreenBlock.blockPos2 != null) {
            Entity entity2 = this.mc.getRenderViewEntity();
            PathRenderer.renderEntity(entity2, Collections.singletonList(this.blockPos2), Color.CYAN);
            BlockPos pos = this.blockPos;
            if (pos != null) {
               boolean enabled = this.blockPos.equals(this.blockPos2);
               if (!enabled) {
                  GlStateManager.enableBlend();
                  GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                  GlStateManager.color(
                     Color.RED.getColorComponents(null)[0], Color.RED.getColorComponents(null)[1], Color.RED.getColorComponents(null)[2], 0.4F
                  );
                  GL11.glLineWidth(BaritoneCore.getBaritoneSettings().pathRenderLineWidthPixels.value);
                  GlStateManager.disableTexture2D();
                  GlStateManager.depthMask(false);
                  GlStateManager.disableDepth();
                  BetterBlockPos pos2 = new BetterBlockPos(this.blockPos2);
                  BetterBlockPos pos3 = new BetterBlockPos(this.blockPos);
                  PathRenderer.renderAxisAlignedBB(
                     new AxisAlignedBB(
                        Math.min(pos2.blockX, pos3.blockX),
                        Math.min(pos2.blockY, pos3.blockY),
                        Math.min(pos2.blockZ, pos3.blockZ),
                        Math.max(pos2.blockX, pos3.blockX) + 1,
                        Math.max(pos2.blockY, pos3.blockY) + 1,
                        Math.max(pos2.blockZ, pos3.blockZ) + 1
                     )
                  );
                  GlStateManager.enableDepth();
                  GlStateManager.depthMask(true);
                  GlStateManager.enableTexture2D();
                  GlStateManager.disableBlend();
               }
            }
         }
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      if (state == 0) {
         if (this.blockPos != null && !this.blockPos.equals(this.blockPos2)) {
            ((BaritoneCore)BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore())
               .getBuilderProcess()
               .handleBlockPos(this.blockPos, this.blockPos2);
            this.blockPos = null;
         } else {
            BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getCustomGoalProcess2().updateGoal2(new GoalTwoBlocks(this.blockPos2));
         }
      } else if (state == 1) {
         BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer()
            .getBaritoneCore()
            .getCustomGoalProcess2()
            .updateGoal2(new GoalBlock(this.blockPos2.up()));
      }

      this.blockPos = null;
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
      this.blockPos = this.blockPos2;
   }

   private Vec3 resolveVec3(double posX, double posY, double posZ) {
      boolean enabled = GLU.gluUnProject(
         (float)posX,
         (float)posY,
         (float)posZ,
         this.floatBuffer3,
         this.floatBuffer,
         this.intBuffer,
         (FloatBuffer)((Buffer)this.floatBuffer2).clear()
      );
      return enabled ? new Vec3(this.floatBuffer2.get(0), this.floatBuffer2.get(1), this.floatBuffer2.get(2)) : null;
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      int posX = Mouse.getX();
      int posY = Mouse.getY();
      Vec3 vec = this.resolveVec3(posX, posY, 0.0);
      Vec3 vec2 = this.resolveVec3(posX, posY, 1.0);
      if (vec != null && vec2 != null) {
         Vec3 vec3 = new Vec3(this.mc.getRenderManager().viewerPosX, this.mc.getRenderManager().viewerPosY, this.mc.getRenderManager().viewerPosZ);
         MovingObjectPosition movingObjectPosition = this.mc.theWorld.rayTraceBlocks(vec.add(vec3), vec2.add(vec3), false, false, true);
         if (movingObjectPosition != null && movingObjectPosition.typeOfHit == MovingObjectType.BLOCK) {
            this.blockPos2 = movingObjectPosition.getBlockPos();
         }
      }
   }
}
