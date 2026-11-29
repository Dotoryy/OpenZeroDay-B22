// 
// Decompiled by Procyon v0.6.0
// 

package intent.zeroday.util;
import intent.zeroday.ui.component.GuiCustomFinishedHelper;


import org.apache.logging.log4j.LogManager;
import net.optifine.player.CapeImageBuffer;
import java.net.Proxy;
import net.optifine.shaders.ShadersTex;
import net.minecraft.src.Config;
import java.io.IOException;
import net.minecraft.client.resources.IResourceManager;
import net.optifine.http.HttpResponse;
import net.minecraft.client.renderer.texture.TextureUtil;
import javax.imageio.ImageIO;
import java.io.InputStream;
import org.apache.commons.io.FileUtils;
import java.io.ByteArrayInputStream;
import net.optifine.http.HttpPipeline;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.io.File;
import java.awt.image.BufferedImage;
import org.apache.logging.log4j.Logger;
import net.minecraft.client.renderer.IImageBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.renderer.texture.SimpleTexture;

public final class ThreadDownloadImageHelper extends SimpleTexture
{
    public transient Runnable runnable;
    private transient String nameText;
    private static AtomicInteger atomicInteger;
    public transient Boolean bufferedImage2;
    public transient GuiCustomFinishedHelper guiCustomFinishedHelper;
    private transient Thread threadRef;
    private transient IImageBuffer iImageBuffer;
    private static Logger logger2;
    public transient boolean active;
    public transient BufferedImage bufferedImage;
    private transient File dataFile;
    private transient boolean hasBufferedImage;
    
    public static final void updateThreadDownloadImageHelper(final ThreadDownloadImageHelper threadDownloadImageHelpe) {
        threadDownloadImageHelpe.updateState3();
    }
    
    public void updateBufferedImage(final BufferedImage bufferedImage2) {
        
        
        this.bufferedImage = bufferedImage2;
        if (this.iImageBuffer != null) {
            this.iImageBuffer.skinAvailable();
        }
        this.bufferedImage2 = (this.bufferedImage != null);
    }
    
    public ThreadDownloadImageHelper(final GuiCustomFinishedHelper guiCustomFinishedHelper2, final Runnable runnable2, final File file, final String nameText, final ResourceLocation resourceLocation, final IImageBuffer iImageBuffer2) {
        super(resourceLocation);
        this.bufferedImage2 = null;
        this.active = false;
        this.guiCustomFinishedHelper = guiCustomFinishedHelper2;
        this.runnable = runnable2;
        this.dataFile = file;
        this.nameText = nameText;
        this.iImageBuffer = iImageBuffer2;
    }
    
    private void syncStorage() {
        
        
        
        
        
        
        
        try {
            final HttpResponse executeRequest = HttpPipeline.executeRequest(HttpPipeline.makeRequest(this.nameText, Minecraft.getMinecraft().getProxy()));
            Label_0086: {
                try {
                    if (executeRequest.getStatus() / 100 == 2) {
                        break Label_0086;
                    }
                }
                catch (final Exception ex) {
                    throw ex;
                }
                return;
            }
            final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(executeRequest.getBody());
            BufferedImage bufferedImage = null;
            Label_0173: {
                Label_0147: {
                    Label_0140: {
                        File file2 = null;
                        if (this.dataFile == null) {
                            break Label_0140;
                        }
                        FileUtils.copyInputStreamToFile((InputStream)byteArrayInputStream, this.dataFile);
                        file2 = this.dataFile;
                        bufferedImage = ImageIO.read(file2);
                        break Label_0147;
                    }
                    bufferedImage = TextureUtil.readBufferedImage((InputStream)byteArrayInputStream);
                    try {
                        if (this.iImageBuffer == null) {
                            break Label_0173;
                        }
                    }
                    catch (final Exception ex4) {
                        throw ex4;
                    }
                }
                bufferedImage = this.iImageBuffer.parseUserSkin(bufferedImage);
            }
            this.updateBufferedImage(bufferedImage);
        }
        catch (final Exception ex5) {
            ThreadDownloadImageHelper.logger2.error("Couldn't download http texture: " + ex5.getClass().getName() + ": " + ex5.getMessage());
            return;
        }
        finally {
            this.updateState3();
        }
        this.updateState3();
    }
    
    public int getGlTextureId() {
        
        
        this.updateState();
        return super.getGlTextureId();
    }
    
    public static final String resolveString(final ThreadDownloadImageHelper threadDownloadImageHelpe2) {
        return threadDownloadImageHelpe2.nameText;
    }
    
    public static final void updateThreadDownloadImageHelper2(final ThreadDownloadImageHelper threadDownloadImageHelpe3) {
        
        threadDownloadImageHelpe3.syncStorage();
    }
    
    public void loadTexture(final IResourceManager resourceManager) throws IOException {
        
        
        
        
        if (this.bufferedImage == null && this.textureLocation != null) {
            super.loadTexture(resourceManager);
        }
        if (this.threadRef == null) {
            if (this.dataFile != null && this.dataFile.isFile()) {
                ThreadDownloadImageHelper.logger2.debug("Loading http texture from local cache ({})", new Object[] { this.dataFile });
                try {
                    this.bufferedImage = ImageIO.read(this.dataFile);
                    if (this.iImageBuffer != null) {
                        this.updateBufferedImage(this.iImageBuffer.parseUserSkin(this.bufferedImage));
                    }
                    this.updateState3();
                }
                catch (final IOException ex) {
                    ThreadDownloadImageHelper.logger2.error("Couldn't load skin " + this.dataFile, (Throwable)ex);
                    this.updateState2();
                }
            }
            else {
                this.updateState2();
            }
        }
    }
    
    public void updateState() {
        
        
        
        
        
        
        
        if (!this.hasBufferedImage && this.bufferedImage != null) {
            this.hasBufferedImage = true;
            if (this.textureLocation != null) {
                this.deleteGlTexture();
            }
            if (Config.isShaders()) {
                ShadersTex.loadSimpleTexture(super.getGlTextureId(), this.bufferedImage, false, false, Config.getResourceManager(), this.textureLocation, this.getMultiTexID());
            }
            else {
                TextureUtil.uploadTextureImage(super.getGlTextureId(), this.bufferedImage);
            }
        }
    }
    
    public void updateState2() {
        
        (this.threadRef = (Thread)new GuiShadersExtThread(this, "Texture Downloader #" + ThreadDownloadImageHelper.atomicInteger.incrementAndGet())).setDaemon(true);
        this.threadRef.start();
    }
    
    public static final IImageBuffer resolveImageBuffer(final ThreadDownloadImageHelper threadDownloadImageHelpe4) {
        return threadDownloadImageHelpe4.iImageBuffer;
    }
    
    public IImageBuffer getIImageBuffer() {
        return this.iImageBuffer;
    }
    
    private boolean isActive() {
        
        if (!this.active) {
            return false;
        }
        final Proxy proxy = Minecraft.getMinecraft().getProxy();
        return (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) && this.nameText.startsWith("http://");
    }
    
    public static final File resolveFile(final ThreadDownloadImageHelper threadDownloadImageHelpe5) {
        return threadDownloadImageHelpe5.dataFile;
    }
    
    public static final Logger getLogger2() {
        return ThreadDownloadImageHelper.logger2;
    }
    
    private void updateState3() {
        this.bufferedImage2 = (this.bufferedImage != null);
        if (this.iImageBuffer instanceof CapeImageBuffer) {
            ((CapeImageBuffer)this.iImageBuffer).cleanup();
        }
        this.runnable.run();
    }
    
    static {
        ThreadDownloadImageHelper.logger2 = LogManager.getLogger();
        ThreadDownloadImageHelper.atomicInteger = new AtomicInteger(0);
    }
    
    public static final boolean canAcceptThreadDownloadImageHelper(final ThreadDownloadImageHelper threadDownloadImageHelpe6) {
        
        return threadDownloadImageHelpe6.isActive();
    }
}
