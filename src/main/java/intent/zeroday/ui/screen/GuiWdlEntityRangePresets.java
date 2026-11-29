package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiSpawnDesktopUtil;
import intent.zeroday.util.GuiUserReturnedUtil;
import intent.zeroday.wdl.handler.WdlPermissionsUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import java.util.Set;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;

public final class GuiWdlEntityRangePresets extends GuiScreen implements GuiYesNoCallback {
   private transient GuiButton spigotButton;
   private transient GuiButton serverButton;
   private transient GuiScreen parentScreen;
   private transient GuiButton cancelButton;
   private transient GuiButton vanillaButton;

   public GuiWdlEntityRangePresets(GuiScreen parentScreen) {
      this.parentScreen = parentScreen;
   }

   @Override
   public void confirmClicked(boolean result, int id) {
      if (result) {
         Set entities = GuiUserReturnedUtil.getSet();
         if (id == 0) {
            for (String entityName : (Iterable<String>)(Iterable<?>)entities) {
               WDLManager.properties.setProperty("Entity." + entityName + ".TrackDistance", Integer.toString(GuiUserReturnedUtil.resolveIndex(entityName)));
            }
         } else if (id == 1) {
            for (String entityName : (Iterable<String>)(Iterable<?>)entities) {
               Class entityClass = GuiUserReturnedUtil.wdlFailedMap.get(entityName);
               if (entityClass != null) {
                  WDLManager.properties.setProperty("Entity." + entityName + ".TrackDistance", Integer.toString(GuiUserReturnedUtil.resolveIndex2(entityClass)));
               }
            }
         } else if (id == 2) {
            for (String entityName : (Iterable<String>)(Iterable<?>)entities) {
               WDLManager.properties.setProperty("Entity." + entityName + ".TrackDistance", Integer.toString(WdlPermissionsUtil.resolveIndex(entityName)));
            }
         }
      }

      this.mc.displayGuiScreen(this.parentScreen);
   }

   @Override
   public void onGuiClosed() {
      WDLManager.updateState2();
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      GuiSpawnDesktopUtil.handleIndex(23, 32, 0, 0, this.height, this.width);
      this.processFontRenderer2(this.fontRendererObj, I18n.format("wdl.gui.rangePresets.title"), this.width / 2, 8.0F, 16777215);
      String description = null;
      if (this.vanillaButton.isMouseOver()) {
         description = I18n.format("wdl.gui.rangePresets.vanilla.description");
      } else if (this.spigotButton.isMouseOver()) {
         description = I18n.format("wdl.gui.rangePresets.spigot.description");
      } else if (this.serverButton.isMouseOver()) {
         description = I18n.format("wdl.gui.rangePresets.server.description") + "\n\n";
         if (this.serverButton.enabled) {
            description = description + I18n.format("wdl.gui.rangePresets.server.installed");
         } else {
            description = description + I18n.format("wdl.gui.rangePresets.server.notInstalled");
         }
      } else if (this.cancelButton.isMouseOver()) {
         description = I18n.format("wdl.gui.rangePresets.cancel.description");
      }

      if (description != null) {
         GuiSpawnDesktopUtil.handleString(description, this.width, this.height, 48);
      }

      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   @Override
   public void initGui() {
      int y = this.height / 4;
      this.vanillaButton = new GuiButton(0, this.width / 2 - 100, y, I18n.format("wdl.gui.rangePresets.vanilla"));
      y += 22;
      this.spigotButton = new GuiButton(1, this.width / 2 - 100, y, I18n.format("wdl.gui.rangePresets.spigot"));
      y += 22;
      this.serverButton = new GuiButton(2, this.width / 2 - 100, y, I18n.format("wdl.gui.rangePresets.server"));
      this.serverButton.enabled = WdlPermissionsUtil.isActive8();
      this.buttonList.add(this.vanillaButton);
      this.buttonList.add(this.spigotButton);
      this.buttonList.add(this.serverButton);
      y += 28;
      this.cancelButton = new GuiButton(100, this.width / 2 - 100, this.height - 29, I18n.format("gui.cancel"));
      this.buttonList.add(this.cancelButton);
   }

   @Override
   public void actionPerformed(GuiButton button) throws IOException {
      if (button.enabled) {
         if (button.id < 3) {
            String upperWarning = I18n.format("wdl.gui.rangePresets.upperWarning");
            String lowerWarning;
            if (button.id == 0) {
               lowerWarning = I18n.format("wdl.gui.rangePresets.vanilla.warning");
            } else if (button.id == 1) {
               lowerWarning = I18n.format("wdl.gui.rangePresets.spigot.warning");
            } else {
               if (button.id != 2) {
                  throw new Error("Button.id should never be negative.");
               }

               lowerWarning = I18n.format("wdl.gui.rangePresets.server.warning");
            }

            this.mc.displayGuiScreen(new GuiYesNo(this, upperWarning, lowerWarning, button.id));
         }

         if (button.id == 100) {
            this.mc.displayGuiScreen(this.parentScreen);
         }
      }
   }
}
