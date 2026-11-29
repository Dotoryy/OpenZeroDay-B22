package net.minecraft.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class Gui
{
    public static final ResourceLocation optionsBackground = new ResourceLocation("textures/gui/options_background.png");
    public static final ResourceLocation statIcons = new ResourceLocation("textures/gui/container/stats_icons.png");
    public static final ResourceLocation icons = new ResourceLocation("textures/gui/icons.png");
    public static Gui gui = new Gui();
    public float zLevel;

    protected void drawHorizontalLine(int startX, int endX, int y, int color)
    {
        if (endX < startX)
        {
            int swap = startX;
            startX = endX;
            endX = swap;
        }

        drawRect(startX, y, endX + 1, y + 1, color);
    }

    protected void drawVerticalLine(int x, int startY, int endY, int color)
    {
        if (endY < startY)
        {
            int swap = startY;
            startY = endY;
            endY = swap;
        }

        drawRect(x, startY + 1, x + 1, endY, color);
    }

    public void processInt12(int x, int startY, int endY, int color)
    {
        if (endY < startY)
        {
            int swap = startY;
            startY = endY;
            endY = swap;
        }

        processInt14(x, startY + 1, x + 1, endY, color);
    }

    public void processInt13(int startX, int endX, int y, int color)
    {
        if (endX < startX)
        {
            int swap = startX;
            startX = endX;
            endX = swap;
        }

        processInt14(startX, y, endX + 1, y + 1, color);
    }

    public static void drawRect(int left, int top, int right, int bottom, int color)
    {
        if (left < right)
        {
            int swapX = left;
            left = right;
            right = swapX;
        }

        if (top < bottom)
        {
            int swapY = top;
            top = bottom;
            bottom = swapY;
        }

        float alpha = (float)(color >> 24 & 255) / 255.0F;
        float red = (float)(color >> 16 & 255) / 255.0F;
        float green = (float)(color >> 8 & 255) / 255.0F;
        float blue = (float)(color & 255) / 255.0F;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(red, green, blue, alpha);
        worldrenderer.begin(7, DefaultVertexFormats.POSITION);
        worldrenderer.pos((double)left, (double)bottom, 0.0D).endVertex();
        worldrenderer.pos((double)right, (double)bottom, 0.0D).endVertex();
        worldrenderer.pos((double)right, (double)top, 0.0D).endVertex();
        worldrenderer.pos((double)left, (double)top, 0.0D).endVertex();
        tessellator.draw();
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    public static final void processInt14(int left, int top, int right, int bottom, int color)
    {
        if (left < right)
        {
            int swapX = left;
            left = right;
            right = swapX;
        }

        if (top < bottom)
        {
            int swapY = top;
            top = bottom;
            bottom = swapY;
        }

        float alpha = (float)(color >> 24 & 255) / 255.0F;
        float red = (float)(color >> 16 & 255) / 255.0F;
        float green = (float)(color >> 8 & 255) / 255.0F;
        float blue = (float)(color & 255) / 255.0F;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(red, green, blue, alpha);
        worldrenderer.begin(7, DefaultVertexFormats.POSITION);
        worldrenderer.pos((double)left, (double)bottom, 0.0D).endVertex();
        worldrenderer.pos((double)right, (double)bottom, 0.0D).endVertex();
        worldrenderer.pos((double)right, (double)top, 0.0D).endVertex();
        worldrenderer.pos((double)left, (double)top, 0.0D).endVertex();
        tessellator.draw();
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    public static final void processDouble9(double left, double top, double right, double bottom, int color)
    {
        if (left < right)
        {
            double swapX = left;
            left = right;
            right = swapX;
        }

        if (top < bottom)
        {
            double swapY = top;
            top = bottom;
            bottom = swapY;
        }

        float alpha = (float)(color >> 24 & 255) / 255.0F;
        float red = (float)(color >> 16 & 255) / 255.0F;
        float green = (float)(color >> 8 & 255) / 255.0F;
        float blue = (float)(color & 255) / 255.0F;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(red, green, blue, alpha);
        worldrenderer.begin(7, DefaultVertexFormats.POSITION);
        worldrenderer.pos(left, bottom, 0.0D).endVertex();
        worldrenderer.pos(right, bottom, 0.0D).endVertex();
        worldrenderer.pos(right, top, 0.0D).endVertex();
        worldrenderer.pos(left, top, 0.0D).endVertex();
        tessellator.draw();
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    public static final void processFloat6(float x, float y, float width, float height, int color)
    {
        processDouble9((double)x, (double)y, (double)(x + width), (double)(y + height), color);
    }

    public static final void processDouble11(double x1, double y1, double x2, double y2, double x3, double y3, double x4, double y4, int color)
    {
        float alpha = (float)(color >> 24 & 255) / 255.0F;
        float red = (float)(color >> 16 & 255) / 255.0F;
        float green = (float)(color >> 8 & 255) / 255.0F;
        float blue = (float)(color & 255) / 255.0F;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(red, green, blue, alpha);
        worldrenderer.begin(7, DefaultVertexFormats.POSITION);
        worldrenderer.pos(x1, y1, 0.0D).endVertex();
        worldrenderer.pos(x3, y3, 0.0D).endVertex();
        worldrenderer.pos(x4, y4, 0.0D).endVertex();
        worldrenderer.pos(x2, y2, 0.0D).endVertex();
        tessellator.draw();
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    public static final void processInt15(int left, int top, int right, int bottom, int color)
    {
        processInt14(left, top, left + 3, bottom, color);
        processInt14(left + 3, top, right, top + 3, color);
        processInt14(right - 3, top + 3, right, bottom, color);
        processInt14(left + 3, bottom - 3, right - 3, bottom, color);
        processInt14(left, top, left + 1, bottom, color);
        processInt14(left + 1, top, right, top + 1, color);
        processInt14(right - 1, top + 1, right, bottom, color);
        processInt14(left + 1, bottom - 1, right - 1, bottom, color);
        processInt14(left + 3, top + 4, left + 4, bottom - 3, -870309856);
        processInt14(left + 3, top + 3, right - 3, top + 4, -870309856);
        processInt14(right - 4, top + 4, right - 3, bottom - 3, -870309856);
        processInt14(left + 4, bottom - 4, right - 4, bottom - 3, -870309856);
        processInt14(left + 4, top + 4, right - 4, bottom - 4, color);
    }

    public void drawGradientRect(int left, int top, int right, int bottom, int startColor, int endColor)
    {
        float startAlpha = (float)(startColor >> 24 & 255) / 255.0F;
        float startRed = (float)(startColor >> 16 & 255) / 255.0F;
        float startGreen = (float)(startColor >> 8 & 255) / 255.0F;
        float startBlue = (float)(startColor & 255) / 255.0F;
        float endAlpha = (float)(endColor >> 24 & 255) / 255.0F;
        float endRed = (float)(endColor >> 16 & 255) / 255.0F;
        float endGreen = (float)(endColor >> 8 & 255) / 255.0F;
        float endBlue = (float)(endColor & 255) / 255.0F;
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.disableAlpha();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.shadeModel(7425);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
        worldrenderer.pos((double)right, (double)top, (double)this.zLevel).color(startRed, startGreen, startBlue, startAlpha).endVertex();
        worldrenderer.pos((double)left, (double)top, (double)this.zLevel).color(startRed, startGreen, startBlue, startAlpha).endVertex();
        worldrenderer.pos((double)left, (double)bottom, (double)this.zLevel).color(endRed, endGreen, endBlue, endAlpha).endVertex();
        worldrenderer.pos((double)right, (double)bottom, (double)this.zLevel).color(endRed, endGreen, endBlue, endAlpha).endVertex();
        tessellator.draw();
        GlStateManager.shadeModel(7424);
        GlStateManager.disableBlend();
        GlStateManager.enableAlpha();
        GlStateManager.enableTexture2D();
    }

    public void processDouble8(double left, double top, double right, double bottom, int topLeftColor, int topRightColor, int bottomLeftColor, int bottomRightColor)
    {
        float tlAlpha = (float)(topLeftColor >> 24 & 255) / 255.0F;
        float tlRed = (float)(topLeftColor >> 16 & 255) / 255.0F;
        float tlGreen = (float)(topLeftColor >> 8 & 255) / 255.0F;
        float tlBlue = (float)(topLeftColor & 255) / 255.0F;
        float trAlpha = (float)(topRightColor >> 24 & 255) / 255.0F;
        float trRed = (float)(topRightColor >> 16 & 255) / 255.0F;
        float trGreen = (float)(topRightColor >> 8 & 255) / 255.0F;
        float trBlue = (float)(topRightColor & 255) / 255.0F;
        float blAlpha = (float)(bottomLeftColor >> 24 & 255) / 255.0F;
        float blRed = (float)(bottomLeftColor >> 16 & 255) / 255.0F;
        float blGreen = (float)(bottomLeftColor >> 8 & 255) / 255.0F;
        float blBlue = (float)(bottomLeftColor & 255) / 255.0F;
        float brAlpha = (float)(bottomRightColor >> 24 & 255) / 255.0F;
        float brRed = (float)(bottomRightColor >> 16 & 255) / 255.0F;
        float brGreen = (float)(bottomRightColor >> 8 & 255) / 255.0F;
        float brBlue = (float)(bottomRightColor & 255) / 255.0F;
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.disableAlpha();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.shadeModel(7425);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
        worldrenderer.pos(right, top, (double)this.zLevel).color(trRed, trGreen, trBlue, trAlpha).endVertex();
        worldrenderer.pos(left, top, (double)this.zLevel).color(tlRed, tlGreen, tlBlue, tlAlpha).endVertex();
        worldrenderer.pos(left, bottom, (double)this.zLevel).color(blRed, blGreen, blBlue, blAlpha).endVertex();
        worldrenderer.pos(right, bottom, (double)this.zLevel).color(brRed, brGreen, brBlue, brAlpha).endVertex();
        tessellator.draw();
        GlStateManager.shadeModel(7424);
        GlStateManager.disableBlend();
        GlStateManager.enableAlpha();
        GlStateManager.enableTexture2D();
    }

    public void drawCenteredString(FontRenderer fontRendererIn, String text, int x, int y, int color)
    {
        fontRendererIn.drawStringWithShadow(text, (float)(x - fontRendererIn.getStringWidth(text) / 2), (float)y, color);
    }

    public void drawString(FontRenderer fontRendererIn, String text, int x, int y, int color)
    {
        fontRendererIn.drawStringWithShadow(text, (float)x, (float)y, color);
    }

    public void processFontRenderer(FontRenderer fontRendererIn, String text, float x, float y, int color)
    {
        fontRendererIn.drawStringWithShadow(text, x, y, color);
    }

    public void processFontRenderer2(FontRenderer fontRendererIn, String text, float x, float y, int color)
    {
        fontRendererIn.drawStringWithShadow(text, x - (float)(fontRendererIn.getStringWidth(text) / 2), y, color);
    }

    public void drawTexturedModalRect(int x, int y, int textureX, int textureY, int width, int height)
    {
        float scaleX = 0.00390625F;
        float scaleY = 0.00390625F;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos((double)(x + 0), (double)(y + height), (double)this.zLevel).tex((double)((float)(textureX + 0) * scaleX), (double)((float)(textureY + height) * scaleY)).endVertex();
        worldrenderer.pos((double)(x + width), (double)(y + height), (double)this.zLevel).tex((double)((float)(textureX + width) * scaleX), (double)((float)(textureY + height) * scaleY)).endVertex();
        worldrenderer.pos((double)(x + width), (double)(y + 0), (double)this.zLevel).tex((double)((float)(textureX + width) * scaleX), (double)((float)(textureY + 0) * scaleY)).endVertex();
        worldrenderer.pos((double)(x + 0), (double)(y + 0), (double)this.zLevel).tex((double)((float)(textureX + 0) * scaleX), (double)((float)(textureY + 0) * scaleY)).endVertex();
        tessellator.draw();
    }

    public void drawTexturedModalRect(float xCoord, float yCoord, int minU, int minV, int maxU, int maxV)
    {
        float scaleX = 0.00390625F;
        float scaleY = 0.00390625F;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos((double)(xCoord + 0.0F), (double)(yCoord + (float)maxV), (double)this.zLevel).tex((double)((float)(minU + 0) * scaleX), (double)((float)(minV + maxV) * scaleY)).endVertex();
        worldrenderer.pos((double)(xCoord + (float)maxU), (double)(yCoord + (float)maxV), (double)this.zLevel).tex((double)((float)(minU + maxU) * scaleX), (double)((float)(minV + maxV) * scaleY)).endVertex();
        worldrenderer.pos((double)(xCoord + (float)maxU), (double)(yCoord + 0.0F), (double)this.zLevel).tex((double)((float)(minU + maxU) * scaleX), (double)((float)(minV + 0) * scaleY)).endVertex();
        worldrenderer.pos((double)(xCoord + 0.0F), (double)(yCoord + 0.0F), (double)this.zLevel).tex((double)((float)(minU + 0) * scaleX), (double)((float)(minV + 0) * scaleY)).endVertex();
        tessellator.draw();
    }

    public void drawTexturedModalRect(int xCoord, int yCoord, TextureAtlasSprite textureSprite, int widthIn, int heightIn)
    {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos((double)(xCoord + 0), (double)(yCoord + heightIn), (double)this.zLevel).tex((double)textureSprite.getMinU(), (double)textureSprite.getMaxV()).endVertex();
        worldrenderer.pos((double)(xCoord + widthIn), (double)(yCoord + heightIn), (double)this.zLevel).tex((double)textureSprite.getMaxU(), (double)textureSprite.getMaxV()).endVertex();
        worldrenderer.pos((double)(xCoord + widthIn), (double)(yCoord + 0), (double)this.zLevel).tex((double)textureSprite.getMaxU(), (double)textureSprite.getMinV()).endVertex();
        worldrenderer.pos((double)(xCoord + 0), (double)(yCoord + 0), (double)this.zLevel).tex((double)textureSprite.getMinU(), (double)textureSprite.getMinV()).endVertex();
        tessellator.draw();
    }

    public void processDouble7(double x, double y, double textureX, double textureY, double width, double height)
    {
        float scaleX = 0.00390625F;
        float scaleY = 0.00390625F;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos(x, y + height, (double)this.zLevel).tex((double)((float)textureX * scaleX), (double)((float)(textureY + height) * scaleY)).endVertex();
        worldrenderer.pos(x + width, y + height, (double)this.zLevel).tex((double)((float)(textureX + width) * scaleX), (double)((float)(textureY + height) * scaleY)).endVertex();
        worldrenderer.pos(x + width, y, (double)this.zLevel).tex((double)((float)(textureX + width) * scaleX), (double)((float)textureY * scaleY)).endVertex();
        worldrenderer.pos(x, y, (double)this.zLevel).tex((double)((float)textureX * scaleX), (double)((float)textureY * scaleY)).endVertex();
        tessellator.draw();
    }

    public static void drawModalRectWithCustomSizedTexture(int x, int y, float u, float v, int width, int height, float textureWidth, float textureHeight)
    {
        float invWidth = 1.0F / textureWidth;
        float invHeight = 1.0F / textureHeight;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos((double)x, (double)(y + height), 0.0D).tex((double)(u * invWidth), (double)((v + (float)height) * invHeight)).endVertex();
        worldrenderer.pos((double)(x + width), (double)(y + height), 0.0D).tex((double)((u + (float)width) * invWidth), (double)((v + (float)height) * invHeight)).endVertex();
        worldrenderer.pos((double)(x + width), (double)y, 0.0D).tex((double)((u + (float)width) * invWidth), (double)(v * invHeight)).endVertex();
        worldrenderer.pos((double)x, (double)y, 0.0D).tex((double)(u * invWidth), (double)(v * invHeight)).endVertex();
        tessellator.draw();
    }

    public static final void processDouble10(double x, double y, double u, double v, double width, double height, double textureWidth, double textureHeight)
    {
        double invWidth = 1.0D / textureWidth;
        double invHeight = 1.0D / textureHeight;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos(x, y + height, 0.0D).tex(u * invWidth, (v + (double)((float)height)) * invHeight).endVertex();
        worldrenderer.pos(x + width, y + height, 0.0D).tex((u + (double)((float)width)) * invWidth, (v + (double)((float)height)) * invHeight).endVertex();
        worldrenderer.pos(x + width, y, 0.0D).tex((u + (double)((float)width)) * invWidth, v * invHeight).endVertex();
        worldrenderer.pos(x, y, 0.0D).tex(u * invWidth, v * invHeight).endVertex();
        tessellator.draw();
    }

    public static void drawScaledCustomSizeModalRect(int x, int y, float u, float v, int uWidth, int vHeight, int width, int height, float tileWidth, float tileHeight)
    {
        float invTileWidth = 1.0F / tileWidth;
        float invTileHeight = 1.0F / tileHeight;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos((double)x, (double)(y + height), 0.0D).tex((double)(u * invTileWidth), (double)((v + (float)vHeight) * invTileHeight)).endVertex();
        worldrenderer.pos((double)(x + width), (double)(y + height), 0.0D).tex((double)((u + (float)uWidth) * invTileWidth), (double)((v + (float)vHeight) * invTileHeight)).endVertex();
        worldrenderer.pos((double)(x + width), (double)y, 0.0D).tex((double)((u + (float)uWidth) * invTileWidth), (double)(v * invTileHeight)).endVertex();
        worldrenderer.pos((double)x, (double)y, 0.0D).tex((double)(u * invTileWidth), (double)(v * invTileHeight)).endVertex();
        tessellator.draw();
    }

    public static final void processFloat7(float x, float y, float u, float v, int uWidth, int vHeight, int width, int height, float tileWidth, float tileHeight)
    {
        float invTileWidth = 1.0F / tileWidth;
        float invTileHeight = 1.0F / tileHeight;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldrenderer.pos((double)x, (double)(y + (float)height), 0.0D).tex((double)(u * invTileWidth), (double)((v + (float)vHeight) * invTileHeight)).endVertex();
        worldrenderer.pos((double)(x + (float)width), (double)(y + (float)height), 0.0D).tex((double)((u + (float)uWidth) * invTileWidth), (double)((v + (float)vHeight) * invTileHeight)).endVertex();
        worldrenderer.pos((double)(x + (float)width), (double)y, 0.0D).tex((double)((u + (float)uWidth) * invTileWidth), (double)(v * invTileHeight)).endVertex();
        worldrenderer.pos((double)x, (double)y, 0.0D).tex((double)(u * invTileWidth), (double)(v * invTileHeight)).endVertex();
        tessellator.draw();
    }
}
