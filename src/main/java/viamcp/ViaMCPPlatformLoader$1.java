package viamcp;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.protocols.base.BaseVersionProvider;
import intent.zeroday.ui.component.GuiBackViaMCP;

// $VF: synthetic class
public final class ViaMCPPlatformLoader$1 extends BaseVersionProvider {
   transient ViaMCPPlatformLoader viaMCPPlatformLoader;

   @Override
   public int getClosestServerProtocol(UserConnection userConnection) throws Exception {
      
      int value = ((userConnection.isClientSide()) ? 1 : 0);
      if (value != 0) {
            return GuiBackViaMCP.getGuiBackViaMCP().getOffsetPx();
         }

         value = super.getClosestServerProtocol(userConnection);

      return value;
   }

   ViaMCPPlatformLoader$1(ViaMCPPlatformLoader viaMCPPlatformLoader2) {
      super();
      this.viaMCPPlatformLoader = viaMCPPlatformLoader2;
      
   }
}
