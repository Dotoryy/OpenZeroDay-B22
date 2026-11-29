package store.intent.zerodevelop.executor;

import java.util.ArrayList;
import java.util.List;
import store.intent.zerodevelop.api.Client;
import store.intent.zerodevelop.api.GameSettings;
import store.intent.zerodevelop.api.Player;
import store.intent.zerodevelop.api.World;
import store.intent.zerodevelop.event.EventMotion;
import store.intent.zerodevelop.event.EventMove;
import store.intent.zerodevelop.event.EventReceivePacket;
import store.intent.zerodevelop.event.EventSendPacket;
import store.intent.zerodevelop.executor.settings.Setting;
import store.intent.zerodevelop.util.Version;

public abstract class Module {
    public Client client;
    public GameSettings gameSettings;
    public Player player;
    public World world;
    public List<Setting> settings = new ArrayList<Setting>();
    private String suffix;

    public void addSetting(Setting setting) {
        this.settings.add(setting);
    }

    public abstract void registerSettings();

    public abstract Version getBuildVersion();

    public abstract String getDescription();

    public abstract Category getCategory();

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public void setGameSettings(GameSettings g) {
        this.gameSettings = g;
    }

    public void setPlayer(Player p) {
        this.player = p;
    }

    public void setWorld(World w) {
        this.world = w;
    }

    public void setClient(Client c) {
        this.client = c;
    }

    public void tick() {
        if (this.gameSettings != null && this.player != null && this.world != null && this.client != null) {
            this.onTick();
        }
    }

    public void update() {
        if (this.gameSettings != null && this.player != null && this.world != null && this.client != null) {
            this.onUpdate();
        }
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    public void onTick() {
    }

    public void onUpdate() {
    }

    public void onMotion(EventMotion event) {
    }

    public void onMove(EventMove event) {
    }

    public void onSend(EventSendPacket event) {
    }

    public void onReceive(EventReceivePacket event) {
    }

    public static enum Category {
        RENDER,
        COMBAT,
        MOVEMENT,
        PLAYER,
        ZERODAYS,
        GHOST,
        MEME,
        DEVELOP;

    }
}

