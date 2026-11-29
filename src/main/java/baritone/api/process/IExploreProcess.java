package baritone.api.process;

import java.nio.file.Path;

public interface IExploreProcess extends IBaritoneProcess {
   void handlePath(Path path, boolean enabled) throws Exception;

   void handleIndex2(int value, int value2);
}
