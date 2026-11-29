package intent.zeroday.util;

import java.net.URI;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class GuiSpawnDesktopUtil {
   private static Logger logger = LogManager.getLogger();
   private static Minecraft minecraft = Minecraft.getMinecraft();

   public GuiSpawnDesktopUtil() {
   }

   public static final boolean canAcceptIndex(int value, int value2, GuiTextField guiTextField) {
      int value3 = value - guiTextField.xPosition;
      
      int value4 = value2 - guiTextField.yPosition;
      
      int value5 = value3;
      if (value3 >= 0 && value3 < guiTextField.getWidth() && value4 >= 0 && value4 < 20) {
            return true;
         }

         value5 = 0;

      return (((value5) & 1) != 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final void renderString(String str, int left, int top, int right, int bottom, int value) {
      
      
      
      
      
      if (str != null) {
         int value2 = right / 2 - left / 2;
         int value3 = bottom - value - top;
         int value4 = value3 + 5;
         GuiScreen.processInt14(value2, value3, value2 + left, value3 + top, 2130706432);
         List list = resolveList(str, left - 10);
         Iterator iter = list.iterator();
         if ((iter.hasNext())) {
            do {
               String str2 = (String)iter.next();
               minecraft.fontRendererObj.computeIntFromString(str2, value2 + 5, value4, 16777215);
               value4 += minecraft.fontRendererObj.FONT_HEIGHT;
            } while (iter.hasNext());
         }
      }
   }

   public static final void updateString(String str) {
      

      try {
         Class forName = Class.forName("java.awt.Desktop");
         Object invoke = forName.getMethod("getDesktop").invoke(null);
         forName.getMethod("browse", URI.class).invoke(invoke, new URI(str));
      } catch (Throwable err) {
         logger.error("Couldn't open link", err);
      }
   }

   public static final List resolveList(String replace, int value) {
      
      
      replace = replace.replace("\r", "");
      return minecraft.fontRendererObj.listFormattedStringToWidth(replace, value);
   }

   public static final void handleString(String str, int posX, int posY, int posZ) {
      
      
      renderString(str, 300, 100, posX, posY, posZ);
   }

   public static final void renderIndex(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      
      
      
      GlStateManager.disableLighting();
      GlStateManager.enableAlpha();
      GlStateManager.disableDepth();
      minecraft.getTextureManager().bindTexture(Gui.optionsBackground);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      float amountF = 32.0F;
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      int value = srcZ + srcX;
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer.pos(destX, value, 0.0).tex(0.0, value / amountF).color(64, 64, 64, 255).endVertex();
      worldRenderer.pos(destZ, value, 0.0).tex(destZ / amountF, value / amountF).color(64, 64, 64, 255).endVertex();
      worldRenderer.pos(destZ, srcZ, 0.0).tex(destZ / amountF, srcZ / amountF).color(64, 64, 64, 255).endVertex();
      worldRenderer.pos(destX, srcZ, 0.0).tex(0.0, srcZ / amountF).color(64, 64, 64, 255).endVertex();
      tessellator.draw();
      int value2 = destY - srcY;
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer.pos(destX, destY, 0.0).tex(0.0, destY / amountF).color(64, 64, 64, 255).endVertex();
      worldRenderer.pos(destZ, destY, 0.0).tex(destZ / amountF, destY / amountF).color(64, 64, 64, 255).endVertex();
      worldRenderer.pos(destZ, value2, 0.0).tex(destZ / amountF, value2 / amountF).color(64, 64, 64, 255).endVertex();
      worldRenderer.pos(destX, value2, 0.0).tex(0.0, value2 / amountF).color(64, 64, 64, 255).endVertex();
      tessellator.draw();
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
      GlStateManager.disableAlpha();
      GlStateManager.shadeModel(7425);
      GlStateManager.disableTexture2D();
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer.pos(destX, value + 4, 0.0).tex(0.0, 1.0).color(0, 0, 0, 0).endVertex();
      worldRenderer.pos(destZ, value + 4, 0.0).tex(1.0, 1.0).color(0, 0, 0, 0).endVertex();
      worldRenderer.pos(destZ, value, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).endVertex();
      worldRenderer.pos(destX, value, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).endVertex();
      tessellator.draw();
      worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer.pos(destX, value2, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).endVertex();
      worldRenderer.pos(destZ, value2, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).endVertex();
      worldRenderer.pos(destZ, value2 - 4, 0.0).tex(1.0, 0.0).color(0, 0, 0, 0).endVertex();
      worldRenderer.pos(destX, value2 - 4, 0.0).tex(0.0, 0.0).color(0, 0, 0, 0).endVertex();
      tessellator.draw();
      GlStateManager.enableTexture2D();
      GlStateManager.shadeModel(7424);
      GlStateManager.enableAlpha();
      GlStateManager.disableBlend();
   }

   public static final void renderString2(String str, int posX, int posY, int posZ) {
      
      
      minecraft.fontRendererObj.drawStringWithShadow(str, posX, posY, posZ);
   }

   public static final void renderIndex2(int left, int top, int right, int bottom) {
      
      
      
      
      
      GlStateManager.disableLighting();
      GlStateManager.enableAlpha();
      Tessellator tessellator2 = Tessellator.getInstance();
      WorldRenderer worldRenderer2 = tessellator2.getWorldRenderer();
      minecraft.getTextureManager().bindTexture(Gui.optionsBackground);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      float amountF = 32.0F;
      worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      worldRenderer2.pos(0.0, right, 0.0).tex(0.0F / amountF, right / amountF).color(32, 32, 32, 255).endVertex();
      worldRenderer2.pos(bottom, right, 0.0).tex(bottom / amountF, right / amountF).color(32, 32, 32, 255).endVertex();
      worldRenderer2.pos(bottom, left, 0.0).tex(bottom / amountF, left / amountF).color(32, 32, 32, 255).endVertex();
      worldRenderer2.pos(top, left, 0.0).tex(top / amountF, left / amountF).color(32, 32, 32, 255).endVertex();
      tessellator2.draw();
   }

   public static final void handleIndex(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      renderIndex2(srcZ, destX, destY, destZ);
      renderIndex(srcX, srcY, srcZ, destX, destY, destZ);
   }
}
