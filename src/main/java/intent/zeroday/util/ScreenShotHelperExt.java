package intent.zeroday.util;
import intent.zeroday.util.module.PickBlockChatComponent;


import java.io.Reader;
import java.io.OutputStream;
import java.awt.image.RenderedImage;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import intent.zeroday.command.CommandManager;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent.Action;
import net.minecraft.util.IChatComponent;
import org.apache.commons.codec.binary.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import intent.zeroday.command.impl.SelfdestructCommand;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class ScreenShotHelperExt extends Thread {
   private static Logger logger = LogManager.getLogger();
   private transient ByteBuffer byteBuffer;
   private static IntBuffer intBuffer;
   private transient int count;
   private static DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");
   private static int[] intValueArray;
   private transient File dataFile;
   private transient int count2;

   @Override
   public void run() {
      
      if (CommandManager.helpCommandBlurHelper.imgurUploadBooleanSetting.isEnabled()) {
         BufferedImage bufferedImage2 = new BufferedImage(this.count, this.count2, 1);
         int[] intValArr = ((DataBufferInt)bufferedImage2.getRaster().getDataBuffer()).getData();

         for (int idx = 0; idx < this.count; idx++) {
            for (int idx2 = 0; idx2 < this.count2; idx2++) {
               int value = this.byteBuffer.getInt((idx + this.count * idx2) * 4);
               intValArr[idx + this.count * (this.count2 - idx2 - 1)] = (value & 0xFF00)
                  + ((value & 0xFF) << 16)
                  + ((value & 0xFF0000) >> 16);
            }
         }

         try {
            ImageIO.write(bufferedImage2, "png", this.dataFile);
            this.writeFile(this.dataFile);
         } catch (IOException ioException) {
         }
      }
   }

   public void writeFile(File file4) {
      
      

      try {
         new PickBlockChatComponent()
            .resolvePickBlockChatComponent2("\u00a7r\u00a72[\u00a7aZeroDay\u00a72]\u00a7r ", EnumChatFormattingExt.STYLE_8)
            .resolvePickBlockChatComponent2("", EnumChatFormattingExt.STYLE_12)
            .resolvePickBlockChatComponent2("\u00a7rUploading screenshot to ", EnumChatFormattingExt.STYLE_3)
            .resolvePickBlockChatComponent2("\u00a7rimgur", EnumChatFormattingExt.STYLE_2)
            .resolvePickBlockChatComponent2("\u00a7r...", EnumChatFormattingExt.STYLE_3)
            .updateState();
         BufferedImage bufferedImage3 = ImageIO.read(new File(file4.getAbsolutePath()));
         ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
         ImageIO.write(bufferedImage3, "png", byteArrayOutputStream);
         byte[] byteValArr = byteArrayOutputStream.toByteArray();
         String encodeBase64String = Base64.encodeBase64String(byteValArr);
         String str = String.valueOf(URLEncoder.encode("image", "UTF-8")) + "=" + URLEncoder.encode(encodeBase64String, "UTF-8");
         URL urL = new URL("https://api.imgur.com/3/image");
         HttpURLConnection httpURLConnection = (HttpURLConnection)urL.openConnection();
         httpURLConnection.setDoOutput(true);
         httpURLConnection.setDoInput(true);
         httpURLConnection.setRequestMethod("POST");
         httpURLConnection.setRequestProperty("Authorization", "Client-ID 57e0280fe5e3a5e");
         httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
         httpURLConnection.connect();
         OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
         outputStreamWriter.write(str);
         outputStreamWriter.flush();
         outputStreamWriter.close();
         StringBuilder builder = new StringBuilder();
         BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));

         String readLine;
         while ((readLine = bufferedReader.readLine()) != null) {
            builder.append(readLine).append(System.lineSeparator());
         }

         bufferedReader.close();
         Gson gson2 = new GsonBuilder().setPrettyPrinting().create();
         JsonObject jsonObject = (JsonObject)gson2.fromJson(builder.toString(), JsonObject.class);
         String str2 = "http://imgur.com/" + jsonObject.get("data").getAsJsonObject().get("id").getAsString();
         new PickBlockChatComponent()
            .resolvePickBlockChatComponent2("\u00a7r\u00a72[\u00a7aZeroDay\u00a72] \u00a7r", EnumChatFormattingExt.STYLE_8)
            .resolvePickBlockChatComponent2("", EnumChatFormattingExt.STYLE_12)
            .resolvePickBlockChatComponent2("\u00a7rImage has been successfully uploaded to ", EnumChatFormattingExt.STYLE_3)
            .resolvePickBlockChatComponent2("\u00a7rimgur", EnumChatFormattingExt.STYLE_2)
            .resolvePickBlockChatComponent2("\u00a7r! ", EnumChatFormattingExt.STYLE_3)
            .resolvePickBlockChatComponent3("\u00a7r\u00a7a" + str2, new ClickEvent(Action.OPEN_URL, str2), EnumChatFormattingExt.STYLE_3)
            .updateState();
      } catch (IOException ioException2) {
         ioException2.printStackTrace();
      }
   }

   private ScreenShotHelperExt(ByteBuffer byteBuffer2, int count, int count2, File file5) {
      this.byteBuffer = byteBuffer2;
      this.count = count;
      this.count2 = count2;
      this.dataFile = file5;
   }

   private static final File transformFile(File file6) {
      
      String toString = dateFormat.format(new Date()).toString();
      int value = 1;

      File file7;
      while ((file7 = new File(file6, String.valueOf(toString) + (value == 1 ? "" : "_" + value) + ".png")).exists()) {
         value++;
      }

      return file7;
   }

   public static final IChatComponent resolveChatComponent(File file8, int value, int value2, Framebuffer framebuffer2) {
      
      
      return resolveChatComponent2(file8, null, value, value2, framebuffer2);
   }

   public static final IChatComponent resolveChatComponent2(File file, String str, int value, int value2, Framebuffer framebuffer) {
        try {
            File file2 = new File(file, "screenshots");
            file2.mkdir();
            if (OpenGlHelper.isFramebufferEnabled()) {
                value = framebuffer.framebufferTextureWidth;
                value2 = framebuffer.framebufferTextureHeight;
            }
            int value3 = value * value2;
            if (intBuffer == null || intBuffer.capacity() < value3) {
                intBuffer = BufferUtils.createIntBuffer(value3);
                intValueArray = new int[value3];
            }
            GL11.glPixelStorei(3333, 1);
            GL11.glPixelStorei(3317, 1);
            intBuffer.clear();
            if (OpenGlHelper.isFramebufferEnabled()) {
                GlStateManager.bindTexture((int)framebuffer.framebufferTexture);
                GL11.glGetTexImage(3553, 0, 32993, 33639, intBuffer);
            } else {
                GL11.glReadPixels(0, 0, value, value2, 32993, 33639, intBuffer);
            }
            intBuffer.get(intValueArray);
            TextureUtil.processPixelValues((int[])intValueArray, (int)value, (int)value2);
            BufferedImage bufferedImage = null;
            if (OpenGlHelper.isFramebufferEnabled()) {
                int value4;
                bufferedImage = new BufferedImage(framebuffer.framebufferWidth, framebuffer.framebufferHeight, 1);
                int value5 = value4 = framebuffer.framebufferTextureHeight - framebuffer.framebufferHeight;
                while (value5 < framebuffer.framebufferTextureHeight) {
                    int value6 = 0;
                    while (value6 < framebuffer.framebufferWidth) {
                        bufferedImage.setRGB(value6, value5 - value4, intValueArray[value5 * framebuffer.framebufferTextureWidth + value6]);
                        ++value6;
                    }
                    ++value5;
                }
            } else {
                bufferedImage = new BufferedImage(value, value2, 1);
                bufferedImage.setRGB(0, 0, value, value2, intValueArray, 0, value);
            }
            File file3 = str == null ? ScreenShotHelperExt.transformFile(file2) : new File(file2, str);
            GL11.glReadBuffer(1028);
            ByteBuffer byteBuffer = BufferUtils.createByteBuffer(value * value2 * 4);
            GL11.glReadPixels(0, 0, value, value2, 6408, 5121, byteBuffer);
            ImageIO.write((RenderedImage)bufferedImage, "png", file3);
            ChatComponentText chatComponentText = new ChatComponentText(file3.getName());
            chatComponentText.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.OPEN_FILE, file3.getAbsolutePath()));
            chatComponentText.getChatStyle().setUnderlined(Boolean.valueOf(true));
            if (SelfdestructCommand.hasShowGUISetting) {
                return new ChatComponentTranslation("screenshot.success", new Object[]{chatComponentText});
            }
            new ScreenShotHelperExt(byteBuffer, value, value2, file3).start();
            if (!CommandManager.helpCommandBlurHelper.imgurUploadBooleanSetting.isEnabled()) {
                return new ChatComponentTranslation("screenshot.success", new Object[]{chatComponentText});
            }
            return new PickBlockChatComponent().resolvePickBlockChatComponent2("\u00a7r\u00a72[\u00a7aZeroDay\u00a72] \u00a7r", new EnumChatFormattingExt[]{EnumChatFormattingExt.STYLE_8}).resolvePickBlockChatComponent2("", new EnumChatFormattingExt[]{EnumChatFormattingExt.STYLE_12}).resolvePickBlockChatComponent2("\u00a7rScreenshot has successfully been saved to \u00a7rminecraft directory!", new EnumChatFormattingExt[]{EnumChatFormattingExt.STYLE_3}).getChatComponentText();
        }
        catch (Exception exception) {
            logger.warn("Couldn't save screenshot", (Throwable)exception);
            return new PickBlockChatComponent().resolvePickBlockChatComponent2("\u00a7r\u00a72[\u00a7aZeroDay\u00a72] \u00a7r", new EnumChatFormattingExt[]{EnumChatFormattingExt.STYLE_8}).resolvePickBlockChatComponent2("", new EnumChatFormattingExt[]{EnumChatFormattingExt.STYLE_12}).resolvePickBlockChatComponent2("\u00a7rCould not save screenshot.", new EnumChatFormattingExt[]{EnumChatFormattingExt.STYLE_1}).getChatComponentText();
        }
    }
}
