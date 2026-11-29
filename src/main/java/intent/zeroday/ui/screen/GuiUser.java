package intent.zeroday.ui.screen;

import intent.zeroday.wdl.handler.WdlPermissionsUtil;
import intent.zeroday.wdl.WDLManager;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;

public final class GuiUser extends GuiScreen {
   private transient String property;
   private transient GuiButton guiButton;
   private transient GuiButton guiButton2;
   private transient GuiScreen guiScreen;
   private transient GuiUser$GuiListExtendedImpl guiListExtendedImpl;

   static final Minecraft resolveMinecraft2(GuiUser guiUser) {
      return guiUser.mc;
   }

   public GuiUser(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   private String getString3() {
      
      
      String property = WDLManager.properties.getProperty("Entity.TrackDistanceMode");
      return I18n.format("wdl.gui.entities.trackDistanceMode." + property);
   }

   @Override
   public void actionPerformed(GuiButton guiButton3) throws IOException {
      
      
      if (guiButton3.id == 100) {
         this.updateState();
      }

      if (guiButton3.id == 101 && guiButton3.enabled) {
         this.mc.displayGuiScreen(new GuiWdlEntityRangePresets(this));
      }

      if (guiButton3.id == 200) {
         this.mc.displayGuiScreen(this.guiScreen);
      }
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      if (!this.guiListExtendedImpl.mouseClicked(mouseX, mouseY, mouseButton)) {
         super.mouseClicked(mouseX, mouseY, mouseButton);
      }
   }

   private boolean isActive() {
      
      return this.property.equals("user");
   }

   static final String resolveString(GuiUser guiUser2) {
      return guiUser2.property;
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      
      if (!this.guiListExtendedImpl.mouseReleased(mouseX, mouseY, state)) {
         super.mouseReleased(mouseX, mouseY, state);
      }
   }

   private void updateState() {
      
      
      
      
      if (this.property.equals("default")) {
         if (WdlPermissionsUtil.isActive8()) {
            this.property = "server";
         } else {
            this.property = "user";
         }
      } else if (this.property.equals("server")) {
         this.property = "user";
      } else {
         this.property = "default";
      }

      WDLManager.properties.setProperty("Entity.TrackDistanceMode", this.property);
      this.guiButton.displayString = this.getString3();
      this.guiButton2.enabled = this.isActive();
   }

   @Override
   public void handleMouseInput() throws IOException {
      
      
      super.handleMouseInput();
      this.guiListExtendedImpl.handleMouseInput();
   }

   @Override
   public void initGui() {
      
      
      
      
      this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height - 29, "OK"));
      this.guiButton = new GuiButton(100, this.width / 2 - 155, 18, 150, 20, this.getString3());
      this.guiButton2 = new GuiButton(101, this.width / 2 + 5, 18, 150, 20, I18n.format("wdl.gui.entities.rangePresets"));
      this.property = WDLManager.properties.getProperty("Entity.TrackDistanceMode");
      this.guiButton2.enabled = this.isActive();
      this.buttonList.add(this.guiButton);
      this.buttonList.add(this.guiButton2);
      this.guiListExtendedImpl = new GuiUser$GuiListExtendedImpl(this);
   }

   @Override
   public void onGuiClosed() {
      
      WDLManager.updateState2();
   }

   static final FontRenderer resolveFontRenderer(GuiUser guiUser3) {
      return guiUser3.fontRendererObj;
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      
      
      this.drawDefaultBackground();
      this.guiListExtendedImpl.drawScreen(mouseX, mouseY, partialTicks);
      this.processFontRenderer2(this.fontRendererObj, I18n.format("wdl.gui.entities.title"), this.width / 2, 8.0F, 16777215);
      super.drawScreen(mouseX, mouseY, partialTicks);
   }
}
