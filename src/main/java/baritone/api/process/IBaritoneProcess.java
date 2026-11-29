package baritone.api.process;


public interface IBaritoneProcess {
   double coordVal = -1.0;
   String d = "INACTIVE";

   boolean isActive2();

   String getString();

   default String getString2() {
      
      
      
      
      
      
      IBaritoneProcess inactiveApi = this;
      if (!this.isActive2()) {
            return d;
         }

         inactiveApi = this;

      return inactiveApi.getString();
   }

   void resetState();

   GuiClientBlockUtil resolveGuiClientBlockUtil(boolean enabled, boolean enabled2);

   default double getDistance() {
      return -1.0;
   }

   boolean isActive();
}
