package baritone.pathing;

import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.BaritoneCore;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.utils.BaritoneBitSetHelper;
import baritone.api.utils.BaritoneUtil;
import intent.zeroday.util.BitSetHelper;
import baritone.api.utils.ICachedWorldData;
import baritone.api.utils.IBaritone;
import intent.zeroday.util.IBlockStateEntry;
import intent.zeroday.util.IBlockStateHelper;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import net.minecraft.util.BlockPos;
import net.minecraft.world.chunk.Chunk;

public final class CachedWorld
implements IBlockStateEntry,
BaritoneHelperCore {
    private transient String nameText;
    private transient int count;
    private transient Long2ObjectMap<BaritoneBitSetHelper> long2ObjectMap = new Long2ObjectOpenHashMap<BaritoneBitSetHelper>();
    private transient LinkedBlockingQueue<Chunk> linkedBlockingQueue = new LinkedBlockingQueue();
    private static int count2 = 58594;

    public final boolean canAcceptIndex(int value, int value2) {
        return this.resolveBaritoneBitSetHelper(value >> 9, value2 >> 9) != null;
    }

    public final void updateChunk(Chunk chunk) {
        try {
            this.linkedBlockingQueue.put(chunk);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
    }

    public void handleIndex(int value, int value2) {
        this.resolveBaritoneBitSetHelper2(value, value2);
    }

    public final boolean canAcceptIndex2(int value, int value2) {
        BaritoneBitSetHelper baritoneBitSetHelper = this.resolveBaritoneBitSetHelper(value >> 9, value2 >> 9);
        if (baritoneBitSetHelper == null) {
            return false;
        }
        return baritoneBitSetHelper.canAcceptIndex(value & 0x1FF, value2 & 0x1FF);
    }

    public final synchronized BaritoneBitSetHelper resolveBaritoneBitSetHelper(int value, int value2) {
        return (BaritoneBitSetHelper)this.long2ObjectMap.get(this.resolveTime(value, value2));
    }

    public IBlockStateHelper resolveBlockStateHelper(int value, int value2) {
        return this.resolveBaritoneBitSetHelper(value, value2);
    }

    private static final void updateBaritoneBitSetHelper(BaritoneBitSetHelper baritoneBitSetHelper) {
        if (baritoneBitSetHelper != null) {
            baritoneBitSetHelper.syncStorage();
        }
    }

    private synchronized List<BaritoneBitSetHelper> getList() {
        return new ArrayList<BaritoneBitSetHelper>(this.long2ObjectMap.values());
    }

    static final LinkedBlockingQueue resolveLinkedBlockingQueue(CachedWorld cachedWorld) {
        return cachedWorld.linkedBlockingQueue;
    }

    public CachedWorld(Path path, int count) {
        if (!Files.exists(path, new LinkOption[0])) {
            try {
                Files.createDirectories(path, new FileAttribute[0]);
            }
            catch (IOException iOException) {}
        }
        this.nameText = path.toString();
        this.count = count;
        System.out.println("Cached world directory: " + path);
        BaritoneCore.getBaritoneThreadPoolExecutor().execute(new Inner1(this, null));
        BaritoneCore.getBaritoneThreadPoolExecutor().execute(this::updateState);
    }

    private void updateBitSetHelper(BitSetHelper bitSetHelper) {
        BaritoneBitSetHelper baritoneBitSetHelper = this.resolveBaritoneBitSetHelper2(bitSetHelper.count >> 5, bitSetHelper.count4 >> 5);
        baritoneBitSetHelper.handleIndex(bitSetHelper.count & 0x1F, bitSetHelper.count4 & 0x1F, bitSetHelper);
    }

    public final ArrayList<BlockPos> resolveArrayList(String str, int value, int value2, int value3, int value4) {
        ArrayList<BlockPos> list = new ArrayList<BlockPos>();
        int value5 = value2 >> 9;
        int value6 = value3 >> 9;
        int value7 = 0;
        while (value7 <= value4) {
            int value8 = -value7;
            while (value8 <= value7) {
                int value9 = -value7;
                while (value9 <= value7) {
                    int value10;
                    int value11;
                    BaritoneBitSetHelper baritoneBitSetHelper;
                    int value12 = value8 * value8 + value9 * value9;
                    if (value12 == value7 && (baritoneBitSetHelper = this.resolveBaritoneBitSetHelper2(value11 = value8 + value5, value10 = value9 + value6)) != null) {
                        list.addAll(baritoneBitSetHelper.resolveArrayList(str));
                    }
                    ++value9;
                }
                ++value8;
            }
            if (list.size() >= value) {
                return list;
            }
            ++value7;
        }
        return list;
    }

    private void updateState() {
        try {
            Thread.sleep(30000L);
            while (true) {
                this.syncStorage();
                Thread.sleep(600000L);
            }
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
            return;
        }
    }

    private void updateBaritoneBitSetHelper2(BaritoneBitSetHelper baritoneBitSetHelper) {
        if (baritoneBitSetHelper != null) {
            baritoneBitSetHelper.writeString(this.nameText);
        }
    }

    private synchronized void updateState2() {
        if (!((Boolean)BaritoneCore.getBaritoneSettings().pruneRegionsFromRAM.value).booleanValue()) {
            return;
        }
        BlockPos blockPos = this.getBlockPos();
        for (BaritoneBitSetHelper baritoneBitSetHelper : this.getList()) {
            int deltaZ;
            int deltaX;
            double distance;
            if (baritoneBitSetHelper == null || !((distance = Math.sqrt((deltaX = (baritoneBitSetHelper.getCount2() << 9) + 256 - blockPos.getX()) * deltaX + (deltaZ = (baritoneBitSetHelper.getCount3() << 9) + 256 - blockPos.getZ()) * deltaZ)) > 1024.0)) continue;
            this.updateString("Deleting cached region " + baritoneBitSetHelper.getCount2() + "," + baritoneBitSetHelper.getCount3() + " from ram");
            this.long2ObjectMap.remove(this.resolveTime(baritoneBitSetHelper.getCount2(), baritoneBitSetHelper.getCount3()));
        }
    }

    static final void handleCachedWorld(CachedWorld cachedWorld, BitSetHelper bitSetHelper) {
        cachedWorld.updateBitSetHelper(bitSetHelper);
    }

    private BlockPos getBlockPos() {
        for (IBaritone baritone : BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getEntries()) {
            ICachedWorldData cachedWorldData = baritone.getBaritoneWorldProvider2().getCachedWorldData();
            if (cachedWorldData == null || cachedWorldData.getCacheBaritoneComponent022() != this) continue;
            return baritone.getBaritoneApiUtil().playerFeet();
        }
        BitSetHelper bitSetHelper = null;
        for (BaritoneBitSetHelper baritoneBitSetHelper : this.getList()) {
            BitSetHelper bitSetHelper2;
            if (baritoneBitSetHelper == null || (bitSetHelper2 = baritoneBitSetHelper.getBitSetHelper()) == null || bitSetHelper != null && bitSetHelper.lastTimeMs >= bitSetHelper2.lastTimeMs) continue;
            bitSetHelper = bitSetHelper2;
        }
        if (bitSetHelper == null) {
            return new BlockPos(0, 0, 0);
        }
        return new BlockPos((bitSetHelper.count << 4) + 8, 0, (bitSetHelper.count4 << 4) + 8);
    }

    public final void syncStorage() {
        if (!((Boolean)BaritoneCore.getBaritoneSettings().chunkCaching.value).booleanValue()) {
            System.out.println("Not saving to disk; chunk caching is disabled.");
            this.getList().forEach(CachedWorld::updateBaritoneBitSetHelper);
            this.updateState2();
            return;
        }
        long timestampMs = System.nanoTime() / 1000000L;
        this.getList().parallelStream().forEach(this::updateBaritoneBitSetHelper2);
        long timestampMs2 = System.nanoTime() / 1000000L;
        System.out.println("World save took " + (timestampMs2 - timestampMs) + "ms");
        this.updateState2();
    }

    private synchronized BaritoneBitSetHelper resolveBaritoneBitSetHelper2(int value, int value2) {
        return this.long2ObjectMap.computeIfAbsent(this.resolveTime(value, value2), timestampMs -> this.resolveBaritoneBitSetHelper3(value, value2, timestampMs));
    }

    private boolean canAcceptIndex3(int value, int value2) {
        return value <= 58594 && value >= -58594 && value2 <= 58594 && value2 >= -58594;
    }

    private long resolveTime(int value, int value2) {
        if (!this.canAcceptIndex3(value, value2)) {
            return 0L;
        }
        return (long)value & 0xFFFFFFFFL | ((long)value2 & 0xFFFFFFFFL) << 32;
    }

    private BaritoneBitSetHelper resolveBaritoneBitSetHelper3(int value, int value2, long timestampMs) {
        BaritoneBitSetHelper baritoneBitSetHelper = new BaritoneBitSetHelper(value, value2, this.count);
        baritoneBitSetHelper.writeString2(this.nameText);
        return baritoneBitSetHelper;
    }

    public final void syncStorage2() {
        long timestampMs = System.nanoTime() / 1000000L;
        this.getList().forEach(this::updateBaritoneBitSetHelper3);
        long timestampMs2 = System.nanoTime() / 1000000L;
        System.out.println("World load took " + (timestampMs2 - timestampMs) + "ms");
    }

    private void updateBaritoneBitSetHelper3(BaritoneBitSetHelper baritoneBitSetHelper) {
        if (baritoneBitSetHelper != null) {
            baritoneBitSetHelper.writeString2(this.nameText);
        }
    }

    public static final class Inner1
    implements Runnable {
        transient CachedWorld cachedWorld;

        private Inner1(CachedWorld cachedWorld) {
            this.cachedWorld = cachedWorld;
        }

        @Override
        public void run() {
            LinkedBlockingQueue linkedBlockingQueue;
            while ((linkedBlockingQueue = CachedWorld.resolveLinkedBlockingQueue(this.cachedWorld)) != null) {
                try {
                    Chunk chunk = (Chunk)linkedBlockingQueue.take();
                    BitSetHelper bitSetHelper = BaritoneUtil.resolveBitSetHelper((Chunk)chunk);
                    CachedWorld.handleCachedWorld(this.cachedWorld, bitSetHelper);
                }
                catch (InterruptedException interruptedException) {
                    interruptedException.printStackTrace();
                    break;
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            }
        }

        Inner1(CachedWorld cachedWorld, Inner1 inner1) {
            this(cachedWorld);
        }
    }
}

