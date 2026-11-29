package intent.zeroday.auth.model;

import intent.zeroday.ui.anim.AnimationTimer;

public final class GuiApiAnimationTimer {
   public transient AltAccountModeType altAccountModeType;
   public transient AltAccountModeHelper altAccountModeHelper;
   public transient long lastTimeMs;
   public transient AnimationTimer animationTimer = new AnimationTimer();

   public void setAltAccountModeType(AltAccountModeType altAccountModeType2) {
      this.altAccountModeType = altAccountModeType2;
   }

   public long getLastTimeMs() {
      return this.lastTimeMs;
   }

   public GuiApiAnimationTimer(AltAccountModeHelper altAccountModeHelper2, AltAccountModeType altAccountModeType3, long lastTimeMs) {
      this.altAccountModeHelper = altAccountModeHelper2;
      this.altAccountModeType = altAccountModeType3;
      this.lastTimeMs = lastTimeMs;
   }

   public AltAccountModeType getAltAccountModeType() {
      return this.altAccountModeType;
   }

   public AltAccountModeHelper getAltAccountModeHelper() {
      return this.altAccountModeHelper;
   }

   public GuiApiAnimationTimer(AltAccountModeHelper altAccountModeHelper3, AltAccountModeType altAccountModeType4) {
      this.altAccountModeHelper = altAccountModeHelper3;
      this.altAccountModeType = altAccountModeType4;
   }

   public void setAltAccountModeHelper(AltAccountModeHelper altAccountModeHelper4) {
      this.altAccountModeHelper = altAccountModeHelper4;
   }

   public void setLastTimeMs(long lastTimeMs) {
      this.lastTimeMs = lastTimeMs;
   }

   public GuiApiAnimationTimer(AltAccountModeHelper altAccountModeHelper5) {
      this.altAccountModeHelper = altAccountModeHelper5;
   }
}
