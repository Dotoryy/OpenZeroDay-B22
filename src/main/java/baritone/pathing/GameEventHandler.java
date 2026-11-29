package baritone.pathing;

import baritone.pathing.BaritoneWorldProvider;
import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.BaritoneCore;
import baritone.api.utils.BaritoneWorldData;
import baritone.api.movement.BlockStateInterface;
import intent.zeroday.util.BlockPosHelper;
import baritone.api.event.BaritoneChatEvent;
import baritone.api.event.PathRenderEvent;
import baritone.api.event.SprintStateEvent;
import baritone.api.event.BaritoneEventState;
import baritone.api.event.PlayerUpdateEvent;
import baritone.api.event.ChunkPostEvent;
import baritone.api.event.PathCalcEvent;
import baritone.api.event.ChunkEventAction;
import baritone.api.event.BaritoneTickType;
import baritone.api.event.BaritoneTickEvent;
import baritone.api.event.RotationMoveStateEvent;
import baritone.api.event.IGameEventNotifier;
import baritone.api.event.IBaritoneEventBus;
import intent.zeroday.util.PacketHelper;
import intent.zeroday.util.WorldClientHelper;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public final class GameEventHandler
implements BaritoneHelperCore,
IBaritoneEventBus {
    private transient BaritoneCore baritoneCore;
    private transient List<IGameEventNotifier> entries = new CopyOnWriteArrayList<IGameEventNotifier>();

    public void updateBlockPosHelper(BlockPosHelper blockPosHelper) {
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handleBlockPosHelper(blockPosHelper, gameEventNotifier));
    }

    private static final void handlePlayerUpdateEvent(PlayerUpdateEvent playerUpdateEvent, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.onPlayerUpdate(playerUpdateEvent);
    }

    public GameEventHandler(BaritoneCore baritoneCore) {
        this.baritoneCore = baritoneCore;
    }

    public final void onPlayerUpdate(PlayerUpdateEvent playerUpdateEvent) {
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handlePlayerUpdateEvent(playerUpdateEvent, gameEventNotifier));
    }

    private static final void handleBlockPosHelper(BlockPosHelper blockPosHelper, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.updateBlockPosHelper(blockPosHelper);
    }

    private static final void handleChunkPostEvent(ChunkPostEvent chunkPostEvent, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.onChunkPost(chunkPostEvent);
    }

    public final void updateWorldClientHelper(WorldClientHelper worldClientHelper) {
        BaritoneWorldProvider baritoneWorldProvider = this.baritoneCore.getBaritoneWorldProvider();
        if (worldClientHelper.getBaritoneEventState() == BaritoneEventState.POST) {
            baritoneWorldProvider.updateState();
            if (worldClientHelper.getWorldClient() != null) {
                baritoneWorldProvider.writeIndex(worldClientHelper.getWorldClient().provider.getDimensionId());
            }
        }
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handleWorldClientHelper(worldClientHelper, gameEventNotifier));
    }

    public final void updatePacketHelper(PacketHelper packetHelper) {
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handlePacketHelper2(packetHelper, gameEventNotifier));
    }

    public void updateState() {
        this.entries.forEach(IGameEventNotifier::updateState);
    }

    public final void onPathRender(PathRenderEvent pathRenderEvent) {
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handlePathRenderEvent(pathRenderEvent, gameEventNotifier));
    }

    private static final void handlePathCalcEvent(PathCalcEvent pathCalcEvent, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.onPathCalc(pathCalcEvent);
    }

    public final void onChunkPost(ChunkPostEvent chunkPostEvent) {
        boolean enabled;
        ChunkEventAction chunkEventAction;
        ChunkEventAction chunkEventAction2;
        BaritoneEventState baritoneEventState = chunkPostEvent.getBaritoneEventState();
        ChunkEventAction chunkEventAction3 = chunkPostEvent.getChunkEventAction();
        boolean condition = baritoneEventState == BaritoneEventState.POST && ((chunkEventAction2 = chunkEventAction3) == (chunkEventAction = ChunkEventAction.POPULATE_FULL) || chunkEventAction3 == ChunkEventAction.POPULATE_PARTIAL);
        World world = this.baritoneCore.getBaritoneApiUtil().world();
        boolean condition2 = baritoneEventState == BaritoneEventState.PRE && chunkEventAction3 == ChunkEventAction.UNLOAD && (enabled = world.getChunkProvider().chunkExists(chunkPostEvent.getCount(), chunkPostEvent.getCount2()));
        boolean enabled2 = condition;
        if (enabled2 || condition2) {
            this.baritoneCore.getBaritoneWorldProvider().updateConsumer(baritoneBaritoneComponen -> GameEventHandler.handleWorld(world, chunkPostEvent, baritoneBaritoneComponen));
        }
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handleChunkPostEvent(chunkPostEvent, gameEventNotifier));
    }

    private static final void handleSprintStateEvent(SprintStateEvent sprintStateEvent, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.onSprintState(sprintStateEvent);
    }

    public void onSprintState(SprintStateEvent sprintStateEvent) {
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handleSprintStateEvent(sprintStateEvent, gameEventNotifier));
    }

    private static final void handleWorld(World world, ChunkPostEvent chunkPostEvent, BaritoneWorldData baritoneBaritoneComponent022Helper) {
        Chunk chunk = world.getChunkFromChunkCoords(chunkPostEvent.getCount(), chunkPostEvent.getCount2());
        baritoneBaritoneComponent022Helper.getCacheBaritoneComponent022().updateChunk(chunk);
    }

    public void onPathCalc(PathCalcEvent pathCalcEvent) {
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handlePathCalcEvent(pathCalcEvent, gameEventNotifier));
    }

    public final void updateGameEventNotifier(IGameEventNotifier gameEventNotifier) {
        this.entries.add(gameEventNotifier);
    }

    public final void onBaritoneTick(BaritoneTickEvent baritoneTickEvent) {
        if (baritoneTickEvent.getBaritoneTickType() == BaritoneTickType.IN) {
            try {
                this.baritoneCore.blockStateInterface = new BlockStateInterface(this.baritoneCore.getBaritoneApiUtil(), true);
            }
            catch (Exception exception) {
                this.baritoneCore.blockStateInterface = null;
            }
        } else {
            this.baritoneCore.blockStateInterface = null;
        }
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handleBaritoneTickEvent(baritoneTickEvent, gameEventNotifier));
    }

    private static final void handlePacketHelper(PacketHelper packetHelper, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.updatePacketHelper2(packetHelper);
    }

    private static final void handleWorldClientHelper(WorldClientHelper worldClientHelper, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.updateWorldClientHelper(worldClientHelper);
    }

    public final void onBaritoneChat(BaritoneChatEvent baritoneChatEvent) {
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handleBaritoneChatEvent(baritoneChatEvent, gameEventNotifier));
    }

    private static final void handlePathRenderEvent(PathRenderEvent pathRenderEvent, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.onPathRender(pathRenderEvent);
    }

    private static final void handleBaritoneTickEvent(BaritoneTickEvent baritoneTickEvent, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.onBaritoneTick(baritoneTickEvent);
    }

    private static final void handleBaritoneChatEvent(BaritoneChatEvent baritoneChatEvent, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.onBaritoneChat(baritoneChatEvent);
    }

    private static final void handleRotationMoveStateEvent(RotationMoveStateEvent rotationMoveStateEvent, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.onRotationMoveState(rotationMoveStateEvent);
    }

    private static final void handlePacketHelper2(PacketHelper packetHelper, IGameEventNotifier gameEventNotifier) {
        gameEventNotifier.updatePacketHelper(packetHelper);
    }

    public final void updatePacketHelper2(PacketHelper packetHelper) {
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handlePacketHelper(packetHelper, gameEventNotifier));
    }

    public void onRotationMoveState(RotationMoveStateEvent rotationMoveStateEvent) {
        this.entries.forEach(gameEventNotifier -> GameEventHandler.handleRotationMoveStateEvent(rotationMoveStateEvent, gameEventNotifier));
    }
}

