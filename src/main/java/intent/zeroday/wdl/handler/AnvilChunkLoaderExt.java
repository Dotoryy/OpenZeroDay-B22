package intent.zeroday.wdl.handler;
import intent.zeroday.util.GuiUserReturnedUtil;


import intent.zeroday.wdl.WDLManager;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBeacon;
import net.minecraft.block.BlockBrewingStand;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockDropper;
import net.minecraft.block.BlockFurnace;
import net.minecraft.block.BlockHopper;
import net.minecraft.block.BlockNote;
import net.minecraft.entity.Entity;
import net.minecraft.entity.DataWatcher.WatchableObject;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.NextTickListEntry;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.chunk.storage.RegionFileCache;
import net.minecraft.world.storage.SaveHandler;
import intent.zeroday.wdl.WDLModInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class AnvilChunkLoaderExt extends AnvilChunkLoader {
   private static Logger logger2 = LogManager.getLogger();
   private transient File dataFile;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Map resolveMap(Chunk chunk2) {
      
      
      
      
      
      
      
      
      DataInputStream dataInputStream = null;
      HashMap map = new HashMap();
      boolean enabled = false /* VF: Semaphore variable */;

      label128: {
         try {
            enabled = true;
            dataInputStream = RegionFileCache.getChunkInputStream(this.dataFile, chunk2.xPosition, chunk2.zPosition);
            if (dataInputStream == null) {
               return map;
            }

            NBTTagCompound nbtTagCompound = CompressedStreamTools.read(dataInputStream);
            NBTTagCompound nbtTagCompound2 = nbtTagCompound.getCompoundTag("Level");
            NBTTagList nbtTagList = nbtTagCompound2.getTagList("TileEntities", 10);
            if (nbtTagList == null) {
               enabled = false;
            } else {
               for (int idx = 0; idx < nbtTagList.tagCount(); idx++) {
                  NBTTagCompound nbtTagCompound3 = nbtTagList.getCompoundTagAt(idx);
                  String str = nbtTagCompound3.getString("id");
                  BlockPos pos = new BlockPos(nbtTagCompound3.getInteger("x"), nbtTagCompound3.getInteger("y"), nbtTagCompound3.getInteger("z"));
                  Block block2 = chunk2.getBlock(pos);

                  try {
                     if (this.canAcceptString(str, pos, block2, nbtTagCompound3, chunk2)) {
                        map.put(pos, nbtTagCompound3);
                        continue;
                     }
                  } catch (Exception ex) {
                     throw ex;
                  }

                  WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.LOADING_TILE_ENTITY, "wdl.messages.tileEntity.notImporting", str, pos);
               }

               enabled = false;
            }
            break label128;
         } catch (Exception ex2) {
            WdlEntityTypeAnd.writeWDLManagerEnumChat(
               WdlMessageType.ERROR, "wdl.messages.generalError.failedToImportTE", chunk2.xPosition, chunk2.zPosition, ex2
            );
            enabled = false;
         } finally {
            if (enabled) {
               if (dataInputStream != null) {
                  try {
                     dataInputStream.close();
                  } catch (Exception ex3) {
                     throw new RuntimeException(ex3);
                  }
               }
            }
         }

         if (dataInputStream != null) {
            try {
               dataInputStream.close();
            } catch (Exception ex4) {
               throw new RuntimeException(ex4);
            }
         }

         return map;
      }

      try {
         dataInputStream.close();
      } catch (Exception ex5) {
         throw new RuntimeException(ex5);
      }

      return map;
   }

   public NBTTagList resolveNBTTagList(Chunk chunk3) {
      
      
      
      
      
      
      
      NBTTagList nbtTagList2 = new NBTTagList();
      if (!WdlPermissionsUtil.canAcceptChunk3(chunk3)) {
         return nbtTagList2;
      }

      ArrayList list2 = new ArrayList();
      ClassInheritanceMultiMap[] classInheritanceMultiMapArr;
      int length = (classInheritanceMultiMapArr = chunk3.getEntityLists()).length;

      for (int idx = 0; idx < length; idx++) {
         ClassInheritanceMultiMap classInheritanceMultiMap = classInheritanceMultiMapArr[idx];
         list2.addAll(classInheritanceMultiMap);
      }

      for (Entity entity2 : WDLManager.hashMultimap.get(chunk3.getChunkCoordIntPair())) {
         entity2.isDead = false;
         list2.add(entity2);
      }

      for (Entity entity3 : (java.lang.Iterable<net.minecraft.entity.Entity>) (java.lang.Iterable<?>) (list2)) {
         if (entity3 == null) {
            logger2.warn("[WDL] Null entity in chunk at " + chunk3.getChunkCoordIntPair());
         } else if (canAcceptEntity(entity3)) {
            for (WDLModInfo wdlModInfo : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(GuiWdlApiUtil.class))) {
               try {
                  if (((GuiWdlApiUtil)wdlModInfo.guiWdlApi).canAcceptEntity(entity3)) {
                     ((GuiWdlApiUtil)wdlModInfo.guiWdlApi).writeEntity(entity3);
                  }
               } catch (Exception ex6) {
                  throw new RuntimeException(
                     "Failed to edit entity " + entity3 + " for chunk at " + chunk3.getChunkCoordIntPair() + " with extension " + wdlModInfo, ex6
                  );
               }
            }

            NBTTagCompound nbtTagCompound4 = new NBTTagCompound();

            try {
               if (entity3.writeToNBTOptional(nbtTagCompound4)) {
                  chunk3.setHasEntities(true);
                  nbtTagList2.appendTag(nbtTagCompound4);
               }
            } catch (Exception ex7) {
               WdlEntityTypeAnd.writeWDLManagerEnumChat(
                  WdlMessageType.ERROR, "wdl.messages.generalError.failedToSaveEntity", entity3, chunk3.xPosition, chunk3.zPosition, ex7
               );
               logger2.warn("Compound: " + nbtTagCompound4);
               logger2.warn("Entity metadata dump:");

               try {
                  label110: {
                     List list = entity3.getDataWatcher().getAllWatched();

                     try {
                        if (list == null) {
                           logger2.warn("No entries (getAllWatched() returned null)");
                           break label110;
                        }
                     } catch (Exception ex8) {
                        throw ex8;
                     }

                     logger2.warn(list);

                     for (WatchableObject watchableObject : (java.lang.Iterable<net.minecraft.entity.DataWatcher.WatchableObject>) (java.lang.Iterable<?>) (list)) {
                        try {
                           if (watchableObject != null) {
                              logger2.warn(
                                 "WatchableObject [getDataValueId()="
                                    + watchableObject.getDataValueId()
                                    + ", getObject()="
                                    + watchableObject.getObject()
                                    + ", getObjectType()="
                                    + watchableObject.getObjectType()
                                    + ", isWatched()="
                                    + watchableObject.isWatched()
                                    + "]"
                              );
                           }
                        } catch (Exception ex9) {
                           throw ex9;
                        }
                     }
                  }
               } catch (Exception ex10) {
                  logger2.warn("Failed to complete dump: ", ex7);
               }

               logger2.warn("End entity metadata dump");
            }
         }
      }

      return nbtTagList2;
   }

   private NBTTagCompound resolveNBTTagCompound(Chunk chunk4, World world2) {
      
      
      
      
      
      NBTTagCompound nbtTagCompound5 = new NBTTagCompound();
      nbtTagCompound5.setByte("V", (byte)1);
      nbtTagCompound5.setInteger("xPos", chunk4.xPosition);
      
      nbtTagCompound5.setInteger("zPos", chunk4.zPosition);
      nbtTagCompound5.setLong("LastUpdate", world2.getTotalWorldTime());
      nbtTagCompound5.setIntArray("HeightMap", chunk4.getHeightMap());
      nbtTagCompound5.setBoolean("TerrainPopulated", chunk4.isTerrainPopulated());
      nbtTagCompound5.setBoolean("LightPopulated", chunk4.isLightPopulated());
      nbtTagCompound5.setLong("InhabitedTime", chunk4.getInhabitedTime());
      ExtendedBlockStorage[] extendedBlockStorageArr = chunk4.getBlockStorageArray();
      NBTTagList nbtTagList3 = new NBTTagList();
      boolean enabled = !world2.provider.getHasNoSky();
      ExtendedBlockStorage[] extendedBlockStorageArr2 = extendedBlockStorageArr;
      int length = extendedBlockStorageArr.length;

      for (int idx = 0; idx < length; idx++) {
         ExtendedBlockStorage extendedBlockStorage = extendedBlockStorageArr2[idx];
         if (extendedBlockStorage != null) {
            NBTTagCompound nbtTagCompound6 = new NBTTagCompound();
            nbtTagCompound6.setByte("Y", (byte)(extendedBlockStorage.getYLocation() >> 4 & 0xFF));
            byte[] byteValArr = new byte[extendedBlockStorage.getData().length];
            NibbleArray nibbleArray = new NibbleArray();
            NibbleArray nibbleArray2 = null;

            for (int idx2 = 0; idx2 < extendedBlockStorage.getData().length; idx2++) {
               char charCode = extendedBlockStorage.getData()[idx2];
               int value = idx2 & 15;
               int value2 = idx2 >> 8 & 15;
               int value3 = idx2 >> 4 & 15;
               if (charCode >> '\f' != 0) {
                  if (nibbleArray2 == null) {
                     nibbleArray2 = new NibbleArray();
                  }

                  nibbleArray2.set(value, value2, value3, charCode >> '\f');
               }

               byteValArr[idx2] = (byte)(charCode >> 4 & 0xFF);
               nibbleArray.set(value, value2, value3, charCode & 15);
            }

            nbtTagCompound6.setByteArray("Blocks", byteValArr);
            nbtTagCompound6.setByteArray("Data", nibbleArray.getData());
            if (nibbleArray2 != null) {
               nbtTagCompound6.setByteArray("Add", nibbleArray2.getData());
            }

            nbtTagCompound6.setByteArray("BlockLight", extendedBlockStorage.getBlocklightArray().getData());
            if (enabled) {
               nbtTagCompound6.setByteArray("SkyLight", extendedBlockStorage.getSkylightArray().getData());
            } else {
               nbtTagCompound6.setByteArray("SkyLight", new byte[extendedBlockStorage.getBlocklightArray().getData().length]);
            }

            nbtTagList3.appendTag(nbtTagCompound6);
         }
      }

      nbtTagCompound5.setTag("Sections", nbtTagList3);
      nbtTagCompound5.setByteArray("Biomes", chunk4.getBiomeArray());
      chunk4.setHasEntities(false);
      NBTTagList nbtTagList4 = this.resolveNBTTagList(chunk4);
      nbtTagCompound5.setTag("Entities", nbtTagList4);
      NBTTagList nbtTagList5 = this.resolveNBTTagList2(chunk4);
      nbtTagCompound5.setTag("TileEntities", nbtTagList5);
      List list2 = world2.getPendingBlockUpdates(chunk4, false);
      if (list2 != null) {
         long totalWorldTime = world2.getTotalWorldTime();
         NBTTagList nbtTagList6 = new NBTTagList();

         for (NextTickListEntry nextTickListEntry : (java.lang.Iterable<net.minecraft.world.NextTickListEntry>) (java.lang.Iterable<?>) (list2)) {
            NBTTagCompound nbtTagCompound7 = new NBTTagCompound();
            ResourceLocation resourceLocation = Block.blockRegistry.getNameForObject(nextTickListEntry.getBlock());
            nbtTagCompound7.setString("i", resourceLocation == null ? "" : resourceLocation.toString());
            nbtTagCompound7.setInteger("x", nextTickListEntry.position.getX());
            nbtTagCompound7.setInteger("y", nextTickListEntry.position.getY());
            nbtTagCompound7.setInteger("z", nextTickListEntry.position.getZ());
            nbtTagCompound7.setInteger("t", (int)(nextTickListEntry.scheduledTime - totalWorldTime));
            nbtTagCompound7.setInteger("p", nextTickListEntry.priority);
            nbtTagList6.appendTag(nbtTagCompound7);
         }

         nbtTagCompound5.setTag("TileTicks", nbtTagList6);
      }

      return nbtTagCompound5;
   }

   public static final boolean canAcceptEntity(Entity entity4) {
      
      
      
      if (entity4 instanceof EntityPlayer) {
         return false;
      } else if (!GuiUserReturnedUtil.canAcceptEntity(entity4)) {
         WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.REMOVE_ENTITY, "wdl.messages.removeEntity.notSavingUserPreference", entity4);
         return false;
      } else {
         return true;
      }
   }

   private static final File resolveFile(SaveHandler saveHandler, WorldProvider worldProvider) {
      
      File file = saveHandler.getWorldDirectory();

      try {
         Method method = worldProvider.getClass().getMethod("getSaveFolder");
         String invoke = (String)method.invoke(worldProvider);
         if (invoke != null) {
            File file2 = new File(file, invoke);
            file2.mkdirs();
            return file2;
         } else {
            return file;
         }
      } catch (Exception ex11) {
         if (worldProvider instanceof WorldProviderHell) {
            File file3 = new File(file, "DIM-1");
            file3.mkdirs();
            return file3;
         } else if (worldProvider instanceof WorldProviderEnd) {
            File file4 = new File(file, "DIM1");
            file4.mkdirs();
            return file4;
         } else {
            return file;
         }
      }
   }

   public NBTTagList resolveNBTTagList2(Chunk chunk5) {
      
      
      
      
      
      NBTTagList nbtTagList7 = new NBTTagList();
      if (!WdlPermissionsUtil.canAcceptChunk5(chunk5)) {
         return nbtTagList7;
      }

      Map map = chunk5.getTileEntityMap();
      Map map2 = this.resolveMap(chunk5);
      Map map3 = WDLManager.lookupMap.get(chunk5.getChunkCoordIntPair());
      if (map3 == null) {
         map3 = new HashMap();
      }

      HashSet set = new HashSet();
      set.addAll(map.keySet());
      set.addAll(map2.keySet());
      set.addAll(map3.keySet());

      for (BlockPos pos2 : (java.lang.Iterable<net.minecraft.util.BlockPos>) (java.lang.Iterable<?>) (set)) {
         if (map3.containsKey(pos2)) {
            NBTTagCompound nbtTagCompound8 = new NBTTagCompound();
            TileEntity tileEntity = (TileEntity)map3.get(pos2);

            try {
               tileEntity.writeToNBT(nbtTagCompound8);
            } catch (Exception ex12) {
               WdlEntityTypeAnd.writeWDLManagerEnumChat(
                  WdlMessageType.ERROR, "wdl.messages.generalError.failedToSaveTE", tileEntity, pos2, chunk5.xPosition, chunk5.zPosition, ex12
               );
               logger2.warn("Compound: " + nbtTagCompound8);
               continue;
            }

            String str = nbtTagCompound8.getString("id") + " (" + tileEntity.getClass().getCanonicalName() + ")";
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.LOADING_TILE_ENTITY, "wdl.messages.tileEntity.usingNew", str, pos2);
            handleBlockPos(pos2, nbtTagCompound8, AnvilImportStatus.NEW_TYPE);
            nbtTagList7.appendTag(nbtTagCompound8);
         } else if (map2.containsKey(pos2)) {
            NBTTagCompound nbtTagCompound9 = (NBTTagCompound)map2.get(pos2);
            String str2 = nbtTagCompound9.getString("id");
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.LOADING_TILE_ENTITY, "wdl.messages.tileEntity.usingOld", str2, pos2);
            handleBlockPos(pos2, nbtTagCompound9, AnvilImportStatus.IMPORTED);
            nbtTagList7.appendTag(nbtTagCompound9);
         } else if (map.containsKey(pos2)) {
            TileEntity tileEntity2 = (TileEntity)map.get(pos2);
            NBTTagCompound nbtTagCompound10 = new NBTTagCompound();

            try {
               tileEntity2.writeToNBT(nbtTagCompound10);
            } catch (Exception ex13) {
               WdlEntityTypeAnd.writeWDLManagerEnumChat(
                  WdlMessageType.ERROR, "wdl.messages.generalError.failedToSaveTE", tileEntity2, pos2, chunk5.xPosition, chunk5.zPosition, ex13
               );
               logger2.warn("Compound: " + nbtTagCompound10);
               continue;
            }

            handleBlockPos(pos2, nbtTagCompound10, AnvilImportStatus.EXISTING);
            nbtTagList7.appendTag(nbtTagCompound10);
         }
      }

      return nbtTagList7;
   }

   public static final AnvilChunkLoaderExt resolveAnvilChunkLoaderExt(SaveHandler saveHandler2, WorldProvider worldProvider2) {
      
      
      return new AnvilChunkLoaderExt(resolveFile(saveHandler2, worldProvider2));
   }

   public static final void handleBlockPos(BlockPos pos3, NBTTagCompound nbtTagCompound11, AnvilImportStatus anvilImportStatus) {
      
      
      
      

      for (WDLModInfo wdlModInfo2 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(IWdlChunkLoadCallback.class))) {
         try {
            if (((IWdlChunkLoadCallback)wdlModInfo2.guiWdlApi).canAcceptBlockPos(pos3, nbtTagCompound11, anvilImportStatus)) {
               ((IWdlChunkLoadCallback)wdlModInfo2.guiWdlApi).handleBlockPos(pos3, nbtTagCompound11, anvilImportStatus);
               WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.LOADING_TILE_ENTITY, "wdl.messages.tileEntity.edited", pos3, wdlModInfo2.getString2());
            }
         } catch (Exception ex14) {
            throw new RuntimeException(
               "Failed to edit tile entity at "
                  + pos3
                  + " with extension "
                  + wdlModInfo2
                  + "; NBT is now "
                  + nbtTagCompound11
                  + " (this may be the "
                  + "initial value, an edited value, or a partially "
                  + "edited value)",
               ex14
            );
         }
      }
   }

   public boolean canAcceptString(String str, BlockPos pos4, Block block3, NBTTagCompound nbtTagCompound12, Chunk chunk6) {
      
      
      if (block3 instanceof BlockChest && str.equals("Chest")) {
         return true;
      }

      if (block3 instanceof BlockDispenser && str.equals("Trap")) {
         return true;
      }

      if (block3 instanceof BlockDropper && str.equals("Dropper")) {
         return true;
      }

      if (block3 instanceof BlockFurnace && str.equals("Furnace")) {
         return true;
      }

      if (block3 instanceof BlockNote && str.equals("Music")) {
         return true;
      }

      if (block3 instanceof BlockBrewingStand && str.equals("Cauldron")) {
         return true;
      }

      if (block3 instanceof BlockHopper && str.equals("Hopper")) {
         return true;
      }

      if (block3 instanceof BlockBeacon && str.equals("Beacon")) {
         return true;
      }

      for (WDLModInfo wdlModInfo3 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(IWdlChunkSaveCallback.class))) {
         if (((IWdlChunkSaveCallback)wdlModInfo3.guiWdlApi).canAcceptString2(str, pos4, block3, nbtTagCompound12, chunk6)) {
            return true;
         }
      }

      return false;
   }

   public AnvilChunkLoaderExt(File file5) {
      super(file5);
      this.dataFile = file5;
   }

   @Override
   public void saveChunk(World world3, Chunk chunk7) throws MinecraftException, IOException {
      
      
      world3.checkSessionLock();
      NBTTagCompound nbtTagCompound13 = this.resolveNBTTagCompound(chunk7, world3);
      NBTTagCompound nbtTagCompound14 = new NBTTagCompound();
      nbtTagCompound14.setTag("Level", nbtTagCompound13);
      this.addChunkToPending(chunk7.getChunkCoordIntPair(), nbtTagCompound14);
   }
}
