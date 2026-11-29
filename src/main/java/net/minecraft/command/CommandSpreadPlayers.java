package net.minecraft.command;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class CommandSpreadPlayers extends CommandBase
{
    public String getCommandName()
    {
        return "spreadplayers";
    }

    public int getRequiredPermissionLevel()
    {
        return 2;
    }

    public String getCommandUsage(ICommandSender sender)
    {
        return "commands.spreadplayers.usage";
    }

    public void processCommand(ICommandSender sender, String[] args) throws CommandException
    {
        if (args.length < 6)
        {
            throw new WrongUsageException("commands.spreadplayers.usage", new Object[0]);
        }
        else
        {
            int i = 0;
            BlockPos blockpos = sender.getPosition();
            double d0 = parseDouble((double)blockpos.getX(), args[i++], true);
            double d1 = parseDouble((double)blockpos.getZ(), args[i++], true);
            double d2 = parseDouble(args[i++], 0.0D);
            double d3 = parseDouble(args[i++], d2 + 1.0D);
            boolean flag = parseBoolean(args[i++]);
            List<Entity> list = Lists.<Entity>newArrayList();

            while (i < args.length)
            {
                String s = args[i++];

                if (PlayerSelector.hasArguments(s))
                {
                    List<Entity> list1 = PlayerSelector.<Entity>matchEntities(sender, s, Entity.class);

                    if (list1.size() == 0)
                    {
                        throw new EntityNotFoundException();
                    }

                    list.addAll(list1);
                }
                else
                {
                    EntityPlayer entityplayer = MinecraftServer.getServer().getConfigurationManager().getPlayerByUsername(s);

                    if (entityplayer == null)
                    {
                        throw new PlayerNotFoundException();
                    }

                    list.add(entityplayer);
                }
            }

            sender.setCommandStat(CommandResultStats.Type.AFFECTED_ENTITIES, list.size());

            if (list.isEmpty())
            {
                throw new EntityNotFoundException();
            }
            else
            {
                sender.addChatMessage(new ChatComponentTranslation("commands.spreadplayers.spreading." + (flag ? "teams" : "players"), new Object[] {Integer.valueOf(list.size()), Double.valueOf(d3), Double.valueOf(d0), Double.valueOf(d1), Double.valueOf(d2)}));
                this.processICommandSender(sender, list, new CommandSpreadPlayers.Position(d0, d1), d2, d3, ((Entity)list.get(0)).worldObj, flag);
            }
        }
    }

    private void processICommandSender(ICommandSender commandSender, List<Entity> list, CommandSpreadPlayers.Position position, double amountD, double amountD2, World worldIn, boolean enabled) throws CommandException
    {
        Random random = new Random();
        double d0 = position.doubleValue - amountD2;
        double d1 = position.doubleValue2 - amountD2;
        double d2 = position.doubleValue + amountD2;
        double d3 = position.doubleValue2 + amountD2;
        CommandSpreadPlayers.Position[] acommandspreadplayers$position = this.computeCommandSpreadPlayersPositionArrayFromRandom(random, enabled ? this.computeIntFromList(list) : list.size(), d0, d1, d2, d3);
        int i = this.computeIntFromCommandSpreadPlayersPosition(position, amountD, worldIn, random, d0, d1, d2, d3, acommandspreadplayers$position, enabled);
        double d4 = this.computeDoubleFromList(list, worldIn, acommandspreadplayers$position, enabled);
        notifyOperators(commandSender, this, "commands.spreadplayers.success." + (enabled ? "teams" : "players"), new Object[] {Integer.valueOf(acommandspreadplayers$position.length), Double.valueOf(position.doubleValue), Double.valueOf(position.doubleValue2)});

        if (acommandspreadplayers$position.length > 1)
        {
            commandSender.addChatMessage(new ChatComponentTranslation("commands.spreadplayers.info." + (enabled ? "teams" : "players"), new Object[] {String.format("%.2f", new Object[]{Double.valueOf(d4)}), Integer.valueOf(i)}));
        }
    }

    private int computeIntFromList(List<Entity> list)
    {
        Set<Team> set = Sets.<Team>newHashSet();

        for (Entity entity : list)
        {
            if (entity instanceof EntityPlayer)
            {
                set.add(((EntityPlayer)entity).getTeam());
            }
            else
            {
                set.add((Team)null);
            }
        }

        return set.size();
    }

    private int computeIntFromCommandSpreadPlayersPosition(CommandSpreadPlayers.Position position, double amountD, World worldIn, Random random, double amountD2, double amountD3, double amountD4, double amountD5, CommandSpreadPlayers.Position[] positionArray, boolean enabled) throws CommandException
    {
        boolean flag = true;
        double d0 = 3.4028234663852886E38D;
        int i;

        for (i = 0; i < 10000 && flag; ++i)
        {
            flag = false;
            d0 = 3.4028234663852886E38D;

            for (int j = 0; j < positionArray.length; ++j)
            {
                CommandSpreadPlayers.Position commandspreadplayers$position = positionArray[j];
                int k = 0;
                CommandSpreadPlayers.Position commandspreadplayers$position1 = new CommandSpreadPlayers.Position();

                for (int l = 0; l < positionArray.length; ++l)
                {
                    if (j != l)
                    {
                        CommandSpreadPlayers.Position commandspreadplayers$position2 = positionArray[l];
                        double d1 = commandspreadplayers$position.computeDoubleFromCommandSpreadPlayersPosition(commandspreadplayers$position2);
                        d0 = Math.min(d1, d0);

                        if (d1 < amountD)
                        {
                            ++k;
                            commandspreadplayers$position1.doubleValue += commandspreadplayers$position2.doubleValue - commandspreadplayers$position.doubleValue;
                            commandspreadplayers$position1.doubleValue2 += commandspreadplayers$position2.doubleValue2 - commandspreadplayers$position.doubleValue2;
                        }
                    }
                }

                if (k > 0)
                {
                    commandspreadplayers$position1.doubleValue /= (double)k;
                    commandspreadplayers$position1.doubleValue2 /= (double)k;
                    double d2 = (double)commandspreadplayers$position1.fetchFloat();

                    if (d2 > 0.0D)
                    {
                        commandspreadplayers$position1.handleAction();
                        commandspreadplayers$position.applyCommandSpreadPlayersPosition(commandspreadplayers$position1);
                    }
                    else
                    {
                        commandspreadplayers$position.processRandom(random, amountD2, amountD3, amountD4, amountD5);
                    }

                    flag = true;
                }

                if (commandspreadplayers$position.checkDouble(amountD2, amountD3, amountD4, amountD5))
                {
                    flag = true;
                }
            }

            if (!flag)
            {
                for (CommandSpreadPlayers.Position commandspreadplayers$position3 : positionArray)
                {
                    if (!commandspreadplayers$position3.checkWorld(worldIn))
                    {
                        commandspreadplayers$position3.processRandom(random, amountD2, amountD3, amountD4, amountD5);
                        flag = true;
                    }
                }
            }
        }

        if (i >= 10000)
        {
            throw new CommandException("commands.spreadplayers.failure." + (enabled ? "teams" : "players"), new Object[] {Integer.valueOf(positionArray.length), Double.valueOf(position.doubleValue), Double.valueOf(position.doubleValue2), String.format("%.2f", new Object[]{Double.valueOf(d0)})});
        }
        else
        {
            return i;
        }
    }

    private double computeDoubleFromList(List<Entity> list, World worldIn, CommandSpreadPlayers.Position[] positionArray, boolean enabled)
    {
        double d0 = 0.0D;
        int i = 0;
        Map<Team, CommandSpreadPlayers.Position> map = Maps.<Team, CommandSpreadPlayers.Position>newHashMap();

        for (int j = 0; j < list.size(); ++j)
        {
            Entity entity = (Entity)list.get(j);
            CommandSpreadPlayers.Position commandspreadplayers$position;

            if (enabled)
            {
                Team team = entity instanceof EntityPlayer ? ((EntityPlayer)entity).getTeam() : null;

                if (!map.containsKey(team))
                {
                    map.put(team, positionArray[i++]);
                }

                commandspreadplayers$position = (CommandSpreadPlayers.Position)map.get(team);
            }
            else
            {
                commandspreadplayers$position = positionArray[i++];
            }

            entity.setPositionAndUpdate((double)((float)MathHelper.floor_double(commandspreadplayers$position.doubleValue) + 0.5F), (double)commandspreadplayers$position.computeIntFromWorld(worldIn), (double)MathHelper.floor_double(commandspreadplayers$position.doubleValue2) + 0.5D);
            double d2 = Double.MAX_VALUE;

            for (int k = 0; k < positionArray.length; ++k)
            {
                if (commandspreadplayers$position != positionArray[k])
                {
                    double d1 = commandspreadplayers$position.computeDoubleFromCommandSpreadPlayersPosition(positionArray[k]);
                    d2 = Math.min(d1, d2);
                }
            }

            d0 += d2;
        }

        d0 = d0 / (double)list.size();
        return d0;
    }

    private CommandSpreadPlayers.Position[] computeCommandSpreadPlayersPositionArrayFromRandom(Random random, int value, double amountD, double amountD2, double amountD3, double amountD4)
    {
        CommandSpreadPlayers.Position[] acommandspreadplayers$position = new CommandSpreadPlayers.Position[value];

        for (int i = 0; i < acommandspreadplayers$position.length; ++i)
        {
            CommandSpreadPlayers.Position commandspreadplayers$position = new CommandSpreadPlayers.Position();
            commandspreadplayers$position.processRandom(random, amountD, amountD2, amountD3, amountD4);
            acommandspreadplayers$position[i] = commandspreadplayers$position;
        }

        return acommandspreadplayers$position;
    }

    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, BlockPos pos)
    {
        return args.length >= 1 && args.length <= 2 ? computeListFromStringArray2(args, 0, pos) : null;
    }

    static class Position
    {
        double doubleValue;
        double doubleValue2;

        Position()
        {
        }

        Position(double doubleValue, double doubleValue2)
        {
            this.doubleValue = doubleValue;
            this.doubleValue2 = doubleValue2;
        }

        double computeDoubleFromCommandSpreadPlayersPosition(CommandSpreadPlayers.Position position)
        {
            double d0 = this.doubleValue - position.doubleValue;
            double d1 = this.doubleValue2 - position.doubleValue2;
            return Math.sqrt(d0 * d0 + d1 * d1);
        }

        void handleAction()
        {
            double d0 = (double)this.fetchFloat();
            this.doubleValue /= d0;
            this.doubleValue2 /= d0;
        }

        float fetchFloat()
        {
            return MathHelper.sqrt_double(this.doubleValue * this.doubleValue + this.doubleValue2 * this.doubleValue2);
        }

        public void applyCommandSpreadPlayersPosition(CommandSpreadPlayers.Position position)
        {
            this.doubleValue -= position.doubleValue;
            this.doubleValue2 -= position.doubleValue2;
        }

        public boolean checkDouble(double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4)
        {
            boolean flag = false;

            if (this.doubleValue < doubleValue)
            {
                this.doubleValue = doubleValue;
                flag = true;
            }
            else if (this.doubleValue > doubleValue3)
            {
                this.doubleValue = doubleValue3;
                flag = true;
            }

            if (this.doubleValue2 < doubleValue2)
            {
                this.doubleValue2 = doubleValue2;
                flag = true;
            }
            else if (this.doubleValue2 > doubleValue4)
            {
                this.doubleValue2 = doubleValue4;
                flag = true;
            }

            return flag;
        }

        public int computeIntFromWorld(World worldIn)
        {
            BlockPos blockpos = new BlockPos(this.doubleValue, 256.0D, this.doubleValue2);

            while (blockpos.getY() > 0)
            {
                blockpos = blockpos.down();

                if (worldIn.getBlockState(blockpos).getBlock().getMaterial() != Material.air)
                {
                    return blockpos.getY() + 1;
                }
            }

            return 257;
        }

        public boolean checkWorld(World worldIn)
        {
            BlockPos blockpos = new BlockPos(this.doubleValue, 256.0D, this.doubleValue2);

            while (blockpos.getY() > 0)
            {
                blockpos = blockpos.down();
                Material material = worldIn.getBlockState(blockpos).getBlock().getMaterial();

                if (material != Material.air)
                {
                    return !material.isLiquid() && material != Material.fire;
                }
            }

            return false;
        }

        public void processRandom(Random random, double amountD, double amountD2, double amountD3, double amountD4)
        {
            this.doubleValue = MathHelper.getRandomDoubleInRange(random, amountD, amountD3);
            this.doubleValue2 = MathHelper.getRandomDoubleInRange(random, amountD2, amountD4);
        }
    }
}
