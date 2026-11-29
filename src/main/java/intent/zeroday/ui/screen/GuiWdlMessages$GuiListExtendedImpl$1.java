package intent.zeroday.ui.screen;

import intent.zeroday.wdl.handler.WdlEntityTypeAnd;
import intent.zeroday.wdl.handler.WdlCategoryHelper;
import intent.zeroday.wdl.handler.WDLManagerEnumChat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;

// $VF: synthetic class
public final class GuiWdlMessages$GuiListExtendedImpl$1 extends ArrayList<IGuiListEntry> {
   transient GuiWdlMessages$GuiListExtendedImpl guiListExtendedImpl;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   GuiWdlMessages$GuiListExtendedImpl$1(GuiWdlMessages$GuiListExtendedImpl guiListExtendedImpl2) {
      super();
      
      this.guiListExtendedImpl = guiListExtendedImpl2;
      
      Map map = WdlEntityTypeAnd.getListMultimap().asMap();
      Iterator iter = map.entrySet().iterator();
      if ((iter.hasNext())) {
         do {
            Entry mapEntry = (Entry)iter.next();
            this.add(new GuiWdlMessages$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, (WdlCategoryHelper)mapEntry.getKey()));
            Iterator iter2 = ((Collection)mapEntry.getValue()).iterator();
            if ((iter2.hasNext())) {
               do {
                  WDLManagerEnumChat wdlManagerEnumChat = (WDLManagerEnumChat)iter2.next();
                  this.add(new GuiWdlMessages$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl2(guiListExtendedImpl2, wdlManagerEnumChat, (WdlCategoryHelper)mapEntry.getKey()));
               } while (iter2.hasNext());
            }
         } while (iter.hasNext());
      }
   }
}
