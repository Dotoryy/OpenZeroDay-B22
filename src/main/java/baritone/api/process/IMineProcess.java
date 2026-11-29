package baritone.api.process;

import net.minecraft.block.Block;

public interface IMineProcess extends IBaritoneProcess {
   default void updateStringArray(String... textArr) {
      
      
      this.handleIndex(0, textArr);
   }

   default void updateBlockArray(Block... blockArr) {
      
      
      this.handleIndex2(0, blockArr);
   }

   void handleIndex2(int value, Block... blockArr2);

   void handleIndex(int value, String... textArr2);

   default void updateState2() {
      this.resetState();
   }
}
