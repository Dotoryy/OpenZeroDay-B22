package intent.zeroday.ui.screen;

import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateWorld;

// $VF: synthetic class
public final class GuiRandomSeed$GuiCreateWorldImpl extends GuiCreateWorld {
   transient GuiRandomSeed guiRandomSeed;

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
   }

   @Override
   public void initGui() {
      
      this.mc.displayGuiScreen(this.guiRandomSeed);
      WDLManager.properties.setProperty("GeneratorOptions", this.chunkProviderSettingsJson);
   }

   public GuiRandomSeed$GuiCreateWorldImpl(GuiRandomSeed guiRandomSeed2) {
      super(guiRandomSeed2);
      
      
      this.guiRandomSeed = guiRandomSeed2;
      this.chunkProviderSettingsJson = WDLManager.properties.getProperty("GeneratorOptions", "");
   }

   @Override
   public void actionPerformed(GuiButton guiButton) throws IOException {
   }
}
