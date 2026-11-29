package intent.zeroday.ui.component;


public final class GuiCustomGuiHelper {
   public static final GuiCustomFinishedHelper resolveGuiCustomFinishedHelper(String str) {
      
      
      
      GuiCustomFinishedHelper guiCustomFinishedHelper = GuiCustomFinishedUtil.resolveGuiCustomFinishedHelper(str);
      
      GuiCustomFinishedHelper guiCustomFinishedHelper2 = guiCustomFinishedHelper;
      if (guiCustomFinishedHelper != null) {
            return guiCustomFinishedHelper;
         }

         guiCustomFinishedHelper2 = new GuiCustomFinishedHelper();

      GuiCustomFinishedHelper guiCustomFinishedHelper3 = guiCustomFinishedHelper2;
      guiCustomFinishedHelper3.labelText = str;
      GuiCustomFinishedHelper guiCustomFinishedHelper4 = guiCustomFinishedHelper3;
      GuiCustomFinishedUtil.entries.add(guiCustomFinishedHelper4);
      guiCustomFinishedHelper4.syncStorage2();
      return guiCustomFinishedHelper4;
   }
}
