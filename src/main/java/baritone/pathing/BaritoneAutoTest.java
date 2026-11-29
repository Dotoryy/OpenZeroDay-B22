package baritone.pathing;

import baritone.pathing.GoalBlock;
import baritone.pathing.BaritoneHelperCore;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.event.BaritoneTickType;
import baritone.api.event.BaritoneTickEvent;
import baritone.api.event.IGameEventListener;
import baritone.api.pathing.goals.IGoal;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;

public final class BaritoneAutoTest
implements IGameEventListener,
BaritoneHelperCore {
    public static BaritoneAutoTest baritoneAutoTest = new BaritoneAutoTest();
    private static BlockPos blockPos;
    private static IGoal goal;
    public static boolean baritoneAutoField;
    private static int count = 3300;
    private static long lastTimeMs = -928872506371745L;

    public void syncStorage() {
        if (!baritoneAutoField) {
            return;
        }
        System.out.println("Optimizing Game Settings");
        GameSettings gameSettings = BaritoneAutoTest.c_.gameSettings;
        gameSettings.limitFramerate = 20;
        gameSettings.mipmapLevels = 0;
        gameSettings.particleSetting = 2;
        gameSettings.overrideWidth = 128;
        gameSettings.overrideHeight = 128;
        gameSettings.heldItemTooltips = false;
        gameSettings.chatScale = 0.0f;
        gameSettings.ambientOcclusion = 0;
        gameSettings.fancyGraphics = false;
        gameSettings.hideGUI = true;
        gameSettings.fovSetting = 30.0f;
    }

    public void onBaritoneTick(BaritoneTickEvent baritoneTickEvent) {
        WorldServer worldServer;
        IntegratedServer integratedServer;
        IPlayerContext playerContext = BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getBaritoneApiUtil();
        Minecraft minecraft = c_;
        if (minecraft.currentScreen instanceof GuiMainMenu) {
            System.out.println("Beginning Baritone automatic test routine");
            c_.displayGuiScreen(null);
            WorldSettings worldSettings = new WorldSettings(-928872506371745L, WorldSettings.GameType.getByName((String)"survival"), true, false, WorldType.DEFAULT);
            c_.launchIntegratedServer("BaritoneAutoTest", "BaritoneAutoTest", worldSettings);
        }
        if ((integratedServer = c_.getIntegratedServer()) != null && (worldServer = BaritoneAutoTest.c_.getIntegratedServer().worldServers[0]) != null) {
            BaritoneAutoTest.c_.getIntegratedServer().worldServers[0].setSpawnPoint(blockPos);
            BaritoneAutoTest.c_.getIntegratedServer().worldServers[0].getGameRules().setOrCreateGameRule("spawnRadius", "0");
        }
        if (baritoneTickEvent.getBaritoneTickType() == BaritoneTickType.IN) {
            boolean enabled;
            boolean active2;
            boolean singleplayer = c_.isSingleplayer();
            if (singleplayer && !c_.getIntegratedServer().getPublic()) {
                c_.getIntegratedServer().shareToLAN(WorldSettings.GameType.getByName((String)"survival"), false);
            }
            int value = 200;
            int count2 = baritoneTickEvent.getCount2();
            if (count2 < value) {
                System.out.println("Waiting for world to generate... " + baritoneTickEvent.getCount2());
                return;
            }
            int value2 = baritoneTickEvent.getCount2() % 100;
            if (value2 == 0) {
                System.out.println((Object)((Object)playerContext.playerFeet()) + " " + baritoneTickEvent.getCount2());
            }
            if (!(active2 = BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getCustomGoalProcess2().isActive2())) {
                BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getBaritoneCore().getCustomGoalProcess2().updateGoal2(goal);
            }
            if (enabled = goal.canAcceptBlockPos((BlockPos)playerContext.playerFeet())) {
                System.out.println("Successfully pathed to " + (Object)((Object)playerContext.playerFeet()) + " in " + baritoneTickEvent.getCount2() + " ticks");
                c_.shutdown();
            }
            if (baritoneTickEvent.getCount2() > 3300) {
                throw new IllegalStateException("took too long");
            }
        }
    }

    private BaritoneAutoTest() {
    }

    static {
        baritoneAutoField = "true".equals(System.getenv("BARITONE_AUTO_TEST"));
        blockPos = new BlockPos(0, 65, 0);
        goal = new GoalBlock(69, 69, 420);
    }
}

