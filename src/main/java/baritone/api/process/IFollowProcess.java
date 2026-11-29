package baritone.api.process;

import java.util.List;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;

public interface IFollowProcess extends IBaritoneProcess {
   Predicate<Entity> getPredicate();

   default void updateState2() {
      this.resetState();
   }

   void setPredicate(Predicate<Entity> predicate);

   List<Entity> getPredicate2();
}
