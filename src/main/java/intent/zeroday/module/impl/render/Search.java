package intent.zeroday.module.impl.render;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import java.awt.Color;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

public final class Search extends Module {
   public transient NumberSetting verticalRangeSetting;
   public transient NumberSetting blockIDSetting;
   public transient TimerUtil timerUtil;
   public static boolean activeState = false;
   public transient Thread threadRef;
   public transient NumberSetting opacitySetting;
   public transient NumberSetting horizontalRangeSetting;
   public transient List<BlockPos> value;


   public void updateState2() {
      this.threadRef = new Thread(this::updateState3);
   }

   public void renderAxisAlignedBB(AxisAlignedBB box, float left, float top, float right, float bottom) {
      
      
      
      
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer.pos(box.minX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      tessellator.draw();
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer.pos(box.maxX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      tessellator.draw();
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer.pos(box.minX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      tessellator.draw();
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer.pos(box.minX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      tessellator.draw();
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer.pos(box.minX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      tessellator.draw();
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer.pos(box.minX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.minX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.maxY, box.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer.pos(box.maxX, box.minY, box.maxZ).color(left, top, right, bottom).endVertex();
      tessellator.draw();
   }

   @Override
   public void onDisable() {
      activeState = false;
      this.threadRef = null;
   }

   @Override
   public void renderOverlay() {
      
      
      if (this.isEnabled()) {
         if (!this.value.isEmpty()) {
            Color color2 = new Color(ZeroDayClient.getIndex());

            for (BlockPos pos2 : this.value) {
               this.renderBlockPos(pos2, color2.getRed() / 255.0F, color2.getGreen() / 255.0F, color2.getBlue() / 255.0F, false);
            }
         }
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void updateState() {
      if (this.isEnabled()) {
         if (this.threadRef == null) {
            this.updateState2();
         }

         if (!this.threadRef.isAlive()) {
            this.updateState2();
            this.threadRef.start();
         }
      }
   }

   public void renderBlockPos(BlockPos pos3, float amountF, float amountF2, float amountF3, boolean enabled) {
      
      
      double deltaX = pos3.getX() - RenderManager.renderPosX;
      double deltaY = pos3.getY() - RenderManager.renderPosY;
      double deltaZ = pos3.getZ() - RenderManager.renderPosZ;
      GL11.glPushMatrix();
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      GlStateManager.disableAlpha();
      AxisAlignedBB box2 = new AxisAlignedBB(deltaX, deltaY, deltaZ, deltaX + (1.0), deltaY + (1.0), deltaZ + (1.0));
      GL11.glColor4d(amountF, amountF2, amountF3, this.opacitySetting.getValue());
      Generator.renderAxisAlignedBB2(box2, amountF, amountF2, amountF3, 0.1001F);
      GL11.glColor4f(amountF, amountF2, amountF3, 1.0F);
      GlStateManager.enableAlpha();
      GL11.glDisable(2848);
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
      GL11.glPopMatrix();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void updateState3() {
      
      Entity[] entityArr = null;
      if (!activeState) {
            return;
         }

         Minecraft mcClient = mc;
         Minecraft mcClient2;
         if (entityArr == null) {
            if (mcClient.thePlayer == null) {
               return;
            }

            mcClient2 = mc;
         } else {
            mcClient2 = mcClient;
         }

         if (mcClient2.theWorld == null) {
            return;
         }

      Minecraft mcClient3;
      do {
         java.util.ArrayList value = new java.util.ArrayList();
         int value2 = 0;
         if ((!(value2 < this.horizontalRangeSetting.getValue()))) {
            this.value = value;

            try {
               Thread.sleep(4000L);
            } catch (InterruptedException interruptedException) {
               interruptedException.printStackTrace();
            }
         } else {
            do {
               int value3 = 0;
               if ((value3 < this.verticalRangeSetting.getValue())) {
                  do {
                     int value4 = 0;
                     if ((value4 < this.horizontalRangeSetting.getValue())) {
                        do {
                           BlockPos pos4 = new BlockPos(
                              mc.thePlayer.posX + value2 - this.horizontalRangeSetting.getValue() / (2.0),
                              mc.thePlayer.posY + value3 - this.verticalRangeSetting.getValue() / (2.0),
                              mc.thePlayer.posZ + value4 - this.horizontalRangeSetting.getValue() / (2.0)
                           );
                           Block block2 = mc.theWorld.getBlockState(pos4).getBlock();
                           int idFromBlock = Block.getIdFromBlock(block2);
                           if (idFromBlock == (int)this.blockIDSetting.getValue()) {
                                 value.add(pos4);
                              }
                        } while (++value4 < this.horizontalRangeSetting.getValue());
                     }
                  } while (++value3 < this.verticalRangeSetting.getValue());
               }
            } while (++value2 < this.horizontalRangeSetting.getValue());

            this.value = value;

            try {
               Thread.sleep(4000L);
            } catch (InterruptedException interruptedException2) {
               interruptedException2.printStackTrace();
            }
         }

         if (!activeState) {
            break;
         }

         Minecraft mcClient4 = mc;
         if (mcClient4.thePlayer == null) {
               break;
            }

            mcClient3 = mc;
      } while (mcClient3.theWorld != null);
   }

   public Search() {
      super("Search", "Search the world for specific blocks.", 0, -597760, Category.RENDER);
      
      
      
      this.blockIDSetting = new NumberSetting("BlockID", 1.0, 1.0, 197.0, 1.0, this);
      this.horizontalRangeSetting = new NumberSetting("Horizontal Range", 100.0, 1.0, 100.0, 1.0, this);
      this.verticalRangeSetting = new NumberSetting("Vertical Range", 20.0, 1.0, 100.0, 1.0, this);
      this.opacitySetting = new NumberSetting("Opacity", 0.2, 0.1, 1.0, 0.1, this);
      this.value = new java.util.ArrayList<>();
      this.timerUtil = new TimerUtil();
      this.updateState13();
   }
}
