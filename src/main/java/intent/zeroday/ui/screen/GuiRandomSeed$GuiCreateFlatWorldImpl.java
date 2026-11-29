package intent.zeroday.ui.screen;

import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateFlatWorld;

// $VF: synthetic class
public final class GuiRandomSeed$GuiCreateFlatWorldImpl extends GuiCreateFlatWorld {
   transient GuiRandomSeed generatoroptionsGuiRandomSeed;

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
   }

   @Override
   public String fetchString() {
      return WDLManager.properties.getProperty("GeneratorOptions", "");
   }

   @Override
   public void initGui() {
      
      this.mc.displayGuiScreen(this.generatoroptionsGuiRandomSeed);
   }

   public GuiRandomSeed$GuiCreateFlatWorldImpl(GuiRandomSeed guiRandomSeed) {
      super(null, WDLManager.properties.getProperty("GeneratorOptions", ""));
      
      
      this.generatoroptionsGuiRandomSeed = guiRandomSeed;
   }

   @Override
   public void actionPerformed(GuiButton guiButton) throws IOException {
   }

   @Override
   public void applyString(String str) {
      
      if (str == null) {
            str = "";
         }

         WDLManager.properties.setProperty("GeneratorOptions", str);
   }
}
