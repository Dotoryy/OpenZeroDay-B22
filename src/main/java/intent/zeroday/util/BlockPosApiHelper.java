package intent.zeroday.util;
import baritone.api.utils.WaypointTag;


import java.util.Date;
import net.minecraft.util.BlockPos;

public final class BlockPosApiHelper implements BlockPosApi {
   private transient WaypointTag waypointTag;
   private transient String nameText;
   private transient BlockPos blockPos;
   private transient long lastTimeMs;

   @Override
   public boolean equals(Object target) {
      

      Object target2 = target;
      if (target2 == null) {
         return false;
      }

      Object target3 = target;
      if (!(target3 instanceof BlockPosApi)) {
         return false;
      }

      BlockPosApi blockPosApi = (BlockPosApi)target;
      boolean enabled = this.nameText.equals(blockPosApi.getNameText());
      return enabled && this.waypointTag == blockPosApi.getWaypointTag() && this.blockPos.equals(blockPosApi.getBlockPos());
   }

   public BlockPosApiHelper(String nameText, WaypointTag waypointTag, BlockPos pos, long lastTimeMs) {
      this.nameText = nameText;
      this.waypointTag = waypointTag;
      this.blockPos = pos;
      this.lastTimeMs = lastTimeMs;
   }

   @Override
   public BlockPos getBlockPos() {
      return this.blockPos;
   }

   @Override
   public String toString() {
      return this.nameText + " " + this.blockPos.toString() + " " + new Date(this.lastTimeMs).toString();
   }

   public BlockPosApiHelper(String str, WaypointTag waypointTag, BlockPos pos2) {
      this(str, waypointTag, pos2, System.currentTimeMillis());
   }

   @Override
   public long getLastTimeMs() {
      return this.lastTimeMs;
   }

   @Override
   public WaypointTag getWaypointTag() {
      return this.waypointTag;
   }

   @Override
   public int hashCode() {
      return this.nameText.hashCode() + this.waypointTag.hashCode() + this.blockPos.hashCode();
   }

   @Override
   public String getNameText() {
      return this.nameText;
   }
}
