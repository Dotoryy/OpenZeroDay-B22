package intent.zeroday.setting.impl;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public final class EnumModeSetting {
   public transient BlockPos blockPos;
   public transient EnumFacing enumFacing;

   public EnumModeSetting(BlockPos pos, EnumFacing enumFacing2) {
      this.blockPos = pos;
      this.enumFacing = enumFacing2;
   }

   public static final EnumModeSetting resolveEnumModeSetting(BlockPos pos2, List list) {
      
      
      

      boolean enabled = list.contains(Minecraft.getMinecraft().theWorld.getBlockState(pos2.add(0, -1, 0)).getBlock());
      EnumModeSetting enumModeSetting;
      if (!enabled) {
         enumModeSetting = new EnumModeSetting(pos2.add(0, -1, 0), EnumFacing.UP);
      } else {
         boolean enabled2 = list.contains(Minecraft.getMinecraft().theWorld.getBlockState(pos2.add(-1, 0, 0)).getBlock());
         if (!enabled2) {
            enumModeSetting = new EnumModeSetting(pos2.add(-1, 0, 0), EnumFacing.EAST);
         } else {
            boolean enabled3 = list.contains(Minecraft.getMinecraft().theWorld.getBlockState(pos2.add(1, 0, 0)).getBlock());
            if (!enabled3) {
               enumModeSetting = new EnumModeSetting(pos2.add(1, 0, 0), EnumFacing.WEST);
            } else {
               boolean enabled4 = list.contains(Minecraft.getMinecraft().theWorld.getBlockState(pos2.add(0, 0, -1)).getBlock());
               enumModeSetting = !enabled4
                  ? new EnumModeSetting(pos2.add(0, 0, -1), EnumFacing.SOUTH)
                  : (
                     !list.contains(Minecraft.getMinecraft().theWorld.getBlockState(pos2.add(0, 0, 1)).getBlock())
                        ? new EnumModeSetting(pos2.add(0, 0, 1), EnumFacing.NORTH)
                        : null
                  );
            }
         }
      }

      return enumModeSetting;
   }
}
