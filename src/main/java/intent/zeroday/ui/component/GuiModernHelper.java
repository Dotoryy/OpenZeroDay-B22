package intent.zeroday.ui.component;
import intent.zeroday.util.SuperheroFXHelper;


public final class GuiModernHelper {
   public transient SuperheroFXHelper superheroFXHelper = new SuperheroFXHelper();

   public float getAngle() {
      return (float)ModernGuiMathUtil.resolveDistance(this.superheroFXHelper.getAngle(), 1.3F);
   }

   public void handleAngle(float amountF, float amountF2) {
      this.superheroFXHelper.handleAngle(amountF, amountF2);
   }

   public void updateAngle(float amountF) {
      this.superheroFXHelper.updateAngle(amountF);
   }
}
