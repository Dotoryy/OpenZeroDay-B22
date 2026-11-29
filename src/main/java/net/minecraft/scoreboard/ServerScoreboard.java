package net.minecraft.scoreboard;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3CPacketUpdateScore;
import net.minecraft.network.play.server.S3DPacketDisplayScoreboard;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.server.MinecraftServer;

public class ServerScoreboard extends Scoreboard
{
    private final MinecraftServer scoreboardMCServer;
    private final Set<ScoreObjective> entrySet = Sets.<ScoreObjective>newHashSet();
    private ScoreboardSaveData scoreboardSaveData;

    public ServerScoreboard(MinecraftServer mcServer)
    {
        this.scoreboardMCServer = mcServer;
    }

    public void applyScore(Score score)
    {
        super.applyScore(score);

        if (this.entrySet.contains(score.getObjective()))
        {
            this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3CPacketUpdateScore(score));
        }

        this.markSaveDataDirty();
    }

    public void applyString(String str)
    {
        super.applyString(str);
        this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3CPacketUpdateScore(str));
        this.markSaveDataDirty();
    }

    public void processString(String str, ScoreObjective scoreObjective)
    {
        super.processString(str, scoreObjective);
        this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3CPacketUpdateScore(str, scoreObjective));
        this.markSaveDataDirty();
    }

    public void setObjectiveInDisplaySlot(int value, ScoreObjective scoreObjective)
    {
        ScoreObjective scoreobjective = this.getObjectiveInDisplaySlot(value);
        super.setObjectiveInDisplaySlot(value, scoreObjective);

        if (scoreobjective != scoreObjective && scoreobjective != null)
        {
            if (this.computeIntFromScoreObjective(scoreobjective) > 0)
            {
                this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3DPacketDisplayScoreboard(value, scoreObjective));
            }
            else
            {
                this.sendDisplaySlotRemovalPackets(scoreobjective);
            }
        }

        if (scoreObjective != null)
        {
            if (this.entrySet.contains(scoreObjective))
            {
                this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3DPacketDisplayScoreboard(value, scoreObjective));
            }
            else
            {
                this.applyScoreObjective(scoreObjective);
            }
        }

        this.markSaveDataDirty();
    }

    public boolean addPlayerToTeam(String player, String newTeam)
    {
        if (super.addPlayerToTeam(player, newTeam))
        {
            ScorePlayerTeam scoreplayerteam = this.getTeam(newTeam);
            this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3EPacketTeams(scoreplayerteam, Arrays.asList(new String[] {player}), 3));
            this.markSaveDataDirty();
            return true;
        }
        else
        {
            return false;
        }
    }

    public void removePlayerFromTeam(String str, ScorePlayerTeam scorePlayerTeam)
    {
        super.removePlayerFromTeam(str, scorePlayerTeam);
        this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3EPacketTeams(scorePlayerTeam, Arrays.asList(new String[] {str}), 4));
        this.markSaveDataDirty();
    }

    public void onScoreObjectiveAdded(ScoreObjective scoreObjectiveIn)
    {
        super.onScoreObjectiveAdded(scoreObjectiveIn);
        this.markSaveDataDirty();
    }

    public void onObjectiveDisplayNameChanged(ScoreObjective scoreObjective)
    {
        super.onObjectiveDisplayNameChanged(scoreObjective);

        if (this.entrySet.contains(scoreObjective))
        {
            this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3BPacketScoreboardObjective(scoreObjective, 2));
        }

        this.markSaveDataDirty();
    }

    public void onScoreObjectiveRemoved(ScoreObjective scoreObjective)
    {
        super.onScoreObjectiveRemoved(scoreObjective);

        if (this.entrySet.contains(scoreObjective))
        {
            this.sendDisplaySlotRemovalPackets(scoreObjective);
        }

        this.markSaveDataDirty();
    }

    public void broadcastTeamCreated(ScorePlayerTeam playerTeam)
    {
        super.broadcastTeamCreated(playerTeam);
        this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3EPacketTeams(playerTeam, 0));
        this.markSaveDataDirty();
    }

    public void sendTeamUpdate(ScorePlayerTeam playerTeam)
    {
        super.sendTeamUpdate(playerTeam);
        this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3EPacketTeams(playerTeam, 2));
        this.markSaveDataDirty();
    }

    public void applyScorePlayerTeam(ScorePlayerTeam playerTeam)
    {
        super.applyScorePlayerTeam(playerTeam);
        this.scoreboardMCServer.getConfigurationManager().sendPacketToAllPlayers(new S3EPacketTeams(playerTeam, 1));
        this.markSaveDataDirty();
    }

    public void applyScoreboardSaveData(ScoreboardSaveData scoreboardSaveData)
    {
        this.scoreboardSaveData = scoreboardSaveData;
    }

    protected void markSaveDataDirty()
    {
        if (this.scoreboardSaveData != null)
        {
            this.scoreboardSaveData.markDirty();
        }
    }

    public List<Packet> computeListFromScoreObjective(ScoreObjective scoreObjective)
    {
        List<Packet> list = Lists.<Packet>newArrayList();
        list.add(new S3BPacketScoreboardObjective(scoreObjective, 0));

        for (int i = 0; i < 19; ++i)
        {
            if (this.getObjectiveInDisplaySlot(i) == scoreObjective)
            {
                list.add(new S3DPacketDisplayScoreboard(i, scoreObjective));
            }
        }

        for (Score score : this.getSortedScores(scoreObjective))
        {
            list.add(new S3CPacketUpdateScore(score));
        }

        return list;
    }

    public void applyScoreObjective(ScoreObjective scoreObjective)
    {
        List<Packet> list = this.computeListFromScoreObjective(scoreObjective);

        for (EntityPlayerMP entityplayermp : this.scoreboardMCServer.getConfigurationManager().getPlayerList())
        {
            for (Packet packet : list)
            {
                entityplayermp.playerNetServerHandler.sendPacket(packet);
            }
        }

        this.entrySet.add(scoreObjective);
    }

    public List<Packet> computeListFromScoreObjective2(ScoreObjective scoreObjective)
    {
        List<Packet> list = Lists.<Packet>newArrayList();
        list.add(new S3BPacketScoreboardObjective(scoreObjective, 1));

        for (int i = 0; i < 19; ++i)
        {
            if (this.getObjectiveInDisplaySlot(i) == scoreObjective)
            {
                list.add(new S3DPacketDisplayScoreboard(i, scoreObjective));
            }
        }

        return list;
    }

    public void sendDisplaySlotRemovalPackets(ScoreObjective scoreObjective)
    {
        List<Packet> list = this.computeListFromScoreObjective2(scoreObjective);

        for (EntityPlayerMP entityplayermp : this.scoreboardMCServer.getConfigurationManager().getPlayerList())
        {
            for (Packet packet : list)
            {
                entityplayermp.playerNetServerHandler.sendPacket(packet);
            }
        }

        this.entrySet.remove(scoreObjective);
    }

    public int computeIntFromScoreObjective(ScoreObjective scoreObjective)
    {
        int i = 0;

        for (int j = 0; j < 19; ++j)
        {
            if (this.getObjectiveInDisplaySlot(j) == scoreObjective)
            {
                ++i;
            }
        }

        return i;
    }
}
