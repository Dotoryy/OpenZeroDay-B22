package baritone.pathing;

import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.BaritoneCore;
import baritone.api.utils.BaritoneWorldData;
import baritone.api.utils.IBaritoneWorldProvider;
import baritone.api.utils.ICachedWorldData;
import baritone.api.utils.IChunkLoaderAccess;
import intent.zeroday.util.IChunkLoaderApi;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.world.WorldServer;
import org.apache.commons.lang3.SystemUtils;

public final class BaritoneWorldProvider
implements IBaritoneWorldProvider,
BaritoneHelperCore {
    private static Map<Path, BaritoneWorldData> lookupMap = new HashMap<Path, BaritoneWorldData>();
    private transient BaritoneWorldData baritoneWorldData;

    public final void updateState() {
        BaritoneWorldData baritoneBaritoneComponent022Helper = this.baritoneWorldData;
        this.baritoneWorldData = null;
        if (baritoneBaritoneComponent022Helper == null) {
            return;
        }
        baritoneBaritoneComponent022Helper.updateState();
    }

    private static final BaritoneWorldData resolveBaritoneWorldData(int value, Path path) {
        return new BaritoneWorldData(path, value);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void writeIndex(int value) {
        File file;
        File file2;
        IntegratedServer integratedServer = c_.getIntegratedServer();
        if (c_.isSingleplayer()) {
            WorldServer worldServer = integratedServer.worldServerForDimension(value);
            IChunkLoaderApi iChunkLoaderApi = (IChunkLoaderApi)worldServer.getChunkProvider();
            IChunkLoaderAccess iChunkLoader = (IChunkLoaderAccess)iChunkLoaderApi.getIChunkLoader();
            File file3 = iChunkLoader.getFileRef();
            if (file3.toPath().relativize(BaritoneWorldProvider.c_.mcDataDir.toPath()).getNameCount() != 2) {
                file3 = file3.getParentFile();
            }
            file = file2 = new File(file3, "baritone");
        } else {
            String str = KillAuraCubecraftUtil.getString();
            if (SystemUtils.IS_OS_WINDOWS) {
                str = str.replace(":", "_");
            }
            file2 = new File(BaritoneCore.getMcDataDir(), str);
            file = BaritoneCore.getMcDataDir();
        }
        try (FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "readme.txt"))) {
            fileOutputStream.write("https://github.com/cabaletta/baritone\n".getBytes());
        }
        catch (IOException iOException) {
            // empty catch block
        }
        Path path = new File(file2, "DIM" + value).toPath();
        if (!Files.exists(path, new LinkOption[0])) {
            try {
                Files.createDirectories(path, new FileAttribute[0]);
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
        System.out.println("Baritone world data dir: " + path);
        Map<Path, BaritoneWorldData> map = lookupMap;
        synchronized (map) {
            this.baritoneWorldData = lookupMap.computeIfAbsent(path, path2 -> BaritoneWorldProvider.resolveBaritoneWorldData(value, path2));
        }
    }

    public ICachedWorldData getCachedWorldData() {
        return this.getBaritoneBaritoneComponent022Helper();
    }

    public final BaritoneWorldData getBaritoneBaritoneComponent022Helper() {
        return this.baritoneWorldData;
    }

    public final void updateConsumer(Consumer<BaritoneWorldData> consumer) {
        if (this.baritoneWorldData != null) {
            consumer.accept(this.baritoneWorldData);
        }
    }
}

