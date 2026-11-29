package intent.zeroday.util;
import intent.zeroday.browser.ICefHtmlVisitor;


import org.cef.callback.CefStringVisitor;

public final class CefStringVisitorHelper implements CefStringVisitor {
   public transient ICefHtmlVisitor cefHtmlVisitor;

   @Override
   public void visit(String str) {
      this.cefHtmlVisitor.updateString(str);
   }

   public CefStringVisitorHelper(ICefHtmlVisitor cefHtmlVisitor) {
      this.cefHtmlVisitor = cefHtmlVisitor;
   }
}
