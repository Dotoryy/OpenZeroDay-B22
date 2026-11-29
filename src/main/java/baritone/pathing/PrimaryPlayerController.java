package baritone.pathing;

import baritone.pathing.BaritoneHelperCore;
import baritone.api.utils.IPlayerController;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;

public enum PrimaryPlayerController implements IPlayerController,
BaritoneHelperCore
{
    INSTANCE;


    public WorldSettings.GameType getWorldSettingsGameType() {
        return PrimaryPlayerController.c_.playerController.getCurrentGameType();
    }

    public boolean canAcceptBlockPos(BlockPos blockPos, EnumFacing enumFacing) {
        return PrimaryPlayerController.c_.playerController.onPlayerDamageBlock(blockPos, enumFacing);
    }

    public void updateWorldSettingsGameType(WorldSettings.GameType gameType) {
        PrimaryPlayerController.c_.playerController.setGameType(gameType);
    }

    public boolean canAcceptEntityPlayerSP(EntityPlayerSP entityPlayerSP, World world) {
        return PrimaryPlayerController.c_.playerController.sendUseItem((EntityPlayer)entityPlayerSP, world, entityPlayerSP.getHeldItem());
    }

    public boolean canAcceptEntityPlayerSP2(EntityPlayerSP entityPlayerSP, World world, BlockPos blockPos, EnumFacing enumFacing, Vec3 vec3) {
        return PrimaryPlayerController.c_.playerController.onPlayerRightClick(entityPlayerSP, (WorldClient)world, entityPlayerSP.getHeldItem(), blockPos, enumFacing, vec3);
    }

    public ItemStack resolveItemStack(int value, int value2, int value3, int value4, EntityPlayer entityPlayer) {
        return PrimaryPlayerController.c_.playerController.windowClick(value, value2, value3, value4, entityPlayer);
    }

    public void updateState() {
        PrimaryPlayerController.c_.playerController.resetBlockRemoving();
    }
}

