package intent.zeroday.module.impl.render;

import intent.zeroday.event.impl.EventWalkingPlayer;
import intent.zeroday.event.impl.EventRenderWorld;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.ui.component.HudRendererMinecraftUtil;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDragonEgg;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

public final class Generator extends Module {
   public static boolean activeState = false;
   
   
   

   public static final void renderTileEntity(TileEntity tileEntity, BlockPos pos2, float amountF, float amountF2, float amountF3, boolean enabled) {
      
      
      
      double deltaX = pos2.getX() - RenderManager.renderPosX;
      double deltaY = pos2.getY() - RenderManager.renderPosY;
      double deltaZ = pos2.getZ() - RenderManager.renderPosZ;
      GL11.glPushMatrix();
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      AxisAlignedBB box = new AxisAlignedBB(deltaX, deltaY, deltaZ, deltaX + (1.0), deltaY + (1.0), deltaZ + (1.0));
      GL11.glColor4d(amountF, amountF2, amountF3, 0.10010000318288803);
      if (!enabled) {
         renderAxisAlignedBB2(box, amountF, amountF2, amountF3, 0.1001F);
      }

      GL11.glColor4f(amountF, amountF2, amountF3, 1.0F);
      GL11.glLineWidth(2.6F);
      if (enabled) {
         renderAxisAlignedBB(box);
      }

      GL11.glDisable(2848);
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
      GL11.glPopMatrix();
   }

   

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public Generator() {
      super("GeneratorESP", "See eggwars generators.", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }

   public void onRenderWorld(EventRenderWorld eventRenderWorld) {
      
      
      
      
      HudRendererMinecraftUtil.renderFlag2(false);

      for (Object target : mc.theWorld.loadedTileEntityList) {
         if (target instanceof TileEntitySign) {
            TileEntitySign tileEntitySign = (TileEntitySign)target;
            if (tileEntitySign.signText[0].getUnformattedText().contains("Generator")) {
               BlockPos pos3 = new BlockPos(tileEntitySign.getPos().getX(), tileEntitySign.getPos().getY() - 1, tileEntitySign.getPos().getZ());
               if (tileEntitySign.signText[1].getUnformattedText().contains("Iron")) {
                  renderTileEntity(tileEntitySign, pos3, 0.6F, 0.6F, 0.6F, false);
               }

               if (tileEntitySign.signText[1].getFormattedText().contains("Gold")) {
                  renderTileEntity(tileEntitySign, pos3, 1.0F, 0.9F, 0.0F, false);
               }

               if (tileEntitySign.signText[1].getFormattedText().contains("Diamond")) {
                  renderTileEntity(tileEntitySign, pos3, 0.5F, 1.0F, 1.0F, false);
               }
            }
         }
      }

      HudRendererMinecraftUtil.renderFlag4(false);

      for (Object target2 : mc.theWorld.loadedTileEntityList) {
         if (target2 instanceof TileEntitySign) {
            TileEntitySign tileEntitySign2 = (TileEntitySign)target2;
            if (tileEntitySign2.signText[0].getUnformattedText().contains("Generator")) {
               BlockPos pos4 = new BlockPos(tileEntitySign2.getPos().getX(), tileEntitySign2.getPos().getY() - 1, tileEntitySign2.getPos().getZ());
               if (tileEntitySign2.signText[1].getUnformattedText().contains("Iron")) {
                  renderTileEntity(tileEntitySign2, pos4, 0.6F, 0.6F, 0.6F, true);
               }

               if (tileEntitySign2.signText[1].getFormattedText().contains("Gold")) {
                  renderTileEntity(tileEntitySign2, pos4, 1.0F, 0.9F, 0.0F, true);
               }

               if (tileEntitySign2.signText[1].getFormattedText().contains("Diamond")) {
                  renderTileEntity(tileEntitySign2, pos4, 0.5F, 1.0F, 1.0F, true);
               }
            }
         }
      }

      HudRendererMinecraftUtil.renderOverlay2();
   }

   

   public static final void renderAxisAlignedBB(AxisAlignedBB box2) {
      
      
      
      
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      worldRenderer.begin(3, DefaultVertexFormats.POSITION);
      worldRenderer.pos(box2.minX, box2.minY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.minY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.minY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.minY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.minY, box2.minZ).endVertex();
      tessellator.draw();
      worldRenderer.begin(3, DefaultVertexFormats.POSITION);
      worldRenderer.pos(box2.minX, box2.maxY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.maxY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.maxY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.maxY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.maxY, box2.minZ).endVertex();
      tessellator.draw();
      worldRenderer.begin(1, DefaultVertexFormats.POSITION);
      worldRenderer.pos(box2.minX, box2.minY, box2.minZ).endVertex();
      worldRenderer.pos(box2.minX, box2.maxY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.minY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.maxY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.minY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.maxY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.minY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.maxY, box2.maxZ).endVertex();
      tessellator.draw();
   }

   public static final void renderAxisAlignedBB2(AxisAlignedBB box3, float left, float top, float right, float bottom) {
      
      
      
      
      Tessellator tessellator2 = Tessellator.getInstance();
      WorldRenderer worldRenderer2 = tessellator2.getWorldRenderer();
      worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer2.pos(box3.minX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      tessellator2.draw();
      worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      tessellator2.draw();
      worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer2.pos(box3.minX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      tessellator2.draw();
      worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer2.pos(box3.minX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      tessellator2.draw();
      worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer2.pos(box3.minX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      tessellator2.draw();
      worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer2.pos(box3.minX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.minX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.minZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.maxY, box3.maxZ).color(left, top, right, bottom).endVertex();
      worldRenderer2.pos(box3.maxX, box3.minY, box3.maxZ).color(left, top, right, bottom).endVertex();
      tessellator2.draw();
   }

   

   public void onWalkingPlayer(EventWalkingPlayer eventWalkingPlayer) {
      
      

      for (int idx = -5; idx < 5; idx++) {
         for (int idx2 = -5; idx2 < 5; idx2++) {
            for (int idx3 = -5; idx3 < 5; idx3++) {
               int value = (int)Minecraft.getMinecraft().thePlayer.posX + idx;
               int value2 = (int)Minecraft.getMinecraft().thePlayer.posY + idx2;
               int value3 = (int)Minecraft.getMinecraft().thePlayer.posZ + idx3;
               BlockPos pos5 = new BlockPos(value, value2, value3);
               Block block2 = EntityPlayerSP.computeBlockFromBlockPos(pos5);
               if (block2 instanceof BlockDragonEgg) {
                  mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(Action.RELEASE_USE_ITEM, new BlockPos(0, 0, 0), EnumFacing.UP));
               }
            }
         }
      }
   }
}
