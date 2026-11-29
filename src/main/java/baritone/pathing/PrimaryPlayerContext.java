package baritone.pathing;

import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.PrimaryPlayerController;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.utils.ICachedWorldData;
import baritone.api.utils.IPlayerController;
import intent.zeroday.util.MovingObjectPositionUtil;
import baritone.api.utils.PlayerRotation;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public enum PrimaryPlayerContext implements IPlayerContext,
BaritoneHelperCore
{
    INSTANCE;


    public EntityPlayerSP player() {
        return PrimaryPlayerContext.c_.thePlayer;
    }

    public MovingObjectPosition objectMouseOver() {
        return MovingObjectPositionUtil.resolveMovingObjectPosition((Entity)this.player(), (PlayerRotation)this.playerRotations(), (double)this.playerController().getDistance());
    }

    public IPlayerController playerController() {
        return PrimaryPlayerController.INSTANCE;
    }

    public ICachedWorldData getCachedWorldData() {
        return BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getBaritoneWorldProvider2().getCachedWorldData();
    }

    public World world() {
        return PrimaryPlayerContext.c_.theWorld;
    }
}

