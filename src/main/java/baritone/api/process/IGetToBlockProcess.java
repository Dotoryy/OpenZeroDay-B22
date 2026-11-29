package baritone.api.process;

import net.minecraft.block.Block;

public interface IGetToBlockProcess extends IBaritoneProcess {
   boolean isActive4();

   void updateBlockArray(Block... blockArr);

   boolean isActive3();
}
