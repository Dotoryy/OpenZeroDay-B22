package store.intent.zerodevelop.util;

public class BlockPos {
    double x;
    double y;
    double z;

    public BlockPos(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public BlockPos(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public BlockPos add(double x, double y, double z) {
        return x == 0.0 && y == 0.0 && z == 0.0 ? this : new BlockPos(this.getX() + x, this.getY() + y, this.getZ() + z);
    }

    public BlockPos subtract(double x, double y, double z) {
        return x == 0.0 && y == 0.0 && z == 0.0 ? this : new BlockPos(this.getX() - x, this.getY() - y, this.getZ() - z);
    }

    public BlockPos add(int x, int y, int z) {
        return (double)x == 0.0 && (double)y == 0.0 && (double)z == 0.0 ? this : new BlockPos(this.getX() + (double)x, this.getY() + (double)y, this.getZ() + (double)z);
    }

    public BlockPos subtract(int x, int y, int z) {
        return (double)x == 0.0 && (double)y == 0.0 && (double)z == 0.0 ? this : new BlockPos(this.getX() - (double)x, this.getY() - (double)y, this.getZ() - (double)z);
    }

    public double getX() {
        return this.x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return this.y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getZ() {
        return this.z;
    }

    public void setZ(double z) {
        this.z = z;
    }
}

