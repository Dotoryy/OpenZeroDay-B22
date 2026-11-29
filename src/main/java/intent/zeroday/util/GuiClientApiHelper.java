package intent.zeroday.util;
import intent.zeroday.browser.ICefHtmlVisitor;


public interface GuiClientApiHelper {
   int getTextureID();

   void injectKeyReleasedByKeyCode(int value, char charCode, int value2);

   void injectMouseMove(int posX, int posY, int posZ, boolean enabled);

   void resize(int value, int value2);

   void draw(double left, double top, double right, double bottom);

   void loadURL(String str);

   void injectMouseWheel(int value, int value2, int value3, int value4, int value5);

   void injectKeyPressedByKeyCode(int value, char charCode, int value2);

   void close();

   void goBack();

   void visitSource(ICefHtmlVisitor cefHtmlVisitor);

   void injectKeyTyped(char charCode, int value);

   void runJS(String str, String str2);

   void goForward();

   void injectMouseButton(int value, int value2, int value3, int value4, boolean enabled, int value5);

   boolean isPageLoading();

   String getURL();
}
