package baritone.pathing;

import baritone.pathing.BlockBreakHelper;
import baritone.pathing.BlockPlaceHelper;
import baritone.pathing.BaritoneCore;
import baritone.api.utils.BaritoneBaritoneApiUtil;
import baritone.api.movement.BaritoneMovementInput;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.event.BaritoneTickType;
import baritone.api.event.BaritoneTickEvent;
import baritone.api.movement.BaritoneInput;
import baritone.api.movement.IInputOverrideHandler;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MovementInputFromOptions;

public final class InputOverrideHandler
extends BaritoneBaritoneApiUtil
implements IInputOverrideHandler {
    private transient BlockPlaceHelper blockPlaceHelper;
    private transient BlockBreakHelper blockBreakHelper;
    private transient Map<BaritoneInput, Boolean> lookupMap = new HashMap<BaritoneInput, Boolean>();

    public final void handleBaritoneInput(BaritoneInput baritoneInput, boolean enabled) {
        if (baritoneInput != null) {
            this.lookupMap.put(baritoneInput, enabled);
        }
    }

    public BlockBreakHelper getBlockBreakHelper() {
        return this.blockBreakHelper;
    }

    public final void updateState2() {
        this.lookupMap.clear();
    }

    public InputOverrideHandler(BaritoneCore baritone) {
        super(baritone);
        this.blockBreakHelper = new BlockBreakHelper(baritone.getBaritoneApiUtil());
        this.blockPlaceHelper = new BlockPlaceHelper(baritone.getBaritoneApiUtil());
    }

    private boolean isActive() {
        return this.baritoneCore.getPathingBehavior().isActive4() || this.baritoneCore != BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore();
    }

    public final void onBaritoneTick(BaritoneTickEvent baritoneTickEvent) {
        if (baritoneTickEvent == null || baritoneTickEvent.getBaritoneTickType() == null || baritoneTickEvent.getBaritoneTickType() == BaritoneTickType.OUT) {
            return;
        }
        if (this.canAcceptBaritoneInput(BaritoneInput.CLICK_LEFT)) {
            this.handleBaritoneInput(BaritoneInput.CLICK_RIGHT, false);
        }
        this.blockBreakHelper.updateFlag(this.canAcceptBaritoneInput(BaritoneInput.CLICK_LEFT));
        this.blockPlaceHelper.updateFlag(this.canAcceptBaritoneInput(BaritoneInput.CLICK_RIGHT));
        if (this.isActive()) {
            if (this.playerContext.player().movementInput.getClass() != BaritoneMovementInput.class) {
                this.playerContext.player().movementInput = new BaritoneMovementInput(this);
            }
        } else if (this.playerContext.player().movementInput.getClass() == BaritoneMovementInput.class) {
            this.playerContext.player().movementInput = new MovementInputFromOptions(Minecraft.getMinecraft().gameSettings);
        }
    }

    public final boolean canAcceptBaritoneInput(BaritoneInput baritoneInput) {
        return baritoneInput == null ? false : this.lookupMap.getOrDefault(baritoneInput, false);
    }
}

