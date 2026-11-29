package store.intent.zerodevelop.api;

import java.util.UUID;
import store.intent.zerodevelop.entity.Entity;
import store.intent.zerodevelop.packet.Packet;
import store.intent.zerodevelop.util.EnumFacing;
import store.intent.zerodevelop.util.ItemStack;
import store.intent.zerodevelop.util.NotificationType;

public interface Player {
    void postNotification(String title, String message, long durationMs, NotificationType type);

    void gotoPosition(int x, int y, int z);

    void gotoLevel(int yLevel);

    void moveForward(double distance);

    void followPlayer(String playerName);

    void setMotionX(double motionX);

    void setMotionY(double motionY);

    void setMotionZ(double motionZ);

    void setPosX(double posX);

    void setPosY(double posY);

    void setPosZ(double posZ);

    void setRotationYaw(float yaw);

    void setRotationPitch(float pitch);

    float getRotationYaw();

    float getRotationPitch();

    float getFallDistance();

    void setFallDistance(float fallDistance);

    float getStepHeight();

    void setStepHeight(float stepHeight);

    double getMotionX();

    double getMotionY();

    double getMotionZ();

    double getPosX();

    double getPosY();

    double getPosZ();

    boolean isDead();

    boolean isOnGround();

    void setOnGround(boolean onGround);

    boolean isSprinting();

    void setSprinting(boolean sprinting);

    boolean isSneaking();

    void setSneaking(boolean sneaking);

    boolean isEating();

    boolean isNoClip();

    void setNoClip(boolean noClip);

    void setFlying(boolean flying);

    boolean getFlying();

    void setFlySpeed(float flySpeed);

    float getFlySpeed();

    float getMoveForward();

    float getMoveStrafing();

    void setMoveForward(float moveForward);

    void setMoveStrafing(float moveStrafing);

    void setSpeed(float speed);

    float getSpeed();

    float getDirection();

    boolean isInLiquid();

    boolean isOnLiquid();

    boolean isMoving();

    void respawnPlayer();

    void swingItem();

    void setPositionAndUpdate(double posX, double posY, double posZ);

    UUID getUniqueID();

    void jump();

    boolean isCollidedHorizontally();

    boolean isCollidedVertically();

    boolean isSwingInProgress();

    boolean isBurning();

    int getTicksExisted();

    float getHealthLevel();

    int getFoodLevel();

    void sendPacket(Packet packet);

    void sendPacketBypassEvent(Packet packet);

    void setPosition(double posX, double posY, double posZ);

    boolean isOnLadder();

    int getHurtTime();

    boolean isInsideBlock();

    void setJumpMovementFactor(float jumpMovementFactor);

    float getJumpMovementFactor();

    void setTimerSpeed(float timerSpeed);

    float getTimerSpeed();

    boolean isBlocking();

    boolean isUsingItem();

    ItemStack getHoldingItem();

    int getHeldItemId();

    String getHeldItemName();

    void syncCurrentPlayItem();

    void sendChatMessage(String message);

    void addChatMessage(String message);

    void addChatZeroDayMessage(String message);

    int getItemInUseCount();

    void setItemInUseCount(int count);

    void attack(Entity target);

    String getName();

    double getBaseMoveSpeed();

    int getJumpBoostAmplifier();

    int getSpeedAmplifier();

    float[] getRotations(double targetX, double targetY, double targetZ, double originX, double originY, double originZ, double eyeHeight, double maxYawStep, double maxPitchStep, double currentYaw, double currentPitch);

    float[] getRotations(double targetX, double targetY, double targetZ, double originX, double originY, double originZ, double eyeHeight);

    float[] getRotationsBlock(double blockX, double blockY, double blockZ, EnumFacing facing);

    float[] getRotationsBlockCenter(double blockX, double blockY, double blockZ);

    float[] getRotations(double targetX, double targetY, double targetZ, double currentYaw, double currentPitch);

    float[] getRotations(double targetX, double targetY, double targetZ, double eyeHeight);

    double normalize(double value, double min, double max);
}
