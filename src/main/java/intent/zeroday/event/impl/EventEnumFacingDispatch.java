package intent.zeroday.event.impl;

import intent.zeroday.event.Event;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public final class EventEnumFacingDispatch extends Event<EventEnumFacingDispatch> {
   private transient EnumFacing enumFacing;
   private transient BlockPos blockPos = null;

   public EventEnumFacingDispatch() {
      this.enumFacing = null;
      this.setBlockPos(this.blockPos);
      this.setEnumFacing(this.enumFacing);
   }

   public void setEnumFacing(EnumFacing enumFacing2) {
      this.enumFacing = enumFacing2;
   }

   public void setBlockPos(BlockPos pos) {
      this.blockPos = pos;
   }

   public EnumFacing getEnumFacing() {
      return this.enumFacing;
   }

   public BlockPos getBlockPos() {
      return this.blockPos;
   }
}
