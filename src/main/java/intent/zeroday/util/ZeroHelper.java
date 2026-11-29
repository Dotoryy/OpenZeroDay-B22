package intent.zeroday.util;

import java.util.ArrayList;
import java.util.List;

public final class ZeroHelper {
   private transient List<String> entries = new ArrayList<>(20);
   private transient boolean active = true;
   private transient String nameText;
   private transient String nameText2;

   protected void setNameText(String nameText) {
      this.nameText = nameText;
   }

   protected void setNameText2(String nameText2) {
      this.nameText2 = nameText2;
   }

   public boolean isActive() {
      return this.active;
   }

   public String getNameText2() {
      return this.nameText2;
   }

   public List<String> getEntries() {
      return this.entries;
   }

   public String getNameText() {
      return this.nameText;
   }

   public void setActive(boolean active) {
      this.active = active;
   }

   public List<String> getList() {
      List list = this.entries;
      list.add(0, this.nameText);
      return list;
   }
}
