package baritone.api.utils;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings.GameType;

public interface IPlayerController {
   ItemStack resolveItemStack(int value, int value2, int value3, int value4, EntityPlayer player2);

   boolean canAcceptBlockPos(BlockPos pos, EnumFacing enumFacing);

   boolean canAcceptEntityPlayerSP2(EntityPlayerSP player3, World world2, BlockPos pos2, EnumFacing enumFacing2, Vec3 vec);

   void updateState();

   void updateWorldSettingsGameType(GameType gameType);

   GameType getWorldSettingsGameType();

   default double getDistance() {
      return this.getWorldSettingsGameType().isCreative() ? 5.0F : 4.5F;
   }

   boolean canAcceptEntityPlayerSP(EntityPlayerSP player4, World world3);
}
