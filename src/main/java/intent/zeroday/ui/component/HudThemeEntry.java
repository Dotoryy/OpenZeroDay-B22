package intent.zeroday.ui.component;

public final class HudThemeEntry {
   public transient int count;
   public transient String nameText;

   public HudThemeEntry(String nameText, int count) {
      this.nameText = nameText;
      this.count = count;
   }
}
