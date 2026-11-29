package viamcp;

import com.viaversion.viaversion.api.platform.PlatformTask;
import java.util.concurrent.Future;

public final class FutureTaskId implements PlatformTask {
   private transient Future<?> future;

   public Future<?> getFuture() {
      return this.future;
   }

   @Override
   public void cancel() {
      this.future.cancel(false);
   }

   public FutureTaskId(Future<?> future2) {
      this.future = future2;
   }

   public Object getObject() {
      return this.getFuture();
   }
}
