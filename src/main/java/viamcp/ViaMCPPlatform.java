package viamcp;

import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.configuration.ConfigurationProvider;
import com.viaversion.viaversion.api.configuration.ViaVersionConfig;
import com.viaversion.viaversion.api.platform.PlatformTask;
import com.viaversion.viaversion.api.platform.ViaPlatform;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import intent.zeroday.util.ZeroDayLoggerHelper;
import intent.zeroday.ui.component.GuiBackViaMCP;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.io.File;
import java.nio.file.Path;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import org.apache.logging.log4j.LogManager;

public final class ViaMCPPlatform implements ViaPlatform<UUID> {
   private transient Logger viaversionLogger;
   private transient ViaAPI<UUID> viaAPI;
   private transient File fileRef;
   private transient ViaMCPConfig ymlViaMCPConfig;

   @Override
   public Logger getLogger() {
      return this.viaversionLogger;
   }

   private ViaCommandSender[] getViaCommandSenderArray() {
      return new ViaCommandSender[1337];
   }

   @Override
   public PlatformTask runRepeatingSync(Runnable runnable, long timestampMs) {
      return new FutureTaskId(
         GuiBackViaMCP.getGuiBackViaMCP()
            .getEventLoop()
            .scheduleAtFixedRate(() -> this.resolveFutureTaskId(runnable), 0L, timestampMs * 50L, TimeUnit.MILLISECONDS)
            .addListener(this.getGenericFutureListener())
      );
   }

   @Override
   public ViaCommandSender[] getOnlinePlayers() {
      return new ViaCommandSender[1337];
   }

   @Override
   public ViaVersionConfig getConf() {
      return this.ymlViaMCPConfig;
   }

   private <T extends Future<?>> GenericFutureListener<T> getGenericFutureListener() {
      return ViaMCPPlatform::updateFuture;
   }

   @Override
   public void sendMessage(UUID uuiD, String str) {
   }

   @Override
   public ViaAPI<UUID> getApi() {
      return this.viaAPI;
   }

   @Override
   public String getPlatformName() {
      return "ViaMCP";
   }

   @Override
   public String getPluginVersion() {
      return "4.1.1";
   }

   @Override
   public boolean kickPlayer(UUID uuiD2, String str) {
      return false;
   }

   public FutureTaskId resolveFutureTaskId(Runnable runnable2) {
      return new FutureTaskId(GuiBackViaMCP.getGuiBackViaMCP().getEventLoop().submit(runnable2).addListener(this.getGenericFutureListener()));
   }

   @Override
   public boolean isOldClientsAllowed() {
      return true;
   }

   @Override
   public File getDataFolder() {
      return this.fileRef;
   }

   @Override
   public boolean isPluginEnabled() {
      return true;
   }

   public ViaMCPPlatform(File file2) {
      
      
      this.viaversionLogger = new ZeroDayLoggerHelper(LogManager.getLogger("ViaVersion"));
      Path path = file2.toPath().resolve("ViaVersion");
      this.ymlViaMCPConfig = new ViaMCPConfig(path.resolve("viaversion.yml").toFile());
      this.fileRef = path.toFile();
      this.viaAPI = new ViaMCPAPIBase();
   }

   @Override
   public String getPlatformVersion() {
      return String.valueOf(47);
   }

   private static final void updateFuture(Future future) throws Exception {
      
      Future future2 = future;
      Future future3;
      if (future2.isCancelled()) {
            return;
         }

         future3 = future;

      Throwable throwable = future3.cause();
      Throwable throwable2;
      if (throwable == null) {
            return;
         }

         throwable2 = future.cause();

      throwable2.printStackTrace();
   }

   private static final Void resolveVoid(Throwable throwable3) {
      
      Throwable throwable4 = throwable3;
      if (throwable3 instanceof CancellationException) {
            return null;
         }

         throwable4 = throwable3;

      throwable4.printStackTrace();
      return null;
   }

   @Override
   public JsonObject getDump() {
      return new JsonObject();
   }

   private FutureTaskId resolveFutureTaskId2(Runnable runnable3) throws Exception {
      return this.resolveFutureTaskId(runnable3);
   }

   public FutureTaskId resolveFutureTaskId3(Runnable runnable4) {
      return new FutureTaskId(
         CompletableFuture.runAsync(runnable4, GuiBackViaMCP.getGuiBackViaMCP().getExecutorService()).exceptionally(ViaMCPPlatform::resolveVoid)
      );
   }

   @Override
   public PlatformTask runSync(Runnable runnable5, long timestampMs) {
      return new FutureTaskId(
         GuiBackViaMCP.getGuiBackViaMCP().getEventLoop().schedule((() -> this.resolveFutureTaskId2(runnable5)), timestampMs * 50L, TimeUnit.MILLISECONDS).addListener(this.getGenericFutureListener())
      );
   }

   public static final String transformString(String str) {
      return GsonComponentSerializer.gson().serialize(LegacyComponentSerializer.legacySection().deserialize(str));
   }

   @Override
   public ConfigurationProvider getConfigurationProvider() {
      return this.ymlViaMCPConfig;
   }

   @Override
   public void onReload() {
      this.viaversionLogger.info("ViaVersion was reloaded? (How did that happen)");
   }

   public PlatformTask runSync(Runnable runnable6) {
      return this.resolveFutureTaskId(runnable6);
   }

   public PlatformTask runAsync(Runnable runnable7) {
      return this.resolveFutureTaskId3(runnable7);
   }

   private void updateRunnable(Runnable runnable8) {
      this.resolveFutureTaskId(runnable8);
   }
}
