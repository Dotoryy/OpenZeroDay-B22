package intent.zeroday.ui.component;
import baritone.api.utils.BaritoneApiUtilApi;
import baritone.api.utils.IBaritone;


import java.util.Iterator;
import java.util.List;
import net.minecraft.client.entity.EntityPlayerSP;

public interface GuiZeroEntityPlayer {
   BaritoneApiUtilApi getBaritoneApiUtilApi();

   IBaritone getBaritoneCore();

   List<IBaritone> getEntries();

   // $VF: Irreducible bytecode was duplicated to produce valid code
   default IBaritone resolveBaritone(EntityPlayerSP player) {
      
      Iterator iter = this.getEntries().iterator();
      if ((!iter.hasNext())) {
         return null;
      }

      do {
         IBaritone baritone = (IBaritone)iter.next();
         if (player.equals(baritone.getBaritoneApiUtil().player())) {
            return baritone;
         }
      } while (iter.hasNext());

      return null;
   }
}
