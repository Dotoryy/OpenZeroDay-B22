package intent.zeroday.ui.component;

import com.google.common.collect.Lists;
import java.util.concurrent.CopyOnWriteArrayList;

public final class GuiZeroHelperHandler {
   public transient long timestampMs;
   public transient CopyOnWriteArrayList<GuiZeroClientUtil> copyOnWriteArrayList = Lists.newCopyOnWriteArrayList();
   public transient String labelText;
   public transient boolean expanded;

   public GuiZeroHelperHandler(String labelText) {
      this.labelText = labelText;
      this.timestampMs = System.currentTimeMillis() / 1000L;
   }

   public GuiZeroHelperHandler(String labelText, long timestampMs) {
      this.labelText = labelText;
      this.timestampMs = timestampMs;
   }
}
