package intent.zeroday.ui.screen;

import com.google.common.collect.Multimap;
import intent.zeroday.wdl.handler.WdlMessageType;
import intent.zeroday.wdl.handler.WdlEntityTypeAnd;
import intent.zeroday.util.GuiUserReturnedUtil;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;

// $VF: synthetic class
public final class GuiUser$GuiListExtendedImpl$1 extends ArrayList<IGuiListEntry> {
   transient GuiUser$GuiListExtendedImpl guiListExtendedImpl;

   GuiUser$GuiListExtendedImpl$1(GuiUser$GuiListExtendedImpl guiListExtendedImpl2) {
      super();
      
      
      
      
      
      
      
      this.guiListExtendedImpl = guiListExtendedImpl2;
      

      try {
         int value = 0;
         Multimap multimap = GuiUserReturnedUtil.getMultimap();
         ArrayList list = new ArrayList(multimap.keySet());
         list.remove("Passive");
         list.remove("Hostile");
         list.remove("Other");
         Collections.sort(list);
         list.add(0, "Hostile");
         list.add(1, "Passive");
         list.add("Other");

         for (Object target : list) {
            try {
               ;
            } catch (Exception ex) {
               throw ex;
            }

            String str = (String)target;
            GuiUser$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl iGuiListEntryImpl = new GuiUser$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, str);
            this.add(iGuiListEntryImpl);
            ArrayList list2 = new ArrayList(multimap.get(str));
            Collections.sort(list2);

            for (String str2 : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (list2)) {
               this.add(new GuiUser$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl2(guiListExtendedImpl2, iGuiListEntryImpl, str2));
               int textWidth = GuiUser.resolveFontRenderer(GuiUser$GuiListExtendedImpl.resolveGuiUser(guiListExtendedImpl2)).getStringWidth(str2);
               if (textWidth > value) {
                  value = textWidth;
               }
            }
         }

         GuiUser$GuiListExtendedImpl.handleGuiUserGuiListExtendedImpl2(guiListExtendedImpl2, value);
         GuiUser$GuiListExtendedImpl.handleGuiUserGuiListExtendedImpl(guiListExtendedImpl2, GuiUser$GuiListExtendedImpl.resolveIndex(guiListExtendedImpl2) + 255);
      } catch (Exception ex2) {
         WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.ERROR, "wdl.messages.generalError.failedToSetUpEntityUI", ex2);
         Minecraft.getMinecraft().displayGuiScreen(null);
      }
   }
}
