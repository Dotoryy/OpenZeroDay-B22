package intent.zeroday.ui.component;

import com.google.common.collect.Lists;
import java.util.List;

public final class GuiZeroVertexFormat {
   public transient List<GuiZeroGuiUtil> entries;

   public GuiZeroVertexFormat() {
      
      this.entries = Lists.newArrayList();
      this.entries.add(new GuiZeroGuiUtil("Position", "Move Player to a position relative to current position."));
      this.entries.add(new GuiZeroGuiUtil("Keybind State", "Hold or release Minecraft Keybinds."));
      this.entries.add(new GuiZeroGuiUtil("Motion", "Set Player motion in three dimensions."));
      this.entries.add(new GuiZeroGuiUtil("Speed", "Set Player movement speed."));
      this.entries.add(new GuiZeroGuiUtil("Jump", "Make Player jump."));
      this.entries.add(new GuiZeroGuiUtil("Rotation", "Rotate Player head, client or server side."));
      this.entries.add(new GuiZeroGuiUtil("Ground State", "Set Player OnGround state, client or server side."));
      this.entries.add(new GuiZeroGuiUtil("Timer Speed", "Modify the speed of the game."));
   }
}
