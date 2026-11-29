package intent.zeroday.module.impl.render;

import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderEntityItem;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class Physics extends Module {
   public static boolean activeState = false;
   public transient double coordVal;
   public transient Random realisticanimationfordroppeditemsRandom;
   public transient long timestampMs;
   public transient double coordVal2;

   public static final ResourceLocation getLocationBlocksTexture() {
      return TextureMap.locationBlocksTexture;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public static final int resolveIndex(ItemStack stack) {
      byte byteData = 1;
      if (stack.stackSize > 48) {
         byteData = 5;
      } else if (stack.stackSize > 32) {
         byteData = 4;
      } else if (stack.stackSize > 16) {
         byteData = 3;
      } else if (stack.stackSize > 1) {
         byteData = 2;
      }

      return byteData;
   }

   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft) {
      if (mc.thePlayer != null) {
         this.timestampMs = System.nanoTime();
         this.coordVal2 = this.coordVal;
         this.coordVal += 1.0;
      }
   }

   public Physics() {
      super("Physics", "Realistic animation for dropped items.", 0, -597760, Category.RENDER);
      
      
      
      this.realisticanimationfordroppeditemsRandom = new Random();
      this.updateState13();
   }

   public void renderRenderEntityItem(RenderEntityItem renderEntityItem, Entity entity2, double posX, double posY, double posZ, float amountF, float amountF2) {
      
      
      
      
      
      
      
      
      ItemStack stack2;
      EntityItem entityItem;
      int value = (stack2 = (entityItem = (EntityItem)entity2).getEntityItem()) != null && stack2.getItem() != null
         ? Item.getIdFromItem(stack2.getItem()) + stack2.getMetadata()
         : 187;
      this.realisticanimationfordroppeditemsRandom.setSeed(value);
      GlStateManager.pushMatrix();
      double amountD = 1.0;
      GlStateManager.scale(amountD, amountD, amountD);
      renderEntityItem.bindTexture(getLocationBlocksTexture());
      renderEntityItem.getRenderManager().renderEngine.getTexture(getLocationBlocksTexture()).setBlurMipmap(false, false);
      GlStateManager.enableRescaleNormal();
      GlStateManager.alphaFunc(516, 0.1F);
      GlStateManager.enableBlend();
      RenderHelper.enableStandardItemLighting();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.pushMatrix();
      IBakedModel iBakedModel = mc.getRenderItem().itemModelMesher.getItemModel(stack2);
      boolean gui3d = iBakedModel.isGui3d();
      if (gui3d) {
         boolean gui3d2 = iBakedModel.isGui3d();
         if (gui3d2) {
            int value2 = resolveIndex(stack2);
            double amountD2;
            double amountD3;
            double amountD4;
            GlStateManager.translate(
               (float)(amountD2 = posX * ((1.0) / amountD)), (float)(amountD3 = posY * ((1.0) / amountD)), (float)(amountD4 = posZ * ((1.0) / amountD))
            );
            GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
            GL11.glRotatef(entityItem.rotationYaw, 0.0F, 0.0F, 1.0F);
            GlStateManager.translate(0.0, (-0.2), (-0.08));
            if (entityItem.floatValue == 0.0F) {
               entityItem.longTimestamp = System.currentTimeMillis() / 2L;
               entityItem.floatValue = 1.0F;
            }

            entityItem.rotationPitch = entityItem.onGround ? 0.0F : (float)(System.currentTimeMillis() / 2L - entityItem.longTimestamp);
            double amountD5 = 0.2;
            GlStateManager.translate(0.0, amountD5, 0.0);
            GlStateManager.rotate(entityItem.rotationPitch, 1.0F, 0.0F, 0.0F);
            if (gui3d2) {
               GlStateManager.translate(0.0, -amountD5, 0.0);
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            boolean enabled = true;
            if (enabled) {
               GlStateManager.disableColorMaterial();
            }

            for (int idx = 0; idx < value2; idx++) {
               if (gui3d) {
                  GlStateManager.pushMatrix();
                  if (idx > 0) {
                     float amountF3 = (this.realisticanimationfordroppeditemsRandom.nextFloat() * 2.0F - 1.0F) * 0.15F;
                     GlStateManager.translate(0.0F, 0.0F, amountF3);
                  }

                  mc.getRenderItem().renderItem(stack2, iBakedModel);
                  GlStateManager.popMatrix();
               } else {
                  GlStateManager.pushMatrix();
                  mc.getRenderItem().renderItem(stack2, iBakedModel);
                  GlStateManager.popMatrix();
                  GlStateManager.translate(0.0F, 0.0F, 0.05375F);
               }
            }

            GlStateManager.disablePolygonOffset();
            GlStateManager.popMatrix();
            GlStateManager.disableRescaleNormal();
            GlStateManager.disableBlend();
            renderEntityItem.bindTexture(getLocationBlocksTexture());
            renderEntityItem.getRenderManager().renderEngine.getTexture(getLocationBlocksTexture()).restoreLastBlurMipmap();

            GlStateManager.popMatrix();
         } else {
            int value3 = resolveIndex(stack2);
            double amountD6;
            double amountD7;
            double amountD8;
            GlStateManager.translate(
               (float)(amountD6 = posX * ((1.0) / amountD)), (float)(amountD7 = posY * ((1.0) / amountD)), (float)(amountD8 = posZ * ((1.0) / amountD))
            );
            GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
            GL11.glRotatef(entityItem.rotationYaw, 0.0F, 0.0F, 1.0F);
            GlStateManager.translate(0.0, 0.0, (-0.04));
            if (mc.getRenderManager().options != null) {
               if (entityItem.floatValue == 0.0F) {
                  entityItem.longTimestamp = System.currentTimeMillis() / 2L;
                  entityItem.floatValue = 1.0F;
               }

               entityItem.rotationPitch = entityItem.onGround ? 0.0F : (float)(System.currentTimeMillis() / 2L - entityItem.longTimestamp);
               double amountD9 = 0.2;
               GlStateManager.rotate(entityItem.rotationPitch, 1.0F, 0.0F, 0.0F);
               if (gui3d2) {
                  GlStateManager.translate(0.0, -amountD9, 0.0);
               }
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            boolean enabled2 = true;
            if (enabled2) {
               GlStateManager.disableColorMaterial();
            }

            for (int idx2 = 0; idx2 < value3; idx2++) {
               if (gui3d) {
                  GlStateManager.pushMatrix();
                  if (idx2 > 0) {
                     float amountF4 = (this.realisticanimationfordroppeditemsRandom.nextFloat() * 2.0F - 1.0F) * 0.15F;
                     GlStateManager.translate(0.0F, 0.0F, amountF4);
                  }

                  mc.getRenderItem().renderItem(stack2, iBakedModel);
                  GlStateManager.popMatrix();
               } else {
                  GlStateManager.pushMatrix();
                  mc.getRenderItem().renderItem(stack2, iBakedModel);
                  GlStateManager.popMatrix();
                  GlStateManager.translate(0.0F, 0.0F, 0.05375F);
               }
            }

            GlStateManager.disablePolygonOffset();
            GlStateManager.popMatrix();
            GlStateManager.disableRescaleNormal();
            GlStateManager.disableBlend();
            renderEntityItem.bindTexture(getLocationBlocksTexture());
            renderEntityItem.getRenderManager().renderEngine.getTexture(getLocationBlocksTexture()).restoreLastBlurMipmap();

            GlStateManager.popMatrix();
         }
      } else {
         boolean gui3d3 = iBakedModel.isGui3d();
         if (gui3d3) {
            int value4 = resolveIndex(stack2);
            double amountD10;
            double amountD11;
            double amountD12;
            GlStateManager.translate(
               (float)(amountD10 = posX * ((1.0) / amountD)), (float)(amountD11 = posY * ((1.0) / amountD)), (float)(amountD12 = posZ * ((1.0) / amountD))
            );
            GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
            GL11.glRotatef(entityItem.rotationYaw, 0.0F, 0.0F, 1.0F);
            GlStateManager.translate(0.0, (-0.2), (-0.08));
            if (entityItem.floatValue == 0.0F) {
               entityItem.longTimestamp = System.currentTimeMillis() / 2L;
               entityItem.floatValue = 1.0F;
            }

            entityItem.rotationPitch = entityItem.onGround ? 0.0F : (float)(System.currentTimeMillis() / 2L - entityItem.longTimestamp);
            double amountD13 = 0.2;
            GlStateManager.translate(0.0, amountD13, 0.0);
            GlStateManager.rotate(entityItem.rotationPitch, 1.0F, 0.0F, 0.0F);
            if (gui3d3) {
               GlStateManager.translate(0.0, -amountD13, 0.0);
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            boolean enabled3 = true;
            float amountF5 = -0.0F * (value4 - 1) * 0.5F;
            float amountF6 = -0.0F * (value4 - 1) * 0.5F;
            float amountF7 = -0.09375F * (value4 - 1) * 0.5F;
            GlStateManager.translate(amountF5, amountF6, amountF7);
            if (enabled3) {
               GlStateManager.disableColorMaterial();
            }

            for (int idx3 = 0; idx3 < value4; idx3++) {
               if (gui3d) {
                  GlStateManager.pushMatrix();
                  if (idx3 > 0) {
                     amountF6 = (this.realisticanimationfordroppeditemsRandom.nextFloat() * 2.0F - 1.0F) * 0.15F;
                     GlStateManager.translate(0.0F, 0.0F, amountF6);
                  }

                  mc.getRenderItem().renderItem(stack2, iBakedModel);
                  GlStateManager.popMatrix();
               } else {
                  GlStateManager.pushMatrix();
                  mc.getRenderItem().renderItem(stack2, iBakedModel);
                  GlStateManager.popMatrix();
                  GlStateManager.translate(0.0F, 0.0F, 0.05375F);
               }
            }

            GlStateManager.disablePolygonOffset();
            GlStateManager.popMatrix();
            GlStateManager.disableRescaleNormal();
            GlStateManager.disableBlend();
            renderEntityItem.bindTexture(getLocationBlocksTexture());
            renderEntityItem.getRenderManager().renderEngine.getTexture(getLocationBlocksTexture()).restoreLastBlurMipmap();

            GlStateManager.popMatrix();
         } else {
            int value5 = resolveIndex(stack2);
            double amountD14;
            double amountD15;
            double amountD16;
            GlStateManager.translate(
               (float)(amountD14 = posX * ((1.0) / amountD)), (float)(amountD15 = posY * ((1.0) / amountD)), (float)(amountD16 = posZ * ((1.0) / amountD))
            );
            GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
            GL11.glRotatef(entityItem.rotationYaw, 0.0F, 0.0F, 1.0F);
            GlStateManager.translate(0.0, 0.0, (-0.04));
            if (mc.getRenderManager().options != null) {
               if (entityItem.floatValue == 0.0F) {
                  entityItem.longTimestamp = System.currentTimeMillis() / 2L;
                  entityItem.floatValue = 1.0F;
               }

               entityItem.rotationPitch = entityItem.onGround ? 0.0F : (float)(System.currentTimeMillis() / 2L - entityItem.longTimestamp);
               double amountD17 = 0.2;
               GlStateManager.rotate(entityItem.rotationPitch, 1.0F, 0.0F, 0.0F);
               if (gui3d3) {
                  GlStateManager.translate(0.0, -amountD17, 0.0);
               }
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            boolean enabled4 = true;
            float amountF8 = -0.0F * (value5 - 1) * 0.5F;
            float amountF9 = -0.0F * (value5 - 1) * 0.5F;
            float amountF10 = -0.09375F * (value5 - 1) * 0.5F;
            GlStateManager.translate(amountF8, amountF9, amountF10);
            if (enabled4) {
               GlStateManager.disableColorMaterial();
            }

            for (int idx4 = 0; idx4 < value5; idx4++) {
               if (gui3d) {
                  GlStateManager.pushMatrix();
                  if (idx4 > 0) {
                     amountF9 = (this.realisticanimationfordroppeditemsRandom.nextFloat() * 2.0F - 1.0F) * 0.15F;
                     GlStateManager.translate(0.0F, 0.0F, amountF9);
                  }

                  mc.getRenderItem().renderItem(stack2, iBakedModel);
                  GlStateManager.popMatrix();
               } else {
                  GlStateManager.pushMatrix();
                  mc.getRenderItem().renderItem(stack2, iBakedModel);
                  GlStateManager.popMatrix();
                  GlStateManager.translate(0.0F, 0.0F, 0.05375F);
               }
            }

            GlStateManager.disablePolygonOffset();
            GlStateManager.popMatrix();
            GlStateManager.disableRescaleNormal();
            GlStateManager.disableBlend();
            renderEntityItem.bindTexture(getLocationBlocksTexture());
            renderEntityItem.getRenderManager().renderEngine.getTexture(getLocationBlocksTexture()).restoreLastBlurMipmap();

            GlStateManager.popMatrix();
         }
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
