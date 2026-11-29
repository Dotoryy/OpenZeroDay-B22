package intent.zeroday.auth.model;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class AltAccountHelper {
   public transient List<GuiApiAnimationTimer> entries = new CopyOnWriteArrayList<>();

   public int getIndex() {
      return this.entries.size();
   }

   public boolean canAcceptAltAccountModeHelper(AltAccountModeHelper altAccountModeHelper2) {
      return this.canAcceptAltAccountModeHelper2(altAccountModeHelper2);
   }

   public void handleAltAccountModeHelper(AltAccountModeHelper altAccountModeHelper3, AltAccountModeType altAccountModeType, long timestampMs) {
      for (GuiApiAnimationTimer guiApiAnimationTimer : this.entries) {
         if (guiApiAnimationTimer.altAccountModeHelper == altAccountModeHelper3) {
            return;
         }
      }

      this.entries.add(new GuiApiAnimationTimer(altAccountModeHelper3, altAccountModeType, timestampMs));
   }

   public boolean canAcceptAltAccountModeHelper2(AltAccountModeHelper altAccountModeHelper4) {
      for (GuiApiAnimationTimer guiApiAnimationTimer2 : this.entries) {
            if (guiApiAnimationTimer2.altAccountModeHelper == altAccountModeHelper4 && (guiApiAnimationTimer2.lastTimeMs <= 0L || guiApiAnimationTimer2.lastTimeMs > System.currentTimeMillis() / 1000L)) {
               return true;
            }
         }

         return false;
   }

   public void updateAltAccountModeHelper(AltAccountModeHelper altAccountModeHelper5) {
      for (GuiApiAnimationTimer guiApiAnimationTimer3 : this.entries) {
         if (guiApiAnimationTimer3.altAccountModeHelper == altAccountModeHelper5) {
            this.entries.remove(guiApiAnimationTimer3);
         }
      }
   }

   public void handleAltAccountModeHelper2(AltAccountModeHelper altAccountModeHelper6, AltAccountModeType altAccountModeType2) {
      this.handleAltAccountModeHelper(altAccountModeHelper6, altAccountModeType2, -1L);
   }
}
