package intent.zeroday.util;

public interface GuiClientApi {
   GuiClientApiHelper resolveGuiClientApiHelper(String str, boolean enabled);

   String transformString(String str);

   GuiClientApiHelper resolveGuiClientApiHelper2(String str);

   void handleString(String str, Class targetClass, boolean enabled, boolean enabled2, boolean enabled3, boolean enabled4, boolean enabled5, boolean enabled6, boolean enabled7);

   void updateGuiClientApiUtil(GuiClientApiUtil guiClientApiUtil);

   boolean canAcceptString(String str);

   String transformString2(String str);

   void updateString(String str);

   void updateGuiClientApiEntry(GuiClientApiEntry guiClientApiEntry);

   boolean isActive();
}
