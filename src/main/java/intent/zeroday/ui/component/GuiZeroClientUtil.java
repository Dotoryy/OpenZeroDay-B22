package intent.zeroday.ui.component;
import intent.zeroday.util.ClientUtilHelper;


import com.google.common.collect.Lists;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class GuiZeroClientUtil extends ClientUtilHelper {
   public transient CopyOnWriteArrayList<GuiZeroMinecraftHelper> copyOnWriteArrayList = Lists.newCopyOnWriteArrayList();
   public transient List<Double> entries = Lists.newArrayList();
   public transient boolean expanded;
   public transient String labelText;
   public transient String labelText2;

   public String getLabelText2() {
      return this.labelText2;
   }

   public String getLabelText() {
      return this.labelText;
   }

   public boolean isExpanded() {
      return this.expanded;
   }

   public void setExpanded(boolean expanded) {
      this.expanded = expanded;
   }

   @Override
   public String toString() {
      return this.labelText + " " + this.entries;
   }

   public void setLabelText2(String labelText2) {
      this.labelText2 = labelText2;
   }

   public void setLabelText(String labelText) {
      this.labelText = labelText;
   }
}
