package intent.zeroday.browser;
import intent.zeroday.util.GuiClientApiHelper;


public final class YoutubeHelper implements GuiClientApiHelper {
   @Override
   public void resize(int value, int value2) {
   }

   @Override
   public void visitSource(ICefHtmlVisitor cefHtmlVisitor) {
      cefHtmlVisitor.updateString("https://www.youtube.com/watch?v=VX5gXHcbJAk");
   }

   @Override
   public void draw(double left, double top, double right, double bottom) {
   }

   @Override
   public void injectKeyTyped(char charCode, int value) {
   }

   @Override
   public void goForward() {
   }

   @Override
   public void injectMouseButton(int value, int value2, int value3, int value4, boolean enabled, int value5) {
   }

   @Override
   public void injectMouseWheel(int value, int value2, int value3, int value4, int value5) {
   }

   @Override
   public void runJS(String str, String str2) {
   }

   @Override
   public void injectKeyReleasedByKeyCode(int value, char charCode, int value2) {
   }

   @Override
   public void injectMouseMove(int posX, int posY, int posZ, boolean enabled) {
   }

   @Override
   public void goBack() {
   }

   @Override
   public int getTextureID() {
      return 0;
   }

   @Override
   public void injectKeyPressedByKeyCode(int value, char charCode, int value2) {
   }

   @Override
   public String getURL() {
      return "about:blank";
   }

   @Override
   public void loadURL(String str) {
   }

   @Override
   public boolean isPageLoading() {
      return true;
   }

   @Override
   public void close() {
   }
}
