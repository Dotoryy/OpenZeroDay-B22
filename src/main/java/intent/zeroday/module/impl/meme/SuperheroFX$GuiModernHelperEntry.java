package intent.zeroday.module.impl.meme;

import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.ui.component.GuiModernHelper;
import intent.zeroday.util.SuperheroFXHelper;

// $VF: synthetic class
public final class SuperheroFX$GuiModernHelperEntry {
   public transient double coordVal;
   public transient int offsetPx;
   public transient float renderPos;
   public transient double coordVal2;
   public transient float renderPos2;
   public transient GuiModernHelper guiModernHelper;
   public transient double coordVal3;
   public transient double coordVal4;
   public transient double coordVal5;
   public transient SuperheroFXHelper superheroFXHelper;
   public transient float renderPos3;
   public transient int offsetPx2;
   public transient float renderPos4;
   public transient double coordVal6;
   transient SuperheroFX superheroFX;
   public transient int offsetPx3;

   public void updateState() {
      this.guiModernHelper.handleAngle(1.0F, 0.05F);
      this.superheroFXHelper.handleAngle(1.0F, 0.08F);
   }

   public SuperheroFX$GuiModernHelperEntry(SuperheroFX superheroFX2, double coordVal, double coordVal6, double coordVal3, float renderPos3, float renderPos, int offsetPx, int offsetPx2, int offsetPx3) {
      this.superheroFX = superheroFX2;
      
      this.guiModernHelper = new GuiModernHelper();
      this.superheroFXHelper = new SuperheroFXHelper();
      this.coordVal = coordVal;
      this.coordVal6 = coordVal6;
      this.coordVal3 = coordVal3;
      this.renderPos3 = renderPos3;
      this.renderPos = renderPos;
      this.offsetPx2 = offsetPx2;
      this.offsetPx3 = offsetPx3;
      this.offsetPx = offsetPx;
      this.coordVal4 = KillAura.resolveAngle((-2.0), 2.0);
      this.coordVal5 = KillAura.resolveAngle((-2.0), 2.0);
      this.renderPos4 = KillAura.resolveAngle((-20.0), 20.0);
      this.renderPos2 = KillAura.resolveAngle((-20.0), 20.0);
   }
}
