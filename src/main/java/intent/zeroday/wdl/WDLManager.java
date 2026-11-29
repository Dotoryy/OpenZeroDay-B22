package intent.zeroday.wdl;

import com.google.common.collect.HashMultimap;
import intent.zeroday.ui.screen.GuiWdlOverwriteChanges;
import intent.zeroday.ui.screen.GuiWdlSaveProgress;
import intent.zeroday.ui.screen.GuiWdlMultiworld;
import intent.zeroday.ui.screen.GuiLinkedWorlds;
import intent.zeroday.wdl.handler.WdlMessageType;
import intent.zeroday.wdl.handler.WdlEntityTypeAnd;
import intent.zeroday.wdl.handler.WDLManagerGuiWdl;
import intent.zeroday.wdl.handler.WDLManagerGuiHelper;
import intent.zeroday.wdl.handler.WDLManagerGuiUtil;
import intent.zeroday.wdl.handler.WDLManagerGuiLinked;
import intent.zeroday.wdl.handler.WdlMultiworldSelectHelper;
import intent.zeroday.wdl.handler.WDLManagerWorldThread;
import intent.zeroday.wdl.handler.WDLManagerRunnableTask;
import intent.zeroday.wdl.handler.AnvilChunkLoaderExt;
import intent.zeroday.wdl.handler.WdlPermissionsUtil;
import intent.zeroday.wdl.handler.WdlNoneType;
import intent.zeroday.wdl.handler.GuiWdlBackupUtil;
import net.minecraft.world.MinecraftException;
import intent.zeroday.wdl.handler.WDLManagerWorldDownloader;
import intent.zeroday.wdl.handler.WDLManagerClazzUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Map.Entry;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.ChunkProviderClient;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.resources.I18n;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.storage.MapData;
import net.minecraft.world.storage.SaveHandler;
import net.minecraft.world.storage.ThreadedFileIOBase;
import intent.zeroday.wdl.WDLModInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class WDLManager {
   public static Properties properties;
   public static boolean hasEmpty;
   public static String nameText;
   public static IChunkLoader iChunkLoader;
   public static String worldDownloaderERROR;
   public static WorldClient worldClient;
   private static int count;
   public static HashMap<ChunkCoordIntPair, Map<BlockPos, TileEntity>> lookupMap;
   public static boolean activeState;
   
   public static NetworkManager networkManager;
   public static boolean activeState2;
   public static BlockPos blockPos;
   public static Properties properties2;
   public static String nameText2;
   public static boolean hasClientBrand;
   public static String nameText3;
   public static Container container;
   public static HashMultimap<ChunkCoordIntPair, Entity> hashMultimap;
   
   public static boolean activeState3;
   public static String worldDownloaderERROR2;
   public static boolean hasProperties2;
   public static Entity entity;
   public static Properties properties3;
   public static SaveHandler saveHandler;
   public static boolean activeState4;
   public static Minecraft minecraft;
   public static HashMap<Integer, MapData> lookupMap2;
   private static Logger logger;
   public static Properties properties4;
   
   public static EntityPlayerSP entityPlayerSP;

   static {
      nameText2 = "1.8.9";
      nameText = "1.8.9a-beta2";
      nameText3 = "Pokechu22/WorldDownloader";
      networkManager = null;
      lookupMap = new HashMap<>();
      hashMultimap = HashMultimap.create();
      lookupMap2 = new HashMap<>();
      activeState3 = false;
      hasEmpty = false;
      hasProperties2 = false;
      hasClientBrand = false;
      activeState2 = false;
      activeState = false;
      activeState4 = false;
      worldDownloaderERROR = "WorldDownloaderERROR";
      worldDownloaderERROR2 = "WorldDownloaderERROR";
      logger = LogManager.getLogger();
      minecraft = Minecraft.getMinecraft();
      properties3 = new Properties();
      properties3.setProperty("ServerName", "");
      properties3.setProperty("WorldName", "");
      properties3.setProperty("LinkedWorlds", "");
      properties3.setProperty("Backup", "ZIP");
      properties3.setProperty("AllowCheats", "true");
      properties3.setProperty("GameType", "keep");
      properties3.setProperty("Time", "keep");
      properties3.setProperty("Weather", "keep");
      properties3.setProperty("MapFeatures", "false");
      properties3.setProperty("RandomSeed", "");
      properties3.setProperty("MapGenerator", "void");
      properties3.setProperty("GeneratorName", "flat");
      properties3.setProperty("GeneratorVersion", "0");
      properties3.setProperty("GeneratorOptions", ";0");
      properties3.setProperty("Spawn", "player");
      properties3.setProperty("SpawnX", "8");
      properties3.setProperty("SpawnY", "127");
      properties3.setProperty("SpawnZ", "8");
      properties3.setProperty("PlayerPos", "keep");
      properties3.setProperty("PlayerX", "8");
      properties3.setProperty("PlayerY", "127");
      properties3.setProperty("PlayerZ", "8");
      properties3.setProperty("PlayerHealth", "20");
      properties3.setProperty("PlayerFood", "20");
      properties3.setProperty("Messages.enableAll", "true");
      properties3.setProperty("Entity.TrackDistanceMode", "server");
      properties3.setProperty("Entity.FireworksRocketEntity.Enabled", "false");
      properties3.setProperty("Entity.EnderDragon.Enabled", "false");
      properties3.setProperty("Entity.WitherBoss.Enabled", "false");
      properties3.setProperty("Entity.PrimedTnt.Enabled", "false");
      properties3.setProperty("Entity.null.Enabled", "false");
      properties3.setProperty("EntityGroup.Other.Enabled", "true");
      properties3.setProperty("EntityGroup.Hostile.Enabled", "true");
      properties3.setProperty("EntityGroup.Passive.Enabled", "true");
      properties3.setProperty("LastSaved", "-1");
      properties3.setProperty("TutorialShown", "false");
      properties3.setProperty("UpdateMinecraftVersion", "client");
      properties3.setProperty("UpdateAllowBetas", "true");
      properties4 = new Properties(properties3);
      FileReader fileReader = null;
      try {
         fileReader = new FileReader(new File(minecraft.mcDataDir, "WorldDownloader.txt"));
         properties4.load(fileReader);
      } catch (Exception ex) {
         logger.debug("Failed to load global properties", ex);
      } finally {
         if (fileReader != null) {
            try {
               fileReader.close();
            } catch (Exception ex2) {
               logger.warn("Failed to close global properties reader", ex2);
            }
         }
      }
      properties2 = new Properties(properties4);
      properties = new Properties(properties2);
   }

   public static final void handleBlockPos(BlockPos pos, TileEntity tileEntity) {
      int value = pos.getX() / 16;
      int value2 = pos.getZ() / 16;
      ChunkCoordIntPair chunkCoordIntPair = new ChunkCoordIntPair(value, value2);
      if (!lookupMap.containsKey(chunkCoordIntPair)) {
         lookupMap.put(chunkCoordIntPair, new HashMap<>());
      }

      lookupMap.get(chunkCoordIntPair).put(pos, tileEntity);
   }

   public static final void updateState() {
      
      
      WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.INFO, "wdl.messages.generalInfo.saveStarted");
      activeState = true;
      WDLManagerWorldThread wdlManagerWorldThread = new WDLManagerWorldThread("WDL Save Thread");
      wdlManagerWorldThread.start();
   }

   public static final void handleContainer(Container container2, IInventory iInventory, int value) {
      
      
      int count = container2.inventorySlots.size();
      int sizeInventory = iInventory.getSizeInventory();
      int value2 = value;

      for (int idx = 0; value2 < count && idx < sizeInventory; value2++) {
         ItemStack stack = container2.getSlot(value2).getStack();
         iInventory.setInventorySlotContents(idx, stack);
         idx++;
      }
   }

   public static final void updateNBTTagCompound(NBTTagCompound nbtTagCompound) {
      
      
      
      String property = properties.getProperty("PlayerHealth");
      if (!property.equals("keep")) {
         short shortData = Short.parseShort(property);
         nbtTagCompound.setShort("Health", shortData);
      }

      String property2 = properties.getProperty("PlayerFood");
      if (!property2.equals("keep")) {
         int value = Integer.parseInt(property2);
         nbtTagCompound.setInteger("foodLevel", value);
         nbtTagCompound.setInteger("foodTickTimer", 0);
         if (value == 20) {
            nbtTagCompound.setFloat("foodSaturationLevel", 5.0F);
         } else {
            nbtTagCompound.setFloat("foodSaturationLevel", 0.0F);
         }

         nbtTagCompound.setFloat("foodExhaustionLevel", 0.0F);
      }

      String property3 = properties.getProperty("PlayerPos");
      if (property3.equals("xyz")) {
         int value2 = Integer.parseInt(properties.getProperty("PlayerX"));
         int value3 = Integer.parseInt(properties.getProperty("PlayerY"));
         int value4 = Integer.parseInt(properties.getProperty("PlayerZ"));
         NBTTagList nbtTagList = new NBTTagList();
         nbtTagList.appendTag(new NBTTagDouble(value2 + (0.5)));
         nbtTagList.appendTag(new NBTTagDouble(value3 + (0.621)));
         nbtTagList.appendTag(new NBTTagDouble(value4 + (0.5)));
         nbtTagCompound.setTag("Pos", nbtTagList);
         NBTTagList nbtTagList2 = new NBTTagList();
         nbtTagList2.appendTag(new NBTTagDouble(0.0));
         nbtTagList2.appendTag(new NBTTagDouble((-1.0E-4)));
         nbtTagList2.appendTag(new NBTTagDouble(0.0));
         nbtTagCompound.setTag("Motion", nbtTagList2);
         NBTTagList nbtTagList3 = new NBTTagList();
         nbtTagList3.appendTag(new NBTTagFloat(0.0F));
         nbtTagList3.appendTag(new NBTTagFloat(0.0F));
         nbtTagCompound.setTag("Rotation", nbtTagList3);
      }

      if (entityPlayerSP.capabilities.allowFlying) {
         nbtTagCompound.getCompoundTag("abilities").setBoolean("flying", true);
      }
   }

   public static final void writeGuiWdlSaveProgress(GuiWdlSaveProgress guiWdlSaveProgress) {
      
      
      
      
      if (WdlPermissionsUtil.isActive9()) {
         File file = new File(saveHandler.getWorldDirectory(), "data");
         file.mkdirs();
         guiWdlSaveProgress.handleString(I18n.format("wdl.saveProgress.map.title"), lookupMap2.size());
         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.SAVING, "wdl.messages.saving.savingMapItemData");
         int value = 0;

         for (Entry mapEntry : lookupMap2.entrySet()) {
            guiWdlSaveProgress.handleString2(I18n.format("wdl.saveProgress.map.saving", mapEntry.getKey()), ++value);
            File file2 = new File(file, "map_" + mapEntry.getKey() + ".dat");
            NBTTagCompound nbtTagCompound2 = new NBTTagCompound();
            NBTTagCompound nbtTagCompound3 = new NBTTagCompound();
            ((MapData)mapEntry.getValue()).writeToNBT(nbtTagCompound3);
            nbtTagCompound2.setTag("data", nbtTagCompound3);

            try {
               CompressedStreamTools.writeCompressed(nbtTagCompound2, new FileOutputStream(file2));
            } catch (IOException ioException) {
               throw new RuntimeException("WDL: Exception while writing map data for map " + mapEntry.getKey() + "!", ioException);
            }
         }

         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.SAVING, "wdl.messages.saving.mapItemDataSaved");
      }
   }

   


   

   public static final void updateGuiWdlSaveProgress(GuiWdlSaveProgress guiWdlSaveProgress2) throws IllegalArgumentException, IllegalAccessException {
      
      
      
      
      
      if (WdlPermissionsUtil.isActive2()) {
         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.SAVING, "wdl.messages.saving.savingChunks");
         ChunkProviderClient chunkProviderClient = (ChunkProviderClient)worldClient.getChunkProvider();
         List list = (List)WDLManagerWorldDownloader.transformObject(chunkProviderClient, List.class);
         guiWdlSaveProgress2.handleString(I18n.format("wdl.saveProgress.chunk.title"), list.size());

         for (int idx = 0; idx < list.size(); idx++) {
            Chunk chunk2 = (Chunk)list.get(idx);
            if (chunk2 != null && WdlPermissionsUtil.canAcceptChunk4(chunk2)) {
               guiWdlSaveProgress2.handleString2(I18n.format("wdl.saveProgress.chunk.saving", chunk2.xPosition, chunk2.zPosition), idx);
               updateChunk(chunk2);
            }
         }

         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.SAVING, "wdl.messages.saving.chunksSaved");
      }
   }

   public static final boolean isActive() {
      
      
      
      
      
      
      
      worldDownloaderERROR = "";
      worldClient = minecraft.theWorld;
      entityPlayerSP = minecraft.thePlayer;
      container = entityPlayerSP.openContainer;
      activeState2 = false;
      NetworkManager networkManager2 = entityPlayerSP.sendQueue.getNetworkManager();
      if (networkManager != networkManager2) {
         syncStorage2();
         WdlEntityTypeAnd.updateState();
      }

      WdlPermissionsUtil.updateState();
      if (networkManager != networkManager2) {
         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.ON_WORLD_LOAD, "wdl.messages.onWorldLoad.differentServer");
         networkManager = networkManager2;
         if (isActive2()) {
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.ON_WORLD_LOAD, "wdl.messages.onWorldLoad.spigot", entityPlayerSP.getClientBrand());
         } else {
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.ON_WORLD_LOAD, "wdl.messages.onWorldLoad.vanilla", entityPlayerSP.getClientBrand());
         }

         hasClientBrand = false;
         return true;
      } else {
         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.ON_WORLD_LOAD, "wdl.messages.onWorldLoad.sameServer");
         if (isActive2()) {
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.ON_WORLD_LOAD, "wdl.messages.onWorldLoad.spigot", entityPlayerSP.getClientBrand());
         } else {
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.ON_WORLD_LOAD, "wdl.messages.onWorldLoad.vanilla", entityPlayerSP.getClientBrand());
         }

         if (hasClientBrand) {
            syncStorage();
         }

         return false;
      }
   }

   public static final String getString() {
      
      
      Map map = Minecraft.getSessionInfo();
      return map.containsKey("X-Minecraft-Version") ? (String)map.get("X-Minecraft-Version") : "1.8.9";
   }

   public static final void updateState2() {
      
      
      writeString(worldDownloaderERROR, properties);
   }

   public static final String transformString(String str) {
      
      return str.isEmpty() ? worldDownloaderERROR2 : worldDownloaderERROR2 + " - " + str;
   }

   public static final void updateState3() {
      
      
      
      if (activeState3) {
         activeState3 = false;
         hasClientBrand = false;
         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.INFO, "wdl.messages.generalInfo.downloadStopped");
         updateState();
      }
   }

   

   public static final void updateState4() {
      
      
      
      minecraft.getSaveLoader().flushCache();
      saveHandler.flush();
      worldClient = null;
      activeState4 = false;
      if (activeState3) {
         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.INFO, "wdl.messages.generalInfo.saveComplete.startingAgain");
         isActive();
      } else {
         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.INFO, "wdl.messages.generalInfo.saveComplete.done");
      }
   }

   public static final void updateNBTTagCompound2(NBTTagCompound nbtTagCompound4) {
      
      
      String property = properties2.getProperty("ServerName");
      String property2 = properties.getProperty("WorldName");
      if (property2.isEmpty()) {
         nbtTagCompound4.setString("LevelName", property);
      } else {
         nbtTagCompound4.setString("LevelName", property + " - " + property2);
      }

      if (properties.getProperty("AllowCheats").equals("true")) {
         nbtTagCompound4.setBoolean("allowCommands", true);
      } else {
         nbtTagCompound4.setBoolean("allowCommands", false);
      }

      String property3 = properties.getProperty("GameType");
      if (property3.equals("keep")) {
         if (entityPlayerSP.capabilities.isCreativeMode) {
            nbtTagCompound4.setInteger("GameType", 1);
         } else {
            nbtTagCompound4.setInteger("GameType", 0);
         }
      } else if (property3.equals("survival")) {
         nbtTagCompound4.setInteger("GameType", 0);
      } else if (property3.equals("creative")) {
         nbtTagCompound4.setInteger("GameType", 1);
      } else if (property3.equals("hardcore")) {
         nbtTagCompound4.setInteger("GameType", 0);
         nbtTagCompound4.setBoolean("hardcore", true);
      }

      String property4 = properties.getProperty("Time");
      if (!property4.equals("keep")) {
         long timestampMs = Integer.parseInt(property4);
         nbtTagCompound4.setLong("Time", timestampMs);
      }

      String property5 = properties.getProperty("RandomSeed");
      long timestampMs2 = 0L;
      if (!property5.isEmpty()) {
         try {
            timestampMs2 = Long.parseLong(property5);
         } catch (NumberFormatException numberFormatException) {
            timestampMs2 = property5.hashCode();
         }
      }

      nbtTagCompound4.setLong("RandomSeed", timestampMs2);
      boolean enabled = Boolean.parseBoolean(properties.getProperty("MapFeatures"));
      nbtTagCompound4.setBoolean("MapFeatures", enabled);
      String property6 = properties.getProperty("GeneratorName");
      nbtTagCompound4.setString("generatorName", property6);
      String property7 = properties.getProperty("GeneratorOptions");
      nbtTagCompound4.setString("generatorOptions", property7);
      int value = Integer.parseInt(properties.getProperty("GeneratorVersion"));
      nbtTagCompound4.setInteger("generatorVersion", value);
      String property8 = properties.getProperty("Weather");
      if (property8.equals("sunny")) {
         nbtTagCompound4.setBoolean("raining", false);
         nbtTagCompound4.setInteger("rainTime", 0);
         nbtTagCompound4.setBoolean("thundering", false);
         nbtTagCompound4.setInteger("thunderTime", 0);
      } else if (property8.equals("rain")) {
         nbtTagCompound4.setBoolean("raining", true);
         nbtTagCompound4.setInteger("rainTime", 24000);
         nbtTagCompound4.setBoolean("thundering", false);
         nbtTagCompound4.setInteger("thunderTime", 0);
      } else if (property8.equals("thunderstorm")) {
         nbtTagCompound4.setBoolean("raining", true);
         nbtTagCompound4.setInteger("rainTime", 24000);
         nbtTagCompound4.setBoolean("thundering", true);
         nbtTagCompound4.setInteger("thunderTime", 24000);
      }

      String property9 = properties.getProperty("Spawn");
      if (property9.equals("player")) {
         int floored = MathHelper.floor_double(entityPlayerSP.posX);
         int floored2 = MathHelper.floor_double(entityPlayerSP.posY);
         int floored3 = MathHelper.floor_double(entityPlayerSP.posZ);
         nbtTagCompound4.setInteger("SpawnX", floored);
         nbtTagCompound4.setInteger("SpawnY", floored2);
         nbtTagCompound4.setInteger("SpawnZ", floored3);
         nbtTagCompound4.setBoolean("initialized", true);
      } else if (property9.equals("xyz")) {
         int value2 = Integer.parseInt(properties.getProperty("SpawnX"));
         int value3 = Integer.parseInt(properties.getProperty("SpawnY"));
         int value4 = Integer.parseInt(properties.getProperty("SpawnZ"));
         nbtTagCompound4.setInteger("SpawnX", value2);
         nbtTagCompound4.setInteger("SpawnY", value3);
         nbtTagCompound4.setInteger("SpawnZ", value4);
         nbtTagCompound4.setBoolean("initialized", true);
      }
   }

   public static final void writeString(String str, Properties properties5) {
      
      
      
      
      File file3 = new File(minecraft.mcDataDir, "saves");
      if (str.length() > 0) {
         String transformString2 = transformString(str);
         File file4 = new File(file3, transformString2);
         file4.mkdirs();

         try {
            properties5.store(new FileWriter(new File(file4, "WorldDownloader.txt")), I18n.format("wdl.props.world.title"));
         } catch (Exception ex3) {
         }
      } else if (!hasEmpty) {
         properties2.putAll(properties5);
      }

      File file5 = new File(file3, worldDownloaderERROR2);
      file5.mkdirs();

      try {
         properties2.store(new FileWriter(new File(file5, "WorldDownloader.txt")), I18n.format("wdl.props.base.title"));
      } catch (Exception ex4) {
      }

      syncStorage3();
   }

   public static final String getString2() {
      
      

      try {
         if (minecraft.getCurrentServerData() != null) {
            String serverName = minecraft.getCurrentServerData().serverName;
            if (serverName.equals(I18n.format("selectServer.defaultName"))) {
               serverName = minecraft.getCurrentServerData().serverIP;
            }

            return serverName;
         }
      } catch (Exception ex5) {
         logger.warn("Exception while getting server name: ", ex5);
      }

      return "Unidentified Server";
   }

   public static final void syncStorage() {
      
      
      
      
      
      
      
      
      
      
      
      
      
      worldClient = minecraft.theWorld;
      if (WdlPermissionsUtil.isActive2()) {
         if (hasEmpty && worldDownloaderERROR.isEmpty()) {
            minecraft.displayGuiScreen(
               new GuiLinkedWorlds(I18n.format("wdl.gui.multiworldSelect.title.startDownload"), new WDLManagerGuiLinked())
            );
         } else if (!hasProperties2) {
            minecraft.displayGuiScreen(new GuiWdlMultiworld(new WdlMultiworldSelectHelper()));
         } else {
            properties = resolveProperties(worldDownloaderERROR);
            saveHandler = (SaveHandler)minecraft.getSaveLoader().getSaveLoader(transformString(worldDownloaderERROR), true);
            FileInputStream fileInputStream = null;

            try {
               label136: {
                  long timestampMs = Long.parseLong(properties.getProperty("LastSaved", "-1"));
                  fileInputStream = new FileInputStream(new File(saveHandler.getWorldDirectory(), "level.dat"));
                  long timestampMs2 = CompressedStreamTools.readCompressed(fileInputStream).getCompoundTag("Data").getLong("LastPlayed");

                  try {
                     if (activeState2 || timestampMs2 <= timestampMs) {
                        break label136;
                     }
                  } catch (Exception ex6) {
                     throw ex6;
                  }

                  minecraft.displayGuiScreen(new GuiWdlOverwriteChanges(timestampMs, timestampMs2));
                  return;
               }
            } catch (Exception ex7) {
               logger.warn(
                  "Error while checking if the map has been played andneeds to be backed up (this is normal if this world has not been saved before): ", ex7
               );
            } finally {
               if (fileInputStream != null) {
                  try {
                     fileInputStream.close();
                  } catch (Exception ex8) {
                     ex8.printStackTrace();
                  }
               }
            }

            minecraft.displayGuiScreen(null);
            minecraft.setIngameFocus();
            iChunkLoader = AnvilChunkLoaderExt.resolveAnvilChunkLoaderExt(saveHandler, worldClient.provider);
            lookupMap = new HashMap<>();
            hashMultimap = HashMultimap.create();
            lookupMap2 = new HashMap<>();
            if (properties2.getProperty("ServerName").isEmpty()) {
               properties2.setProperty("ServerName", getString2());
            }

            hasClientBrand = true;
            activeState3 = true;
            WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.INFO, "wdl.messages.generalInfo.downloadStarted");
         }
      }
   }

   public static final void handleInventory(IInventory iInventory2, IInventory iInventory3) {
      for (int idx = 0; idx < iInventory2.getFieldCount(); idx++) {
         iInventory3.setField(idx, iInventory2.getField(idx));
      }
   }

   public static final NBTTagCompound resolveNBTTagCompound(GuiWdlSaveProgress guiWdlSaveProgress3) {
      
      
      
      
      
      
      
      if (!WdlPermissionsUtil.isActive2()) {
         return new NBTTagCompound();
      }

      guiWdlSaveProgress3.handleString(I18n.format("wdl.saveProgress.playerData.title"), 3 + WDLManagerClazzUtil.resolveList(WDLManagerGuiUtil.class).size());
      WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.SAVING, "wdl.messages.saving.savingPlayer");
      guiWdlSaveProgress3.handleString2(I18n.format("wdl.saveProgress.playerData.creatingNBT"), 1);
      NBTTagCompound nbtTagCompound5 = new NBTTagCompound();
      entityPlayerSP.writeToNBT(nbtTagCompound5);
      guiWdlSaveProgress3.handleString2(I18n.format("wdl.saveProgress.playerData.editingNBT"), 2);
      updateNBTTagCompound(nbtTagCompound5);
      int value = 3;

      for (WDLModInfo wdlModInfo : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(WDLManagerGuiUtil.class))) {
         guiWdlSaveProgress3.handleString2(I18n.format("wdl.saveProgress.playerData.extension", wdlModInfo.getString2()), value);
         ((WDLManagerGuiUtil)wdlModInfo.guiWdlApi).handleEntityPlayerSP(entityPlayerSP, saveHandler, nbtTagCompound5);
         value++;
      }

      guiWdlSaveProgress3.handleString2(I18n.format("wdl.saveProgress.playerData.writingNBT"), value);
      FileOutputStream fileOutputStream = null;

      try {
         File file6 = new File(saveHandler.getWorldDirectory(), "playerdata");
         File file7 = new File(file6, entityPlayerSP.getUniqueID().toString() + ".dat.tmp");
         File file8 = new File(file6, entityPlayerSP.getUniqueID().toString() + ".dat");
         fileOutputStream = new FileOutputStream(file7);

         try {
            CompressedStreamTools.writeCompressed(nbtTagCompound5, fileOutputStream);
            if (file8.exists()) {
               file8.delete();
            }
         } catch (Exception ex9) {
            throw ex9;
         }

         file7.renameTo(file8);
      } catch (Exception ex10) {
         throw new RuntimeException("Couldn't save the player!", ex10);
      } finally {
         if (fileOutputStream != null) {
            try {
               fileOutputStream.close();
            } catch (IOException ioException2) {
               throw new RuntimeException(ioException2);
            }
         }
      }

      WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.SAVING, "wdl.messages.saving.playerSaved");
      return nbtTagCompound5;
   }

   public static final String getString3() {
      
      
      
      String str = getString();
      String version = Minecraft.getMinecraft().getVersion();
      String clientModName = ClientBrandRetriever.getClientModName();
      return String.format("Minecraft %s (%s/%s)", str, version, clientModName);
   }

   public static final void handleThrowable(Throwable throwable, String str) {
      
      
      
      
      
      CrashReport crashReport;
      if (throwable instanceof ReportedException) {
         CrashReport crashReport2 = ((ReportedException)throwable).getCrashReport();
         crashReport = CrashReport.makeCrashReport(crashReport2.getCrashCause(), str + " (" + crashReport2.getCauseStackTraceOrString() + ")");

         try {
            List list2 = (List)WDLManagerWorldDownloader.transformObject(crashReport2, List.class);
            List list3 = (List)WDLManagerWorldDownloader.transformObject(crashReport, List.class);
            list3.addAll(list2);
         } catch (Exception ex11) {
            crashReport.makeCategory("An exception occured while trying to copy the origional categories.").addCrashSectionThrowable(":(", ex11);
         }
      } else {
         crashReport = CrashReport.makeCrashReport(throwable, str);
      }

      minecraft.crashed(crashReport);
   }

   public static final String getString4() {
      
      
      return getString2().replaceAll("\\W+", "_");
   }

   public static final void syncStorage2() {
      
      
      worldDownloaderERROR2 = getString4();
      properties2 = new Properties(properties4);
      FileReader fileReader2 = null;

      try {
         File file9 = new File(minecraft.mcDataDir, "saves");
         File file10 = new File(file9, worldDownloaderERROR2);
         fileReader2 = new FileReader(new File(file10, "WorldDownloader.txt"));
         properties2.load(fileReader2);
         hasProperties2 = true;
      } catch (Exception ex12) {
         hasProperties2 = false;
         logger.debug("Failed to load base properties", ex12);
      } finally {
         if (fileReader2 != null) {
            try {
               fileReader2.close();
            } catch (Exception ex13) {
               logger.warn("Failed to close base properties reader", ex13);
            }
         }
      }

      if (properties2.getProperty("LinkedWorlds").isEmpty()) {
         hasEmpty = false;
         properties = new Properties(properties2);
      } else {
         hasEmpty = true;
      }
   }

   public static final boolean isActive2() {
      
      return entityPlayerSP != null && entityPlayerSP.getClientBrand() != null ? entityPlayerSP.getClientBrand().toLowerCase().contains("spigot") : false;
   }

   public static final String getString5() {
      
      
      
      
      StringBuilder builder = new StringBuilder();
      builder.append("### CORE INFO\n\n");
      builder.append("WDL version: ").append("1.8.9a-beta2").append('\n');
      builder.append("Launched version: ").append(Minecraft.getMinecraft().getVersion()).append('\n');
      builder.append("Client brand: ").append(ClientBrandRetriever.getClientModName()).append('\n');
      builder.append("File location: ");

      try {
         String path = new File(WDLManager.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getPath();
         String property = System.getProperty("user.name");
         path = path.replace(property, "<USERNAME>");
         builder.append(path);
      } catch (Exception ex14) {
         builder.append("Unknown (").append(ex14.toString()).append(')');
      }

      builder.append("\n\n### EXTENSIONS\n\n");
      Map map2 = WDLManagerClazzUtil.getMap();
      builder.append(map2.size()).append(" loaded\n");

      for (Entry mapEntry : (java.lang.Iterable<java.util.Map.Entry>) (java.lang.Iterable<?>) (map2.entrySet())) {
         builder.append("\n#### ").append((String)mapEntry.getKey()).append("\n\n");

         try {
            builder.append(((WDLModInfo)mapEntry.getValue()).getString());
         } catch (Exception ex15) {
            builder.append("ERROR: ").append(ex15).append('\n');
            StackTraceElement[] stackTraceElementArr;
            int length = (stackTraceElementArr = ex15.getStackTrace()).length;

            for (int idx = 0; idx < length; idx++) {
               StackTraceElement stackTraceElement = stackTraceElementArr[idx];
               builder.append(stackTraceElement).append('\n');
            }
         }
      }

      builder.append("\n### STATE\n\n");
      builder.append("minecraft: ").append(minecraft).append('\n');
      builder.append("worldClient: ").append(worldClient).append('\n');
      builder.append("networkManager: ").append(networkManager).append('\n');
      builder.append("thePlayer: ").append(entityPlayerSP).append('\n');
      builder.append("windowContainer: ").append(container).append('\n');
      builder.append("lastClickedBlock: ").append(blockPos).append('\n');
      builder.append("lastEntity: ").append(entity).append('\n');
      builder.append("saveHandler: ").append(saveHandler).append('\n');
      builder.append("chunkLoader: ").append(iChunkLoader).append('\n');
      builder.append("newTileEntities: ").append(lookupMap).append('\n');
      builder.append("newEntities: ").append(hashMultimap).append('\n');
      builder.append("newMapDatas: ").append(lookupMap2).append('\n');
      builder.append("downloading: ").append(activeState3).append('\n');
      builder.append("isMultiworld: ").append(hasEmpty).append('\n');
      builder.append("propsFound: ").append(hasProperties2).append('\n');
      builder.append("startOnChange: ").append(hasClientBrand).append('\n');
      builder.append("overrideLastModifiedCheck: ").append(activeState2).append('\n');
      builder.append("saving: ").append(activeState).append('\n');
      builder.append("worldLoadingDeferred: ").append(activeState4).append('\n');
      builder.append("worldName: ").append(worldDownloaderERROR).append('\n');
      builder.append("baseFolderName: ").append(worldDownloaderERROR2).append('\n');
      builder.append("### CONNECTED SERVER\n\n");
      ServerData serverData = Minecraft.getMinecraft().getCurrentServerData();
      if (serverData == null) {
         builder.append("No data\n");
      } else {
         builder.append("Name: ").append(serverData.serverName).append('\n');
         builder.append("IP: ").append(serverData.serverIP).append('\n');
      }

      builder.append("\n### PROPERTIES\n\n");
      builder.append("\n#### BASE\n\n");
      if (properties2 != null) {
         if (!properties2.isEmpty()) {
            for (Entry mapEntry2 : properties2.entrySet()) {
               builder.append(mapEntry2.getKey()).append(": ").append(mapEntry2.getValue());
               builder.append('\n');
            }
         } else {
            builder.append("empty\n");
         }
      } else {
         builder.append("null\n");
      }

      builder.append("\n#### WORLD\n\n");
      if (properties != null) {
         if (!properties.isEmpty()) {
            for (Entry mapEntry3 : properties.entrySet()) {
               builder.append(mapEntry3.getKey()).append(": ").append(mapEntry3.getValue());
               builder.append('\n');
            }
         } else {
            builder.append("empty\n");
         }
      } else {
         builder.append("null\n");
      }

      builder.append("\n#### DEFAULT\n\n");
      if (properties4 != null) {
         if (!properties4.isEmpty()) {
            for (Entry mapEntry4 : properties4.entrySet()) {
               builder.append(mapEntry4.getKey()).append(": ").append(mapEntry4.getValue());
               builder.append('\n');
            }
         } else {
            builder.append("empty\n");
         }
      } else {
         builder.append("null\n");
      }

      return builder.toString();
   }

   public static final void updateChunk(Chunk chunk3) {
      
      
      
      if (WdlPermissionsUtil.isActive2()) {
         if (WdlPermissionsUtil.canAcceptChunk4(chunk3)) {
            chunk3.setTerrainPopulated(true);

            try {
               iChunkLoader.saveChunk(worldClient, chunk3);
            } catch (Exception ex16) {
               WdlEntityTypeAnd.writeWDLManagerEnumChat(
                  WdlMessageType.ERROR, "wdl.messages.generalError.failedToSaveChunk", chunk3.xPosition, chunk3.zPosition, ex16
               );
            }
         }
      }
   }

   public static final void syncStorage3() {
      
      

      try {
         properties4.store(new FileWriter(new File(minecraft.mcDataDir, "WorldDownloader.txt")), I18n.format("wdl.props.global.title"));
      } catch (Exception ex17) {
      }
   }

   public static final void updateState5() {
      
      
      boolean enabled = activeState3;
      if (enabled) {
         minecraft.getSaveLoader().flushCache();
         saveHandler.flush();
         hasClientBrand = false;
         activeState = false;
         activeState3 = false;
         activeState4 = false;
         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.INFO, "wdl.messages.generalInfo.downloadCanceled");
      }
   }

   public static final void writeGuiWdlSaveProgress2(GuiWdlSaveProgress guiWdlSaveProgress4, NBTTagCompound nbtTagCompound6) {
      
      
      
      
      
      
      
      if (WdlPermissionsUtil.isActive2()) {
         guiWdlSaveProgress4.handleString(I18n.format("wdl.saveProgress.worldMetadata.title"), 3 + WDLManagerClazzUtil.resolveList(WDLManagerGuiWdl.class).size());
         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.SAVING, "wdl.messages.saving.savingWorld");
         guiWdlSaveProgress4.handleString2(I18n.format("wdl.saveProgress.worldMetadata.creatingNBT"), 1);
         worldClient.getWorldInfo().setSaveVersion(19133);
         NBTTagCompound nbtTagCompound7 = worldClient.getWorldInfo().cloneNBTCompound(nbtTagCompound6);
         guiWdlSaveProgress4.handleString2(I18n.format("wdl.saveProgress.worldMetadata.editingNBT"), 2);
         updateNBTTagCompound2(nbtTagCompound7);
         int value = 3;

         for (WDLModInfo wdlModInfo2 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(WDLManagerGuiWdl.class))) {
            guiWdlSaveProgress4.handleString2(I18n.format("wdl.saveProgress.worldMetadata.extension", wdlModInfo2.getString2()), value);
            ((WDLManagerGuiWdl)wdlModInfo2.guiWdlApi).handleWorldClient(worldClient, worldClient.getWorldInfo(), saveHandler, nbtTagCompound7);
            value++;
         }

         guiWdlSaveProgress4.handleString2(I18n.format("wdl.saveProgress.worldMetadata.writingNBT"), value);
         File file11 = saveHandler.getWorldDirectory();
         NBTTagCompound nbtTagCompound8 = new NBTTagCompound();
         nbtTagCompound8.setTag("Data", nbtTagCompound7);
         properties.setProperty("LastSaved", Long.toString(nbtTagCompound7.getLong("LastPlayed")));
         FileOutputStream fileOutputStream2 = null;

         try {
            File file12 = new File(file11, "level.dat_new");
            File file13 = new File(file11, "level.dat_old");
            File file14 = new File(file11, "level.dat");
            fileOutputStream2 = new FileOutputStream(file12);

            try {
               CompressedStreamTools.writeCompressed(nbtTagCompound8, fileOutputStream2);
               if (file13.exists()) {
                  file13.delete();
               }
            } catch (Exception ex18) {
               throw ex18;
            }

            try {
               file14.renameTo(file13);
               if (file14.exists()) {
                  file14.delete();
               }
            } catch (Exception ex19) {
               throw ex19;
            }

            file12.renameTo(file14);
            if (file12.exists()) {
               file12.delete();
            }
         } catch (Exception ex20) {
            throw new RuntimeException("Couldn't save the world metadata!", ex20);
         } finally {
            if (fileOutputStream2 != null) {
               try {
                  fileOutputStream2.close();
               } catch (IOException ioException3) {
                  throw new RuntimeException(ioException3);
               }
            }
         }

         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.SAVING, "wdl.messages.saving.worldSaved");
      }
   }

   public static final Properties resolveProperties(String str) {
      
      
      Properties properties6 = new Properties(properties2);
      if (str.isEmpty()) {
         return properties6;
      }

      File file15 = new File(minecraft.mcDataDir, "saves");
      String transformString2 = transformString(str);
      File file16 = new File(file15, transformString2);
      Object target = null;

      try {
         properties6.load(new FileReader(new File(file16, "WorldDownloader.txt")));
         return properties6;
      } catch (Exception ex21) {
         logger.debug("Failed to load world props for " + worldDownloaderERROR, ex21);
         return properties6;
      }
   }

   public static final void updateState6() throws Exception {
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      if (!WdlPermissionsUtil.isActive2()) {
         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.ERROR, "wdl.messages.generalError.forbidden");
      } else {
         WdlNoneType wdlNoneType = WdlNoneType.resolveWdlNoneType(properties2.getProperty("Backup", "ZIP"));
         GuiWdlSaveProgress guiWdlSaveProgress5 = new GuiWdlSaveProgress(
            I18n.format("wdl.saveProgress.title"), (wdlNoneType != WdlNoneType.NONE ? 6 : 5) + WDLManagerClazzUtil.resolveList(WDLManagerGuiHelper.class).size()
         );
         minecraft.addScheduledTask(new WDLManagerRunnableTask(guiWdlSaveProgress5));
         updateState2();

         try {
            saveHandler.checkSessionLock();
         } catch (MinecraftException minecraftException) {
            throw new RuntimeException("WorldDownloader: Couldn't get session lock for saving the world!", minecraftException);
         }

         NBTTagCompound nbtTagCompound9 = resolveNBTTagCompound(guiWdlSaveProgress5);
         writeGuiWdlSaveProgress2(guiWdlSaveProgress5, nbtTagCompound9);
         writeGuiWdlSaveProgress(guiWdlSaveProgress5);
         updateGuiWdlSaveProgress(guiWdlSaveProgress5);
         updateState2();

         for (WDLModInfo wdlModInfo3 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(WDLManagerGuiHelper.class))) {
            guiWdlSaveProgress5.handleString(I18n.format("wdl.saveProgress.extension.title", wdlModInfo3.getString2()), 1);
            ((WDLManagerGuiHelper)wdlModInfo3.guiWdlApi).updateFile(saveHandler.getWorldDirectory());
         }

         try {
            WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.SAVING, "wdl.messages.saving.flushingIO");
            guiWdlSaveProgress5.handleString(I18n.format("wdl.saveProgress.flushingIO.title"), 1);
            guiWdlSaveProgress5.handleString2(I18n.format("wdl.saveProgress.flushingIO.subtitle"), 1);
            ThreadedFileIOBase.getThreadedIOInstance().waitForFinish();
         } catch (Exception ex22) {
            throw new RuntimeException("Threw exception waiting for asynchronous IO to finish. Hmmm.", ex22);
         }

         if (wdlNoneType != WdlNoneType.NONE) {
            WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.SAVING, "wdl.messages.saving.backingUp");
            guiWdlSaveProgress5.handleString(wdlNoneType.getString2(), 1);
            guiWdlSaveProgress5.handleString2(I18n.format("wdl.saveProgress.backingUp.preparing"), 1);

            try {
               GuiWdlBackupUtil.writeFile5(saveHandler.getWorldDirectory(), transformString(worldDownloaderERROR), wdlNoneType, guiWdlSaveProgress5);
            } catch (IOException ioException4) {
               WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.ERROR, "wdl.messages.generalError.failedToBackUp");
            }
         }

         guiWdlSaveProgress5.resetState();
      }
   }
}
