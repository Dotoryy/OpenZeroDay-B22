package viamcp;

import com.viaversion.viabackwards.api.ViaBackwardsPlatform;
import intent.zeroday.ui.component.GuiBackViaMCP;
import java.io.File;
import java.util.logging.Logger;

public final class ViaBackwardsPlatformImpl implements ViaBackwardsPlatform {
   private transient File viabackwardsFile;

   @Override
   public boolean isOutdated() {
      return false;
   }

   @Override
   public File getDataFolder() {
      return new File(this.viabackwardsFile, "config.yml");
   }

   @Override
   public Logger getLogger() {
      return GuiBackViaMCP.getGuiBackViaMCP().getViamcpLogger();
   }

   @Override
   public void disable() {
   }

   public ViaBackwardsPlatformImpl(File file) {
      
      this.init(this.viabackwardsFile = new File(file, "ViaBackwards"));
   }
}
