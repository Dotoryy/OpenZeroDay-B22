package intent.zeroday.util;

import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.src.Config;
import net.minecraft.util.IThreadListener;

public final class PacketUtilHelper {
   public static int dimensionID = Integer.MIN_VALUE;

   public static final void renderPacket(Packet packet) {
      
      
      
      if (packet instanceof S08PacketPlayerPosLook) {
         Config.getRenderGlobal().onPlayerPositionSet();
      }

      if (packet instanceof S07PacketRespawn) {
         S07PacketRespawn s07PacketRespawn = (S07PacketRespawn)packet;
         dimensionID = s07PacketRespawn.getDimensionID();
      } else if (packet instanceof S01PacketJoinGame) {
         S01PacketJoinGame s01PacketJoinGame = (S01PacketJoinGame)packet;
         dimensionID = s01PacketJoinGame.getDimension();
      } else {
         dimensionID = Integer.MIN_VALUE;
      }
   }

   public static final void handlePacket(Packet packet2, INetHandler iNetHandler, IThreadListener iThreadListener) throws RuntimeExceptionHelper {
      
      
      if (!iThreadListener.isCallingFromMinecraftThread()) {
         iThreadListener.addScheduledTask(new RunnableTaskPacket(packet2, iNetHandler));
         throw RuntimeExceptionHelper.runtimeExceptionHelper;
      }

      renderPacket(packet2);
   }
}
