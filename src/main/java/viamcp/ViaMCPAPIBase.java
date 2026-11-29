package viamcp;
import io.netty.buffer.ByteBuf;


import com.viaversion.viaversion.ViaAPIBase;
import java.util.UUID;

public final class ViaMCPAPIBase extends ViaAPIBase<UUID> {

   
   @Override
   public int getPlayerVersion(java.util.UUID argument0) {
      return (int) ((this).getPlayerVersion(((java.util.UUID)(argument0))));
   }




   
   @Override
   public void sendRawPacket(java.util.UUID argument0, io.netty.buffer.ByteBuf argument1) {
      (this).sendRawPacket(((java.util.UUID)(argument0)), argument1);
   }



}
