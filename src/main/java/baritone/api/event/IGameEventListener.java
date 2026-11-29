package baritone.api.event;
import intent.zeroday.util.BlockPosHelper;
import intent.zeroday.util.PacketHelper;
import intent.zeroday.util.WorldClientHelper;


public interface IGameEventListener extends IGameEventNotifier {
   @Override
   default void onRotationMoveState(RotationMoveStateEvent rotationMoveStateEvent) {
   }

   @Override
   default void onPathRender(PathRenderEvent pathRenderEvent) {
   }

   @Override
   default void onBaritoneTick(BaritoneTickEvent baritoneTickEvent) {
   }

   @Override
   default void onChunkPost(ChunkPostEvent chunkPostEvent) {
   }

   @Override
   default void updatePacketHelper(PacketHelper packetHelper) {
   }

   @Override
   default void updateBlockPosHelper(BlockPosHelper blockPosHelper) {
   }

   @Override
   default void onPathCalc(PathCalcEvent pathCalcEvent) {
   }

   @Override
   default void onBaritoneChat(BaritoneChatEvent baritoneChatEvent) {
   }

   @Override
   default void updateState() {
   }

   @Override
   default void onSprintState(SprintStateEvent sprintStateEvent) {
   }

   @Override
   default void updateWorldClientHelper(WorldClientHelper worldClientHelper) {
   }

   @Override
   default void onPlayerUpdate(PlayerUpdateEvent playerUpdateEvent) {
   }

   @Override
   default void updatePacketHelper2(PacketHelper packetHelper2) {
   }
}
