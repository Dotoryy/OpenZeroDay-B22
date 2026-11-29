package intent.zeroday.ui.component;


public final class HudRendererHelper {
   private transient float renderPos;
   private transient float renderPos2;
   private transient float renderPos3;
   private transient long timestampMs;
   private transient float renderPos4;

   public void handleAngle(float amountF, float amountF2, int value, int value2) {
      long timestampMs = System.currentTimeMillis();
      long elapsedMs = timestampMs - this.timestampMs;
      this.timestampMs = timestampMs;
      this.renderPos2 = HudColorMathUtil.transformAngle(amountF, this.renderPos2, 8L, value);
      this.renderPos3 = HudColorMathUtil.transformAngle(amountF2, this.renderPos3, 8L, value2);
   }

   public HudRendererHelper(float renderPos, float renderPos4, float renderPos2, float renderPos3) {
      this.renderPos = renderPos;
      this.renderPos4 = renderPos4;
      this.renderPos2 = renderPos2;
      this.renderPos3 = renderPos3;
   }

   public float getRenderPos2() {
      return this.renderPos2;
   }

   public void setRenderPos2(float renderPos2) {
      this.renderPos2 = renderPos2;
   }

   public float getRenderPos3() {
      return this.renderPos3;
   }

   public float getRenderPos4() {
      return this.renderPos4;
   }

   public void setRenderPos3(float renderPos3) {
      this.renderPos3 = renderPos3;
   }

   public void handleAngle2(float amountF, float amountF2, int value, int value2) {
      long timestampMs = System.currentTimeMillis();
      
      long elapsedMs = timestampMs - this.timestampMs;
      
      if (elapsedMs > 60L) {
            elapsedMs = 16L;
         }

         this.timestampMs = timestampMs;
         this.renderPos2 = HudColorMathUtil.transformAngle(amountF, this.renderPos2, elapsedMs, value);
         this.renderPos3 = HudColorMathUtil.transformAngle(amountF2, this.renderPos3, elapsedMs, value2);
   }

   public float getRenderPos() {
      return this.renderPos;
   }

   public void setRenderPos(float renderPos) {
      this.renderPos = renderPos;
   }

   public void setRenderPos4(float renderPos4) {
      this.renderPos4 = renderPos4;
   }
}
