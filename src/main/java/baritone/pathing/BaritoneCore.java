package baritone.pathing;

import baritone.api.BaritoneSettings;
import baritone.pathing.BaritoneWorldProvider;
import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.BaritoneAutoTest;
import baritone.pathing.GameEventHandler;
import baritone.pathing.PrimaryPlayerContext;
import baritone.pathing.FarmProcess;
import baritone.pathing.FishProcess;
import baritone.pathing.FollowProcess;
import baritone.pathing.GetToBlockProcess;
import baritone.pathing.PathingBehavior;
import baritone.pathing.MineProcess;
import baritone.pathing.CustomGoalProcess;
import baritone.pathing.ExploreProcess;
import baritone.pathing.BackfillProcess;
import baritone.pathing.BuilderProcess;
import baritone.pathing.InputOverrideHandler;
import intent.zeroday.ui.screen.GuiClientScreenBlock;
import baritone.api.process.IMineProcess;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.BaritoneBaritoneApiUtil;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.utils.BaritoneChatControl;
import baritone.api.movement.BlockStateInterface;
import baritone.api.utils.BaritoneGuiClientHelper;
import baritone.api.utils.BaritoneItemStackUtil;
import baritone.api.utils.BaritonePitchHelperHelper;
import baritone.api.utils.IBaritoneWorldProvider;
import baritone.api.event.IGameEventNotifier;
import baritone.api.movement.ILookBehavior;
import baritone.api.movement.IPathingBehavior;
import baritone.api.movement.IInputOverrideHandler;
import baritone.api.event.IBaritoneEventBus;
import baritone.api.process.ICustomGoalProcess;
import baritone.api.utils.IBaritone;
import baritone.api.process.IFollowProcess;
import baritone.api.process.IExploreProcess;
import baritone.api.process.IGetToBlockProcess;
import baritone.api.utils.ISelectionManager;
import baritone.api.process.IFarmProcess;
import baritone.api.process.IFishProcess;
import intent.zeroday.util.InventoryEnderChestExt;
import baritone.api.process.IBuilderProcess;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.FileAttribute;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;

public final class BaritoneCore
implements IBaritone {
    private transient BackfillProcess backfillProcess;
    private transient InventoryEnderChestExt inventoryEnderChestExt;
    private transient FishProcess fishProcess;
    private transient InputOverrideHandler inputOverrideHandler;
    private transient GetToBlockProcess getToBlockProcess;
    private transient CustomGoalProcess customGoalProcess;
    private transient BaritoneGuiClientHelper baritoneGuiClientHelper;
    private transient PathingBehavior pathingBehavior;
    private transient MineProcess mineProcess;
    private transient FarmProcess farmProcess;
    private transient BuilderProcess builderProcess;
    private transient boolean hasBaritoneAutoField;
    private transient BaritonePitchHelperHelper baritonePitchHelperHelper;
    private transient BaritoneWorldProvider baritoneWorldProvider;
    public transient BlockStateInterface blockStateInterface;
    private transient ExploreProcess exploreProcess;
    private transient BaritoneItemStackUtil baritoneItemStackUtil;
    private static File mcDataDir;
    private transient IPlayerContext playerContext;
    private static ThreadPoolExecutor baritoneThreadPoolExecutor;
    private transient GameEventHandler gameEventHandler = new GameEventHandler(this);
    private transient FollowProcess followProcess;

    public IExploreProcess getExploreProcess() {
        return this.getExploreProcess2();
    }

    public static final BaritoneSettings getBaritoneSettings() {
        return BaritoneBaritoneSettingsUtil.getBaritoneSettings();
    }

    public FishProcess getFishProcess() {
        return this.fishProcess;
    }

    public BaritoneWorldProvider getBaritoneWorldProvider() {
        return this.baritoneWorldProvider;
    }

    public synchronized void updateState() {
        if (this.hasBaritoneAutoField) {
            return;
        }
        this.playerContext = PrimaryPlayerContext.INSTANCE;
        this.pathingBehavior = new PathingBehavior(this);
        this.baritonePitchHelperHelper = new BaritonePitchHelperHelper(this);
        this.inventoryEnderChestExt = new InventoryEnderChestExt(this);
        this.baritoneItemStackUtil = new BaritoneItemStackUtil(this);
        this.inputOverrideHandler = new InputOverrideHandler(this);
        new BaritoneChatControl((IBaritone)this);
        this.baritoneGuiClientHelper = new BaritoneGuiClientHelper(this);
        this.followProcess = new FollowProcess(this);
        this.mineProcess = new MineProcess(this);
        this.customGoalProcess = new CustomGoalProcess(this);
        this.getToBlockProcess = new GetToBlockProcess(this);
        this.builderProcess = new BuilderProcess(this);
        this.exploreProcess = new ExploreProcess(this);
        this.backfillProcess = new BackfillProcess(this);
        this.farmProcess = new FarmProcess(this);
        this.fishProcess = new FishProcess(this);
        this.baritoneWorldProvider = new BaritoneWorldProvider();
        if (BaritoneAutoTest.baritoneAutoField) {
            this.gameEventHandler.updateGameEventNotifier((IGameEventNotifier)BaritoneAutoTest.baritoneAutoTest);
        }
        this.hasBaritoneAutoField = true;
    }

    public PathingBehavior getPathingBehavior() {
        return this.pathingBehavior;
    }

    public IFollowProcess getFollowProcess() {
        return this.getFollowProcess2();
    }

    private static final void updateState2() {
        try {
            Thread.sleep(100L);
            BaritoneHelperCore.c_.addScheduledTask(BaritoneCore::updateState4);
        }
        catch (Exception exception) {}
    }

    public IPlayerContext getBaritoneApiUtil() {
        return this.playerContext;
    }

    public CustomGoalProcess getCustomGoalProcess() {
        return this.customGoalProcess;
    }

    public FarmProcess getFarmProcess() {
        return this.farmProcess;
    }

    public BuilderProcess getBuilderProcess() {
        return this.builderProcess;
    }

    public IInputOverrideHandler getInputOverrideHandler() {
        return this.getInputOverrideHandler2();
    }

    public IGetToBlockProcess getGetToBlockProcess() {
        return this.getGetToBlockProcess2();
    }

    public InputOverrideHandler getInputOverrideHandler2() {
        return this.inputOverrideHandler;
    }

    public IFarmProcess getFarmProcess2() {
        return this.getFarmProcess();
    }

    public ISelectionManager getSelectionManager() {
        return this.getBaritoneGuiClientHelper();
    }

    public InventoryEnderChestExt getInventoryEnderChestExt() {
        return this.inventoryEnderChestExt;
    }

    public ILookBehavior getLookBehavior() {
        return this.getBaritonePitchHelperHelper();
    }

    public FollowProcess getFollowProcess2() {
        return this.followProcess;
    }

    public GetToBlockProcess getGetToBlockProcess2() {
        return this.getToBlockProcess;
    }

    public BaritonePitchHelperHelper getBaritonePitchHelperHelper() {
        return this.baritonePitchHelperHelper;
    }

    public void updateBaritoneBaritoneApiUtil(BaritoneBaritoneApiUtil baritoneBaritoneApiUtil) {
        this.gameEventHandler.updateGameEventNotifier((IGameEventNotifier)baritoneBaritoneApiUtil);
    }

    public IMineProcess getMineProcess() {
        return this.getMineProcess2();
    }

    public BaritoneItemStackUtil getBaritoneItemStackUtil() {
        return this.baritoneItemStackUtil;
    }

    public IBaritoneEventBus getGameEventHandler() {
        return this.gameEventHandler;
    }

    public ICustomGoalProcess getCustomGoalProcess2() {
        return this.getCustomGoalProcess();
    }

    public ExploreProcess getExploreProcess2() {
        return this.exploreProcess;
    }

    public void updateState3() {
        new Thread(BaritoneCore::updateState2).start();
    }

    public IFishProcess getFishProcess2() {
        return this.getFishProcess();
    }

    public IPathingBehavior getPathingBehavior2() {
        return this.getPathingBehavior();
    }

    public static final File getMcDataDir() {
        return mcDataDir;
    }

    public IBaritoneWorldProvider getBaritoneWorldProvider2() {
        return this.getBaritoneWorldProvider();
    }

    public IBuilderProcess getBuilderProcess2() {
        return this.getBuilderProcess();
    }

    public MineProcess getMineProcess2() {
        return this.mineProcess;
    }

    static {
        String str = "baritone";
        baritoneThreadPoolExecutor = new ThreadPoolExecutor(4, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue<Runnable>());
        mcDataDir = new File(Minecraft.getMinecraft().mcDataDir, str);
        if (!Files.exists(mcDataDir.toPath(), new LinkOption[0])) {
            try {
                Files.createDirectories(mcDataDir.toPath(), new FileAttribute[0]);
            }
            catch (IOException iOException) {}
        }
    }

    private static final void updateState4() {
        BaritoneHelperCore.c_.displayGuiScreen((GuiScreen)new GuiClientScreenBlock());
    }

    public BaritoneGuiClientHelper getBaritoneGuiClientHelper() {
        return this.baritoneGuiClientHelper;
    }

    public static final Executor getBaritoneThreadPoolExecutor() {
        return baritoneThreadPoolExecutor;
    }
}

