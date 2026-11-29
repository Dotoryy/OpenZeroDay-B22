package intent.zeroday.util;
import intent.zeroday.ui.component.GuiCustomFinishedHelper;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.src.Config;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

public final class GuiShadersExtThread extends Thread {
   public transient ThreadDownloadImageHelper threadDownloadImageHelper;

   private static final int resolveIndex(Integer integer) {
      return integer;
   }

   private static final int resolveIndex2(Integer integer2) {
      return integer2;
   }

   public GuiShadersExtThread(ThreadDownloadImageHelper threadDownloadImageHelpe, String str) {
      super(str);
      this.threadDownloadImageHelper = threadDownloadImageHelpe;
      
   }

   @Override
   public void run() {
        HttpURLConnection httpURLConnection = null;
        ThreadDownloadImageHelper.getLogger2().debug("Downloading http texture from {} to {}", ThreadDownloadImageHelper.resolveString((ThreadDownloadImageHelper)this.threadDownloadImageHelper), ThreadDownloadImageHelper.resolveFile((ThreadDownloadImageHelper)this.threadDownloadImageHelper));
        if (ThreadDownloadImageHelper.canAcceptThreadDownloadImageHelper((ThreadDownloadImageHelper)this.threadDownloadImageHelper)) {
            ThreadDownloadImageHelper.updateThreadDownloadImageHelper2((ThreadDownloadImageHelper)this.threadDownloadImageHelper);
        } else {
            BufferedImage bufferedImage = null;
            byte[] byArray = null;
            try {
                if (!ThreadDownloadImageHelper.resolveString((ThreadDownloadImageHelper)this.threadDownloadImageHelper).startsWith("file://")) {
                    httpURLConnection = (HttpURLConnection)new URL(ThreadDownloadImageHelper.resolveString((ThreadDownloadImageHelper)this.threadDownloadImageHelper)).openConnection(Minecraft.getMinecraft().getProxy());
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.addRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/83.0.4103.106 Safari/537.36");
                    httpURLConnection.connect();
                    if (httpURLConnection.getResponseCode() / 100 != 2) {
                        if (httpURLConnection.getErrorStream() != null) {
                            Config.readAll((InputStream)httpURLConnection.getErrorStream());
                        }
                        return;
                    }
                }
                InputStream inputStream;
                InputStream inputStream2 = inputStream = ThreadDownloadImageHelper.resolveString((ThreadDownloadImageHelper)this.threadDownloadImageHelper).startsWith("file://") ? new FileInputStream(ThreadDownloadImageHelper.resolveString((ThreadDownloadImageHelper)this.threadDownloadImageHelper).replace("file://", "")) : httpURLConnection.getInputStream();
                if (ThreadDownloadImageHelper.resolveFile((ThreadDownloadImageHelper)this.threadDownloadImageHelper) != null) {
                    FileUtils.copyInputStreamToFile(inputStream, ThreadDownloadImageHelper.resolveFile((ThreadDownloadImageHelper)this.threadDownloadImageHelper));
                    byArray = IOUtils.toByteArray(new FileInputStream(ThreadDownloadImageHelper.resolveFile((ThreadDownloadImageHelper)this.threadDownloadImageHelper)));
                }
                if (ThreadDownloadImageHelper.resolveString((ThreadDownloadImageHelper)this.threadDownloadImageHelper).endsWith(".gif")) {
                    Object read;
                    int value;
                    Object target;
                    Closeable closeable;
                    Object target2;
                    byte[] byArray2 = byArray;
                    if (byArray == null) {
                        target2 = new BufferedInputStream(inputStream);
                        closeable = new ByteArrayOutputStream();
                        target = new byte[1024];
                        value = 0;
                        while (-1 != (value = ((InputStream)target2).read((byte[])target))) {
                            ((ByteArrayOutputStream)closeable).write((byte[])target, 0, value);
                        }
                        ((ByteArrayOutputStream)closeable).close();
                        ((InputStream)target2).close();
                        byArray2 = ((ByteArrayOutputStream)closeable).toByteArray();
                    }
                    target2 = byArray2;
                    closeable = new ByteArrayInputStream(byArray2);
                    target = ImageIO.getImageReadersBySuffix("gif").next();
                    ((ImageReader)target).setInput(ImageIO.createImageInputStream(closeable));
                    ((ByteArrayInputStream)closeable).close();
                    value = ((ImageReader)target).getNumImages(true);
                    IIOMetadata iIOMetadata = ((ImageReader)target).getImageMetadata(0);
                    String nativeMetadataFormatName = iIOMetadata.getNativeMetadataFormatName();
                    IIOMetadataNode iIOMetadataNode = (IIOMetadataNode)iIOMetadata.getAsTree(nativeMetadataFormatName);
                    IIOMetadataNode iIOMetadataNode2 = GuiCustomFinishedHelper.transformIOMetadataNode((IIOMetadataNode)iIOMetadataNode, (String)"GraphicControlExtension");
                    this.threadDownloadImageHelper.guiCustomFinishedHelper.offsetPx4 = Integer.parseInt(iIOMetadataNode2.getAttribute("delayTime")) * 10;
                    this.threadDownloadImageHelper.guiCustomFinishedHelper.offsetPx = value;
                    this.threadDownloadImageHelper.guiCustomFinishedHelper.offsetPx2 = 1;
                    this.threadDownloadImageHelper.guiCustomFinishedHelper.hasByteValArray = true;
                    ArrayList<Integer> list = new ArrayList<Integer>();
                    ArrayList<Integer> list2 = new ArrayList<Integer>();
                    String[] stringArray = new String[]{"imageLeftPosition", "imageTopPosition", "imageWidth", "imageHeight"};
                    ArrayList<BufferedImage> list3 = new ArrayList<BufferedImage>();
                    int value2 = 0;
                    int value3 = 0;
                    BufferedImage bufferedImage2 = null;
                    int value4 = 0;
                    int value5 = 0;
                    int value6 = 0;
                    while (value6 < value) {
                        read = ((ImageReader)target).read(value6);
                        if (bufferedImage2 == null) {
                            bufferedImage2 = (BufferedImage)read;
                            value4 = this.threadDownloadImageHelper.guiCustomFinishedHelper.offsetPx3 = bufferedImage2.getWidth();
                            this.threadDownloadImageHelper.guiCustomFinishedHelper.offsetPx8 = bufferedImage2.getHeight();
                        }
                        if (value2 + ((BufferedImage)read).getHeight() >= 30000) {
                            ++value5;
                            value4 += ((BufferedImage)read).getWidth();
                            value2 = 0;
                        }
                        value3 = Math.max(value3, value2 += ((BufferedImage)read).getHeight());
                        list3.add((BufferedImage)read);
                        ++value6;
                    }
                    BufferedImage bufferedImage3 = new BufferedImage(value4, value3, 2);
                    read = bufferedImage3.getGraphics();
                    int value7 = 0;
                    int value8 = 0;
                    value5 = 0;
                    int value9 = 0;
                    for (Object target3 : list3) {
                        if (value7 + ((BufferedImage)target3).getHeight() >= 30000) {
                            ++value5;
                            ++this.threadDownloadImageHelper.guiCustomFinishedHelper.offsetPx2;
                            value9 += ((BufferedImage)target3).getWidth();
                            value7 = 0;
                        }
                        if (value9 + ((BufferedImage)target3).getWidth() >= 30000) break;
                        for (BufferedImage bufferedImage4 : list3) {
                            if (target3 == bufferedImage4) break;
                            ((Graphics)read).drawImage(bufferedImage4, value9, value7, null);
                        }
                        ((Graphics)read).drawImage((Image)target3, value9, value7, null);
                        list.add(value9);
                        list2.add(value7);
                        ++value8;
                        value7 += ((BufferedImage)target3).getHeight();
                    }
                    ((Graphics)read).dispose();
                    if (bufferedImage3.getHeight() > 30000 || bufferedImage3.getWidth() > 30000) {
                        Object target4;
                        target4 = new ByteArrayInputStream((byte[])target2);
                        bufferedImage = TextureUtil.readBufferedImage((InputStream)target4);
                        ((ByteArrayInputStream)target4).close();
                        this.threadDownloadImageHelper.guiCustomFinishedHelper.hasByteValArray = false;
                    } else {
                        bufferedImage = bufferedImage3;
                    }
                    this.threadDownloadImageHelper.guiCustomFinishedHelper.intValueArray = list.stream().mapToInt(GuiShadersExtThread::resolveIndex2).toArray();
                    this.threadDownloadImageHelper.guiCustomFinishedHelper.intValueArray2 = list2.stream().mapToInt(GuiShadersExtThread::resolveIndex).toArray();
                    list2.add(value7);
                } else {
                    bufferedImage = TextureUtil.readBufferedImage((InputStream)inputStream);
                }
                if (ThreadDownloadImageHelper.resolveImageBuffer((ThreadDownloadImageHelper)this.threadDownloadImageHelper) != null) {
                    bufferedImage = ThreadDownloadImageHelper.resolveImageBuffer((ThreadDownloadImageHelper)this.threadDownloadImageHelper).parseUserSkin(bufferedImage);
                }
                this.threadDownloadImageHelper.updateBufferedImage(bufferedImage);
            }
            catch (Exception exception) {
                ThreadDownloadImageHelper.getLogger2().error("Couldn't download http texture: " + exception.getClass().getName() + ": " + exception.getMessage());
                return;
            }
            finally {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                ThreadDownloadImageHelper.updateThreadDownloadImageHelper((ThreadDownloadImageHelper)this.threadDownloadImageHelper);
            }
        }
    }
}
