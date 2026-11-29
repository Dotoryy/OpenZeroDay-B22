package baritone.api.utils;

import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3i;

public final class BetterBlockPos
extends BlockPos {
    public transient int blockY;
    public transient int blockZ;
    public transient int blockX;

    public BlockPos west(int value) {
        return this.westBy(value);
    }

    public static final long longHash(int posX, int posY, int posZ) {
        long timestampMs = 3241L;
        long timestampMs2 = 3457689L * 3241L + (long)posX;
        long timestampMs3 = 8734625L * timestampMs2 + (long)posY;
        long timestampMs4 = 2873465L * timestampMs3 + (long)posZ;
        return timestampMs4;
    }

    public BetterBlockPos northBy(int value) {
        return value == 0 ? this : new BetterBlockPos(this.blockX, this.blockY, this.blockZ - value);
    }

    public BlockPos down() {
        return this.downPos();
    }

    public BlockPos offset(EnumFacing enumFacing, int value) {
        return this.offsetFacing2(enumFacing, value);
    }

    public BetterBlockPos westBy(int value) {
        return value == 0 ? this : new BetterBlockPos(this.blockX - value, this.blockY, this.blockZ);
    }

    public BetterBlockPos(double posX, double posY, double posZ) {
        this(MathHelper.floor_double((double)posX), MathHelper.floor_double((double)posY), MathHelper.floor_double((double)posZ));
    }

    public BetterBlockPos(BlockPos blockPos) {
        this(blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    public BlockPos south() {
        return this.southPos();
    }

    public BetterBlockPos eastBy(int value) {
        return value == 0 ? this : new BetterBlockPos(this.blockX + value, this.blockY, this.blockZ);
    }

    public BetterBlockPos westPos() {
        return new BetterBlockPos(this.blockX - 1, this.blockY, this.blockZ);
    }

    public BetterBlockPos eastPos() {
        return new BetterBlockPos(this.blockX + 1, this.blockY, this.blockZ);
    }

    public BetterBlockPos downBy(int value) {
        return value == 0 ? this : new BetterBlockPos(this.blockX, this.blockY - value, this.blockZ);
    }

    public BlockPos down(int value) {
        return this.downBy(value);
    }

    public BlockPos east() {
        return this.eastPos();
    }

    public BlockPos north() {
        return this.northPos();
    }

    public BlockPos east(int value) {
        return this.eastBy(value);
    }

    public int hashCode() {
        return (int)BetterBlockPos.longHash(this.blockX, this.blockY, this.blockZ);
    }

    public static final long longHash2(BetterBlockPos betterBlockPos) {
        return BetterBlockPos.longHash(betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ);
    }

    public BetterBlockPos southPos() {
        return new BetterBlockPos(this.blockX, this.blockY, this.blockZ + 1);
    }

    public BlockPos up(int value) {
        return this.upBy(value);
    }

    public BlockPos north(int value) {
        return this.northBy(value);
    }

    public BetterBlockPos upBy(int value) {
        return value == 0 ? this : new BetterBlockPos(this.blockX, this.blockY + value, this.blockZ);
    }

    public BlockPos west() {
        return this.westPos();
    }

    public boolean equals(Object target) {
        Object target2 = target;
        if (target2 == null) {
            return false;
        }
        Object target3 = target;
        if (target3 instanceof BetterBlockPos) {
            BetterBlockPos betterBlockPos = (BetterBlockPos)((Object)target);
            return betterBlockPos.blockX == this.blockX && betterBlockPos.blockY == this.blockY && betterBlockPos.blockZ == this.blockZ;
        }
        BlockPos blockPos = (BlockPos)target;
        int posX = blockPos.getX();
        return posX == this.blockX && blockPos.getY() == this.blockY && blockPos.getZ() == this.blockZ;
    }

    public BlockPos south(int value) {
        return this.resolveBetterBlockPos(value);
    }

    public BetterBlockPos(int blockX, int blockY, int blockZ) {
        super(blockX, blockY, blockZ);
        this.blockX = blockX;
        this.blockY = blockY;
        this.blockZ = blockZ;
    }

    public BlockPos up() {
        return this.upPos();
    }

    public BetterBlockPos offsetFacing(EnumFacing enumFacing) {
        Vec3i vec3i = enumFacing.getDirectionVec();
        return new BetterBlockPos(this.blockX + vec3i.getX(), this.blockY + vec3i.getY(), this.blockZ + vec3i.getZ());
    }

    public BetterBlockPos upPos() {
        return new BetterBlockPos(this.blockX, this.blockY + 1, this.blockZ);
    }

    public BetterBlockPos northPos() {
        return new BetterBlockPos(this.blockX, this.blockY, this.blockZ - 1);
    }

    public BlockPos offset(EnumFacing enumFacing) {
        return this.offsetFacing(enumFacing);
    }

    public BetterBlockPos downPos() {
        return new BetterBlockPos(this.blockX, this.blockY - 1, this.blockZ);
    }

    public BetterBlockPos resolveBetterBlockPos(int value) {
        return value == 0 ? this : new BetterBlockPos(this.blockX, this.blockY, this.blockZ + value);
    }

    public BetterBlockPos offsetFacing2(EnumFacing enumFacing, int value) {
        if (value == 0) {
            return this;
        }
        Vec3i vec3i = enumFacing.getDirectionVec();
        return new BetterBlockPos(this.blockX + vec3i.getX() * value, this.blockY + vec3i.getY() * value, this.blockZ + vec3i.getZ() * value);
    }
}

