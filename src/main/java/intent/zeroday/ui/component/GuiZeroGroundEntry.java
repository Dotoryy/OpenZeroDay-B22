package intent.zeroday.ui.component;

import com.google.common.collect.Lists;
import java.util.List;

public final class GuiZeroGroundEntry {
   public transient List<GuiZeroGuiHelper> entries;

   public GuiZeroGroundEntry() {
      
      this.entries = Lists.newArrayList();
      this.entries.add(new GuiZeroGuiHelper(this, "On Ground", "Get if Player is on the ground."));
      this.entries.add(new GuiZeroGuiHelper(this, "Fall Distance", "Get Player fall distance."));
      this.entries.add(new GuiZeroGuiHelper(this, "Is Moving", "Get if any move keybinds are pressed."));
      this.entries.add(new GuiZeroGuiHelper(this, "Motion Y", "Get Player vertical motion."));
      this.entries.add(new GuiZeroGuiHelper(this, "Touching Wall", "Get if Player bounding box is colliding with wall."));
      this.entries.add(new GuiZeroGuiHelper(this, "Solid Block Below", "Get if block under Player is a full block."));
      this.entries.add(new GuiZeroGuiHelper(this, "Blocking", "Get if Player is blocking with a sword."));
      this.entries.add(new GuiZeroGuiHelper(this, "Eating", "Get if Player is consuming food."));
   }
}
