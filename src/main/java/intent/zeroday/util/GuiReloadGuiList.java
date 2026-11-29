package intent.zeroday.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;

public class GuiReloadGuiList extends GuiListExtended {
   public transient int fontRendererObj;
   private transient List<IGuiListEntry> entries;
   public transient int offsetPx;

   @Override
   public IGuiListEntry getListEntry(int value) {
      return this.entries.get(value);
   }

   public void updateState() {
      this.entries.clear();
   }

   public void updateState2() {
      this.entries.add(new GuiListExtendedI(this.mc, "", 16777215));
   }

   public GuiReloadGuiList(Minecraft mcClient, int value, int value2, int fontRendererObj, int offsetPx) {
      super(mcClient, value, value2, fontRendererObj, value2 - offsetPx, mcClient.fontRendererObj.FONT_HEIGHT + 1);
      this.fontRendererObj = fontRendererObj;
      this.offsetPx = offsetPx;
      this.entries = new ArrayList<>();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void handleString(String str, String str2) {
      
      
      
      
      List list = GuiSpawnDesktopUtil.resolveList(str, this.getListWidth());
      
      Iterator iter = list.iterator();
      if ((iter.hasNext())) {
         do {
            String str3 = (String)iter.next();
            this.entries.add(new GuiListExtendedHelper(this.mc, str3, str2));
         } while (iter.hasNext());
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void updateString(String str) {
      
      
      
      List list2 = GuiSpawnDesktopUtil.resolveList(str, this.getListWidth());
      
      Iterator iter2 = list2.iterator();
      if ((iter2.hasNext())) {
         do {
            String str2 = (String)iter2.next();
            this.entries.add(new GuiListExtendedI(this.mc, str2, 16777215));
         } while (iter2.hasNext());
      }
   }

   @Override
   public int getListWidth() {
      return this.width - 18;
   }

   @Override
   public int getScrollBarX() {
      return this.width - 10;
   }

   @Override
   protected int getSize() {
      return this.entries.size();
   }
}
