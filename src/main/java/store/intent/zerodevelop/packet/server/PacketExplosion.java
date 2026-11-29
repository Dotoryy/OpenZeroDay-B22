package store.intent.zerodevelop.packet.server;

import java.util.List;
import store.intent.zerodevelop.packet.Packet;
import store.intent.zerodevelop.util.BlockPos;

public class PacketExplosion
extends Packet {
    public double posX;
    public double posY;
    public double posZ;
    public float strength;
    public List<BlockPos> affectedBlockPositions;
    public float motionX;
    public float motionY;
    public float motionZ;

    public PacketExplosion() {
    }

    public PacketExplosion(double posX, double posY, double posZ, float strength, List<BlockPos> affectedBlockPositions, float motionX, float motionY, float motionZ) {
        this.posX = posX;
        this.posY = posY;
        this.posZ = posZ;
        this.strength = strength;
        this.affectedBlockPositions = affectedBlockPositions;
        this.motionX = motionX;
        this.motionY = motionY;
        this.motionZ = motionZ;
    }

    public double getPosX() {
        return this.posX;
    }

    public void setPosX(double posX) {
        this.posX = posX;
    }

    public double getPosY() {
        return this.posY;
    }

    public void setPosY(double posY) {
        this.posY = posY;
    }

    public double getPosZ() {
        return this.posZ;
    }

    public void setPosZ(double posZ) {
        this.posZ = posZ;
    }

    public float getStrength() {
        return this.strength;
    }

    public void setStrength(float strength) {
        this.strength = strength;
    }

    public List<BlockPos> getAffectedBlockPositions() {
        return this.affectedBlockPositions;
    }

    public void setAffectedBlockPositions(List<BlockPos> affectedBlockPositions) {
        this.affectedBlockPositions = affectedBlockPositions;
    }

    public float getMotionX() {
        return this.motionX;
    }

    public void setMotionX(float motionX) {
        this.motionX = motionX;
    }

    public float getMotionY() {
        return this.motionY;
    }

    public void setMotionY(float motionY) {
        this.motionY = motionY;
    }

    public float getMotionZ() {
        return this.motionZ;
    }

    public void setMotionZ(float motionZ) {
        this.motionZ = motionZ;
    }
}

