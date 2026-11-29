package store.intent.zerodevelop.api;

import java.util.List;
import store.intent.zerodevelop.entity.Entity;
import store.intent.zerodevelop.entity.PlayerEntity;
import store.intent.zerodevelop.util.BlockPos;

public interface World {
    List<Entity> getLoadedEntities();

    List<PlayerEntity> getLoadedPlayerEntities();

    void removeEntity(Entity entity);

    boolean matchesBlockId(BlockPos pos, int blockId);

    boolean isLiquid(BlockPos pos);

    boolean isSolid(BlockPos pos);

    boolean isOpaque(BlockPos pos);

    boolean isTranslucent(BlockPos pos);
}
