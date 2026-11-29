package baritone.api.utils;
import baritone.api.movement.CalculationContext;
import baritone.api.movement.IPathingBehavior;
import baritone.api.pathing.goals.GoalAxis;
import baritone.api.pathing.goals.GoalGetToBlock;
import baritone.api.pathing.goals.GoalNear;
import baritone.api.pathing.goals.GoalStrictDirectHelper;
import baritone.api.process.IBaritoneProcess;
import baritone.api.process.ICustomGoalProcess;
import baritone.api.process.IGetToBlockProcess;
import intent.zeroday.util.BlockPosApiHelper;
import intent.zeroday.util.BlockUtilHelper;

import baritone.api.event.IGameEventNotifier;
import java.util.Iterator;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.GoalBlock;
import baritone.pathing.BaritoneHelperCore;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.player.AutoArmor;
import intent.zeroday.module.impl.player.Baritone;
import intent.zeroday.module.impl.player.BestSword;
import baritone.api.utils.WaypointTag;
import intent.zeroday.util.BlockPosApi;
import baritone.api.event.BaritoneChatEvent;
import baritone.api.utils.IBaritone;
import baritone.api.utils.IPlayerContext;
import baritone.api.pathing.goals.IGoal;
import baritone.api.pathing.goals.GoalYLevelHelper;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.event.IGameEventListener;
import baritone.api.pathing.goals.GoalXZ;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.BlockPos;
import baritone.api.BaritoneSetting;
import baritone.pathing.SettingsUtil;
import baritone.pathing.MineProcess;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ChunkProviderClient;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.util.ReportedException;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.chunk.Chunk;

public final class BaritoneChatControl implements BaritoneHelperCore, IGameEventListener {
   private static String nameText = "baritone - Output settings into chat\nsettings - Same as baritone\ngoal - Create a goal (one number is '<Y>', two is '<X> <Z>', three is '<X> <Y> <Z>, 'clear' to clear)\npath - Go towards goal\nrepack - (debug) Repacks chunk cache\nrescan - (debug) Same as repack\naxis - Paths towards the closest axis or diagonal axis, at y=120\ncancel - Cancels current path\nforcecancel - sudo cancel (only use if very glitched, try toggling 'pause' first)\ngc - Calls System.gc();\ninvert - Runs away from the goal instead of towards it\nfollow - Follows a player 'follow username'\nreloadall - (debug) Reloads chunk cache\nsaveall - (debug) Saves chunk cache\nfind - (debug) outputs how many blocks of a certain type are within the cache\nmine - Paths to and mines specified blocks 'mine x_ore y_ore ...'\nthisway - Creates a goal X blocks where you're facing\nlist - Lists waypoints under a category\nget - Same as list\nshow - Same as list\nsave - Saves a waypoint (works but don't try to make sense of it)\ndelete - Deletes a waypoint\ngoto - Paths towards specified block or waypoint\nspawn - Paths towards world spawn or your most recent bed right-click\nsethome - Sets \"home\"\nhome - Paths towards \"home\" \ncosts - (debug) all movement costs from current location\nGo to https://github.com/cabaletta/baritone/blob/master/USAGE.md for more information";
   public transient IBaritone baritone;
   private static String nameText2;
   public transient IPlayerContext playerContext;

   private void updateList(List list) {
      
      

      for (ItemStack stack : (java.lang.Iterable<net.minecraft.item.ItemStack>) (java.lang.Iterable<?>) (list)) {
         if (stack.stackSize > 0) {
            this.updateString2(stack.stackSize + "x " + stack.getDisplayName() + "@" + stack.getItemDamage());
         }
      }
   }

   private IGoal resolveGoal(String[] textArr) {
      
      

      try {
         BetterBlockPos pos2 = this.playerContext.playerFeet();
         IGoal goal;
         switch (textArr.length) {
            case 0:
               goal = new GoalBlock(pos2);
               break;
            case 1:
               goal = new GoalYLevelHelper(this.resolveIndex(textArr[0], pos2.blockY));
               break;
            case 2:
               goal = new GoalXZ(this.resolveIndex(textArr[0], pos2.blockX), this.resolveIndex(textArr[1], pos2.blockZ));
               break;
            case 3:
               goal = new GoalBlock(
                  new BlockPos(
                     this.resolveIndex(textArr[0], pos2.blockX),
                     this.resolveIndex(textArr[1], pos2.blockY),
                     this.resolveIndex(textArr[2], pos2.blockZ)
                  )
               );
               break;
            default:
               this.updateString2("unable to understand lol");
               return null;
         }

         return goal;
      } catch (NumberFormatException numberFormatException) {
         this.updateString2("unable to parse integer " + numberFormatException);
         return null;
      }
   }

   @Override
   public void onBaritoneChat(BaritoneChatEvent baritoneChatEvent) {
      
      String nameText = baritoneChatEvent.getNameText();
      if (BaritoneBaritoneSettingsUtil.getBaritoneSettings().prefixControl.value && nameText.startsWith("#")) {
         if (!this.canAcceptString(nameText.substring("#".length()))) {
            this.updateString2("Invalid command");
         }

         baritoneChatEvent.resetState();
      } else if (BaritoneBaritoneSettingsUtil.getBaritoneSettings().chatControl.value || BaritoneBaritoneSettingsUtil.getBaritoneSettings().removePrefix.value) {
         if (this.canAcceptString(nameText)) {
            ZeroDayClient.computeObjectFromClass(Baritone.class).updateState2();
            baritoneChatEvent.resetState();
         }
      }
   }

   @SuppressWarnings({"unchecked", "rawtypes"})
   public boolean canAcceptString(String rawCmd) {
        String cmd = rawCmd.toLowerCase(Locale.US).trim();
        IPathingBehavior pathingBehavior = this.baritone.getPathingBehavior2();
        ICustomGoalProcess customGoalProcess = this.baritone.getCustomGoalProcess2();
        List<BaritoneSetting<Boolean, String>> boolSettings = BaritoneBaritoneSettingsUtil.getBaritoneSettings().getAllValuesByType(Boolean.class);
        for (BaritoneSetting<Boolean, String> setting : boolSettings) {
            if (!cmd.equalsIgnoreCase(setting.getName())) continue;
            setting.value = !setting.value;
            this.updateString2("Toggled " + setting.getName() + " to " + setting.value);
            SettingsUtil.writeBaritoneSettings(BaritoneBaritoneSettingsUtil.getBaritoneSettings());
            return true;
        }
        if (cmd.equals("baritone") || cmd.equals("modifiedsettings") || cmd.startsWith("settings m") || cmd.equals("modified")) {
            this.updateString2("All settings that have been modified from their default values:");
            for (Object modSetting : SettingsUtil.resolveList(BaritoneBaritoneSettingsUtil.getBaritoneSettings())) {
                this.updateString2(modSetting.toString());
            }
            return true;
        }
        if (cmd.startsWith("settings")) {
            String pageArg = cmd.substring("settings".length());
            try {
                int page = Integer.parseInt(pageArg.trim());
                int startIdx = page * 10;
                int endIdx = Math.min(BaritoneBaritoneSettingsUtil.getBaritoneSettings().allSettings.size(), (page + 1) * 10);
                this.updateString2("Settings " + startIdx + " to " + (endIdx - 1) + ":");
                for (int idx = startIdx; idx < endIdx; ++idx) {
                    this.updateString2(BaritoneBaritoneSettingsUtil.getBaritoneSettings().allSettings.get(idx).toString());
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                this.updateString2("All settings:");
                for (Object s : BaritoneBaritoneSettingsUtil.getBaritoneSettings().allSettings) {
                    this.updateString2(s.toString());
                }
                this.updateString2("To get one page of ten settings at a time, do settings <num>");
            }
            return true;
        }
        if (cmd.equals("") || cmd.equals("help") || cmd.equals("?")) {
            String[] helpLines = "baritone - Output settings into chat\nsettings - Same as baritone\ngoal - Create a goal (one number is '<Y>', two is '<X> <Z>', three is '<X> <Y> <Z>, 'clear' to clear)\npath - Go towards goal\nrepack - (debug) Repacks chunk cache\nrescan - (debug) Same as repack\naxis - Paths towards the closest axis or diagonal axis, at y=120\ncancel - Cancels current path\nforcecancel - sudo cancel (only use if very glitched, try toggling 'pause' first)\ngc - Calls System.gc();\ninvert - Runs away from the goal instead of towards it\nfollow - Follows a player 'follow username'\nreloadall - (debug) Reloads chunk cache\nsaveall - (debug) Saves chunk cache\nfind - (debug) outputs how many blocks of a certain type are within the cache\nmine - Paths to and mines specified blocks 'mine x_ore y_ore ...'\nthisway - Creates a goal X blocks where you're facing\nlist - Lists waypoints under a category\nget - Same as list\nshow - Same as list\nsave - Saves a waypoint (works but don't try to make sense of it)\ndelete - Deletes a waypoint\ngoto - Paths towards specified block or waypoint\nspawn - Paths towards world spawn or your most recent bed right-click\nsethome - Sets \"home\"\nhome - Paths towards \"home\" \ncosts - (debug) all movement costs from current location\nGo to https://github.com/cabaletta/baritone/blob/master/USAGE.md for more information".split("\n");
            for (String line : helpLines) {
                this.updateString2(line);
            }
            return true;
        }
        if (cmd.contains(" ")) {
            String settingKey = cmd.substring(0, cmd.indexOf(32));
            String settingVal = cmd.substring(cmd.indexOf(32) + 1);
            BaritoneSetting<?, ?> targetSetting = BaritoneBaritoneSettingsUtil.getBaritoneSettings().byLowerName.get(settingKey);
            if (targetSetting != null) {
                if (settingVal.equals("reset")) {
                    this.updateString2("Resetting setting " + settingKey + " to default value.");
                    targetSetting.reset();
                } else {
                    try {
                        SettingsUtil.handleBaritoneSettings(BaritoneBaritoneSettingsUtil.getBaritoneSettings(), settingKey, settingVal);
                    } catch (Exception ex) {
                        this.updateString2("Unable to parse setting");
                        return true;
                    }
                }
                SettingsUtil.writeBaritoneSettings(BaritoneBaritoneSettingsUtil.getBaritoneSettings());
                this.updateString2(targetSetting.toString());
                return true;
            }
        }
        if (BaritoneBaritoneSettingsUtil.getBaritoneSettings().byLowerName.containsKey(cmd)) {
            Object existingSetting = BaritoneBaritoneSettingsUtil.getBaritoneSettings().byLowerName.get(cmd);
            this.updateString2(existingSetting.toString());
            return true;
        }
        if (cmd.startsWith("goal")) {
            String goalRest = cmd.substring(4).trim();
            IGoal goal;
            if (goalRest.equals("clear") || goalRest.equals("none")) {
                goal = null;
            } else {
                String[] parts = goalRest.split(" ");
                if (parts[0].equals("")) {
                    parts = new String[0];
                }
                goal = this.resolveGoal(parts);
                if (goal == null) {
                    return true;
                }
            }
            customGoalProcess.updateGoal(goal);
            this.updateString2("Goal: " + goal);
            return true;
        }
        if (cmd.equals("crash")) {
            StringBuilder sb = new StringBuilder();
            CrashReport report = new CrashReport("Manually triggered debug crash", new Throwable());
            BaritoneChatControl.c_.addGraphicsAndWorldToCrashReport(report);
            new ReportedException(report).printStackTrace();
            report.getSectionsInStringBuilder(sb);
            System.out.println(sb);
            this.updateString2(sb.toString());
            this.updateString2("ok");
            return true;
        }
        if (cmd.equals("path")) {
            if (pathingBehavior.getGuiClientBlockPos() == null) {
                this.updateString2("No goal.");
            } else if (pathingBehavior.getGuiClientBlockPos().canAcceptBlockPos(this.playerContext.playerFeet())) {
                this.updateString2("Already in goal");
            } else if (pathingBehavior.isActive4()) {
                this.updateString2("Currently executing a path. Please cancel it first.");
            } else {
                customGoalProcess.updateGoal2(pathingBehavior.getGuiClientBlockPos());
            }
            return true;
        }
        if (cmd.equals("proc")) {
            Optional<?> activeOpt = this.baritone.getSelectionManager().getOptional();
            if (!activeOpt.isPresent()) {
                this.updateString2("No process is in control");
                return true;
            }
            IBaritoneProcess proc = (IBaritoneProcess) activeOpt.get();
            this.updateString2("Class: " + proc.getClass());
            this.updateString2("Priority: " + proc.getDistance());
            this.updateString2("Temporary: " + proc.isActive());
            this.updateString2("Display name: " + proc.getString2());
            this.updateString2("Command: " + this.baritone.getSelectionManager().getOptional2());
            return true;
        }
        if (cmd.equals("version")) {
            String ver = BaritoneChatControl.class.getPackage().getImplementationVersion();
            if (ver == null) {
                this.updateString2("No version detected. Either dev environment or broken install.");
            } else {
                this.updateString2("You are using Baritone v" + ver);
            }
            return true;
        }
        if (cmd.equals("repack") || cmd.equals("rescan")) {
            ChunkProviderClient chunkProvider = (ChunkProviderClient) this.playerContext.world().getChunkProvider();
            int playerChunkX = this.playerContext.playerFeet().getX() >> 4;
            int playerChunkZ = this.playerContext.playerFeet().getZ() >> 4;
            int queued = 0;
            for (int cx = playerChunkX - 40; cx <= playerChunkX + 40; ++cx) {
                for (int cz = playerChunkZ - 40; cz <= playerChunkZ + 40; ++cz) {
                    Chunk chunk = chunkProvider.chunkMapping.getValueByKey(ChunkCoordIntPair.chunkXZ2Int(cx, cz));
                    if (chunk != null) {
                        ++queued;
                        this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getCacheBaritoneComponent022().updateChunk(chunk);
                    }
                }
            }
            this.updateString2("Queued " + queued + " chunks for repacking");
            return true;
        }
        if (cmd.startsWith("build")) {
            String schematicName;
            BlockPos buildOrigin;
            try {
                String[] parts = cmd.substring("build".length()).trim().split(" ");
                schematicName = parts[0] + ".schematic";
                BetterBlockPos feet = this.playerContext.playerFeet();
                buildOrigin = new BlockPos(
                    this.resolveIndex(parts[1], feet.blockX),
                    this.resolveIndex(parts[2], feet.blockY),
                    this.resolveIndex(parts[3], feet.blockZ)
                );
            } catch (Exception ex) {
                schematicName = cmd.substring(5).trim() + ".schematic";
                buildOrigin = this.playerContext.playerFeet();
            }
            this.updateString2("Loading '" + schematicName + "' to build from origin " + buildOrigin);
            boolean loaded = this.baritone.getBuilderProcess2().canAcceptString2(schematicName, buildOrigin);
            this.updateString2(loaded ? "Loaded" : "Unable to load");
            return true;
        }
        if (cmd.equals("come")) {
            customGoalProcess.updateGoal2(new GoalBlock(new BlockPos(BaritoneHelperCore.c_.getRenderViewEntity())));
            this.updateString2("Coming");
            return true;
        }
        if (cmd.equals("axis") || cmd.equals("highway")) {
            customGoalProcess.updateGoal2(new GoalAxis());
            return true;
        }
        if (cmd.equals("cancel") || cmd.equals("stop")) {
            pathingBehavior.isActive();
            this.updateString2("Process Ended");
            return true;
        }
        if (cmd.equals("forcecancel")) {
            pathingBehavior.isActive();
            pathingBehavior.updateState2();
            this.updateString2("Process Force-Closed");
            return true;
        }
        if (cmd.equals("gc")) {
            System.gc();
            this.updateString2("Called System.gc();");
            return true;
        }
        if (cmd.equals("invert")) {
            IGoal currentGoal = pathingBehavior.getGuiClientBlockPos();
            BlockPos origin;
            if (currentGoal instanceof GoalXZ) {
                origin = new BlockPos(((GoalXZ) currentGoal).getGoalX(), 0, ((GoalXZ) currentGoal).getGoalZ());
            } else if (currentGoal instanceof GoalBlock) {
                origin = ((GoalBlock) currentGoal).getBlockPos();
            } else {
                this.updateString2("Goal must be GoalXZ or GoalBlock to invert");
                this.updateString2("Inverting goal of player feet");
                origin = this.playerContext.playerFeet();
            }
            customGoalProcess.updateGoal2(new BaritoneChatControl$1(this, 1.0, origin));
            return true;
        }
        if (cmd.startsWith("cleararea")) {
            String rest = cmd.substring("cleararea ".length());
            BlockPos corner1;
            BlockPos corner2;
            if (rest.isEmpty()) {
                IGoal currentGoal = this.baritone.getPathingBehavior2().getGuiClientBlockPos();
                if (!(currentGoal instanceof GoalBlock)) {
                    this.updateString2("Need to specify goal of opposite corner");
                    return true;
                }
                corner1 = ((GoalBlock) currentGoal).getBlockPos();
                corner2 = this.playerContext.playerFeet();
            } else {
                try {
                    String[] parts = rest.split(" ");
                    corner1 = this.playerContext.playerFeet();
                    corner2 = new BlockPos(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
                } catch (ArrayIndexOutOfBoundsException | NullPointerException | NumberFormatException ex) {
                    this.updateString2("unable to parse");
                    return true;
                }
            }
            this.baritone.getBuilderProcess2().handleBlockPos(corner1, corner2);
            return true;
        }
        if (cmd.equals("resume")) {
            this.baritone.getBuilderProcess2().resetState3();
            this.updateString2("resumed");
            return true;
        }
        if (cmd.equals("pause")) {
            this.baritone.getBuilderProcess2().resetState2();
            this.updateString2("paused");
            return true;
        }
        if (cmd.equals("reset")) {
            for (BaritoneSetting<?, ?> s : BaritoneBaritoneSettingsUtil.getBaritoneSettings().allSettings) {
                s.reset();
            }
            SettingsUtil.writeBaritoneSettings(BaritoneBaritoneSettingsUtil.getBaritoneSettings());
            this.updateString2("Baritone settings reset");
            return true;
        }
        if (cmd.equals("tunnel")) {
            customGoalProcess.updateGoal2(new GoalStrictDirectHelper(this.playerContext.playerFeet(), this.playerContext.player().getHorizontalFacing()));
            this.updateString2("tunneling");
            return true;
        }
        if (cmd.equals("render")) {
            BetterBlockPos pos = this.playerContext.playerFeet();
            Minecraft.getMinecraft().renderGlobal.markBlockRangeForRenderUpdate(pos.blockX - 500, pos.blockY - 500, pos.blockZ - 500, pos.blockX + 500, pos.blockY + 500, pos.blockZ + 500);
            this.updateString2("okay");
            return true;
        }
        if (cmd.startsWith("fish")) {
            String rest = cmd.substring("fish".length()).trim();
            String[] parts;
            if (!rest.isEmpty() && (parts = rest.split(" ")).length == 6) {
                this.baritone.getFishProcess2().handleBlockPos(
                    new BlockPos(Integer.valueOf(parts[0]), Integer.valueOf(parts[1]), Integer.valueOf(parts[2])),
                    new BlockPos(Integer.valueOf(parts[3]), Integer.valueOf(parts[4]), Integer.valueOf(parts[5]))
                );
                this.updateString2("fishing");
                return true;
            }
            this.baritone.getFishProcess2().handleBlockPos(null, null);
            this.updateString2("fishing");
            return true;
        }
        if (cmd.startsWith("farm")) {
            String rest = cmd.substring("farm".length()).trim();
            String[] parts;
            if (!rest.isEmpty() && (parts = rest.split(" ")).length == 6) {
                this.baritone.getFarmProcess2().handleBlockPos(
                    new BlockPos(Integer.valueOf(parts[0]), Integer.valueOf(parts[1]), Integer.valueOf(parts[2])),
                    new BlockPos(Integer.valueOf(parts[3]), Integer.valueOf(parts[4]), Integer.valueOf(parts[5]))
                );
                this.updateString2("farming");
                return true;
            }
            this.baritone.getFarmProcess2().handleBlockPos(null, null);
            this.updateString2("farming");
            return true;
        }
        if (cmd.equals("chests")) {
            for (Map.Entry<?, ?> mapEntry : this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getContainersBaritoneHelper2().getMap().entrySet()) {
                this.updateString2("" + mapEntry.getKey());
                this.updateList(((ITrackedInventory) mapEntry.getValue()).getList());
            }
            return true;
        }
        if (cmd.startsWith("followentities")) {
            this.baritone.getFollowProcess().setPredicate(Entity.class::isInstance);
            this.updateString2("Following any entities");
            return true;
        }
        if (cmd.startsWith("followentity")) {
            String query = cmd.substring(12).trim();
            Optional<Entity> found = Optional.empty();
            for (Entity ent : this.playerContext.world().loadedEntityList) {
                String lowerName = ent.getName().trim().toLowerCase();
                if ((!lowerName.contains(query) && !query.contains(lowerName)) || ent instanceof EntityItem || ent instanceof EntityPlayer) continue;
                found = Optional.of(ent);
            }
            if (!found.isPresent()) {
                this.updateString2("Entity not found");
                return true;
            }
            Predicate<Entity> animalPred = EntityAnimal.class::isInstance;
            Predicate<Entity> itemPred = EntityItem.class::isInstance;
            Predicate<Entity> validItemPred = BaritoneChatControl::canAcceptEntity;
            Predicate<Entity> xpPred = EntityXPOrb.class::isInstance;
            this.baritone.getFollowProcess().setPredicate(animalPred.or(itemPred.and(validItemPred)).or(xpPred));
            this.updateString2("Following entity " + found.get());
            return true;
        }
        if (cmd.startsWith("autoplay")) {
            this.baritone.getFollowProcess().setPredicate(BaritoneChatControl::canAcceptEntity2);
            this.updateString2("Autoplaying");
            return true;
        }
        if (cmd.startsWith("followplayers")) {
            this.baritone.getFollowProcess().setPredicate(BaritoneChatControl::canAcceptEntity3);
            this.updateString2("Following any players");
            return true;
        }
        if (cmd.startsWith("follow")) {
            String query = cmd.substring(6).trim();
            Optional<EntityPlayer> found = Optional.empty();
            if (query.length() == 0) {
                found = (Optional) this.playerContext.getOptional2();
            } else {
                for (Entity ent : this.playerContext.world().playerEntities) {
                    if (!(ent instanceof EntityPlayer)) continue;
                    EntityPlayer candidate = (EntityPlayer) ent;
                    String lowerName = candidate.getName().trim().toLowerCase();
                    if (lowerName.equals(this.playerContext.player().getName().trim().toLowerCase())) continue;
                    if (!lowerName.contains(query) && !query.contains(lowerName)) continue;
                    found = Optional.of(candidate);
                }
            }
            if (!found.isPresent()) {
                this.updateString2("Not found");
                return true;
            }
            Entity target = found.get();
            this.baritone.getFollowProcess().setPredicate(target::equals);
            this.updateString2("Following " + found.get().getName());
            return true;
        }
        if (cmd.startsWith("explorefilter")) {
            String rest = cmd.substring("explorefilter".length()).trim();
            String[] parts = rest.split(" ");
            Path filterPath = Minecraft.getMinecraft().mcDataDir.toPath().resolve(parts[0]);
            boolean invert = parts.length > 1;
            try {
                this.baritone.getExploreProcess().handlePath(filterPath, invert);
                this.updateString2("Loaded filter. Inverted: " + invert);
                if (invert) {
                    this.updateString2("Chunks on this list will be treated as possibly unexplored, all others will be treated as certainly explored");
                } else {
                    this.updateString2("Chunks on this list will be treated as certainly explored, all others will be treated as possibly unexplored");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                this.updateString2("Unable to load " + filterPath);
            }
            return true;
        }
        if (cmd.equals("reloadall")) {
            this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getCacheBaritoneComponent022().syncStorage2();
            this.updateString2("ok");
            return true;
        }
        if (cmd.equals("saveall")) {
            this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getCacheBaritoneComponent022().syncStorage();
            this.updateString2("ok");
            return true;
        }
        if (cmd.startsWith("explore")) {
            String rest = cmd.substring("explore".length()).trim();
            int startX;
            int startZ;
            try {
                startX = Integer.parseInt(rest.split(" ")[0]);
                startZ = Integer.parseInt(rest.split(" ")[1]);
            } catch (Exception ex) {
                startX = this.playerContext.playerFeet().blockX;
                startZ = this.playerContext.playerFeet().blockZ;
            }
            this.baritone.getExploreProcess().handleIndex2(startX, startZ);
            this.updateString2("Exploring from " + startX + "," + startZ);
            return true;
        }
        if (cmd.equals("blacklist")) {
            IGetToBlockProcess getToBlock = this.baritone.getGetToBlockProcess();
            if (!getToBlock.isActive2()) {
                this.updateString2("GetToBlockProcess is not currently active");
                return true;
            }
            if (getToBlock.isActive4()) {
                this.updateString2("Blacklisted closest instances");
            } else {
                this.updateString2("No known locations, unable to blacklist");
            }
            return true;
        }
        if (cmd.startsWith("find")) {
            String blockName = cmd.substring(4).trim();
            BetterBlockPos feet = this.playerContext.playerFeet();
            List<BlockPos> found = this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getCacheBaritoneComponent022().resolveArrayList(blockName, 1, feet.getX(), feet.getZ(), 4);
            this.updateString2("Have " + found.size() + " locations");
            for (BlockPos pos : found) {
                Block actual = this.playerContext.world().getBlockState(pos).getBlock();
                if (!BlockUtilHelper.resolveString(actual).equalsIgnoreCase(blockName)) {
                    this.updateString("Was looking for " + blockName + " but actually found " + actual + " " + BlockUtilHelper.resolveString(actual));
                }
            }
            return true;
        }
        if (cmd.startsWith("mine")) {
            String[] parts = cmd.substring(4).trim().split(" ");
            try {
                int quantity = Integer.parseInt(parts[1]);
                Block block = BlockUtilHelper.resolveBlock2(parts[0]);
                this.baritone.getMineProcess().handleIndex2(quantity, new Block[]{block});
                this.updateString2("Will mine " + quantity + " " + parts[0]);
                return true;
            } catch (ArrayIndexOutOfBoundsException | NullPointerException | NumberFormatException ex) {
                for (String name : parts) {
                    if (BlockUtilHelper.resolveBlock(name) == null) {
                        this.updateString2(name + " isn't a valid block name");
                        return true;
                    }
                }
                this.baritone.getMineProcess().handleIndex(0, parts);
                this.updateString2("Started mining blocks of type " + Arrays.toString(parts));
                return true;
            }
        }
        if (cmd.equals("click")) {
            this.baritone.updateState3();
            this.updateString2("aight dude");
            return true;
        }
        if (cmd.startsWith("thisway") || cmd.startsWith("forward")) {
            try {
                IGoal goal = GoalXZ.resolveGoalXZ(this.playerContext.getVec3(), this.playerContext.player().rotationYaw, Double.parseDouble(cmd.substring(7).trim()));
                customGoalProcess.updateGoal(goal);
                this.updateString2("Goal: " + goal);
            } catch (NumberFormatException ex) {
                this.updateString2("Error unable to parse '" + cmd.substring(7).trim() + "' to a double.");
            }
            return true;
        }
        if (cmd.startsWith("list") || cmd.startsWith("get ") || cmd.startsWith("show")) {
            String tagArg = cmd.substring(4).trim();
            if (tagArg.endsWith("s")) {
                tagArg = tagArg.substring(0, tagArg.length() - 1);
            }
            WaypointTag tag = WaypointTag.resolveWaypointTag(tagArg);
            if (tag == null) {
                this.updateString2("Not a valid tag. Tags are: " + Arrays.asList(WaypointTag.values()).toString().toLowerCase());
                return true;
            }
            Set<BlockPosApi> wpSet = this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getWaypointsWouldHelper().resolveSet(tag);
            List<BlockPosApi> sorted = new ArrayList<BlockPosApi>(wpSet);
            sorted.sort(Comparator.comparingLong(BlockPosApi::getLastTimeMs));
            this.updateString2("Waypoints under tag " + tag + ":");
            for (BlockPosApi wp : sorted) {
                this.updateString2(wp.toString());
            }
            return true;
        }
        if (cmd.startsWith("save")) {
            String wpName = cmd.substring(4).trim();
            BlockPos wpPos = this.playerContext.playerFeet();
            if (wpName.contains(" ")) {
                this.updateString2("Name contains a space, assuming it's in the format 'save waypointName X Y Z'");
                String[] parts = wpName.split(" ");
                if (parts.length != 4) {
                    this.updateString2("Unable to parse, expected four things");
                    return true;
                }
                try {
                    wpPos = new BlockPos(Integer.parseInt(parts[1]), Integer.parseInt(parts[2]), Integer.parseInt(parts[3]));
                } catch (NumberFormatException ex) {
                    this.updateString2("Unable to parse coordinate integers");
                    return true;
                }
                wpName = parts[0];
            }
            this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getWaypointsWouldHelper().updateBlockPosApi(new BlockPosApiHelper(wpName, WaypointTag.USER, wpPos));
            this.updateString2("Saved user defined position " + wpPos + " under name '" + wpName + "'. Say 'goto " + wpName + "' to set goal, say 'list user' to list custom waypoints.");
            return true;
        }
        if (cmd.startsWith("delete")) {
            String wpName = cmd.substring(6).trim();
            BlockPosApi targetWp = ((Set<BlockPosApi>) this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getWaypointsWouldHelper().getSet())
                .stream()
                .filter(wp -> BaritoneChatControl.canAcceptString2(wpName, wp))
                .findFirst()
                .orElse(null);
            if (targetWp == null) {
                this.updateString2("No user defined position under the name '" + wpName + "' found.");
                return true;
            }
            this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getWaypointsWouldHelper().updateBlockPosApi2(targetWp);
            this.updateString2("Deleted user defined position under name '" + wpName + "'.");
            return true;
        }
        if (cmd.startsWith("near")) {
            String arg = cmd.substring(4).trim();
            if (arg.endsWith("s") && WaypointTag.resolveWaypointTag(arg.substring(0, arg.length() - 1)) != null) {
                arg = arg.substring(0, arg.length() - 1);
            }
            Block nearBlock = BlockUtilHelper.resolveBlock(arg);
            if (nearBlock != null) {
                CalculationContext ctx = new CalculationContext(this.baritone, true);
                List<BlockPos> matches = MineProcess.resolveList2(ctx, Collections.singletonList(nearBlock), 64, Collections.<BlockPos>emptyList(), Collections.<BlockPos>emptyList());
                customGoalProcess.updateGoal2(new GoalNear(matches.get(0), 2));
                return true;
            }
        }
        if (cmd.startsWith("goto")) {
            String gotoArg = cmd.substring(4).trim();
            if (gotoArg.endsWith("s") && WaypointTag.resolveWaypointTag(gotoArg.substring(0, gotoArg.length() - 1)) != null) {
                gotoArg = gotoArg.substring(0, gotoArg.length() - 1);
            }
            WaypointTag tag = WaypointTag.resolveWaypointTag(gotoArg);
            BlockPosApi targetWp;
            if (tag != null) {
                targetWp = this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getWaypointsWouldHelper().resolveBlockPosApi(tag);
                if (targetWp == null) {
                    this.updateString2("None saved for tag " + tag);
                    return true;
                }
            } else {
                String lookup = gotoArg;
                Block targetBlock = BlockUtilHelper.resolveBlock(lookup);
                if (targetBlock != null) {
                    this.baritone.getGetToBlockProcess().updateBlockArray(new Block[]{targetBlock});
                    return true;
                }
                targetWp = ((Set<BlockPosApi>) this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getWaypointsWouldHelper().getSet())
                    .stream()
                    .filter(wp -> BaritoneChatControl.canAcceptString3(lookup, wp))
                    .max(Comparator.comparingLong(BlockPosApi::getLastTimeMs))
                    .orElse(null);
                if (targetWp == null) {
                    IGoal coordGoal = this.resolveGoal(gotoArg.split(" "));
                    if (coordGoal != null) {
                        this.updateString2("Going to " + coordGoal);
                        customGoalProcess.updateGoal2(coordGoal);
                    }
                    return true;
                }
            }
            IGoal wpGoal = targetWp.getWaypointTag() == WaypointTag.BED
                ? new GoalGetToBlock(targetWp.getBlockPos())
                : new GoalBlock(targetWp.getBlockPos());
            customGoalProcess.updateGoal2(wpGoal);
            return true;
        }
        if (cmd.equals("spawn") || cmd.equals("bed")) {
            BlockPosApi bedWp = this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getWaypointsWouldHelper().resolveBlockPosApi(WaypointTag.BED);
            if (bedWp == null) {
                BlockPos bedLoc = this.playerContext.player().getBedLocation();
                GoalXZ spawnGoal = new GoalXZ(bedLoc.getX(), bedLoc.getZ());
                this.updateString2("spawn not saved, defaulting to world spawn. set goal to " + spawnGoal);
                customGoalProcess.updateGoal2(spawnGoal);
            } else {
                GoalGetToBlock bedGoal = new GoalGetToBlock(bedWp.getBlockPos());
                customGoalProcess.updateGoal2(bedGoal);
                this.updateString2("Set goal to most recent bed " + bedGoal);
            }
            return true;
        }
        if (cmd.equals("sethome")) {
            this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getWaypointsWouldHelper().updateBlockPosApi(new BlockPosApiHelper("", WaypointTag.HOME, this.playerContext.playerFeet()));
            this.updateString2("Saved. Say home to set goal.");
            return true;
        }
        if (cmd.equals("home")) {
            BlockPosApi homeWp = this.baritone.getBaritoneWorldProvider2().getCachedWorldData().getWaypointsWouldHelper().resolveBlockPosApi(WaypointTag.HOME);
            if (homeWp == null) {
                this.updateString2("home not saved");
            } else {
                GoalBlock homeGoal = new GoalBlock(homeWp.getBlockPos());
                customGoalProcess.updateGoal2(homeGoal);
                this.updateString2("Going to saved home " + homeGoal);
            }
            return true;
        }
        return false;
    }

   private int resolveIndex(String str, int value) {
      return str.equals("~") ? value : (str.startsWith("~") ? Integer.parseInt(str.substring(1)) + value : Integer.parseInt(str));
   }

   private static final boolean canAcceptEntity(Entity entity2) {
      return EntityItem.checkEntity(entity2);
   }

   private static final boolean canAcceptString2(String str, BlockPosApi blockPosApi) {
      return blockPosApi.getWaypointTag() == WaypointTag.USER && blockPosApi.getNameText().equalsIgnoreCase(str);
   }

   private static final boolean canAcceptEntity2(Entity entity3) {
      
      
      
      
      if (entity3 instanceof EntityPlayer && !entity3.isInvisible()) {
         return true;
      }

      if (entity3 instanceof EntityItem) {
         ItemStack stack2 = ((EntityItem)entity3).getEntityItem();
         Item item2 = stack2.getItem();
         if (item2 == Items.golden_apple) {
            return true;
         }

         if (item2 == Items.ender_pearl) {
            return true;
         }

         if (item2 instanceof ItemArmor) {
            if (!ZeroDayClient.computeObjectFromClass(AutoArmor.class).canAcceptItemStack(stack2)
               && !ZeroDayClient.computeObjectFromClass(AutoArmor.class).canAcceptItemStack2(stack2)) {
               return false;
            }

            return true;
         }

         if (item2 instanceof ItemSword && c_.thePlayer.getCurrentEquippedItem() != null && c_.thePlayer.getCurrentEquippedItem().getItem() instanceof ItemSword) {
            float amountF = BestSword.resolveAngle(stack2) + ((ItemSword)item2).getDamageVsEntity();
            float amountF2 = BestSword.resolveAngle(c_.thePlayer.getCurrentEquippedItem())
               + ((ItemSword)c_.thePlayer.getCurrentEquippedItem().getItem()).getDamageVsEntity();
            if (amountF > amountF2) {
               return true;
            }

            return false;
         }
      }

      return false;
   }

   public BaritoneChatControl(IBaritone baritone) {
      this.baritone = baritone;
      this.playerContext = baritone.getBaritoneApiUtil();
      baritone.getGameEventHandler().updateGameEventNotifier(this);
   }

   private static final boolean canAcceptString3(String str, BlockPosApi blockPosApi2) {
      return blockPosApi2.getNameText().equalsIgnoreCase(str);
   }

   private static final boolean canAcceptEntity3(Entity entity4) {
      
      return entity4 instanceof EntityPlayer && !entity4.isInvisible();
   }
}
