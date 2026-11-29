package intent.zeroday.ui.component;

import java.util.Arrays;

public final class GuiZeroJumpUtil extends GuiZeroClientUtil {
   public GuiZeroJumpUtil(GuiZeroMinecraftHelper... guiZeroMinecraftHelperArr) {
      super();
      
      this.setLabelText("Jump");
      this.setLabelText2("Make Player jump.");
      this.copyOnWriteArrayList.addAll(Arrays.asList(guiZeroMinecraftHelperArr));
   }
}
