package baritone.api.event;
import baritone.api.utils.BaritoneApi;


import java.util.Objects;
import java.util.Optional;

public final class PathCalcResult {
   private transient PathCalcResultType pathCalcResultType;
   private transient BaritoneApi baritoneApi;

   public final Optional<BaritoneApi> getOptional() {
      return Optional.ofNullable(this.baritoneApi);
   }

   public PathCalcResult(PathCalcResultType pathCalcResultType) {
      this(pathCalcResultType, null);
   }

   public PathCalcResult(PathCalcResultType pathCalcResultType, BaritoneApi baritoneApi2) {
      Objects.requireNonNull(pathCalcResultType);
      this.baritoneApi = baritoneApi2;
      this.pathCalcResultType = pathCalcResultType;
   }

   public final PathCalcResultType getPathCalcResultType() {
      return this.pathCalcResultType;
   }
}
