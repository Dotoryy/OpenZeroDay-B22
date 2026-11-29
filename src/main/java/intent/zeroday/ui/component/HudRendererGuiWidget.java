package intent.zeroday.ui.component;

import intent.zeroday.ZeroDayClient;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

public final class HudRendererGuiWidget extends Gui {
   private static int offsetPx = 0;
   private transient RenderItem renderItem;
   public transient FontRenderer fontRenderer;
   private static int offsetPx2 = 0;
   private transient Minecraft minecraft = Minecraft.getMinecraft();

   public static final int getOffsetPx2() {
      return offsetPx2;
   }

   public void renderDistance(double left, double top, double right, double bottom, int value) {
      
      
      processInt14((int)left, (int)top, (int)right, (int)bottom, value);
   }

   public void renderDistance2(double left, double top, double right, double bottom, double amountD, double amountD2, double amountD3, double amountD4) {
      
      
      GL11.glPushMatrix();
      double amountD5 = amountD3 / amountD;
      double amountD6 = amountD4 / amountD2;
      GL11.glScaled(amountD5, amountD6, 0.0);
      this.renderDistance5(left / amountD5, top / amountD6, right, bottom, left / amountD5 + amountD - left / amountD5, top / amountD6 + amountD2 - top / amountD6);
      GL11.glPopMatrix();
   }

   public void renderString(String str, int value, int value2) {
      
      
      this.processFontRenderer2(this.fontRenderer, str, value, value2, 16777215);
   }

   public void renderString2(String str, double amountD, double amountD2) {
      
      
      
      this.renderString8(str, amountD - this.resolveIndex2(str), amountD2);
   }

   public void renderIndex(int left, int top, int right, int bottom) {
      
      
      GlStateManager.color(1.0F, 1.0F, 1.0F);
      GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.9F);
      processInt14(left, top, right, bottom, Color.WHITE.getRGB());
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 0.9F);
      processInt14(left, top, right, top + 1, Color.WHITE.getRGB());
      processInt14(left, top, left + 1, bottom, Color.WHITE.getRGB());
      processInt14(right - 1, top, right, bottom, Color.WHITE.getRGB());
      processInt14(left, bottom - 1, right, bottom, Color.WHITE.getRGB());
   }

   public HudRendererGuiWidget() {
      this.renderItem = this.minecraft.getRenderItem();
      this.fontRenderer = this.minecraft.fontRendererObj;
   }

   public void renderIndex2(int left, int top, int right, int bottom) {
      
      
      
      
      
      
      GlStateManager.disableLighting();
      GlStateManager.enableAlpha();
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      this.minecraft.getTextureManager().bindTexture(Gui.optionsBackground);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      float amountF = 32.0F;
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer.pos(left, bottom, 0.0).tex(left / amountF, (bottom + 0) / amountF).color(32, 32, 32, 255).endVertex();
      worldRenderer.pos(right, bottom, 0.0).tex(right / amountF, (bottom + 0) / amountF).color(32, 32, 32, 255).endVertex();
      worldRenderer.pos(right, top, 0.0).tex(right / amountF, (top + 0) / amountF).color(32, 32, 32, 255).endVertex();
      worldRenderer.pos(left, top, 0.0).tex(left / amountF, (top + 0) / amountF).color(32, 32, 32, 255).endVertex();
      tessellator.draw();
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
      GlStateManager.disableAlpha();
      GlStateManager.shadeModel(7425);
      GlStateManager.disableDepth();
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
      GlStateManager.disableAlpha();
      GlStateManager.shadeModel(7425);
      GlStateManager.enableTexture2D();
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer.pos(left, top + 4, 0.0).tex(0.0, 1.0).color(0, 0, 0, 0).endVertex();
      worldRenderer.pos(right, top + 4, 0.0).tex(1.0, 1.0).color(0, 0, 0, 0).endVertex();
      worldRenderer.pos(right, top, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).endVertex();
      worldRenderer.pos(left, top, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).endVertex();
      tessellator.draw();
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer.pos(left, bottom, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).endVertex();
      worldRenderer.pos(right, bottom, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).endVertex();
      worldRenderer.pos(right, bottom - 4, 0.0).tex(1.0, 0.0).color(0, 0, 0, 0).endVertex();
      worldRenderer.pos(left, bottom - 4, 0.0).tex(0.0, 0.0).color(0, 0, 0, 0).endVertex();
      tessellator.draw();
      GlStateManager.shadeModel(7424);
      GlStateManager.enableAlpha();
      GlStateManager.disableBlend();
   }

   public RenderItem getRenderItem() {
      return this.renderItem;
   }

   public int getIndex() {
      ScaledResolution scaledRes = new ScaledResolution(this.minecraft);
      return scaledRes.getScaledWidth();
   }

   public void renderString3(String str, double posX, double posY, double posZ) {
      
      
      
      GL11.glPushMatrix();
      GL11.glScaled(posZ, posZ, posZ);
      this.processFontRenderer(
         this.fontRenderer, str, (int)(posX / posZ - this.resolveIndex2(str)), (int)(posY / posZ), 16777215
      );
      GL11.glPopMatrix();
   }

   @Override
   public void processDouble7(double srcX, double srcY, double srcZ, double destX, double destY, double destZ) {
      
      this.drawTexturedModalRect((int)srcX, (int)srcY, (int)srcZ, (int)destX, (int)destY, (int)destZ);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public int transformIndex(int value) {
      
      
      
      String str = "";
      
      int value2 = 0;
      

      while (true) {
         while (value2 <= value) {
            str = str + " ";
            value2++;
         }

         ScaledResolution scaledRes2 = new ScaledResolution(this.minecraft);
            return scaledRes2.getScaledWidth() / 2 - this.fontRenderer.getStringWidth(str);

         
      }
   }

   public void renderIndex3(int left, int top, int right, int bottom) {
      
      
      
      
      
      Tessellator tessellator2 = Tessellator.getInstance();
      WorldRenderer worldRenderer2 = tessellator2.getWorldRenderer();
      this.minecraft.getTextureManager().bindTexture(Gui.optionsBackground);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      
      worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer2.pos(left, bottom, 0.0).tex(0.0, bottom / 32.0F).color(64, 64, 64, 255).endVertex();
      worldRenderer2.pos(left + right, bottom, 0.0).tex(right / 32.0F, bottom / 32.0F).color(64, 64, 64, 255).endVertex();
      worldRenderer2.pos(left + right, top, 0.0).tex(right / 32.0F, top / 32.0F).color(64, 64, 64, 255).endVertex();
      worldRenderer2.pos(left, top, 0.0).tex(0.0, top / 32.0F).color(64, 64, 64, 255).endVertex();
      tessellator2.draw();
   }

   public List resolveList(String str, int value) {
      
      
      if (value < 10) {
         value = 10;
      }

      return this.fontRenderer.listFormattedStringToWidth(str, value);
   }

   public int transformIndex2(int value) {
      
      
      String str = "";

      for (int idx = 0; idx <= value; idx++) {
         str = str + " ";
      }

      ScaledResolution scaledRes3 = new ScaledResolution(this.minecraft);
      return scaledRes3.getScaledWidth() - this.fontRenderer.getStringWidth(str) - 5;
   }

   public static final int getOffsetPx() {
      return offsetPx;
   }

   public void renderString4(String str, int value) {
      
      
      
      if (!ZeroDayClient.minigameServerState.active101) {
         this.renderString2(
            str,
            (double)((int)((this.getIndex() - 2) / this.resolveDistance(ZeroDayClient.minigameServerState.count8))),
            (double)value
         );
      } else {
         this.renderString8(str, 2.0, value);
      }
   }

   public void renderIndex4(int value) {
      
      
      
      
      
      GlStateManager.disableLighting();
      GlStateManager.enableAlpha();
      Tessellator tessellator3 = Tessellator.getInstance();
      WorldRenderer worldRenderer3 = tessellator3.getWorldRenderer();
      this.minecraft.getTextureManager().bindTexture(optionsBackground);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      
      worldRenderer3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer3.pos(0.0, this.getIndex2(), 0.0).tex(0.0, this.getIndex2() / 32.0F + value).color(64, 64, 64, 255).endVertex();
      worldRenderer3.pos(this.getIndex(), this.getIndex2(), 0.0)
         .tex(this.getIndex() / 32.0F, this.getIndex2() / 32.0F + value)
         .color(64, 64, 64, 255)
         .endVertex();
      worldRenderer3.pos(this.getIndex(), 0.0, 0.0)
         .tex(this.getIndex() / 32.0F, value)
         .color(64, 64, 64, 255)
         .endVertex();
      worldRenderer3.pos(0.0, 0.0, 0.0).tex(0.0, value).color(64, 64, 64, 255).endVertex();
      tessellator3.draw();
   }

   public FontRenderer getFontRenderer() {
      return this.fontRenderer;
   }

   public void renderString5(String str, double posX, double posY, double posZ) {
      
      
      GL11.glPushMatrix();
      GL11.glScaled(posZ, posZ, posZ);
      this.processFontRenderer2(this.fontRenderer, str, (int)(posX / posZ), (int)(posY / posZ), 16777215);
      GL11.glPopMatrix();
   }

   public void renderItemStack(ItemStack stack, float amountF, float amountF2) {
      
      
      
      
      
      RenderHelper.enableGUIStandardItemLighting();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.renderItem.processFontRenderer(this.fontRenderer, stack, amountF, amountF2, null);
      this.renderItem.processItemStack3(stack, amountF, amountF2 + 1.0F);
      this.renderItem.processItemStack3(stack, amountF, amountF2 - 1.0F);
      this.renderItem.processItemStack3(stack, amountF + 1.0F, amountF2);
      this.renderItem.processItemStack3(stack, amountF - 1.0F, amountF2);
      this.renderItem.processItemStack(stack, amountF, amountF2);
      this.renderItem.processFontRenderer2(this.fontRenderer, stack, amountF, amountF2, null);
      GlStateManager.disableLighting();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public List<String> resolveList2(String str, int value) {
      Entity[] entityArr = null;
      ArrayList list = new ArrayList((str.length() + value - 1) / value);
      Entity[] entityArr2 = entityArr;
      int value2 = 0;
      ArrayList list2;
      if (value2 >= str.length()) {
         list2 = list;
         if (entityArr2 == null) {
            return list;
         }
      } else {
         list2 = list;
      }

      while (true) {
         list2.add(str.substring(value2, Math.min(str.length(), value2 + value)));
         value2 += value;
         if (value2 >= str.length()) {
            list2 = list;
            return list;
         } else {
            list2 = list;
         }
      }
   }

   public void renderString6(String str, int value) {
      
      
      
      this.renderString8(str, this.getIndex() - this.resolveIndex2(str) - 2, value);
   }

   public int resolveIndex(String str) {
      
      
      return this.fontRenderer.getStringWidth(str) - 2;
   }

   public void renderItemStack2(ItemStack stack2, float amountF, float amountF2) {
      
      
      
      RenderHelper.enableGUIStandardItemLighting();
      this.renderItem.processItemStack(stack2, amountF, amountF2);
      this.renderItem.processFontRenderer3(this.fontRenderer, stack2, amountF, amountF2);
      GlStateManager.disableLighting();
   }

   public void renderString7(String str, int value) {
      
      
      
      if (ZeroDayClient.minigameServerState.active101) {
         this.renderString2(str, (double)(this.getIndex() - 2), (double)value);
      } else {
         this.renderString8(str, 2.0, value);
      }
   }

   public void renderItemStack3(ItemStack stack3, double amountD, double amountD2, String str) {
      
      
      
      RenderHelper.enableGUIStandardItemLighting();
      this.renderItem.processItemStack(stack3, (int)amountD, (int)amountD2);
      this.renderItem.processFontRenderer2(this.fontRenderer, stack3, (int)amountD, (int)amountD2, str);
      GlStateManager.disableLighting();
   }

   public void renderString8(String str, double amountD, double amountD2) {
      
      
      this.processFontRenderer(this.fontRenderer, str, (int)amountD, (int)amountD2, 16777215);
   }

   public void renderString9(String str, double posX, double posY, double posZ) {
      
      
      
      GL11.glPushMatrix();
      GL11.glScaled(posZ, posZ, posZ);
      this.fontRenderer
         .computeIntFromString(
            str, (int)(posX / posZ - this.fontRenderer.getStringWidth(str) / 2), (int)(posY / posZ), 16777215
         );
      GL11.glPopMatrix();
   }

   public void renderIndex5(int value, int value2) {
      
      
      
      
      
      Tessellator tessellator4 = Tessellator.getInstance();
      WorldRenderer worldRenderer4 = tessellator4.getWorldRenderer();
      this.minecraft.getTextureManager().bindTexture(Gui.optionsBackground);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      
      worldRenderer4.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer4.pos(0.0, value2, 0.0).tex(0.0, value2 / 32.0F).color(64, 64, 64, 255).endVertex();
      worldRenderer4.pos(0 + this.getIndex(), value2, 0.0)
         .tex(this.getIndex() / 32.0F, value2 / 32.0F)
         .color(64, 64, 64, 255)
         .endVertex();
      worldRenderer4.pos(0 + this.getIndex(), value, 0.0)
         .tex(this.getIndex() / 32.0F, value / 32.0F)
         .color(64, 64, 64, 255)
         .endVertex();
      worldRenderer4.pos(0.0, value, 0.0).tex(0.0, value / 32.0F).color(64, 64, 64, 255).endVertex();
      tessellator4.draw();
   }

   public void renderIndex6(int left, int top, int right, int bottom) {
      
      
      
      
      
      
      

      try {
         GlStateManager.disableLighting();
         GlStateManager.enableAlpha();
         Tessellator tessellator5 = Tessellator.getInstance();
         WorldRenderer worldRenderer5 = tessellator5.getWorldRenderer();
         this.minecraft.getTextureManager().bindTexture(Gui.optionsBackground);
         
         processInt14(left, top, right, bottom, Integer.MIN_VALUE);
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
         GlStateManager.disableAlpha();
         GlStateManager.shadeModel(7425);
         GlStateManager.disableDepth();
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
         GlStateManager.disableAlpha();
         GlStateManager.shadeModel(7425);
         GlStateManager.enableTexture2D();
         worldRenderer5.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
         worldRenderer5.pos(left, top + 4, 0.0).tex(0.0, 1.0).color(0, 0, 0, 0).endVertex();
         worldRenderer5.pos(right, top + 4, 0.0).tex(1.0, 1.0).color(0, 0, 0, 0).endVertex();
         worldRenderer5.pos(right, top, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).endVertex();
         worldRenderer5.pos(left, top, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).endVertex();
         tessellator5.draw();
         worldRenderer5.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
         worldRenderer5.pos(left, bottom, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).endVertex();
         worldRenderer5.pos(right, bottom, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).endVertex();
         worldRenderer5.pos(right, bottom - 4, 0.0).tex(1.0, 0.0).color(0, 0, 0, 0).endVertex();
         worldRenderer5.pos(left, bottom - 4, 0.0).tex(0.0, 0.0).color(0, 0, 0, 0).endVertex();
         tessellator5.draw();
         GlStateManager.shadeModel(7424);
         GlStateManager.enableAlpha();
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }

   public void renderString10(String str, double posX, double posY, double posZ) {
      
      
      GL11.glPushMatrix();
      GL11.glScaled(posZ, posZ, posZ);
      this.processFontRenderer(this.fontRenderer, str, (int)(posX / posZ), (int)(posY / posZ), 16777215);
      GL11.glPopMatrix();
   }

   public void renderDistance3(double srcX, double srcY, double srcZ, double destX, double destY, double destZ) {
      
      
      GL11.glPushMatrix();
      double amountD = destY / srcZ;
      double amountD2 = destZ / destX;
      GL11.glScaled(amountD, amountD2, 0.0);
      this.renderDistance4(srcX / amountD, srcY / amountD2, srcX / amountD + srcZ, srcY / amountD2 + destX);
      GL11.glPopMatrix();
   }

   public void renderItemStack4(ItemStack stack4, int value, int value2) {
      
      
      
      GL11.glPushMatrix();
      GL11.glTranslated((100 - ZeroDayClient.minigameServerState.count8) / 5, 0.0, 0.0);
      RenderHelper.enableGUIStandardItemLighting();
      this.renderItem.processItemStack(stack4, value, value2);
      this.renderItem.processFontRenderer3(this.fontRenderer, stack4, value, value2);
      GlStateManager.disableLighting();
      GL11.glPopMatrix();
   }

   public void renderString11(String str, int value) {
      
      
      
      if (ZeroDayClient.minigameServerState.active101) {
         this.renderString2(
            str,
            (double)((int)((this.getIndex() - 2) / this.resolveDistance(ZeroDayClient.minigameServerState.count8))),
            (double)value
         );
      } else {
         this.renderString8(str, 2.0, value);
      }
   }

   public String transformString(String str, int value) {
      
      
      return str == null ? str : this.fontRenderer.trimStringToWidth(str, value, false);
   }

   public int resolveIndex2(String str) {
      
      
      return this.fontRenderer.getStringWidth(str);
   }

   public double resolveDistance(int value) {
      int value2 = value;
      if (value < 50) {
         value2 = 25 + value / 2;
      }

      return value2 * (0.02);
   }

   public void renderDistance4(double left, double top, double right, double bottom) {
      
      
      
      
      double amountD = 0.0;
      double amountD2 = 0.0;
      double amountD3 = right - left;
      double amountD4 = bottom - top;
      float amountF = 0.00390625F;
      float amountF2 = 0.00390625F;
      Tessellator tessellator6 = Tessellator.getInstance();
      WorldRenderer worldRenderer6 = tessellator6.getWorldRenderer();
      worldRenderer6.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer6.pos(left + (0.0), top + amountD4, this.zLevel).tex((float)(amountD + (0.0)) * amountF, (float)(amountD2 + amountD4) * amountF2).endVertex();
      worldRenderer6.pos(left + amountD3, top + amountD4, this.zLevel).tex((float)(amountD + amountD3) * amountF, (float)(amountD2 + amountD4) * amountF2).endVertex();
      worldRenderer6.pos(left + amountD3, top + (0.0), this.zLevel).tex((float)(amountD + amountD3) * amountF, (float)(amountD2 + (0.0)) * amountF2).endVertex();
      worldRenderer6.pos(left + (0.0), top + (0.0), this.zLevel)
         .tex((float)(amountD + (0.0)) * amountF, (float)(amountD2 + (0.0)) * amountF2)
         .endVertex();
      tessellator6.draw();
   }

   public void renderDistance5(double srcX, double srcY, double srcZ, double destX, double destY, double destZ) {
      
      
      
      
      float amountF = 0.00390625F;
      float amountF2 = 0.00390625F;
      Tessellator tessellator7 = Tessellator.getInstance();
      WorldRenderer worldRenderer7 = tessellator7.getWorldRenderer();
      worldRenderer7.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldRenderer7.pos(srcX + (0.0), srcY + destZ, this.zLevel).tex((float)(srcZ + (0.0)) * amountF, (float)(destX + destZ) * amountF2).endVertex();
      worldRenderer7.pos(srcX + destY, srcY + destZ, this.zLevel).tex((float)(srcZ + destY) * amountF, (float)(destX + destZ) * amountF2).endVertex();
      worldRenderer7.pos(srcX + destY, srcY + (0.0), this.zLevel).tex((float)(srcZ + destY) * amountF, (float)(destX + (0.0)) * amountF2).endVertex();
      worldRenderer7.pos(srcX + (0.0), srcY + (0.0), this.zLevel)
         .tex((float)(srcZ + (0.0)) * amountF, (float)(destX + (0.0)) * amountF2)
         .endVertex();
      tessellator7.draw();
   }

   public static final void renderIndex7(int posX, int posY, int posZ, float amountF, float amountF2, int value, int value2, EntityLivingBase living) {
      
      
      GlStateManager.disableColorMaterial();
      GlStateManager.pushMatrix();
      GlStateManager.translate(posX, posY, 50.0F);
      GlStateManager.scale(-posZ - 30.0F, posZ + 30.0F, posZ);
      GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
      float renderYawOffset = living.renderYawOffset;
      float yaw = living.rotationYaw;
      float pitch = living.rotationPitch;
      float prevRotationYawHead = living.prevRotationYawHead;
      float rotationYawHead = living.rotationYawHead;
      GlStateManager.rotate(135.0F, 0.0F, 1.0F, 0.0F);
      RenderHelper.enableStandardItemLighting();
      GlStateManager.rotate(-135.0F + value, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(value2, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate(-((float)Math.atan(amountF2 / 40.0F)) * 20.0F, 1.0F, 0.0F, 0.0F);
      living.renderYawOffset = (float)Math.atan(amountF / 40.0F) * 20.0F;
      living.rotationYaw = (float)Math.atan(amountF / 40.0F) * 40.0F;
      living.rotationPitch = -((float)Math.atan(amountF2 / 40.0F)) * 20.0F;
      living.rotationYawHead = living.rotationYaw;
      living.prevRotationYawHead = living.rotationYaw;
      GlStateManager.translate(0.0F, 0.0F, 0.0F);
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      renderManager.setPlayerViewY(180.0F);
      renderManager.setRenderShadow(false);
      renderManager.renderEntityWithPosYaw(living, 0.0, value2 == 0 ? 0.0 : (-1.0), 0.0, 0.0F, 1.0F);
      renderManager.setRenderShadow(true);
      living.renderYawOffset = renderYawOffset;
      living.rotationYaw = yaw;
      living.rotationPitch = pitch;
      living.prevRotationYawHead = prevRotationYawHead;
      living.rotationYawHead = rotationYawHead;
      GlStateManager.popMatrix();
      RenderHelper.disableStandardItemLighting();
      GlStateManager.disableRescaleNormal();
      GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
      GlStateManager.disableTexture2D();
      GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
   }

   public int getIndex2() {
      ScaledResolution scaledRes4 = new ScaledResolution(this.minecraft);
      return scaledRes4.getScaledHeight();
   }

   public static final void handleIndex(int value, int value2) {
      if (value != 0 || value2 != 0) {
         offsetPx2 = value;
         offsetPx = value2;
      }
   }
}
