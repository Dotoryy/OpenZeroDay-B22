package store.intent.zerodevelop.entity;

import store.intent.zerodevelop.entity.Entity;

public class PlayerEntity
extends Entity {
    boolean isYou;

    public boolean isYou() {
        return this.isYou;
    }

    public void setYou(boolean isYou) {
        this.isYou = isYou;
    }

    public PlayerEntity(int id) {
        super(id);
    }
}

