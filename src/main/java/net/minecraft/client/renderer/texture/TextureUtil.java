package net.minecraft.client.renderer.texture;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.IntBuffer;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.Mipmaps;
import net.optifine.reflect.Reflector;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL12;

public class TextureUtil
{
    private static final Logger logger = LogManager.getLogger();
    private static final IntBuffer dataBuffer = GLAllocation.createDirectIntBuffer(4194304);
    public static final DynamicTexture missingTexture = new DynamicTexture(16, 16);
    public static final int[] missingTextureData = missingTexture.getTextureData();
    private static final int[] mipmapBuffer;
    private static int[] dataArray = new int[4194304];

    public static int glGenTextures()
    {
        return GlStateManager.generateTexture();
    }

    public static void deleteTexture(int textureId)
    {
        GlStateManager.deleteTexture(textureId);
    }

    public static int uploadTextureImage(int value, BufferedImage bufferedImage)
    {
        return uploadTextureImageAllocate(value, bufferedImage, false, false);
    }

    public static void uploadTexture(int textureId, int[] valueArray, int value, int value2)
    {
        bindTexture(textureId);
        uploadTextureSub(0, valueArray, value, value2, 0, 0, false, false, false);
    }

    public static int[][] generateMipmapData(int value, int value2, int[][] valueArrayArray)
    {
        int[][] aint = new int[value + 1][];
        aint[0] = valueArrayArray[0];

        if (value > 0)
        {
            boolean flag = false;

            for (int i = 0; i < valueArrayArray[0].length; ++i)
            {
                if (valueArrayArray[0][i] >> 24 == 0)
                {
                    flag = true;
                    break;
                }
            }

            for (int l1 = 1; l1 <= value; ++l1)
            {
                if (valueArrayArray[l1] != null)
                {
                    aint[l1] = valueArrayArray[l1];
                }
                else
                {
                    int[] aint1 = aint[l1 - 1];
                    int[] aint2 = new int[aint1.length >> 2];
                    int j = value2 >> l1;
                    int k = aint2.length / j;
                    int l = j << 1;

                    for (int i1 = 0; i1 < j; ++i1)
                    {
                        for (int j1 = 0; j1 < k; ++j1)
                        {
                            int k1 = 2 * (i1 + j1 * l);
                            aint2[i1 + j1 * j] = blendColors(aint1[k1 + 0], aint1[k1 + 1], aint1[k1 + 0 + l], aint1[k1 + 1 + l], flag);
                        }
                    }

                    aint[l1] = aint2;
                }
            }
        }

        return aint;
    }

    private static int blendColors(int value, int value2, int value3, int value4, boolean enabled)
    {
        return Mipmaps.alphaBlend(value, value2, value3, value4);
    }

    private static int blendColorComponent(int value, int value2, int value3, int value4, int value5)
    {
        float f = (float)Math.pow((double)((float)(value >> value5 & 255) / 255.0F), 2.2D);
        float f1 = (float)Math.pow((double)((float)(value2 >> value5 & 255) / 255.0F), 2.2D);
        float f2 = (float)Math.pow((double)((float)(value3 >> value5 & 255) / 255.0F), 2.2D);
        float f3 = (float)Math.pow((double)((float)(value4 >> value5 & 255) / 255.0F), 2.2D);
        float f4 = (float)Math.pow((double)(f + f1 + f2 + f3) * 0.25D, 0.45454545454545453D);
        return (int)((double)f4 * 255.0D);
    }

    public static void uploadTextureMipmap(int[][] valueArrayArray, int value, int value2, int value3, int value4, boolean enabled, boolean enabled2)
    {
        for (int i = 0; i < valueArrayArray.length; ++i)
        {
            int[] aint = valueArrayArray[i];
            uploadTextureSub(i, aint, value >> i, value2 >> i, value3 >> i, value4 >> i, enabled, enabled2, valueArrayArray.length > 1);
        }
    }

    private static void uploadTextureSub(int value, int[] valueArray, int value2, int value3, int value4, int value5, boolean enabled, boolean enabled2, boolean enabled3)
    {
        int i = 4194304 / value2;
        setTextureBlurMipmap(enabled, enabled3);
        setTextureClamped(enabled2);
        int j;

        for (int k = 0; k < value2 * value3; k += value2 * j)
        {
            int l = k / value2;
            j = Math.min(i, value3 - l);
            int i1 = value2 * j;
            copyToBufferPos(valueArray, k, i1);
            GL11.glTexSubImage2D(GL11.GL_TEXTURE_2D, value, value4, value5 + l, value2, j, GL12.GL_BGRA, GL12.GL_UNSIGNED_INT_8_8_8_8_REV, (IntBuffer)dataBuffer);
        }
    }

    public static int uploadTextureImageAllocate(int value, BufferedImage bufferedImage, boolean enabled, boolean enabled2)
    {
        allocateTexture(value, bufferedImage.getWidth(), bufferedImage.getHeight());
        return uploadTextureImageSub(value, bufferedImage, 0, 0, enabled, enabled2);
    }

    public static void allocateTexture(int posX, int posY, int posZ)
    {
        allocateTextureImpl(posX, 0, posY, posZ);
    }

    public static void allocateTextureImpl(int value, int value2, int value3, int value4)
    {
        Object object = TextureUtil.class;

        if (Reflector.SplashScreen.exists())
        {
            object = Reflector.SplashScreen.getTargetClass();
        }

        synchronized (object)
        {
            deleteTexture(value);
            bindTexture(value);
        }

        if (value2 >= 0)
        {
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL12.GL_TEXTURE_MAX_LEVEL, value2);
            GL11.glTexParameterf(GL11.GL_TEXTURE_2D, GL12.GL_TEXTURE_MIN_LOD, 0.0F);
            GL11.glTexParameterf(GL11.GL_TEXTURE_2D, GL12.GL_TEXTURE_MAX_LOD, (float)value2);
            GL11.glTexParameterf(GL11.GL_TEXTURE_2D, GL14.GL_TEXTURE_LOD_BIAS, 0.0F);
        }

        for (int i = 0; i <= value2; ++i)
        {
            GL11.glTexImage2D(GL11.GL_TEXTURE_2D, i, GL11.GL_RGBA, value3 >> i, value4 >> i, 0, GL12.GL_BGRA, GL12.GL_UNSIGNED_INT_8_8_8_8_REV, (IntBuffer)((IntBuffer)null));
        }
    }

    public static int uploadTextureImageSub(int textureId, BufferedImage bufferedImage, int value, int value2, boolean enabled, boolean enabled2)
    {
        bindTexture(textureId);
        uploadTextureImageSubImpl(bufferedImage, value, value2, enabled, enabled2);
        return textureId;
    }

    private static void uploadTextureImageSubImpl(BufferedImage bufferedImage, int value, int value2, boolean enabled, boolean enabled2)
    {
        int i = bufferedImage.getWidth();
        int j = bufferedImage.getHeight();
        int k = 4194304 / i;
        int[] aint = dataArray;
        setTextureBlurred(enabled);
        setTextureClamped(enabled2);

        for (int l = 0; l < i * j; l += i * k)
        {
            int i1 = l / i;
            int j1 = Math.min(k, j - i1);
            int k1 = i * j1;
            bufferedImage.getRGB(0, i1, i, j1, aint, 0, i);
            copyToBuffer(aint, k1);
            GL11.glTexSubImage2D(GL11.GL_TEXTURE_2D, 0, value, value2 + i1, i, j1, GL12.GL_BGRA, GL12.GL_UNSIGNED_INT_8_8_8_8_REV, (IntBuffer)dataBuffer);
        }
    }

    public static void setTextureClamped(boolean textureClamped)
    {
        if (textureClamped)
        {
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
        }
        else
        {
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_REPEAT);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_REPEAT);
        }
    }

    private static void setTextureBlurred(boolean textureBlurred)
    {
        setTextureBlurMipmap(textureBlurred, false);
    }

    public static void setTextureBlurMipmap(boolean enabled, boolean enabled2)
    {
        if (enabled)
        {
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, enabled2 ? GL11.GL_LINEAR_MIPMAP_LINEAR : GL11.GL_LINEAR);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        }
        else
        {
            int i = Config.getMipmapType();
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, enabled2 ? i : GL11.GL_NEAREST);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
        }
    }

    private static void copyToBuffer(int[] valueArray, int value)
    {
        copyToBufferPos(valueArray, 0, value);
    }

    private static void copyToBufferPos(int[] valueArray, int value, int value2)
    {
        int[] aint = valueArray;

        if (Minecraft.getMinecraft().gameSettings.anaglyph)
        {
            aint = updateAnaglyph(valueArray);
        }

        dataBuffer.clear();
        dataBuffer.put(aint, value, value2);
        dataBuffer.position(0).limit(value2);
    }

    static void bindTexture(int value)
    {
        GlStateManager.bindTexture(value);
    }

    public static int[] readImageData(IResourceManager resourceManager, ResourceLocation imageLocation) throws IOException
    {
        BufferedImage bufferedimage = readBufferedImage(resourceManager.getResource(imageLocation).getInputStream());

        if (bufferedimage == null)
        {
            return null;
        }
        else
        {
            int i = bufferedimage.getWidth();
            int j = bufferedimage.getHeight();
            int[] aint = new int[i * j];
            bufferedimage.getRGB(0, 0, i, j, aint, 0, i);
            return aint;
        }
    }

    public static BufferedImage readBufferedImage(InputStream imageStream) throws IOException
    {
        if (imageStream == null)
        {
            return null;
        }
        else
        {
            BufferedImage bufferedimage;

            try
            {
                bufferedimage = ImageIO.read(imageStream);
            }
            finally
            {
                IOUtils.closeQuietly(imageStream);
            }

            return bufferedimage;
        }
    }

    public static int[] updateAnaglyph(int[] valueArray)
    {
        int[] aint = new int[valueArray.length];

        for (int i = 0; i < valueArray.length; ++i)
        {
            aint[i] = anaglyphColor(valueArray[i]);
        }

        return aint;
    }

    public static int anaglyphColor(int value)
    {
        int i = value >> 24 & 255;
        int j = value >> 16 & 255;
        int k = value >> 8 & 255;
        int l = value & 255;
        int i1 = (j * 30 + k * 59 + l * 11) / 100;
        int j1 = (j * 30 + k * 70) / 100;
        int k1 = (j * 30 + l * 70) / 100;
        return i << 24 | i1 << 16 | j1 << 8 | k1;
    }

    public static void processPixelValues(int[] valueArray, int value, int value2)
    {
        int[] aint = new int[value];
        int i = value2 / 2;

        for (int j = 0; j < i; ++j)
        {
            System.arraycopy(valueArray, j * value, aint, 0, value);
            System.arraycopy(valueArray, (value2 - 1 - j) * value, valueArray, j * value, value);
            System.arraycopy(aint, 0, valueArray, (value2 - 1 - j) * value, value);
        }
    }

    static
    {
        int i = -16777216;
        int j = -524040;
        int[] aint = new int[] { -524040, -524040, -524040, -524040, -524040, -524040, -524040, -524040};
        int[] aint1 = new int[] { -16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216};
        int k = aint.length;

        for (int l = 0; l < 16; ++l)
        {
            System.arraycopy(l < k ? aint : aint1, 0, missingTextureData, 16 * l, k);
            System.arraycopy(l < k ? aint1 : aint, 0, missingTextureData, 16 * l + k, k);
        }

        missingTexture.updateDynamicTexture();
        mipmapBuffer = new int[4];
    }
}
