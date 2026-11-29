package intent.zeroday.ui.screen;

import intent.zeroday.wdl.handler.WdlMessageType;
import intent.zeroday.wdl.handler.WdlEntityTypeAnd;
import intent.zeroday.wdl.handler.WdlPermissionsUtil;
import intent.zeroday.util.GuiReloadGuiList;
import intent.zeroday.wdl.WDLManager;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;

public final class GuiReloadPermissions extends GuiScreen {
   private transient GuiButton guiButton;
   private transient GuiReloadGuiList guiReloadGuiList;
   private transient int netHandler = -1;
   private static int offsetPx;
   private transient GuiScreen guiScreen;
   private static int offsetPx2;

   @Override
   public void initGui() {
      
      
      this.buttonList.clear();
      
      this.buttonList.add(new GuiButton(100, this.width / 2 - 100, this.height - 29, I18n.format("gui.done")));
      this.buttonList.add(new GuiButton(200, this.width / 2 - 155, 39, 100, 20, I18n.format("wdl.gui.permissions.current")));
      boolean active7 = WdlPermissionsUtil.isActive7();
         if (active7) {
            this.buttonList.add(new GuiButton(201, this.width / 2 - 50, 39, 100, 20, I18n.format("wdl.gui.permissions.request")));
            this.buttonList.add(new GuiButton(202, this.width / 2 + 55, 39, 100, 20, I18n.format("wdl.gui.permissions.overrides")));
         }

         this.guiButton = new GuiButton(1, this.width / 2 + 5, 18, 150, 20, "Reload permissions");
         this.buttonList.add(this.guiButton);
         this.guiReloadGuiList = new GuiReloadGuiList(this.mc, this.width, this.height, 61, 32);
         this.guiReloadGuiList.updateString("\u00a7c\u00a7lThis is a work in progress.");
         boolean active6 = WdlPermissionsUtil.isActive6();
         if (active6) {
            this.guiReloadGuiList.updateState2();
            if (!WdlPermissionsUtil.isActive7()) {
               this.guiReloadGuiList
                  .updateString(
                     "\u00a7cThe serverside permission plugin is out of date and does support permission requests.  Please go ask a server administrator to update the plugin."
                  );
               this.guiReloadGuiList.updateState2();
            }

            if (WdlPermissionsUtil.getString() != null) {
               this.guiReloadGuiList.updateString("Note from the server moderators: ");
               this.guiReloadGuiList.updateString(WdlPermissionsUtil.getString());
               this.guiReloadGuiList.updateState2();
            }

            this.guiReloadGuiList.updateString("These are your current permissions:");
            this.guiReloadGuiList.updateString("Can download: " + WdlPermissionsUtil.isActive11());
            this.guiReloadGuiList.updateString("Can save chunks as you move: " + WdlPermissionsUtil.isActiveState5());
            if (!WdlPermissionsUtil.isActiveState5() && WdlPermissionsUtil.isActive11()) {
               this.guiReloadGuiList.updateString("Nearby chunk save radius: " + WdlPermissionsUtil.getCount());
            }

            this.guiReloadGuiList.updateString("Can save entities: " + WdlPermissionsUtil.isActive10());
            this.guiReloadGuiList.updateString("Can save tile entities: " + WdlPermissionsUtil.isActive());
            this.guiReloadGuiList.updateString("Can save containers: " + WdlPermissionsUtil.isActive4());
            this.guiReloadGuiList
               .updateString("Received entity ranges: " + WdlPermissionsUtil.isActive8() + " (" + WdlPermissionsUtil.getMap3().size() + " total)");
         }
   }

   public GuiReloadPermissions(GuiScreen guiScreen2) {
      this.guiScreen = guiScreen2;
   }

   @Override
   public void handleMouseInput() throws IOException {
      
      
      super.handleMouseInput();
      this.guiReloadGuiList.handleMouseInput();
   }

   @Override
   public void updateScreen() {
      
      if (this.netHandler > 0) {
         this.netHandler--;
      } else if (this.netHandler == 0) {
         this.initGui();
         this.netHandler = -1;
      }
   }

   @Override
   public void mouseReleased(int mouseX, int mouseY, int state) {
      
      
      if (!this.guiReloadGuiList.mouseReleased(mouseX, mouseY, state)) {
         super.mouseReleased(mouseX, mouseY, state);
      }
   }

   @Override
   public void onGuiClosed() {
      
      WDLManager.updateState2();
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      if (this.guiReloadGuiList != null) {
         this.guiReloadGuiList.drawScreen(mouseX, mouseY, partialTicks);
         this.processFontRenderer2(this.fontRendererObj, "Permission info", this.width / 2, 8.0F, 16777215);
         if (!WdlPermissionsUtil.isActive6()) {
            this.processFontRenderer2(
               this.fontRendererObj,
               "No permissions received; defaulting to everything enabled.",
               this.width / 2,
               (this.height - 32 - 23) / 2 + 23 - this.fontRendererObj.FONT_HEIGHT / 2,
               16777215
            );
         }

         super.drawScreen(mouseX, mouseY, partialTicks);
      }
   }

   @Override
   public void actionPerformed(GuiButton guiButton2) throws IOException {
      
      
      
      
      if (guiButton2.id == 1) {
         C17PacketCustomPayload c17PacketCustomPayload;
         try {
            c17PacketCustomPayload = new C17PacketCustomPayload("WDL|INIT", new PacketBuffer(Unpooled.copiedBuffer("1.8.9a-beta2".getBytes("UTF-8"))));
         } catch (UnsupportedEncodingException unsupportedEncodingException) {
            WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.ERROR, "wdl.messages.generalError.noUTF8");
            c17PacketCustomPayload = new C17PacketCustomPayload("WDL|INIT", new PacketBuffer(Unpooled.buffer()));
         }

         WDLManager.minecraft.getNetHandler().addToSendQueue(c17PacketCustomPayload);
         guiButton2.enabled = false;
         guiButton2.displayString = "Refershing...";
         this.netHandler = 50;
      }

      if (guiButton2.id == 100) {
         this.mc.displayGuiScreen(this.guiScreen);
      }

      if (guiButton2.id == 201) {
         this.mc.displayGuiScreen(new GuiPermissionRequest(this.guiScreen));
      }

      if (guiButton2.id == 202) {
         this.mc.displayGuiScreen(new GuiSendRequest(this.guiScreen));
      }
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      
      
      this.guiReloadGuiList.mouseClicked(mouseX, mouseY, mouseButton);
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }
}
