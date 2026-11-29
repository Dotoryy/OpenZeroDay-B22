package store.intent.zerodevelop.packet.client;

import store.intent.zerodevelop.packet.Packet;
import store.intent.zerodevelop.util.BlockPos;
import store.intent.zerodevelop.util.ItemStack;

public class PacketPlace
extends Packet {
    public static BlockPos NULL = new BlockPos(-1, -1, -1);
    public BlockPos position;
    public ItemStack stack;
    public float facingX;
    public float facingY;
    public float facingZ;
    public int placeDirection;

    public PacketPlace(ItemStack stack) {
        this(NULL, stack, 0.0f, 0.0f, 0.0f, 255);
    }

    public PacketPlace(BlockPos position, ItemStack stack, float facingX, float facingY, float facingZ, int placeDirection) {
        this.position = position;
        this.stack = stack;
        this.facingX = facingX;
        this.facingY = facingY;
        this.facingZ = facingZ;
        this.placeDirection = placeDirection;
    }

    public BlockPos getPosition() {
        return this.position;
    }

    public void setPosition(BlockPos position) {
        this.position = position;
    }

    public ItemStack getStack() {
        return this.stack;
    }

    public void setStack(ItemStack stack) {
        this.stack = stack;
    }

    public float getFacingX() {
        return this.facingX;
    }

    public void setFacingX(float facingX) {
        this.facingX = facingX;
    }

    public float getFacingY() {
        return this.facingY;
    }

    public void setFacingY(float facingY) {
        this.facingY = facingY;
    }

    public float getFacingZ() {
        return this.facingZ;
    }

    public void setFacingZ(float facingZ) {
        this.facingZ = facingZ;
    }

    public int getPlaceDirection() {
        return this.placeDirection;
    }

    public void setPlaceDirection(int placeDirection) {
        this.placeDirection = placeDirection;
    }
}

