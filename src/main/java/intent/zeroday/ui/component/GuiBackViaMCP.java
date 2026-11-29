package intent.zeroday.ui.component;
import intent.zeroday.util.ZeroDayLoggerHelper;


import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.viaversion.viaversion.ViaManagerImpl;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.data.MappingDataLoader;
import io.netty.channel.EventLoop;
import io.netty.channel.local.LocalEventLoopGroup;
import java.io.File;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.logging.Logger;
import org.apache.logging.log4j.LogManager;
import viamcp.ViaBackwardsPlatformImpl;
import viamcp.ViaMCPInjector;
import viamcp.ViaMCPPlatform;
import viamcp.ViaMCPPlatformLoader;
import viamcp.ViaRewindPlatformImpl;

public final class GuiBackViaMCP {
   private transient int offsetPx;
   public static int offsetPx2;
   
   public transient GuiBackGuiButton guiBackGuiButton;
   public transient EventLoop eventLoop;
   private transient File completableFuture2;
   public transient CompletableFuture<Void> completableFuture;
   private transient String labelText;
   public transient ExecutorService executorService;
   private static GuiBackViaMCP guiBackViaMCP;
   
   private transient Logger viamcpLogger;
   

   public int getOffsetPx() {
      return this.offsetPx;
   }

   public EventLoop getEventLoop() {
      return this.eventLoop;
   }

   public CompletableFuture<Void> getCompletableFuture() {
      return this.completableFuture;
   }

   public void initViaMcp() {
      
      
      
      
      
      ThreadFactory threadFactory = new ThreadFactoryBuilder().setDaemon(true).setNameFormat("ViaMCP-%d").build();
      this.executorService = Executors.newFixedThreadPool(8, threadFactory);
      this.eventLoop = new LocalEventLoopGroup(1, threadFactory).next();
      
      this.eventLoop.submit(this.completableFuture::join);
      this.setOffsetPx(47);
      this.completableFuture2 = new File("ViaMCP");
      boolean enabled = this.completableFuture2.mkdir();
      if (enabled) {
            this.getViamcpLogger().info("Creating ViaMCP Folder");
         }

         Via.init(
            ViaManagerImpl.builder()
               .injector(new ViaMCPInjector())
               .loader(new ViaMCPPlatformLoader())
               .platform(new ViaMCPPlatform(this.completableFuture2))
               .build()
         );
         MappingDataLoader.enableMappingsCache();
         ((ViaManagerImpl)Via.getManager()).init();
         new ViaBackwardsPlatformImpl(this.completableFuture2);
         new ViaRewindPlatformImpl(this.completableFuture2);
         this.completableFuture.complete(null);
   }

   public void setCompletableFuture2(File file) {
      this.completableFuture2 = file;
   }

   public void setOffsetPx(int offsetPx) {
      this.offsetPx = offsetPx;
   }

   static {
      guiBackViaMCP = new GuiBackViaMCP();
   }




   public Logger getViamcpLogger() {
      return this.viamcpLogger;
   }

   public ExecutorService getExecutorService() {
      return this.executorService;
   }

   public void updateState() {
      this.guiBackGuiButton = new GuiBackGuiButton(-1, 5, 5, 110, 20);
   }

   public GuiBackViaMCP() {
      
      
      this.viamcpLogger = new ZeroDayLoggerHelper(LogManager.getLogger("ViaMCP"));
      this.completableFuture = new CompletableFuture<>();
   }

   public void handleIndex(int value, int value2, int value3, int value4) {
      this.guiBackGuiButton = new GuiBackGuiButton(-1, value, value2, Math.max(value3, 110), value4);
   }

   public File getCompletableFuture2() {
      return this.completableFuture2;
   }

   

   public String getLabelText() {
      return this.labelText;
   }

   public static final GuiBackViaMCP getGuiBackViaMCP() {
      return guiBackViaMCP;
   }

   public void setLabelText(String labelText) {
      this.labelText = labelText;
   }
}
