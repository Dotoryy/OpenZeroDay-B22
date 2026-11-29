package intent.zeroday.ui.component;

public final class GuiClickHelperUtil {
   public transient boolean expanded;
   public transient float renderPos;
   public transient float renderPos2;
   public transient float renderPos3;
   public transient float renderPos4;
   public transient float renderPos5;

   public GuiClickHelperUtil(float renderPos5, float renderPos3, float renderPos, float renderPos4) {
      this.renderPos5 = renderPos5;
      this.renderPos3 = renderPos3;
      this.renderPos = renderPos;
      this.renderPos4 = renderPos4;
   }
}
