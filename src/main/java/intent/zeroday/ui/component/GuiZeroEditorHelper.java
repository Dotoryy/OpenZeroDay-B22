package intent.zeroday.ui.component;

import com.google.common.collect.Lists;
import java.util.List;

public final class GuiZeroEditorHelper {
   public transient List<GuiZeroHelper> entries;

   public GuiZeroEditorHelper() {
      
      this.entries = Lists.newArrayList();
      this.entries.add(new GuiZeroHelper("Editor", "Module Flow View"));
      this.entries.add(new GuiZeroHelper("Player Actions", "Position, Motion, Rotation..."));
      this.entries.add(new GuiZeroHelper("World Properties", "Loaded Players, Bounding Box..."));
      this.entries.add(new GuiZeroHelper("Player Properties", "OnGround, FallDistance, IsMoving..."));
      this.entries.add(new GuiZeroHelper("Utilities", "Timer, Angles, Aim..."));
      this.entries.add(new GuiZeroHelper("Math", "Multiply, Divide, Random. Range..."));
      this.entries.add(new GuiZeroHelper("Programming", "Variables, Conditional Statements..."));
   }
}
