package intent.zeroday.ui.screen;

import intent.zeroday.wdl.handler.WdlNoneType;
import intent.zeroday.util.GuiSpawnDesktopUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;

public final class GuiBackup extends GuiScreen {
   private transient GuiScreen guiScreen;
   private transient WdlNoneType wdlNoneType;
   private static int[] intValueArray;
   private transient String description3Text;

   @Override
   public void initGui() {
      
      
      this.wdlNoneType = WdlNoneType.resolveWdlNoneType(WDLManager.properties2.getProperty("Backup", "ZIP"));
      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, 32, this.getString()));
      this.buttonList.add(new GuiButton(100, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
   }

   static final int[] getIndexArray() {
      if (intValueArray != null) {
         return intValueArray;
      }

      int[] intValArr = new int[WdlNoneType.values().length];

      try {
         intValArr[WdlNoneType.FOLDER.ordinal()] = 2;
      } catch (NoSuchFieldError noSuchFieldError) {
      }

      try {
         intValArr[WdlNoneType.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError noSuchFieldError2) {
      }

      try {
         intValArr[WdlNoneType.ZIP.ordinal()] = 3;
      } catch (NoSuchFieldError noSuchFieldError3) {
      }

      intValueArray = intValArr;
      return intValArr;
   }

   private String getString() {
      
      
      
      return I18n.format("wdl.gui.backup.backupMode", this.wdlNoneType.getString());
   }

   public GuiBackup(GuiScreen guiScreen2) {
      super();
      
      
      this.guiScreen = guiScreen2;
      this.description3Text = I18n.format("wdl.gui.backup.description1")
         + "\n\n"
         + I18n.format("wdl.gui.backup.description2")
         + "\n\n"
         + I18n.format("wdl.gui.backup.description3");
   }

   @Override
   public void onGuiClosed() {
      
      WDLManager.properties2.setProperty("Backup", this.wdlNoneType.name());
      WDLManager.updateState2();
   }

   @Override
   public void actionPerformed(GuiButton guiButton) throws IOException {
      
      
      
      if (guiButton.enabled) {
         if (guiButton.id == 0) {
            switch (getIndexArray()[this.wdlNoneType.ordinal()]) {
               case 1:
                  this.wdlNoneType = WdlNoneType.FOLDER;
                  break;
               case 2:
                  this.wdlNoneType = WdlNoneType.ZIP;
                  break;
               case 3:
                  this.wdlNoneType = WdlNoneType.NONE;
            }

            guiButton.displayString = this.getString();
         } else if (guiButton.id == 100) {
            this.mc.displayGuiScreen(this.guiScreen);
         }
      }
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      GuiSpawnDesktopUtil.handleIndex(23, 32, 0, 0, this.height, this.width);
      this.processFontRenderer2(this.fontRendererObj, I18n.format("wdl.gui.backup.title"), this.width / 2, 8.0F, 16777215);
      super.drawScreen(mouseX, mouseY, partialTicks);
      GuiSpawnDesktopUtil.renderString(this.description3Text, this.width - 50, 3 * this.height / 5, this.width, this.height, 48);
   }
}
