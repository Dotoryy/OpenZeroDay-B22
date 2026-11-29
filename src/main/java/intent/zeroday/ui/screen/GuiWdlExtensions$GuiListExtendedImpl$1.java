package intent.zeroday.ui.screen;

import intent.zeroday.wdl.handler.WDLManagerClazzUtil;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;
import intent.zeroday.wdl.WDLModInfo;

// $VF: synthetic class
public final class GuiWdlExtensions$GuiListExtendedImpl$1 extends ArrayList<IGuiListEntry> {
   transient GuiWdlExtensions$GuiListExtendedImpl guiListExtendedImpl;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   GuiWdlExtensions$GuiListExtendedImpl$1(GuiWdlExtensions$GuiListExtendedImpl guiListExtendedImpl2) {
      super();
      
      
      
      this.guiListExtendedImpl = guiListExtendedImpl2;
      
      Iterator iter = WDLManagerClazzUtil.getMap().values().iterator();
      if ((iter.hasNext())) {
         do {
            WDLModInfo wdlModInfo = (WDLModInfo)iter.next();
            this.add(new GuiWdlExtensions$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(guiListExtendedImpl2, wdlModInfo));
         } while (iter.hasNext());
      }
   }
}
