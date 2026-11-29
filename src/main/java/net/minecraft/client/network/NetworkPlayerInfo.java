package net.minecraft.client.network;

import com.google.common.base.Objects;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldSettings;

public class NetworkPlayerInfo
{
    private final GameProfile gameProfile;
    private WorldSettings.GameType gameType;
    private int responseTime;
    private boolean playerTexturesLoaded = false;
    private ResourceLocation locationSkin;
    private ResourceLocation locationCape;
    private String skinType;
    private IChatComponent displayName;
    private int intValue = 0;
    private int intValue2 = 0;
    private long longTimestamp = 0L;
    private long longTimestamp2 = 0L;
    private long longTimestamp3 = 0L;

    public NetworkPlayerInfo(GameProfile gameProfile)
    {
        this.gameProfile = gameProfile;
    }

    public NetworkPlayerInfo(S38PacketPlayerListItem.AddPlayerData addPlayerData)
    {
        this.gameProfile = addPlayerData.getProfile();
        this.gameType = addPlayerData.getGameMode();
        this.responseTime = addPlayerData.getPing();
        this.displayName = addPlayerData.getDisplayName();
    }

    public GameProfile getGameProfile()
    {
        return this.gameProfile;
    }

    public WorldSettings.GameType getGameType()
    {
        return this.gameType;
    }

    public int getResponseTime()
    {
        return this.responseTime;
    }

    protected void setGameType(WorldSettings.GameType gameType)
    {
        this.gameType = gameType;
    }

    protected void setResponseTime(int responseTime)
    {
        this.responseTime = responseTime;
    }

    public boolean hasLocationSkin()
    {
        return this.locationSkin != null;
    }

    public String getSkinType()
    {
        return this.skinType == null ? DefaultPlayerSkin.getSkinType(this.gameProfile.getId()) : this.skinType;
    }

    public ResourceLocation getLocationSkin()
    {
        if (this.locationSkin == null)
        {
            this.loadPlayerTextures();
        }

        return (ResourceLocation)Objects.firstNonNull(this.locationSkin, DefaultPlayerSkin.getDefaultSkin(this.gameProfile.getId()));
    }

    public ResourceLocation getLocationCape()
    {
        if (this.locationCape == null)
        {
            this.loadPlayerTextures();
        }

        return this.locationCape;
    }

    public ScorePlayerTeam getPlayerTeam()
    {
        return Minecraft.getMinecraft().theWorld.getScoreboard().getPlayersTeam(this.getGameProfile().getName());
    }

    protected void loadPlayerTextures()
    {
        synchronized (this)
        {
            if (!this.playerTexturesLoaded)
            {
                this.playerTexturesLoaded = true;
                Minecraft.getMinecraft().getSkinManager().loadProfileTextures(this.gameProfile, new SkinManager.SkinAvailableCallback()
                {
                    public void skinAvailable(Type type, ResourceLocation location, MinecraftProfileTexture profileTexture)
                    {
                        switch (type)
                        {
                            case SKIN:
                                NetworkPlayerInfo.this.locationSkin = location;
                                NetworkPlayerInfo.this.skinType = profileTexture.getMetadata("model");

                                if (NetworkPlayerInfo.this.skinType == null)
                                {
                                    NetworkPlayerInfo.this.skinType = "default";
                                }

                                break;

                            case CAPE:
                                NetworkPlayerInfo.this.locationCape = location;
                        }
                    }
                }, true);
            }
        }
    }

    public void setDisplayName(IChatComponent displayNameIn)
    {
        this.displayName = displayNameIn;
    }

    public IChatComponent getDisplayName()
    {
        return this.displayName;
    }

    public int getIntValue()
    {
        return this.intValue;
    }

    public void applyInt(int intValue)
    {
        this.intValue = intValue;
    }

    public int getIntValue2()
    {
        return this.intValue2;
    }

    public void applyInt2(int intValue2)
    {
        this.intValue2 = intValue2;
    }

    public long getLongTimestamp()
    {
        return this.longTimestamp;
    }

    public void applyLong(long longTimestamp)
    {
        this.longTimestamp = longTimestamp;
    }

    public long getLongTimestamp2()
    {
        return this.longTimestamp2;
    }

    public void applyLong2(long longTimestamp2)
    {
        this.longTimestamp2 = longTimestamp2;
    }

    public long getLongTimestamp3()
    {
        return this.longTimestamp3;
    }

    public void applyLong3(long longTimestamp3)
    {
        this.longTimestamp3 = longTimestamp3;
    }

    public String fetchString()
    {
        return this.getDisplayName() != null ? this.getDisplayName().getFormattedText() : this.getGameProfile().getName();
    }
}
