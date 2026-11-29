package baritone.api.utils;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.process.IBaritoneProcess;


import java.util.Optional;

public interface ISelectionManager {
   void updateBaritoneProcess(IBaritoneProcess inactiveApi);

   Optional<GuiClientBlockUtil> getOptional2();

   Optional<IBaritoneProcess> getOptional();
}
