package baritone.pathing;

import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.BaritoneCore;
import baritone.api.utils.IPlayerContext;
import baritone.api.process.IBaritoneProcess;

public abstract class BaritoneProcessBase
implements IBaritoneProcess,
BaritoneHelperCore {
    protected transient BaritoneCore baritoneCore;
    protected transient IPlayerContext playerContext;

    public boolean isActive() {
        return false;
    }

    public BaritoneProcessBase(BaritoneCore baritoneCore) {
        this.baritoneCore = baritoneCore;
        this.playerContext = baritoneCore.getBaritoneApiUtil();
        baritoneCore.getBaritoneGuiClientHelper().updateBaritoneProcess((IBaritoneProcess)this);
    }
}

