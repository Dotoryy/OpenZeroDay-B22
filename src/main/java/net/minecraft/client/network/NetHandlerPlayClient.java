package net.minecraft.client.network;

import com.google.common.collect.Maps;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.mojang.authlib.GameProfile;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventChat;
import intent.zeroday.module.impl.player.CheatDetection;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.event.BaritoneEventState;
import baritone.api.event.ChunkPostEvent;
import baritone.api.event.ChunkEventAction;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import baritone.api.utils.IBaritone;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.PacketUtilHelper;
import intent.zeroday.wdl.handler.WdlOnBlockEvent;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.GuardianSound;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.GuiScreenDemo;
import net.minecraft.client.gui.GuiScreenRealmsProxy;
import net.minecraft.client.gui.GuiWinGame;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.IProgressMeter;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EntityPickupFX;
import net.minecraft.client.player.inventory.ContainerLocalMenu;
import net.minecraft.client.player.inventory.LocalBlockIntercommunication;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.stream.MetadataAchievement;
import net.minecraft.client.stream.MetadataCombat;
import net.minecraft.client.stream.MetadataPlayerDeath;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.NpcMerchant;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Items;
import net.minecraft.inventory.AnimalChest;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S05PacketSpawnPosition;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S09PacketHeldItemChange;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0DPacketCollectItem;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S10PacketSpawnPainting;
import net.minecraft.network.play.server.S11PacketSpawnExperienceOrb;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S20PacketEntityProperties;
import net.minecraft.network.play.server.S21PacketChunkData;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S24PacketBlockAction;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S26PacketMapChunkBulk;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S2APacketParticles;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S2CPacketSpawnGlobalEntity;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S30PacketWindowItems;
import net.minecraft.network.play.server.S31PacketWindowProperty;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.network.play.server.S33PacketUpdateSign;
import net.minecraft.network.play.server.S34PacketMaps;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.network.play.server.S36PacketSignEditorOpen;
import net.minecraft.network.play.server.S37PacketStatistics;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S39PacketPlayerAbilities;
import net.minecraft.network.play.server.S3APacketTabComplete;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3CPacketUpdateScore;
import net.minecraft.network.play.server.S3DPacketDisplayScoreboard;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.network.play.server.S41PacketServerDifficulty;
import net.minecraft.network.play.server.S42PacketCombatEvent;
import net.minecraft.network.play.server.S43PacketCamera;
import net.minecraft.network.play.server.S44PacketWorldBorder;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.network.play.server.S46PacketSetCompressionLevel;
import net.minecraft.network.play.server.S47PacketPlayerListHeaderFooter;
import net.minecraft.network.play.server.S48PacketResourcePackSend;
import net.minecraft.network.play.server.S49PacketUpdateEntityNBT;
import net.minecraft.potion.PotionEffect;
import net.minecraft.realms.DisconnectedRealmsScreen;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.tileentity.TileEntityFlowerPot;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StringUtils;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.Explosion;
import net.minecraft.world.WorldProviderSurface;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.storage.MapData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetHandlerPlayClient implements INetHandlerPlayClient
{
    private static final Logger logger = LogManager.getLogger();
    private final NetworkManager netManager;
    private final GameProfile profile;
    private final GuiScreen guiScreenServer;
    private Minecraft gameController;
    private WorldClient clientWorldController;
    public boolean doneLoadingTerrain;
    private final Map<UUID, NetworkPlayerInfo> playerInfoMap = Maps.<UUID, NetworkPlayerInfo>newHashMap();
    public int currentServerMaxPlayers = 20;
    private boolean hasStatistics = false;
    private final Random avRandomizer = new Random();

    public NetHandlerPlayClient(Minecraft mcIn, GuiScreen serverScreenIn, NetworkManager networkManagerIn, GameProfile profileIn)
    {
        this.gameController = mcIn;
        this.guiScreenServer = serverScreenIn;
        this.netManager = networkManagerIn;
        this.profile = profileIn;
    }

    public void cleanup()
    {
        this.clientWorldController = null;
    }

    public void handleJoinGame(S01PacketJoinGame packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        this.gameController.playerController = new PlayerControllerMP(this.gameController, this);
        this.clientWorldController = new WorldClient(this, new WorldSettings(0L, packetIn.getGameType(), false, packetIn.isHardcoreMode(), packetIn.getWorldType()), packetIn.getDimension(), packetIn.getDifficulty(), this.gameController.mcProfiler);
        this.gameController.gameSettings.difficulty = packetIn.getDifficulty();
        this.gameController.loadWorld(this.clientWorldController);
        this.gameController.thePlayer.dimension = packetIn.getDimension();
        this.gameController.displayGuiScreen(new GuiDownloadTerrain(this));
        this.gameController.thePlayer.setEntityId(packetIn.getEntityId());
        this.currentServerMaxPlayers = packetIn.getMaxPlayers();
        this.gameController.thePlayer.setReducedDebug(packetIn.isReducedDebugInfo());
        this.gameController.playerController.setGameType(packetIn.getGameType());
        this.gameController.gameSettings.sendSettingsToServer();
        this.netManager.sendPacket(new C17PacketCustomPayload("MC|Brand", (new PacketBuffer(Unpooled.buffer())).writeString(ClientBrandRetriever.getClientModName())));
    }

    public void handleSpawnObject(S0EPacketSpawnObject packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        double posX = (double)packetIn.getX() / 32.0D;
        double posY = (double)packetIn.getY() / 32.0D;
        double posZ = (double)packetIn.getZ() / 32.0D;
        Entity entity = null;

        if (packetIn.getType() == 10)
        {
            entity = EntityMinecart.getMinecart(this.clientWorldController, posX, posY, posZ, EntityMinecart.EnumMinecartType.byNetworkID(packetIn.getIntValue()));
        }
        else if (packetIn.getType() == 90)
        {
            Entity angler = this.clientWorldController.getEntityByID(packetIn.getIntValue());

            if (angler instanceof EntityPlayer)
            {
                entity = new EntityFishHook(this.clientWorldController, posX, posY, posZ, (EntityPlayer)angler);
            }

            packetIn.applyInt(0);
        }
        else if (packetIn.getType() == 60)
        {
            entity = new EntityArrow(this.clientWorldController, posX, posY, posZ);
        }
        else if (packetIn.getType() == 61)
        {
            entity = new EntitySnowball(this.clientWorldController, posX, posY, posZ);
        }
        else if (packetIn.getType() == 71)
        {
            entity = new EntityItemFrame(this.clientWorldController, new BlockPos(MathHelper.floor_double(posX), MathHelper.floor_double(posY), MathHelper.floor_double(posZ)), EnumFacing.getHorizontal(packetIn.getIntValue()));
            packetIn.applyInt(0);
        }
        else if (packetIn.getType() == 77)
        {
            entity = new EntityLeashKnot(this.clientWorldController, new BlockPos(MathHelper.floor_double(posX), MathHelper.floor_double(posY), MathHelper.floor_double(posZ)));
            packetIn.applyInt(0);
        }
        else if (packetIn.getType() == 65)
        {
            entity = new EntityEnderPearl(this.clientWorldController, posX, posY, posZ);
        }
        else if (packetIn.getType() == 72)
        {
            entity = new EntityEnderEye(this.clientWorldController, posX, posY, posZ);
        }
        else if (packetIn.getType() == 76)
        {
            entity = new EntityFireworkRocket(this.clientWorldController, posX, posY, posZ, (ItemStack)null);
        }
        else if (packetIn.getType() == 63)
        {
            entity = new EntityLargeFireball(this.clientWorldController, posX, posY, posZ, (double)packetIn.getSpeedX() / 8000.0D, (double)packetIn.getSpeedY() / 8000.0D, (double)packetIn.getSpeedZ() / 8000.0D);
            packetIn.applyInt(0);
        }
        else if (packetIn.getType() == 64)
        {
            entity = new EntitySmallFireball(this.clientWorldController, posX, posY, posZ, (double)packetIn.getSpeedX() / 8000.0D, (double)packetIn.getSpeedY() / 8000.0D, (double)packetIn.getSpeedZ() / 8000.0D);
            packetIn.applyInt(0);
        }
        else if (packetIn.getType() == 66)
        {
            entity = new EntityWitherSkull(this.clientWorldController, posX, posY, posZ, (double)packetIn.getSpeedX() / 8000.0D, (double)packetIn.getSpeedY() / 8000.0D, (double)packetIn.getSpeedZ() / 8000.0D);
            packetIn.applyInt(0);
        }
        else if (packetIn.getType() == 62)
        {
            entity = new EntityEgg(this.clientWorldController, posX, posY, posZ);
        }
        else if (packetIn.getType() == 73)
        {
            entity = new EntityPotion(this.clientWorldController, posX, posY, posZ, packetIn.getIntValue());
            packetIn.applyInt(0);
        }
        else if (packetIn.getType() == 75)
        {
            entity = new EntityExpBottle(this.clientWorldController, posX, posY, posZ);
            packetIn.applyInt(0);
        }
        else if (packetIn.getType() == 1)
        {
            entity = new EntityBoat(this.clientWorldController, posX, posY, posZ);
        }
        else if (packetIn.getType() == 50)
        {
            entity = new EntityTNTPrimed(this.clientWorldController, posX, posY, posZ, (EntityLivingBase)null);
        }
        else if (packetIn.getType() == 78)
        {
            entity = new EntityArmorStand(this.clientWorldController, posX, posY, posZ);
        }
        else if (packetIn.getType() == 51)
        {
            entity = new EntityEnderCrystal(this.clientWorldController, posX, posY, posZ);
        }
        else if (packetIn.getType() == 2)
        {
            entity = new EntityItem(this.clientWorldController, posX, posY, posZ);
        }
        else if (packetIn.getType() == 70)
        {
            entity = new EntityFallingBlock(this.clientWorldController, posX, posY, posZ, Block.getStateById(packetIn.getIntValue() & 65535));
            packetIn.applyInt(0);
        }

        if (entity != null)
        {
            entity.serverPosX = packetIn.getX();
            entity.serverPosY = packetIn.getY();
            entity.serverPosZ = packetIn.getZ();
            entity.rotationPitch = (float)(packetIn.getPitch() * 360) / 256.0F;
            entity.rotationYaw = (float)(packetIn.getYaw() * 360) / 256.0F;
            Entity[] parts = entity.getParts();

            if (parts != null)
            {
                int idOffset = packetIn.getEntityID() - entity.getEntityId();

                for (int partIdx = 0; partIdx < parts.length; ++partIdx)
                {
                    parts[partIdx].setEntityId(parts[partIdx].getEntityId() + idOffset);
                }
            }

            entity.setEntityId(packetIn.getEntityID());
            this.clientWorldController.addEntityToWorld(packetIn.getEntityID(), entity);

            if (packetIn.getIntValue() > 0)
            {
                if (packetIn.getType() == 60)
                {
                    Entity shooter = this.clientWorldController.getEntityByID(packetIn.getIntValue());

                    if (shooter instanceof EntityLivingBase && entity instanceof EntityArrow)
                    {
                        ((EntityArrow)entity).shootingEntity = shooter;
                    }
                }

                entity.setVelocity((double)packetIn.getSpeedX() / 8000.0D, (double)packetIn.getSpeedY() / 8000.0D, (double)packetIn.getSpeedZ() / 8000.0D);
            }
        }
    }

    public void handleSpawnExperienceOrb(S11PacketSpawnExperienceOrb packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = new EntityXPOrb(this.clientWorldController, (double)packetIn.getX() / 32.0D, (double)packetIn.getY() / 32.0D, (double)packetIn.getZ() / 32.0D, packetIn.getXPValue());
        entity.serverPosX = packetIn.getX();
        entity.serverPosY = packetIn.getY();
        entity.serverPosZ = packetIn.getZ();
        entity.rotationYaw = 0.0F;
        entity.rotationPitch = 0.0F;
        entity.setEntityId(packetIn.getEntityID());
        this.clientWorldController.addEntityToWorld(packetIn.getEntityID(), entity);
    }

    public void handleSpawnGlobalEntity(S2CPacketSpawnGlobalEntity packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        double posX = (double)packetIn.getX() / 32.0D;
        double posY = (double)packetIn.getY() / 32.0D;
        double posZ = (double)packetIn.getZ() / 32.0D;
        Entity entity = null;

        if (packetIn.getType() == 1)
        {
            entity = new EntityLightningBolt(this.clientWorldController, posX, posY, posZ);
        }

        if (entity != null)
        {
            entity.serverPosX = packetIn.getX();
            entity.serverPosY = packetIn.getY();
            entity.serverPosZ = packetIn.getZ();
            entity.rotationYaw = 0.0F;
            entity.rotationPitch = 0.0F;
            entity.setEntityId(packetIn.getEntityId());
            this.clientWorldController.addWeatherEffect(entity);
        }
    }

    public void handleSpawnPainting(S10PacketSpawnPainting packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        EntityPainting entitypainting = new EntityPainting(this.clientWorldController, packetIn.getPosition(), packetIn.getFacing(), packetIn.getTitle());
        this.clientWorldController.addEntityToWorld(packetIn.getEntityID(), entitypainting);
    }

    public void handleEntityVelocity(S12PacketEntityVelocity packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = this.clientWorldController.getEntityByID(packetIn.getEntityID());

        if (entity != null)
        {
            entity.setVelocity((double)packetIn.getMotionX() / 8000.0D, (double)packetIn.getMotionY() / 8000.0D, (double)packetIn.getMotionZ() / 8000.0D);
        }
    }

    public void handleEntityMetadata(S1CPacketEntityMetadata packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = this.clientWorldController.getEntityByID(packetIn.getEntityId());

        if (entity != null && packetIn.getItemList() != null)
        {
            entity.getDataWatcher().updateWatchedObjectsFromList(packetIn.getItemList());
        }
    }

    public void handleSpawnPlayer(S0CPacketSpawnPlayer packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        double posX = (double)packetIn.getX() / 32.0D;
        double posY = (double)packetIn.getY() / 32.0D;
        double posZ = (double)packetIn.getZ() / 32.0D;
        float yaw = (float)(packetIn.getYaw() * 360) / 256.0F;
        float pitch = (float)(packetIn.getPitch() * 360) / 256.0F;
        EntityOtherPlayerMP otherPlayer = new EntityOtherPlayerMP(this.gameController.theWorld, this.getPlayerInfo(packetIn.getPlayer()).getGameProfile());
        otherPlayer.prevPosX = otherPlayer.lastTickPosX = (double)(otherPlayer.serverPosX = packetIn.getX());
        otherPlayer.prevPosY = otherPlayer.lastTickPosY = (double)(otherPlayer.serverPosY = packetIn.getY());
        otherPlayer.prevPosZ = otherPlayer.lastTickPosZ = (double)(otherPlayer.serverPosZ = packetIn.getZ());
        int currentItemId = packetIn.getCurrentItemID();

        if (currentItemId == 0)
        {
            otherPlayer.inventory.mainInventory[otherPlayer.inventory.currentItem] = null;
        }
        else
        {
            otherPlayer.inventory.mainInventory[otherPlayer.inventory.currentItem] = new ItemStack(Item.getItemById(currentItemId), 1, 0);
        }

        otherPlayer.setPositionAndRotation(posX, posY, posZ, yaw, pitch);
        this.clientWorldController.addEntityToWorld(packetIn.getEntityID(), otherPlayer);
        List<DataWatcher.WatchableObject> watchedList = packetIn.fetchList();

        if (watchedList != null)
        {
            otherPlayer.getDataWatcher().updateWatchedObjectsFromList(watchedList);
        }
    }

    public void handleEntityTeleport(S18PacketEntityTeleport packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = this.clientWorldController.getEntityByID(packetIn.getEntityId());

        if (entity != null)
        {
            entity.serverPosX = packetIn.getX();
            entity.serverPosY = packetIn.getY();
            entity.serverPosZ = packetIn.getZ();
            double posX = (double)entity.serverPosX / 32.0D;
            double posY = (double)entity.serverPosY / 32.0D;
            double posZ = (double)entity.serverPosZ / 32.0D;
            float yaw = (float)(packetIn.getYaw() * 360) / 256.0F;
            float pitch = (float)(packetIn.getPitch() * 360) / 256.0F;

            if (Math.abs(entity.posX - posX) < 0.03125D && Math.abs(entity.posY - posY) < 0.015625D && Math.abs(entity.posZ - posZ) < 0.03125D)
            {
                entity.setPositionAndRotation2(entity.posX, entity.posY, entity.posZ, yaw, pitch, 3, true);
            }
            else
            {
                entity.setPositionAndRotation2(posX, posY, posZ, yaw, pitch, 3, true);
            }

            entity.onGround = packetIn.getOnGround();
        }
    }

    public void handleHeldItemChange(S09PacketHeldItemChange packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        if (packetIn.getHeldItemHotbarIndex() >= 0 && packetIn.getHeldItemHotbarIndex() < InventoryPlayer.getHotbarSize())
        {
            this.gameController.thePlayer.inventory.currentItem = packetIn.getHeldItemHotbarIndex();
        }
    }

    public void handleEntityMovement(S14PacketEntity packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = packetIn.getEntity(this.clientWorldController);

        if (entity != null)
        {
            entity.serverPosX += packetIn.getPosX();
            entity.serverPosY += packetIn.getPosY();
            entity.serverPosZ += packetIn.getPosZ();
            double posX = (double)entity.serverPosX / 32.0D;
            double posY = (double)entity.serverPosY / 32.0D;
            double posZ = (double)entity.serverPosZ / 32.0D;
            float yaw = packetIn.isEnabledFlag() ? (float)(packetIn.getYaw() * 360) / 256.0F : entity.rotationYaw;
            float pitch = packetIn.isEnabledFlag() ? (float)(packetIn.getPitch() * 360) / 256.0F : entity.rotationPitch;
            entity.setPositionAndRotation2(posX, posY, posZ, yaw, pitch, 3, false);
            entity.onGround = packetIn.getOnGround();
        }
    }

    public void handleEntityHeadLook(S19PacketEntityHeadLook packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = packetIn.getEntity(this.clientWorldController);

        if (entity != null)
        {
            float headYaw = (float)(packetIn.getYaw() * 360) / 256.0F;
            entity.setRotationYawHead(headYaw);
        }
    }

    public void handleDestroyEntities(S13PacketDestroyEntities packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        for (int idx = 0; idx < packetIn.getEntityIDs().length; ++idx)
        {
            this.clientWorldController.removeEntityFromWorld(packetIn.getEntityIDs()[idx]);
        }
    }

    public void handlePlayerPosLook(S08PacketPlayerPosLook packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        EntityPlayer entityplayer = this.gameController.thePlayer;
        double posX = packetIn.getX();
        double posY = packetIn.getY();
        double posZ = packetIn.getZ();
        float yaw = packetIn.getYaw();
        float pitch = packetIn.getPitch();

        if (packetIn.getEntrySet().contains(S08PacketPlayerPosLook.EnumFlags.X))
        {
            posX += entityplayer.posX;
        }
        else
        {
            entityplayer.motionX = 0.0D;
        }

        if (packetIn.getEntrySet().contains(S08PacketPlayerPosLook.EnumFlags.Y))
        {
            posY += entityplayer.posY;
        }
        else
        {
            entityplayer.motionY = 0.0D;
        }

        if (packetIn.getEntrySet().contains(S08PacketPlayerPosLook.EnumFlags.Z))
        {
            posZ += entityplayer.posZ;
        }
        else
        {
            entityplayer.motionZ = 0.0D;
        }

        if (packetIn.getEntrySet().contains(S08PacketPlayerPosLook.EnumFlags.X_ROT))
        {
            pitch += entityplayer.rotationPitch;
        }

        if (packetIn.getEntrySet().contains(S08PacketPlayerPosLook.EnumFlags.Y_ROT))
        {
            yaw += entityplayer.rotationYaw;
        }

        entityplayer.setPositionAndRotation(posX, posY, posZ, yaw, pitch);
        this.netManager.sendPacket(new C03PacketPlayer.C06PacketPlayerPosLook(entityplayer.posX, entityplayer.getEntityBoundingBox().minY, entityplayer.posZ, entityplayer.rotationYaw, entityplayer.rotationPitch, false));

        if (!this.doneLoadingTerrain)
        {
            this.gameController.thePlayer.prevPosX = this.gameController.thePlayer.posX;
            this.gameController.thePlayer.prevPosY = this.gameController.thePlayer.posY;
            this.gameController.thePlayer.prevPosZ = this.gameController.thePlayer.posZ;
            this.doneLoadingTerrain = true;
            this.gameController.displayGuiScreen((GuiScreen)null);
        }
    }

    public void handleMultiBlockChange(S22PacketMultiBlockChange packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        for (S22PacketMultiBlockChange.BlockUpdateData blockUpdate : packetIn.getChangedBlocks())
        {
            this.clientWorldController.invalidateRegionAndSetBlock(blockUpdate.getPos(), blockUpdate.getBlockState());
        }
    }

    private void handleChunkData3(S21PacketChunkData packetIn)
    {
        for (IBaritone baritoneProvider : BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getEntries())
        {
            if (baritoneProvider.getBaritoneApiUtil().player().sendQueue == this)
            {
                baritoneProvider.getGameEventHandler().onChunkPost(
                    new ChunkPostEvent(
                        BaritoneEventState.PRE,
                        packetIn.isEnabledFlag() ? ChunkEventAction.POPULATE_FULL : ChunkEventAction.POPULATE_PARTIAL,
                        packetIn.getChunkX(),
                        packetIn.getChunkZ()
                    )
                );
            }
        }
    }

    private void handleChunkData2(S21PacketChunkData packetIn)
    {
        for (IBaritone baritoneProvider : BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getEntries())
        {
            if (baritoneProvider.getBaritoneApiUtil().player().sendQueue == this)
            {
                baritoneProvider.getGameEventHandler().onChunkPost(
                    new ChunkPostEvent(
                        BaritoneEventState.POST,
                        packetIn.isEnabledFlag() ? ChunkEventAction.POPULATE_FULL : ChunkEventAction.POPULATE_PARTIAL,
                        packetIn.getChunkX(),
                        packetIn.getChunkZ()
                    )
                );
            }
        }
    }

    public void handleChunkData(S21PacketChunkData packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        if (packetIn.isEnabledFlag())
        {
            if (packetIn.getExtractedSize() == 0)
            {
                this.clientWorldController.doPreChunk(packetIn.getChunkX(), packetIn.getChunkZ(), false);
                return;
            }

            this.clientWorldController.doPreChunk(packetIn.getChunkX(), packetIn.getChunkZ(), true);
        }

        this.clientWorldController.invalidateBlockReceiveRegion(packetIn.getChunkX() << 4, 0, packetIn.getChunkZ() << 4, (packetIn.getChunkX() << 4) + 15, 256, (packetIn.getChunkZ() << 4) + 15);
        Chunk chunk = this.clientWorldController.getChunkFromChunkCoords(packetIn.getChunkX(), packetIn.getChunkZ());
        this.handleChunkData3(packetIn);
        chunk.fillChunk(packetIn.getExtractedDataBytes(), packetIn.getExtractedSize(), packetIn.isEnabledFlag());
        this.clientWorldController.markBlockRangeForRenderUpdate(packetIn.getChunkX() << 4, 0, packetIn.getChunkZ() << 4, (packetIn.getChunkX() << 4) + 15, 256, (packetIn.getChunkZ() << 4) + 15);

        if (!packetIn.isEnabledFlag() || !(this.clientWorldController.provider instanceof WorldProviderSurface))
        {
            chunk.resetRelightChecks();
        }

        this.handleChunkData2(packetIn);
    }

    public void handleBlockChange(S23PacketBlockChange packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        this.clientWorldController.invalidateRegionAndSetBlock(packetIn.getBlockPosition(), packetIn.getBlockState());
    }

    public void handleDisconnect(S40PacketDisconnect packetIn)
    {
        this.netManager.closeChannel(packetIn.getReason());
    }

    public void onDisconnect(IChatComponent reason)
    {
        this.gameController.loadWorld((WorldClient)null);

        if (this.guiScreenServer != null)
        {
            if (this.guiScreenServer instanceof GuiScreenRealmsProxy)
            {
                this.gameController.displayGuiScreen((new DisconnectedRealmsScreen(((GuiScreenRealmsProxy)this.guiScreenServer).getRealmsScreen(), "disconnect.lost", reason)).getProxy());
            }
            else
            {
                this.gameController.displayGuiScreen(new GuiDisconnected(this.guiScreenServer, "disconnect.lost", reason));
            }
        }
        else
        {
            this.gameController.displayGuiScreen(new GuiDisconnected(new GuiMultiplayer(new GuiMainMenu()), "disconnect.lost", reason));
        }
    }

    public void addToSendQueue(Packet<?> packetIn)
    {
        this.netManager.sendPacket(packetIn);
    }

    public void addToSendQueueSilent(Packet<?> packetIn)
    {
        this.netManager.processPacket2(packetIn);
    }

    public void processPacket(Packet<?> packetIn)
    {
        this.netManager.sendPacket(packetIn);
    }

    public void handleCollectItem(S0DPacketCollectItem packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity collected = this.clientWorldController.getEntityByID(packetIn.getCollectedItemEntityID());
        EntityLivingBase collector = (EntityLivingBase)this.clientWorldController.getEntityByID(packetIn.getEntityID());

        if (collector == null)
        {
            collector = this.gameController.thePlayer;
        }

        if (collected != null)
        {
            if (collected instanceof EntityXPOrb)
            {
                this.clientWorldController.playSoundAtEntity(collected, "random.orb", 0.2F, ((this.avRandomizer.nextFloat() - this.avRandomizer.nextFloat()) * 0.7F + 1.0F) * 2.0F);
            }
            else
            {
                this.clientWorldController.playSoundAtEntity(collected, "random.pop", 0.2F, ((this.avRandomizer.nextFloat() - this.avRandomizer.nextFloat()) * 0.7F + 1.0F) * 2.0F);
            }

            this.gameController.effectRenderer.addEffect(new EntityPickupFX(this.clientWorldController, collected, collector, 0.5F));
            this.clientWorldController.removeEntityFromWorld(packetIn.getCollectedItemEntityID());
        }
    }

    public void handleChat(S02PacketChat packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        if (packetIn.getType() == 2)
        {
            EventChat eventChat = new EventChat();
            eventChat.iChatComponent = packetIn.getChatComponent();
            eventChat.fire();
            this.gameController.ingameGUI.setRecordPlaying(packetIn.getChatComponent(), false);
        }
        else
        {
            this.gameController.ingameGUI.getChatGUI().printChatMessage(packetIn.getChatComponent());
            ((CheatDetection)ZeroDayClient.resolveModule("CheatDetection")).updateChatComponent(packetIn.getChatComponent());
        }

        WdlOnBlockEvent.handleNetHandlerPlayClient2(this, packetIn);
    }

    public void handleAnimation(S0BPacketAnimation packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = this.clientWorldController.getEntityByID(packetIn.getEntityID());

        if (entity != null)
        {
            if (packetIn.getAnimationType() == 0)
            {
                EntityLivingBase living = (EntityLivingBase)entity;
                living.swingItem();
            }
            else if (packetIn.getAnimationType() == 1)
            {
                entity.performHurtAnimation();
            }
            else if (packetIn.getAnimationType() == 2)
            {
                EntityPlayer player = (EntityPlayer)entity;
                player.wakeUpPlayer(false, false, false);
            }
            else if (packetIn.getAnimationType() == 4)
            {
                this.gameController.effectRenderer.emitParticleAtEntity(entity, EnumParticleTypes.CRIT);
            }
            else if (packetIn.getAnimationType() == 5)
            {
                this.gameController.effectRenderer.emitParticleAtEntity(entity, EnumParticleTypes.CRIT_MAGIC);
            }
        }
    }

    public void handleUseBed(S0APacketUseBed packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        packetIn.getPlayer(this.clientWorldController).trySleep(packetIn.getBedPosition());
    }

    public void handleSpawnMob(S0FPacketSpawnMob packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        double posX = (double)packetIn.getX() / 32.0D;
        double posY = (double)packetIn.getY() / 32.0D;
        double posZ = (double)packetIn.getZ() / 32.0D;
        float yaw = (float)(packetIn.getYaw() * 360) / 256.0F;
        float pitch = (float)(packetIn.getPitch() * 360) / 256.0F;
        EntityLivingBase mob = (EntityLivingBase)EntityList.createEntityByID(packetIn.getEntityType(), this.gameController.theWorld);
        mob.serverPosX = packetIn.getX();
        mob.serverPosY = packetIn.getY();
        mob.serverPosZ = packetIn.getZ();
        mob.renderYawOffset = mob.rotationYawHead = (float)(packetIn.getHeadPitch() * 360) / 256.0F;
        Entity[] parts = mob.getParts();

        if (parts != null)
        {
            int idOffset = packetIn.getEntityID() - mob.getEntityId();

            for (int partIdx = 0; partIdx < parts.length; ++partIdx)
            {
                parts[partIdx].setEntityId(parts[partIdx].getEntityId() + idOffset);
            }
        }

        mob.setEntityId(packetIn.getEntityID());
        mob.setPositionAndRotation(posX, posY, posZ, yaw, pitch);
        mob.motionX = (double)((float)packetIn.getVelocityX() / 8000.0F);
        mob.motionY = (double)((float)packetIn.getVelocityY() / 8000.0F);
        mob.motionZ = (double)((float)packetIn.getVelocityZ() / 8000.0F);
        this.clientWorldController.addEntityToWorld(packetIn.getEntityID(), mob);
        List<DataWatcher.WatchableObject> watchedList = packetIn.fetchList();

        if (watchedList != null)
        {
            mob.getDataWatcher().updateWatchedObjectsFromList(watchedList);
        }
    }

    public void handleTimeUpdate(S03PacketTimeUpdate packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        this.gameController.theWorld.setTotalWorldTime(packetIn.getTotalWorldTime());
        this.gameController.theWorld.setWorldTime(packetIn.getWorldTime());
    }

    public void handleSpawnPosition(S05PacketSpawnPosition packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        this.gameController.thePlayer.setSpawnPoint(packetIn.getSpawnPos(), true);
        this.gameController.theWorld.getWorldInfo().setSpawn(packetIn.getSpawnPos());
    }

    public void handleEntityAttach(S1BPacketEntityAttach packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity attached = this.clientWorldController.getEntityByID(packetIn.getEntityId());
        Entity vehicle = this.clientWorldController.getEntityByID(packetIn.getVehicleEntityId());

        if (packetIn.getLeash() == 0)
        {
            boolean newlyMounted = false;

            if (packetIn.getEntityId() == this.gameController.thePlayer.getEntityId())
            {
                attached = this.gameController.thePlayer;

                if (vehicle instanceof EntityBoat)
                {
                    ((EntityBoat)vehicle).setIsBoatEmpty(false);
                }

                newlyMounted = attached.ridingEntity == null && vehicle != null;
            }
            else if (vehicle instanceof EntityBoat)
            {
                ((EntityBoat)vehicle).setIsBoatEmpty(true);
            }

            if (attached == null)
            {
                return;
            }

            attached.mountEntity(vehicle);

            if (newlyMounted)
            {
                GameSettings gamesettings = this.gameController.gameSettings;
                this.gameController.ingameGUI.setRecordPlaying(I18n.format("mount.onboard", new Object[] {GameSettings.getKeyDisplayString(gamesettings.keyBindSneak.getKeyCode())}), false);
            }
        }
        else if (packetIn.getLeash() == 1 && attached instanceof EntityLiving)
        {
            if (vehicle != null)
            {
                ((EntityLiving)attached).setLeashedToEntity(vehicle, false);
            }
            else
            {
                ((EntityLiving)attached).clearLeashed(false, false);
            }
        }
    }

    public void handleEntityStatus(S19PacketEntityStatus packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = packetIn.getEntity(this.clientWorldController);

        if (entity != null)
        {
            if (packetIn.getOpCode() == 21)
            {
                this.gameController.getSoundHandler().playSound(new GuardianSound((EntityGuardian)entity));
            }
            else
            {
                entity.handleStatusUpdate(packetIn.getOpCode());
            }
        }
    }

    public void handleUpdateHealth(S06PacketUpdateHealth packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        this.gameController.thePlayer.setPlayerSPHealth(packetIn.getHealth());
        this.gameController.thePlayer.getFoodStats().setFoodLevel(packetIn.getFoodLevel());
        this.gameController.thePlayer.getFoodStats().setFoodSaturationLevel(packetIn.getSaturationLevel());
    }

    public void handleSetExperience(S1FPacketSetExperience packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        this.gameController.thePlayer.setXPStats(packetIn.getFloatValue(), packetIn.getTotalExperience(), packetIn.getLevel());
    }

    public void handleRespawn(S07PacketRespawn packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        if (packetIn.getDimensionID() != this.gameController.thePlayer.dimension)
        {
            this.doneLoadingTerrain = false;
            Scoreboard scoreboard = this.clientWorldController.getScoreboard();
            this.clientWorldController = new WorldClient(this, new WorldSettings(0L, packetIn.getGameType(), false, this.gameController.theWorld.getWorldInfo().isHardcoreModeEnabled(), packetIn.getWorldType()), packetIn.getDimensionID(), packetIn.getDifficulty(), this.gameController.mcProfiler);
            this.clientWorldController.setWorldScoreboard(scoreboard);
            this.gameController.loadWorld(this.clientWorldController);
            this.gameController.thePlayer.dimension = packetIn.getDimensionID();
            this.gameController.displayGuiScreen(new GuiDownloadTerrain(this));
        }

        this.gameController.setDimensionAndSpawnPlayer(packetIn.getDimensionID());
        this.gameController.playerController.setGameType(packetIn.getGameType());
    }

    public void handleExplosion(S27PacketExplosion packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Explosion explosion = new Explosion(this.gameController.theWorld, (Entity)null, packetIn.getX(), packetIn.getY(), packetIn.getZ(), packetIn.getStrength(), packetIn.getAffectedBlockPositions());
        explosion.doExplosionB(true);
        this.gameController.thePlayer.motionX += (double)packetIn.getFloatValue();
        this.gameController.thePlayer.motionY += (double)packetIn.getFloatValue2();
        this.gameController.thePlayer.motionZ += (double)packetIn.getFloatValue3();
    }

    public void handleOpenWindow(S2DPacketOpenWindow packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        EntityPlayerSP entityplayersp = this.gameController.thePlayer;

        if ("minecraft:container".equals(packetIn.getGuiId()))
        {
            entityplayersp.displayGUIChest(new InventoryBasic(packetIn.getWindowTitle(), packetIn.getSlotCount()));
            entityplayersp.openContainer.windowId = packetIn.getWindowId();
        }
        else if ("minecraft:villager".equals(packetIn.getGuiId()))
        {
            entityplayersp.displayVillagerTradeGui(new NpcMerchant(entityplayersp, packetIn.getWindowTitle()));
            entityplayersp.openContainer.windowId = packetIn.getWindowId();
        }
        else if ("EntityHorse".equals(packetIn.getGuiId()))
        {
            Entity horseEntity = this.clientWorldController.getEntityByID(packetIn.getEntityId());

            if (horseEntity instanceof EntityHorse)
            {
                entityplayersp.displayGUIHorse((EntityHorse)horseEntity, new AnimalChest(packetIn.getWindowTitle(), packetIn.getSlotCount()));
                entityplayersp.openContainer.windowId = packetIn.getWindowId();
            }
        }
        else if (!packetIn.hasSlots())
        {
            entityplayersp.displayGui(new LocalBlockIntercommunication(packetIn.getGuiId(), packetIn.getWindowTitle()));
            entityplayersp.openContainer.windowId = packetIn.getWindowId();
        }
        else
        {
            ContainerLocalMenu containerlocalmenu = new ContainerLocalMenu(packetIn.getGuiId(), packetIn.getWindowTitle(), packetIn.getSlotCount());
            entityplayersp.displayGUIChest(containerlocalmenu);
            entityplayersp.openContainer.windowId = packetIn.getWindowId();
        }
    }

    public void handleSetSlot(S2FPacketSetSlot packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        EntityPlayer entityplayer = this.gameController.thePlayer;

        if (packetIn.getWindowId() == -1)
        {
            entityplayer.inventory.setItemStack(packetIn.getItem());
        }
        else
        {
            boolean nonInventoryCreativeTab = false;

            if (this.gameController.currentScreen instanceof GuiContainerCreative)
            {
                GuiContainerCreative creativeScreen = (GuiContainerCreative)this.gameController.currentScreen;
                nonInventoryCreativeTab = creativeScreen.getSelectedTabIndex() != CreativeTabs.tabInventory.getTabIndex();
            }

            if (packetIn.getWindowId() == 0 && packetIn.getSlot() >= 36 && packetIn.getSlot() < 45)
            {
                ItemStack existingStack = entityplayer.inventoryContainer.getSlot(packetIn.getSlot()).getStack();

                if (packetIn.getItem() != null && (existingStack == null || existingStack.stackSize < packetIn.getItem().stackSize))
                {
                    packetIn.getItem().animationsToGo = 5;
                }

                entityplayer.inventoryContainer.putStackInSlot(packetIn.getSlot(), packetIn.getItem());
            }
            else if (packetIn.getWindowId() == entityplayer.openContainer.windowId && (packetIn.getWindowId() != 0 || !nonInventoryCreativeTab))
            {
                entityplayer.openContainer.putStackInSlot(packetIn.getSlot(), packetIn.getItem());
            }
        }
    }

    public void handleConfirmTransaction(S32PacketConfirmTransaction packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Container container = null;
        EntityPlayer entityplayer = this.gameController.thePlayer;

        if (packetIn.getWindowId() == 0)
        {
            container = entityplayer.inventoryContainer;
        }
        else if (packetIn.getWindowId() == entityplayer.openContainer.windowId)
        {
            container = entityplayer.openContainer;
        }

        if (container != null && !packetIn.isEnabledFlag())
        {
            this.addToSendQueue(new C0FPacketConfirmTransaction(packetIn.getWindowId(), packetIn.getActionNumber(), true));
        }
    }

    public void handleWindowItems(S30PacketWindowItems packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        EntityPlayer entityplayer = this.gameController.thePlayer;

        if (packetIn.getWindowId() == 0)
        {
            entityplayer.inventoryContainer.putStacksInSlots(packetIn.getItemStacks());
        }
        else if (packetIn.getWindowId() == entityplayer.openContainer.windowId)
        {
            entityplayer.openContainer.putStacksInSlots(packetIn.getItemStacks());
        }
    }

    public void handleSignEditorOpen(S36PacketSignEditorOpen packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        TileEntity tileentity = this.clientWorldController.getTileEntity(packetIn.getSignPosition());

        if (!(tileentity instanceof TileEntitySign))
        {
            tileentity = new TileEntitySign();
            tileentity.setWorldObj(this.clientWorldController);
            tileentity.setPos(packetIn.getSignPosition());
        }

        this.gameController.thePlayer.openEditSign((TileEntitySign)tileentity);
    }

    public void handleUpdateSign(S33PacketUpdateSign packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        boolean foundSign = false;

        if (this.gameController.theWorld.isBlockLoaded(packetIn.getPos()))
        {
            TileEntity tileentity = this.gameController.theWorld.getTileEntity(packetIn.getPos());

            if (tileentity instanceof TileEntitySign)
            {
                TileEntitySign signTile = (TileEntitySign)tileentity;

                if (signTile.getIsEditable())
                {
                    System.arraycopy(packetIn.getLines(), 0, signTile.signText, 0, 4);
                    signTile.markDirty();
                }

                foundSign = true;
            }
        }

        if (!foundSign && this.gameController.thePlayer != null)
        {
            this.gameController.thePlayer.addChatMessage(new ChatComponentText("Unable to locate sign at " + packetIn.getPos().getX() + ", " + packetIn.getPos().getY() + ", " + packetIn.getPos().getZ()));
        }
    }

    public void handleUpdateTileEntity(S35PacketUpdateTileEntity packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        if (this.gameController.theWorld.isBlockLoaded(packetIn.getPos()))
        {
            TileEntity tileentity = this.gameController.theWorld.getTileEntity(packetIn.getPos());
            int tileType = packetIn.getTileEntityType();

            if (tileType == 1 && tileentity instanceof TileEntityMobSpawner || tileType == 2 && tileentity instanceof TileEntityCommandBlock || tileType == 3 && tileentity instanceof TileEntityBeacon || tileType == 4 && tileentity instanceof TileEntitySkull || tileType == 5 && tileentity instanceof TileEntityFlowerPot || tileType == 6 && tileentity instanceof TileEntityBanner)
            {
                tileentity.readFromNBT(packetIn.getNbtCompound());
            }
        }
    }

    public void handleWindowProperty(S31PacketWindowProperty packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        EntityPlayer entityplayer = this.gameController.thePlayer;

        if (entityplayer.openContainer != null && entityplayer.openContainer.windowId == packetIn.getWindowId())
        {
            entityplayer.openContainer.updateProgressBar(packetIn.getVarIndex(), packetIn.getVarValue());
        }
    }

    public void handleEntityEquipment(S04PacketEntityEquipment packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = this.clientWorldController.getEntityByID(packetIn.getEntityID());

        if (entity != null)
        {
            entity.setCurrentItemOrArmor(packetIn.getEquipmentSlot(), packetIn.getItemStack());
        }
    }

    public void handleCloseWindow(S2EPacketCloseWindow packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        this.gameController.thePlayer.closeScreenAndDropStack();
    }

    public void handleBlockAction(S24PacketBlockAction packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        this.gameController.theWorld.addBlockEvent(packetIn.getBlockPosition(), packetIn.getBlockType(), packetIn.getData1(), packetIn.getData2());
        WdlOnBlockEvent.handleNetHandlerPlayClient(this, packetIn);
    }

    public void handleBlockBreakAnim(S25PacketBlockBreakAnim packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        this.gameController.theWorld.sendBlockBreakProgress(packetIn.getBreakerId(), packetIn.getPosition(), packetIn.getProgress());
    }

    public void handleMapChunkBulk(S26PacketMapChunkBulk packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        for (int idx = 0; idx < packetIn.getChunkCount(); ++idx)
        {
            int chunkX = packetIn.getChunkX(idx);
            int chunkZ = packetIn.getChunkZ(idx);
            this.clientWorldController.doPreChunk(chunkX, chunkZ, true);
            this.clientWorldController.invalidateBlockReceiveRegion(chunkX << 4, 0, chunkZ << 4, (chunkX << 4) + 15, 256, (chunkZ << 4) + 15);
            Chunk chunk = this.clientWorldController.getChunkFromChunkCoords(chunkX, chunkZ);
            chunk.fillChunk(packetIn.getChunkBytes(idx), packetIn.getChunkSize(idx), true);
            this.clientWorldController.markBlockRangeForRenderUpdate(chunkX << 4, 0, chunkZ << 4, (chunkX << 4) + 15, 256, (chunkZ << 4) + 15);

            if (!(this.clientWorldController.provider instanceof WorldProviderSurface))
            {
                chunk.resetRelightChecks();
            }
        }
    }

    public void handleChangeGameState(S2BPacketChangeGameState packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        EntityPlayer entityplayer = this.gameController.thePlayer;
        int state = packetIn.getGameState();
        float value = packetIn.getFloatValue();
        int roundedValue = MathHelper.floor_float(value + 0.5F);

        if (state >= 0 && state < S2BPacketChangeGameState.MESSAGE_NAMES.length && S2BPacketChangeGameState.MESSAGE_NAMES[state] != null)
        {
            entityplayer.addChatComponentMessage(new ChatComponentTranslation(S2BPacketChangeGameState.MESSAGE_NAMES[state], new Object[0]));
        }

        if (state == 1)
        {
            this.clientWorldController.getWorldInfo().setRaining(true);
            this.clientWorldController.setRainStrength(0.0F);
        }
        else if (state == 2)
        {
            this.clientWorldController.getWorldInfo().setRaining(false);
            this.clientWorldController.setRainStrength(1.0F);
        }
        else if (state == 3)
        {
            this.gameController.playerController.setGameType(WorldSettings.GameType.getByID(roundedValue));
        }
        else if (state == 4)
        {
            this.gameController.displayGuiScreen(new GuiWinGame());
        }
        else if (state == 5)
        {
            GameSettings gamesettings = this.gameController.gameSettings;

            if (value == 0.0F)
            {
                this.gameController.displayGuiScreen(new GuiScreenDemo());
            }
            else if (value == 101.0F)
            {
                this.gameController.ingameGUI.getChatGUI().printChatMessage(new ChatComponentTranslation("demo.help.movement", new Object[] {GameSettings.getKeyDisplayString(gamesettings.keyBindForward.getKeyCode()), GameSettings.getKeyDisplayString(gamesettings.keyBindLeft.getKeyCode()), GameSettings.getKeyDisplayString(gamesettings.keyBindBack.getKeyCode()), GameSettings.getKeyDisplayString(gamesettings.keyBindRight.getKeyCode())}));
            }
            else if (value == 102.0F)
            {
                this.gameController.ingameGUI.getChatGUI().printChatMessage(new ChatComponentTranslation("demo.help.jump", new Object[] {GameSettings.getKeyDisplayString(gamesettings.keyBindJump.getKeyCode())}));
            }
            else if (value == 103.0F)
            {
                this.gameController.ingameGUI.getChatGUI().printChatMessage(new ChatComponentTranslation("demo.help.inventory", new Object[] {GameSettings.getKeyDisplayString(gamesettings.keyBindInventory.getKeyCode())}));
            }
        }
        else if (state == 6)
        {
            this.clientWorldController.playSound(entityplayer.posX, entityplayer.posY + (double)entityplayer.getEyeHeight(), entityplayer.posZ, "random.successful_hit", 0.18F, 0.45F, false);
        }
        else if (state == 7)
        {
            this.clientWorldController.setRainStrength(value);
        }
        else if (state == 8)
        {
            this.clientWorldController.setThunderStrength(value);
        }
        else if (state == 10)
        {
            this.clientWorldController.spawnParticle(EnumParticleTypes.MOB_APPEARANCE, entityplayer.posX, entityplayer.posY, entityplayer.posZ, 0.0D, 0.0D, 0.0D, new int[0]);
            this.clientWorldController.playSound(entityplayer.posX, entityplayer.posY, entityplayer.posZ, "mob.guardian.curse", 1.0F, 1.0F, false);
        }
    }

    public void handleMaps(S34PacketMaps packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        MapData mapdata = ItemMap.loadMapData(packetIn.getMapId(), this.gameController.theWorld);
        packetIn.setMapdataTo(mapdata);
        this.gameController.entityRenderer.getMapItemRenderer().updateMapTexture(mapdata);
        WdlOnBlockEvent.handleNetHandlerPlayClient4(this, packetIn);
    }

    public void handleEffect(S28PacketEffect packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        if (packetIn.isSoundServerwide())
        {
            this.gameController.theWorld.playBroadcastSound(packetIn.getSoundType(), packetIn.getSoundPos(), packetIn.getSoundData());
        }
        else
        {
            this.gameController.theWorld.playAuxSFX(packetIn.getSoundType(), packetIn.getSoundPos(), packetIn.getSoundData());
        }
    }

    public void handleStatistics(S37PacketStatistics packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        boolean unlockedAny = false;

        for (Entry<StatBase, Integer> entry : packetIn.getEntryMap().entrySet())
        {
            StatBase statbase = entry.getKey();
            int statValue = entry.getValue().intValue();

            if (statbase.isAchievement() && statValue > 0)
            {
                if (this.hasStatistics && this.gameController.thePlayer.getStatFileWriter().readStat(statbase) == 0)
                {
                    Achievement achievement = (Achievement)statbase;
                    this.gameController.guiAchievement.displayAchievement(achievement);
                    this.gameController.getTwitchStream().processMetadata(new MetadataAchievement(achievement), 0L);

                    if (statbase == AchievementList.openInventory)
                    {
                        this.gameController.gameSettings.showInventoryAchievementHint = false;
                        this.gameController.gameSettings.saveOptions();
                    }
                }

                unlockedAny = true;
            }

            this.gameController.thePlayer.getStatFileWriter().unlockAchievement(this.gameController.thePlayer, statbase, statValue);
        }

        if (!this.hasStatistics && !unlockedAny && this.gameController.gameSettings.showInventoryAchievementHint)
        {
            this.gameController.guiAchievement.displayUnformattedAchievement(AchievementList.openInventory);
        }

        this.hasStatistics = true;

        if (this.gameController.currentScreen instanceof IProgressMeter)
        {
            ((IProgressMeter)this.gameController.currentScreen).doneLoading();
        }
    }

    public void handleEntityEffect(S1DPacketEntityEffect packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = this.clientWorldController.getEntityByID(packetIn.getEntityId());

        if (entity instanceof EntityLivingBase)
        {
            PotionEffect potioneffect = new PotionEffect(packetIn.getEffectId(), packetIn.getDuration(), packetIn.getAmplifier(), false, packetIn.checkState2());
            potioneffect.setPotionDurationMax(packetIn.checkState());
            ((EntityLivingBase)entity).addPotionEffect(potioneffect);
        }
    }

    public void handleCombatEvent(S42PacketCombatEvent packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity attacker = this.clientWorldController.getEntityByID(packetIn.intValue2);
        EntityLivingBase livingAttacker = attacker instanceof EntityLivingBase ? (EntityLivingBase)attacker : null;

        if (packetIn.eventType == S42PacketCombatEvent.Event.END_COMBAT)
        {
            long durationMs = (long)(1000 * packetIn.intValue3 / 20);
            MetadataCombat metadatacombat = new MetadataCombat(this.gameController.thePlayer, livingAttacker);
            this.gameController.getTwitchStream().processMetadata2(metadatacombat, 0L - durationMs, 0L);
        }
        else if (packetIn.eventType == S42PacketCombatEvent.Event.ENTITY_DIED)
        {
            Entity deceased = this.clientWorldController.getEntityByID(packetIn.intValue);

            if (deceased == Minecraft.getMinecraft().thePlayer)
            {
                for (IBaritone baritoneProvider : BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getEntries())
                {
                    if (baritoneProvider.getBaritoneApiUtil().player().sendQueue == this)
                    {
                        baritoneProvider.getGameEventHandler().updateState();
                    }
                }
            }

            if (deceased instanceof EntityPlayer)
            {
                MetadataPlayerDeath metadataplayerdeath = new MetadataPlayerDeath((EntityPlayer)deceased, livingAttacker);
                metadataplayerdeath.applyString(packetIn.deathMessage);
                this.gameController.getTwitchStream().processMetadata(metadataplayerdeath, 0L);
            }
        }
    }

    public void handleServerDifficulty(S41PacketServerDifficulty packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        this.gameController.theWorld.getWorldInfo().setDifficulty(packetIn.getDifficulty());
        this.gameController.theWorld.getWorldInfo().setDifficultyLocked(packetIn.isDifficultyLocked());
    }

    public void handleCamera(S43PacketCamera packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = packetIn.getEntity(this.clientWorldController);

        if (entity != null)
        {
            this.gameController.setRenderViewEntity(entity);
        }
    }

    public void handleWorldBorder(S44PacketWorldBorder packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        packetIn.applyWorldBorder(this.clientWorldController.getWorldBorder());
    }

    @SuppressWarnings("incomplete-switch")
    public void handleTitle(S45PacketTitle packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        S45PacketTitle.Type titleType = packetIn.getType();
        String title = null;
        String subTitle = null;
        String formattedMessage = packetIn.getMessage() != null ? packetIn.getMessage().getFormattedText() : "";

        switch (titleType)
        {
            case TITLE:
                title = formattedMessage;
                break;

            case SUBTITLE:
                subTitle = formattedMessage;
                break;

            case RESET:
                this.gameController.ingameGUI.displayTitle("", "", -1, -1, -1);
                this.gameController.ingameGUI.setDefaultTitlesTimes();
                return;
        }

        this.gameController.ingameGUI.displayTitle(title, subTitle, packetIn.getFadeInTime(), packetIn.getDisplayTime(), packetIn.getFadeOutTime());
    }

    public void handleSetCompressionLevel(S46PacketSetCompressionLevel packetIn)
    {
        if (!this.netManager.isLocalChannel())
        {
            this.netManager.setCompressionTreshold(packetIn.getThreshold());
        }
    }

    public void handlePlayerListHeaderFooter(S47PacketPlayerListHeaderFooter packetIn)
    {
        this.gameController.ingameGUI.getTabList().setHeader(packetIn.getHeader().getFormattedText().length() == 0 ? null : packetIn.getHeader());
        this.gameController.ingameGUI.getTabList().setFooter(packetIn.getFooter().getFormattedText().length() == 0 ? null : packetIn.getFooter());
    }

    public void handleRemoveEntityEffect(S1EPacketRemoveEntityEffect packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = this.clientWorldController.getEntityByID(packetIn.getEntityId());

        if (entity instanceof EntityLivingBase)
        {
            ((EntityLivingBase)entity).removePotionEffectClient(packetIn.getEffectId());
        }
    }

    @SuppressWarnings("incomplete-switch")
    public void handlePlayerListItem(S38PacketPlayerListItem packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        for (S38PacketPlayerListItem.AddPlayerData playerData : packetIn.getEntries())
        {
            if (packetIn.getAction() == S38PacketPlayerListItem.Action.REMOVE_PLAYER)
            {
                this.playerInfoMap.remove(playerData.getProfile().getId());
            }
            else
            {
                NetworkPlayerInfo playerInfo = this.playerInfoMap.get(playerData.getProfile().getId());

                if (packetIn.getAction() == S38PacketPlayerListItem.Action.ADD_PLAYER)
                {
                    playerInfo = new NetworkPlayerInfo(playerData);
                    this.playerInfoMap.put(playerInfo.getGameProfile().getId(), playerInfo);
                }

                if (playerInfo != null)
                {
                    switch (packetIn.getAction())
                    {
                        case ADD_PLAYER:
                            playerInfo.setGameType(playerData.getGameMode());
                            playerInfo.setResponseTime(playerData.getPing());
                            break;

                        case UPDATE_GAME_MODE:
                            playerInfo.setGameType(playerData.getGameMode());
                            break;

                        case UPDATE_LATENCY:
                            playerInfo.setResponseTime(playerData.getPing());
                            break;

                        case UPDATE_DISPLAY_NAME:
                            playerInfo.setDisplayName(playerData.getDisplayName());
                    }
                }
            }
        }
    }

    public void handleKeepAlive(S00PacketKeepAlive packetIn)
    {
        this.addToSendQueue(new C00PacketKeepAlive(packetIn.getId()));
    }

    public void handlePlayerAbilities(S39PacketPlayerAbilities packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        EntityPlayer entityplayer = this.gameController.thePlayer;

        if (entityplayer != null && entityplayer.capabilities != null && packetIn != null)
        {
            entityplayer.capabilities.isFlying = packetIn.isFlying();
            entityplayer.capabilities.isCreativeMode = packetIn.isCreativeMode();
            entityplayer.capabilities.disableDamage = packetIn.isInvulnerable();
            entityplayer.capabilities.allowFlying = packetIn.isAllowFlying();
            entityplayer.capabilities.setFlySpeed(packetIn.getFlySpeed());
            entityplayer.capabilities.setPlayerWalkSpeed(packetIn.getWalkSpeed());
        }
    }

    public void handleTabComplete(S3APacketTabComplete packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        String[] completions = packetIn.getMatches();

        if (this.gameController.currentScreen instanceof GuiChat)
        {
            GuiChat guichat = (GuiChat)this.gameController.currentScreen;
            guichat.onAutocompleteResponse(completions);
        }
    }

    public void handleSoundEffect(S29PacketSoundEffect packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        this.gameController.theWorld.playSound(packetIn.getX(), packetIn.getY(), packetIn.getZ(), packetIn.getSoundName(), packetIn.getVolume(), packetIn.getPitch(), false);
    }

    public boolean checkString(String url, String hash)
    {
        try
        {
            URI uri = new URI(url);
            String scheme = uri.getScheme();
            boolean isLevelScheme = "level".equals(scheme);

            if (!"http".equals(scheme) && !"https".equals(scheme) && !isLevelScheme)
            {
                this.getNetworkManager().sendPacket(new C19PacketResourcePackStatus(hash, C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD));
                throw new URISyntaxException(url, "Wrong protocol");
            }
            else if (!isLevelScheme)
            {
                return true;
            }
            else
            {
                String decodedPath = URLDecoder.decode(url.substring("level://".length()), StandardCharsets.UTF_8.toString());

                if (!decodedPath.contains("..") && decodedPath.endsWith("/resources.zip"))
                {
                    return true;
                }
                else
                {
                    System.out.println("Server was rejected after requesting " + decodedPath);
                    GuiZeroCustomUtil.handleString("Security Violation", "This server illegally requested system files but was subverted.", 5000L, GuiZeroModeType.SECURITY, new Class[0]);
                    throw new URISyntaxException(decodedPath, "Invalid levelstorage resourcepack path");
                }
            }
        }
        catch (Exception exception)
        {
            this.getNetworkManager().sendPacket(new C19PacketResourcePackStatus(hash, C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD));
            return false;
        }
    }

    public void handleResourcePack(S48PacketResourcePackSend packetIn)
    {
        final String packUrl = packetIn.getURL();
        final String packHash = packetIn.getHash();

        if (packUrl.startsWith("level://"))
        {
            if (!this.checkString(packUrl, packHash))
            {
                return;
            }

            String relativePath = packUrl.substring("level://".length());
            File savesDir = new File(this.gameController.mcDataDir, "saves");
            File packFile = new File(savesDir, relativePath);

            if (packFile.isFile())
            {
                this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.ACCEPTED));
                Futures.addCallback(this.gameController.getResourcePackRepository().setResourcePackInstance(packFile), new FutureCallback<Object>()
                {
                    public void onSuccess(Object result)
                    {
                        NetHandlerPlayClient.this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.SUCCESSFULLY_LOADED));
                    }
                    public void onFailure(Throwable failure)
                    {
                        NetHandlerPlayClient.this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD));
                    }
                });
            }
            else
            {
                this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD));
            }
        }
        else
        {
            if (this.gameController.getCurrentServerData() != null && this.gameController.getCurrentServerData().getResourceMode() == ServerData.ServerResourceMode.ENABLED)
            {
                this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.ACCEPTED));
                Futures.addCallback(this.gameController.getResourcePackRepository().downloadResourcePack(packUrl, packHash), new FutureCallback<Object>()
                {
                    public void onSuccess(Object result)
                    {
                        NetHandlerPlayClient.this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.SUCCESSFULLY_LOADED));
                    }
                    public void onFailure(Throwable failure)
                    {
                        NetHandlerPlayClient.this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD));
                    }
                });
            }
            else if (this.gameController.getCurrentServerData() != null && this.gameController.getCurrentServerData().getResourceMode() != ServerData.ServerResourceMode.PROMPT)
            {
                this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.DECLINED));
            }
            else
            {
                this.gameController.addScheduledTask(new Runnable()
                {
                    public void run()
                    {
                        NetHandlerPlayClient.this.gameController.displayGuiScreen(new GuiYesNo(new GuiYesNoCallback()
                        {
                            public void confirmClicked(boolean result, int id)
                            {
                                NetHandlerPlayClient.this.gameController = Minecraft.getMinecraft();

                                if (result)
                                {
                                    if (NetHandlerPlayClient.this.gameController.getCurrentServerData() != null)
                                    {
                                        NetHandlerPlayClient.this.gameController.getCurrentServerData().setResourceMode(ServerData.ServerResourceMode.ENABLED);
                                    }

                                    NetHandlerPlayClient.this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.ACCEPTED));
                                    Futures.addCallback(NetHandlerPlayClient.this.gameController.getResourcePackRepository().downloadResourcePack(packUrl, packHash), new FutureCallback<Object>()
                                    {
                                        public void onSuccess(Object downloadResult)
                                        {
                                            NetHandlerPlayClient.this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.SUCCESSFULLY_LOADED));
                                        }
                                        public void onFailure(Throwable failure)
                                        {
                                            NetHandlerPlayClient.this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD));
                                        }
                                    });
                                }
                                else
                                {
                                    if (NetHandlerPlayClient.this.gameController.getCurrentServerData() != null)
                                    {
                                        NetHandlerPlayClient.this.gameController.getCurrentServerData().setResourceMode(ServerData.ServerResourceMode.DISABLED);
                                    }

                                    NetHandlerPlayClient.this.netManager.sendPacket(new C19PacketResourcePackStatus(packHash, C19PacketResourcePackStatus.Action.DECLINED));
                                }

                                ServerList.applyServerData(NetHandlerPlayClient.this.gameController.getCurrentServerData());
                                NetHandlerPlayClient.this.gameController.displayGuiScreen((GuiScreen)null);
                            }
                        }, I18n.format("multiplayer.texturePrompt.line1", new Object[0]), I18n.format("multiplayer.texturePrompt.line2", new Object[0]), 0));
                    }
                });
            }
        }
    }

    public void handleEntityNBT(S49PacketUpdateEntityNBT packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = packetIn.getEntity(this.clientWorldController);

        if (entity != null)
        {
            entity.clientUpdateEntityNBT(packetIn.getTagCompound());
        }
    }

    public void handleCustomPayload(S3FPacketCustomPayload packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        if ("MC|TrList".equals(packetIn.getChannelName()))
        {
            PacketBuffer packetbuffer = packetIn.getBufferData();

            try
            {
                int windowId = packetbuffer.readInt();
                GuiScreen guiscreen = this.gameController.currentScreen;

                if (guiscreen != null && guiscreen instanceof GuiMerchant && windowId == this.gameController.thePlayer.openContainer.windowId)
                {
                    IMerchant imerchant = ((GuiMerchant)guiscreen).getMerchant();
                    MerchantRecipeList merchantrecipelist = MerchantRecipeList.readFromBuf(packetbuffer);
                    imerchant.setRecipes(merchantrecipelist);
                }
            }
            catch (IOException ioexception)
            {
                logger.error("Couldn\'t load trade info", ioexception);
            }
            finally
            {
                packetbuffer.release();
            }
        }
        else if ("MC|Brand".equals(packetIn.getChannelName()))
        {
            this.gameController.thePlayer.setClientBrand(packetIn.getBufferData().readStringFromBuffer(32767));
        }
        else if ("MC|BOpen".equals(packetIn.getChannelName()))
        {
            ItemStack itemstack = this.gameController.thePlayer.getCurrentEquippedItem();

            if (itemstack != null && itemstack.getItem() == Items.written_book)
            {
                this.gameController.displayGuiScreen(new GuiScreenBook(this.gameController.thePlayer, itemstack, false));
            }
        }

        WdlOnBlockEvent.handleNetHandlerPlayClient3(this, packetIn);
    }

    public void handleScoreboardObjective(S3BPacketScoreboardObjective packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Scoreboard scoreboard = this.clientWorldController.getScoreboard();

        if (packetIn.getIntValue() == 0)
        {
            ScoreObjective scoreobjective = scoreboard.addScoreObjective(packetIn.getObjectiveName(), IScoreObjectiveCriteria.DUMMY);
            scoreobjective.setDisplayName(packetIn.getObjectiveValue());
            scoreobjective.setRenderType(packetIn.getType());
        }
        else
        {
            ScoreObjective existingObjective = scoreboard.getObjective(packetIn.getObjectiveName());

            if (packetIn.getIntValue() == 1)
            {
                scoreboard.removeObjective(existingObjective);
            }
            else if (packetIn.getIntValue() == 2)
            {
                existingObjective.setDisplayName(packetIn.getObjectiveValue());
                existingObjective.setRenderType(packetIn.getType());
            }
        }
    }

    public void handleUpdateScore(S3CPacketUpdateScore packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Scoreboard scoreboard = this.clientWorldController.getScoreboard();
        ScoreObjective scoreobjective = scoreboard.getObjective(packetIn.getObjectiveName());

        if (packetIn.getScoreAction() == S3CPacketUpdateScore.Action.CHANGE)
        {
            Score score = scoreboard.getValueFromObjective(packetIn.getPlayerName(), scoreobjective);
            score.setScorePoints(packetIn.getScoreValue());
        }
        else if (packetIn.getScoreAction() == S3CPacketUpdateScore.Action.REMOVE)
        {
            if (StringUtils.isNullOrEmpty(packetIn.getObjectiveName()))
            {
                scoreboard.removeObjectiveFromEntity(packetIn.getPlayerName(), (ScoreObjective)null);
            }
            else if (scoreobjective != null)
            {
                scoreboard.removeObjectiveFromEntity(packetIn.getPlayerName(), scoreobjective);
            }
        }
    }

    public void handleDisplayScoreboard(S3DPacketDisplayScoreboard packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Scoreboard scoreboard = this.clientWorldController.getScoreboard();

        if (packetIn.getScoreName().length() == 0)
        {
            scoreboard.setObjectiveInDisplaySlot(packetIn.getPosition(), (ScoreObjective)null);
        }
        else
        {
            ScoreObjective scoreobjective = scoreboard.getObjective(packetIn.getScoreName());
            scoreboard.setObjectiveInDisplaySlot(packetIn.getPosition(), scoreobjective);
        }
    }

    public void handleTeams(S3EPacketTeams packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Scoreboard scoreboard = this.clientWorldController.getScoreboard();
        ScorePlayerTeam scoreplayerteam;

        if (packetIn.getAction() == 0)
        {
            scoreplayerteam = scoreboard.createTeam(packetIn.getName());
        }
        else
        {
            scoreplayerteam = scoreboard.getTeam(packetIn.getName());
        }

        if (packetIn.getAction() == 0 || packetIn.getAction() == 2)
        {
            scoreplayerteam.setTeamName(packetIn.getDisplayName());
            scoreplayerteam.setNamePrefix(packetIn.getPrefix());
            scoreplayerteam.setNameSuffix(packetIn.getSuffix());
            scoreplayerteam.setChatFormat(EnumChatFormatting.computeEnumChatFormattingFromInt(packetIn.getColor()));
            scoreplayerteam.applyInt(packetIn.getFriendlyFlags());
            Team.EnumVisible visibility = Team.EnumVisible.computeTeamEnumVisibleFromString(packetIn.getNameTagVisibility());

            if (visibility != null)
            {
                scoreplayerteam.setNameTagVisibility(visibility);
            }
        }

        if (packetIn.getAction() == 0 || packetIn.getAction() == 3)
        {
            for (String playerName : packetIn.getPlayers())
            {
                scoreboard.addPlayerToTeam(playerName, packetIn.getName());
            }
        }

        if (packetIn.getAction() == 4)
        {
            for (String playerName : packetIn.getPlayers())
            {
                scoreboard.removePlayerFromTeam(playerName, scoreplayerteam);
            }
        }

        if (packetIn.getAction() == 1)
        {
            scoreboard.removeTeam(scoreplayerteam);
        }
    }

    public void handleParticles(S2APacketParticles packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);

        if (packetIn.getParticleCount() == 0)
        {
            double speedX = (double)(packetIn.getParticleSpeed() * packetIn.getXOffset());
            double speedY = (double)(packetIn.getParticleSpeed() * packetIn.getYOffset());
            double speedZ = (double)(packetIn.getParticleSpeed() * packetIn.getZOffset());

            try
            {
                this.clientWorldController.spawnParticle(packetIn.getParticleType(), packetIn.isLongDistance(), packetIn.getXCoordinate(), packetIn.getYCoordinate(), packetIn.getZCoordinate(), speedX, speedY, speedZ, packetIn.getParticleArgs());
            }
            catch (Throwable ignored)
            {
                logger.warn("Could not spawn particle effect " + packetIn.getParticleType());
            }
        }
        else
        {
            for (int countIdx = 0; countIdx < packetIn.getParticleCount(); ++countIdx)
            {
                double offsetX = this.avRandomizer.nextGaussian() * (double)packetIn.getXOffset();
                double offsetY = this.avRandomizer.nextGaussian() * (double)packetIn.getYOffset();
                double offsetZ = this.avRandomizer.nextGaussian() * (double)packetIn.getZOffset();
                double speedX = this.avRandomizer.nextGaussian() * (double)packetIn.getParticleSpeed();
                double speedY = this.avRandomizer.nextGaussian() * (double)packetIn.getParticleSpeed();
                double speedZ = this.avRandomizer.nextGaussian() * (double)packetIn.getParticleSpeed();

                try
                {
                    this.clientWorldController.spawnParticle(packetIn.getParticleType(), packetIn.isLongDistance(), packetIn.getXCoordinate() + offsetX, packetIn.getYCoordinate() + offsetY, packetIn.getZCoordinate() + offsetZ, speedX, speedY, speedZ, packetIn.getParticleArgs());
                }
                catch (Throwable ignored)
                {
                    logger.warn("Could not spawn particle effect " + packetIn.getParticleType());
                    return;
                }
            }
        }
    }

    public void handleEntityProperties(S20PacketEntityProperties packetIn)
    {
        PacketUtilHelper.handlePacket(packetIn, this, this.gameController);
        Entity entity = this.clientWorldController.getEntityByID(packetIn.getEntityId());

        if (entity != null)
        {
            if (!(entity instanceof EntityLivingBase))
            {
                throw new IllegalStateException("Server tried to update attributes of a non-living entity (actually: " + entity + ")");
            }
            else
            {
                BaseAttributeMap attributeMap = ((EntityLivingBase)entity).getAttributeMap();

                for (S20PacketEntityProperties.Snapshot snapshot : packetIn.getItemList())
                {
                    IAttributeInstance attributeInstance = attributeMap.getAttributeInstanceByName(snapshot.getTextValue());

                    if (attributeInstance == null)
                    {
                        attributeInstance = attributeMap.registerAttribute(new RangedAttribute((IAttribute)null, snapshot.getTextValue(), 0.0D, 2.2250738585072014E-308D, Double.MAX_VALUE));
                    }

                    attributeInstance.setBaseValue(snapshot.getDoubleValue());
                    attributeInstance.removeAllModifiers();

                    for (AttributeModifier modifier : snapshot.getCollection())
                    {
                        attributeInstance.applyModifier(modifier);
                    }
                }
            }
        }
    }

    public NetworkManager getNetworkManager()
    {
        return this.netManager;
    }

    public Collection<NetworkPlayerInfo> getPlayerInfoMap()
    {
        return this.playerInfoMap.values();
    }

    public NetworkPlayerInfo getPlayerInfo(UUID uniqueId)
    {
        return this.playerInfoMap.get(uniqueId);
    }

    public NetworkPlayerInfo getPlayerInfo(String playerName)
    {
        for (NetworkPlayerInfo playerInfo : this.playerInfoMap.values())
        {
            if (playerInfo.getGameProfile().getName().equals(playerName))
            {
                return playerInfo;
            }
        }

        return null;
    }

    public GameProfile getGameProfile()
    {
        return this.profile;
    }
}
