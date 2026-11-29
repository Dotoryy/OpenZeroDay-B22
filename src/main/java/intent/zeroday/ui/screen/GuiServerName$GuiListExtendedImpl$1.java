package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiUpdateUpdateAllow;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;

// $VF: synthetic class
public final class GuiServerName$GuiListExtendedImpl$1 extends ArrayList<IGuiListEntry> {
   transient GuiServerName$GuiListExtendedImpl guiListExtendedImpl;

   GuiServerName$GuiListExtendedImpl$1(GuiServerName$GuiListExtendedImpl guiListExtendedImpl2) {
      super();
      
      
      
      
      
      this.guiListExtendedImpl = guiListExtendedImpl2;
      this.add(new GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, "worldOverrides", new GuiSpawnX(GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(guiListExtendedImpl2)), true));
      this.add(new GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, "generatorOverrides", new GuiRandomSeed(GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(guiListExtendedImpl2)), true));
         this.add(new GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, "playerOverrides", new GuiPlayerHealth(GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(guiListExtendedImpl2)), true));
         this.add(new GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, "entityOptions", new GuiUser(GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(guiListExtendedImpl2)), true));
         this.add(new GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, "backupOptions", new GuiBackup(GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(guiListExtendedImpl2)), true));
         this.add(new GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, "messageOptions", new GuiWdlMessages(GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(guiListExtendedImpl2)), false));
         this.add(
            new GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, "permissionsInfo", new GuiReloadPermissions(GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(guiListExtendedImpl2)), false)
         );
         this.add(new GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, "about", new GuiWdlAbout(GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(guiListExtendedImpl2)), false));
         if (GuiUpdateUpdateAllow.isActive()) {
            this.add(
               0,
               new GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(
                  guiListExtendedImpl2, "updates.hasNew", new GuiUpdateMinecraftVersion(GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(guiListExtendedImpl2)), false
               )
            );
         } else {
            this.add(
               new GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, "updates", new GuiUpdateMinecraftVersion(GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(guiListExtendedImpl2)), false)
            );
         }
   }
}
