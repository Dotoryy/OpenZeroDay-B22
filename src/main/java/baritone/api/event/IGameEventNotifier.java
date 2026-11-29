package baritone.api.event;
import intent.zeroday.util.BlockPosHelper;
import intent.zeroday.util.PacketHelper;
import intent.zeroday.util.WorldClientHelper;


public interface IGameEventNotifier {
   void updatePacketHelper(PacketHelper packetHelper);

   void onPlayerUpdate(PlayerUpdateEvent playerUpdateEvent);

   void onBaritoneChat(BaritoneChatEvent baritoneChatEvent);

   void updateWorldClientHelper(WorldClientHelper worldClientHelper);

   void onRotationMoveState(RotationMoveStateEvent rotationMoveStateEvent);

   void updatePacketHelper2(PacketHelper packetHelper2);

   void onPathRender(PathRenderEvent pathRenderEvent);

   void onSprintState(SprintStateEvent sprintStateEvent);

   void onBaritoneTick(BaritoneTickEvent baritoneTickEvent);

   void updateBlockPosHelper(BlockPosHelper blockPosHelper);

   void onPathCalc(PathCalcEvent pathCalcEvent);

   void onChunkPost(ChunkPostEvent chunkPostEvent);

   void updateState();
}
