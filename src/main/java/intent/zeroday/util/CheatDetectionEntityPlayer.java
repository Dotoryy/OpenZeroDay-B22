package intent.zeroday.util;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;

public final class CheatDetectionEntityPlayer {
   public transient List<CheatDetectionVELOCITYHelper> entries = Lists.newArrayList();

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public boolean canAcceptEntityPlayer(EntityPlayer player2) {
      
      Iterator iter = this.entries.iterator();
      boolean enabled;
      if ((!iter.hasNext())) {
         enabled = false;
      } else {
         while (true) {
            CheatDetectionVELOCITYHelper cheatDetectionVELOCITYHe = (CheatDetectionVELOCITYHelper)iter.next();
            if (cheatDetectionVELOCITYHe.entityPlayer == player2) {
               enabled = true;
               return true;
               
            }

            if (!iter.hasNext()) {
               enabled = false;
               break;
            }
         }
      }

      return enabled;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public CheatDetectionVELOCITYHelper resolveCheatDetectionVELOCITYHelper(EntityPlayer player3) {
      
      Iterator iter2 = this.entries.iterator();
      if ((!iter2.hasNext())) {
         return null;
      }

      do {
         CheatDetectionVELOCITYHelper cheatDetectionVELOCITYHe2 = (CheatDetectionVELOCITYHelper)iter2.next();
         if (cheatDetectionVELOCITYHe2.entityPlayer == player3) {
            return cheatDetectionVELOCITYHe2;
         }
      } while (iter2.hasNext());

      return null;
   }

   public void handleCheatDetectionVELOCITYHelper(CheatDetectionVELOCITYHelper cheatDetectionVELOCITYHe3, CheatDetectionModeType cheatDetectionModeType) {
      cheatDetectionVELOCITYHe3.resolveCheatDetectionHelper(cheatDetectionModeType).resetState();
   }
}
