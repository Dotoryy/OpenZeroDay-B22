package intent.zeroday.ui.component;

public final class GuiConfigException extends Exception {
   private static long lastTimeMs;

   public GuiConfigException(String str) {
      super(str);
   }
}
