package intent.zeroday.util;
import intent.zeroday.browser.ICefQueryCallback;


public interface GuiClientApiUtil {
   boolean canAcceptGuiClientApiHelper(GuiClientApiHelper guiClientApiHelper, long timestampMs, String str, boolean enabled, ICefQueryCallback cefQueryCallback);

   void handleGuiClientApiHelper4(GuiClientApiHelper guiClientApiHelper2, long timestampMs);
}
