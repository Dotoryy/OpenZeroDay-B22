package intent.zeroday.browser;


public class GuiDiscordHelper {
   public transient String labelText;
   public transient GuiDiscordHelperUtil guiDiscordHelperUtil;
   public transient float renderPos;
   public transient float renderPos2;
   public transient float renderPos3;
   public transient float renderPos4;
   public transient float renderPos5;
   public transient boolean expanded;

   public void handleString(String str, float amountF, float amountF2, float amountF3, float amountF4, float amountF5) {
      
      
      this.guiDiscordHelperUtil.handleString(str, amountF, amountF2, amountF3, amountF4, amountF5);
   }

   public void handleAngle(float renderPos5, float renderPos4) {
      this.renderPos5 = renderPos5;
      this.renderPos4 = renderPos4;
   }

   public void resetState() {
   }

   public void updateState3() {
      
      
      
      GuiDiscordHelper guiDiscordHelper = this;
      if (this.expanded) {
            return;
         }

         this.guiDiscordHelperUtil.expanded2 = true;
         guiDiscordHelper = this;

      guiDiscordHelper.updateState();
   }

   public GuiDiscordHelper(GuiDiscordHelperUtil guiDiscordHelperUtil2) {
      this.guiDiscordHelperUtil = guiDiscordHelperUtil2;
   }

   public void setRenderPos(float renderPos) {
      this.renderPos = renderPos;
   }

   public void updateState4() {
      
      
      this.guiDiscordHelperUtil
         .handleString(
            this.labelText, this.renderPos5, this.renderPos4, this.renderPos3, this.renderPos2, this.renderPos
         );
   }

   public void resetState2() {
      this.expanded = true;
      this.guiDiscordHelperUtil.expanded2 = false;
   }

   public void handleAngle2(float renderPos3, float renderPos2) {
      this.renderPos3 = renderPos3;
      this.renderPos2 = renderPos2;
   }

   public void updateFlag(boolean enabled) {
      this.guiDiscordHelperUtil.expanded = enabled;
   }

   public void updateState5() {
      
      GuiDiscordHelper guiDiscordHelper2 = this;
      if (this.expanded) {
            return;
         }

         this.guiDiscordHelperUtil.expanded2 = false;
         guiDiscordHelper2 = this;

      guiDiscordHelper2.resetState();
   }

   public void resetState3() {
      this.expanded = false;
   }

   public void setLabelText(String labelText) {
      this.labelText = labelText;
   }

   public boolean isActive() {
      return this.guiDiscordHelperUtil.expanded;
   }

   public void updateState() {
   }
}
