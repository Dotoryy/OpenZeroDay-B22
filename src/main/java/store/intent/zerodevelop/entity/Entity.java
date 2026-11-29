package store.intent.zerodevelop.entity;

public class Entity {
    public int entityId;
    public double health;
    public String name;
    public String unformattedName;
    public double posX;
    public double posY;
    public double posZ;
    public double lastTickPosX;
    public double lastTickPosY;
    public double lastTickPosZ;
    public double height;
    public float rotationYaw;
    public float rotationPitch;
    public boolean visible;

    public Entity(int id) {
        this.entityId = id;
    }

    public double getLastTickPosX() {
        return this.lastTickPosX;
    }

    public void setLastTickPosX(double lastTickPosX) {
        this.lastTickPosX = lastTickPosX;
    }

    public double getLastTickPosY() {
        return this.lastTickPosY;
    }

    public void setLastTickPosY(double lastTickPosY) {
        this.lastTickPosY = lastTickPosY;
    }

    public double getLastTickPosZ() {
        return this.lastTickPosZ;
    }

    public void setLastTickPosZ(double lastTickPosZ) {
        this.lastTickPosZ = lastTickPosZ;
    }

    public double getHeight() {
        return this.height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public int getEntityId() {
        return this.entityId;
    }

    public void setEntityId(int entityId) {
        this.entityId = entityId;
    }

    public double getHealth() {
        return this.health;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnformattedName() {
        return this.unformattedName;
    }

    public void setUnformattedName(String unformattedName) {
        this.unformattedName = unformattedName;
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

    public float getRotationYaw() {
        return this.rotationYaw;
    }

    public void setRotationYaw(float rotationYaw) {
        this.rotationYaw = rotationYaw;
    }

    public float getRotationPitch() {
        return this.rotationPitch;
    }

    public void setRotationPitch(float rotationPitch) {
        this.rotationPitch = rotationPitch;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public double getDistanceToEntity(double x, double y, double z) {
        double xDiff = this.getPosX() - x;
        double yDiff = this.getPosY() - y;
        double zDiff = this.getPosZ() - z;
        return Math.sqrt(xDiff * xDiff + yDiff * yDiff + zDiff * zDiff);
    }
}

