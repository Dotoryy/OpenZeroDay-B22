package intent.zeroday.util;
import intent.zeroday.wdl.handler.IWdlEntityTrackCallback;
import intent.zeroday.wdl.handler.WDLManagerClazzUtil;
import intent.zeroday.wdl.handler.WDLManagerWorldDownloader;
import intent.zeroday.wdl.handler.WdlEntityTypeAnd;
import intent.zeroday.wdl.handler.WdlMessageType;
import intent.zeroday.wdl.handler.WdlPermissionsUtil;


import intent.zeroday.wdl.WDLManager;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.item.EntityMinecartChest;
import net.minecraft.entity.item.EntityMinecartHopper;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.AnimalChest;
import net.minecraft.inventory.ContainerBeacon;
import net.minecraft.inventory.ContainerBrewingStand;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.ContainerDispenser;
import net.minecraft.inventory.ContainerFurnace;
import net.minecraft.inventory.ContainerHopper;
import net.minecraft.inventory.ContainerHorseInventory;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryEnderChest;
import net.minecraft.profiler.Profiler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityBrewingStand;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.tileentity.TileEntityNote;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.storage.MapData;
import intent.zeroday.wdl.WDLModInfo;

public final class EntityHorseExt {
   private static Profiler profiler = Minecraft.getMinecraft().mcProfiler;

   public static final void updateWorldClient(WorldClient world2) {
      
      
      
      
      
      
      
      
      profiler.startSection("Core");
      if (!WDLManager.minecraft.isIntegratedServerRunning()) {
         if (WDLManager.activeState3) {
            if (!WDLManager.activeState) {
               WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.INFO, "wdl.messages.generalInfo.worldChanged");
               WDLManager.activeState4 = true;
               WDLManager.updateState();
            }

            profiler.endSection();
         } else {
            boolean active = WDLManager.isActive();
            GuiUpdateUpdateAllow.updateState();
            profiler.endSection();

            for (WDLModInfo wdlModInfo : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(IWdlEntityTrackCallback.class))) {
               profiler.startSection(wdlModInfo.nameText);
               ((IWdlEntityTrackCallback)wdlModInfo.guiWdlApi).handleWorldClient(world2, active);
               profiler.endSection();
            }
         }
      }
   }

   public static final void updateChunk(Chunk chunk2) {
      
      
      
      if (WDLManager.activeState3) {
         if (chunk2 != null) {
            if (WdlPermissionsUtil.canAcceptChunk4(chunk2)) {
               WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.CHUNK_UNLOADED, "wdl.messages.onChunkNoLongerNeeded.saved", chunk2.xPosition, chunk2.zPosition);
               WDLManager.updateChunk(chunk2);
            } else {
               WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.CHUNK_UNLOADED, "wdl.messages.onChunkNoLongerNeeded.didNotSave", chunk2.xPosition, chunk2.zPosition);
            }
         }
      }
   }

   public static final boolean isActive() {
      
      
      
      
      
      
      
      
      
      
      
      
      if (!WDLManager.activeState3) {
         return true;
      }

      String str = "";
      if (WDLManager.entityPlayerSP.ridingEntity != null
         && WDLManager.entityPlayerSP.ridingEntity instanceof EntityHorse
         && WDLManager.container instanceof ContainerHorseInventory) {
         EntityHorse entityHorse = (EntityHorse)WDLManagerWorldDownloader.transformObject(WDLManager.container, EntityHorse.class);
         if (entityHorse == WDLManager.entityPlayerSP.ridingEntity) {
            if (!WdlPermissionsUtil.canAcceptIndex2(entityHorse.chunkCoordX, entityHorse.chunkCoordZ)) {
               WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.GUI_CLOSED_INFO, "wdl.messages.onGuiClosedInfo.cannotSaveEntities");
               return true;
            }

            EntityHorse entityHorse2 = (EntityHorse)WDLManager.entityPlayerSP.ridingEntity;
            AnimalChest animalChest = new AnimalChest(
               "HorseChest", !entityHorse2.isChested() || entityHorse2.getHorseType() != 1 && entityHorse2.getHorseType() != 2 ? 2 : 17
            );
            animalChest.setCustomName(entityHorse2.getName());
            WDLManager.handleContainer(WDLManager.container, animalChest, 0);
            animalChest.addInventoryChangeListener(entityHorse2);
            WDLManagerWorldDownloader.handleObject(entityHorse2, AnimalChest.class, animalChest);
            WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.GUI_CLOSED_INFO, "wdl.messages.onGuiClosedInfo.savedRiddenHorse");
            return true;
         }
      }

      if (WDLManager.entity != null) {
         if (!WdlPermissionsUtil.canAcceptIndex2(WDLManager.entity.chunkCoordX, WDLManager.entity.chunkCoordZ)) {
            WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.GUI_CLOSED_INFO, "wdl.messages.onGuiClosedInfo.cannotSaveEntities");
            return true;
         }

         if (WDLManager.entity instanceof EntityMinecartChest && WDLManager.container instanceof ContainerChest) {
            EntityMinecartChest entityMinecartChest = (EntityMinecartChest)WDLManager.entity;

            for (int idx = 0; idx < entityMinecartChest.getSizeInventory(); idx++) {
               entityMinecartChest.setInventorySlotContents(idx, WDLManager.container.getSlot(idx).getStack());
            }

            str = "storageMinecart";
         } else if (WDLManager.entity instanceof EntityMinecartHopper && WDLManager.container instanceof ContainerHopper) {
            EntityMinecartHopper entityMinecartHopper = (EntityMinecartHopper)WDLManager.entity;

            for (int idx2 = 0; idx2 < entityMinecartHopper.getSizeInventory(); idx2++) {
               entityMinecartHopper.setInventorySlotContents(idx2, WDLManager.container.getSlot(idx2).getStack());
            }

            str = "hopperMinecart";
         } else if (WDLManager.entity instanceof EntityVillager && WDLManager.container instanceof ContainerMerchant) {
            EntityVillager entityVillager = (EntityVillager)WDLManager.entity;
            
            MerchantRecipeList merchantRecipeList = ((IMerchant)WDLManagerWorldDownloader.transformObject(WDLManager.container, IMerchant.class))
               .getRecipes(WDLManager.entityPlayerSP);
            
            WDLManagerWorldDownloader.handleObject(entityVillager, MerchantRecipeList.class, merchantRecipeList);
            str = "villager";
         } else {
            if (!(WDLManager.entity instanceof EntityHorse) || !(WDLManager.container instanceof ContainerHorseInventory)) {
               return false;
            }

            EntityHorse entityHorse3 = (EntityHorse)WDLManager.entity;
            AnimalChest animalChest2 = new AnimalChest(
               "HorseChest", !entityHorse3.isChested() || entityHorse3.getHorseType() != 1 && entityHorse3.getHorseType() != 2 ? 2 : 17
            );
            
            animalChest2.setCustomName(entityHorse3.getName());
            
            WDLManager.handleContainer(WDLManager.container, animalChest2, 0);
            animalChest2.addInventoryChangeListener(entityHorse3);
            WDLManagerWorldDownloader.handleObject(entityHorse3, AnimalChest.class, animalChest2);
            str = "horse";
         }

         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.GUI_CLOSED_INFO, "wdl.messages.onGuiClosedInfo.savedEntity." + str);
         return true;
      } else {
         TileEntity tileEntity = WDLManager.worldClient.getTileEntity(WDLManager.blockPos);
         if (tileEntity == null) {
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.GUI_CLOSED_WARNING, "wdl.messages.onGuiClosedWarning.couldNotGetTE", WDLManager.blockPos);
            return true;
         }

         if (!WdlPermissionsUtil.canAcceptIndex3(tileEntity.getPos().getX() << 4, tileEntity.getPos().getZ() << 4)) {
            WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.GUI_CLOSED_INFO, "wdl.messages.onGuiClosedInfo.cannotSaveTileEntities");
            return true;
         }

         if (WDLManager.container instanceof ContainerChest && tileEntity instanceof TileEntityChest) {
            if (WDLManager.container.inventorySlots.size() > 63) {
               BlockPos pos = WDLManager.blockPos;
               TileEntity tileEntity2 = tileEntity;
               BlockPos pos2 = null;
               BlockPos pos3 = null;
               TileEntityChest tileEntityChest = null;
               TileEntityChest tileEntityChest2 = null;
               BlockPos pos4 = pos.add(0, 0, 1);
               TileEntity tileEntity3 = WDLManager.worldClient.getTileEntity(pos4);
               if (tileEntity3 instanceof TileEntityChest && ((TileEntityChest)tileEntity3).getChestType() == ((TileEntityChest)tileEntity2).getChestType()) {
                  tileEntityChest = (TileEntityChest)tileEntity2;
                  tileEntityChest2 = (TileEntityChest)tileEntity3;
                  pos2 = pos;
                  pos3 = pos4;
               }

               pos4 = pos.add(0, 0, -1);
               tileEntity3 = WDLManager.worldClient.getTileEntity(pos4);
               if (tileEntity3 instanceof TileEntityChest && ((TileEntityChest)tileEntity3).getChestType() == ((TileEntityChest)tileEntity2).getChestType()) {
                  tileEntityChest = (TileEntityChest)tileEntity3;
                  tileEntityChest2 = (TileEntityChest)tileEntity2;
                  pos2 = pos4;
                  pos3 = pos;
               }

               pos4 = pos.add(1, 0, 0);
               tileEntity3 = WDLManager.worldClient.getTileEntity(pos4);
               if (tileEntity3 instanceof TileEntityChest && ((TileEntityChest)tileEntity3).getChestType() == ((TileEntityChest)tileEntity2).getChestType()) {
                  tileEntityChest = (TileEntityChest)tileEntity2;
                  tileEntityChest2 = (TileEntityChest)tileEntity3;
                  pos2 = pos;
                  pos3 = pos4;
               }

               pos4 = pos.add(-1, 0, 0);
               tileEntity3 = WDLManager.worldClient.getTileEntity(pos4);
               if (tileEntity3 instanceof TileEntityChest && ((TileEntityChest)tileEntity3).getChestType() == ((TileEntityChest)tileEntity2).getChestType()) {
                  tileEntityChest = (TileEntityChest)tileEntity3;
                  tileEntityChest2 = (TileEntityChest)tileEntity2;
                  pos2 = pos4;
                  pos3 = pos;
               }

               if (tileEntityChest == null || tileEntityChest2 == null || pos2 == null || pos3 == null) {
                  WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.ERROR, "wdl.messages.onGuiClosedWarning.failedToFindDoubleChest");
                  return true;
               }

               WDLManager.handleContainer(WDLManager.container, tileEntityChest, 0);
               WDLManager.handleContainer(WDLManager.container, tileEntityChest2, 27);
               WDLManager.handleBlockPos(pos2, tileEntityChest);
               WDLManager.handleBlockPos(pos3, tileEntityChest2);
               
               
               str = "doubleChest";
            } else {
               WDLManager.handleContainer(WDLManager.container, (TileEntityChest)tileEntity, 0);
               
               WDLManager.handleBlockPos(WDLManager.blockPos, tileEntity);
               
               str = "singleChest";
            }
         } else if (WDLManager.container instanceof ContainerChest && tileEntity instanceof TileEntityEnderChest) {
            InventoryEnderChest inventoryEnderChest = WDLManager.entityPlayerSP.getInventoryEnderChest();
            int sizeInventory = inventoryEnderChest.getSizeInventory();
            int count = WDLManager.container.inventorySlots.size();

            for (int idx3 = 0; idx3 < count && idx3 < sizeInventory; idx3++) {
               inventoryEnderChest.setInventorySlotContents(idx3, WDLManager.container.getSlot(idx3).getStack());
            }

            str = "enderChest";
         } else if (WDLManager.container instanceof ContainerBrewingStand && tileEntity instanceof TileEntityBrewingStand) {
            IInventory iInventory = (IInventory)WDLManagerWorldDownloader.transformObject(WDLManager.container, IInventory.class);
            
            WDLManager.handleContainer(WDLManager.container, (TileEntityBrewingStand)tileEntity, 0);
            
            WDLManager.handleInventory(iInventory, (TileEntityBrewingStand)tileEntity);
            WDLManager.handleBlockPos(WDLManager.blockPos, tileEntity);
            str = "brewingStand";
         } else if (WDLManager.container instanceof ContainerDispenser && tileEntity instanceof TileEntityDispenser) {
            WDLManager.handleContainer(WDLManager.container, (TileEntityDispenser)tileEntity, 0);
            
            WDLManager.handleBlockPos(WDLManager.blockPos, tileEntity);
            
            str = "dispenser";
         } else if (WDLManager.container instanceof ContainerFurnace && tileEntity instanceof TileEntityFurnace) {
            IInventory iInventory2 = (IInventory)WDLManagerWorldDownloader.transformObject(WDLManager.container, IInventory.class);
            
            WDLManager.handleContainer(WDLManager.container, (TileEntityFurnace)tileEntity, 0);
            
            WDLManager.handleInventory(iInventory2, (TileEntityFurnace)tileEntity);
            WDLManager.handleBlockPos(WDLManager.blockPos, tileEntity);
            str = "furnace";
         } else if (WDLManager.container instanceof ContainerHopper && tileEntity instanceof TileEntityHopper) {
            WDLManager.handleContainer(WDLManager.container, (TileEntityHopper)tileEntity, 0);
            
            WDLManager.handleBlockPos(WDLManager.blockPos, tileEntity);
            
            str = "hopper";
         } else {
            if (!(WDLManager.container instanceof ContainerBeacon) || !(tileEntity instanceof TileEntityBeacon)) {
               return false;
            }

            IInventory iInventory3 = ((ContainerBeacon)WDLManager.container).getTileBeacon();
            
            TileEntityBeacon tileEntityBeacon = (TileEntityBeacon)tileEntity;
            
            WDLManager.handleContainer(WDLManager.container, tileEntityBeacon, 0);
            WDLManager.handleInventory(iInventory3, tileEntityBeacon);
            WDLManager.handleBlockPos(WDLManager.blockPos, tileEntity);
            str = "beacon";
         }

         WdlEntityTypeAnd.handleWDLManagerEnumChat(WdlMessageType.GUI_CLOSED_INFO, "wdl.messages.onGuiClosedInfo.savedTileEntity." + str);
         return true;
      }
   }

   public static final void updateString(String str) {
      
      
      if (WDLManager.activeState3 && str.startsWith("Seed: ")) {
         String substring = str.substring(6);
         WDLManager.properties.setProperty("RandomSeed", substring);
         if (WDLManager.properties.getProperty("MapGenerator", "void").equals("void")) {
            WDLManager.properties.setProperty("MapGenerator", "default");
            WDLManager.properties.setProperty("GeneratorName", "default");
            WDLManager.properties.setProperty("GeneratorVersion", "1");
            WDLManager.properties.setProperty("GeneratorOptions", "");
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.INFO, "wdl.messages.generalInfo.seedAndGenSet", substring);
         } else {
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.INFO, "wdl.messages.generalInfo.seedSet", substring);
         }
      }
   }

   public static final void handleString(String str, byte[] byteValArr) {
      
      
      WdlPermissionsUtil.handleString2(str, byteValArr);
   }

   public static final void updateEntity(Entity entity2) {
      
      
      
      
      if (WDLManager.activeState3 && entity2 != null && WdlPermissionsUtil.canAcceptIndex2(entity2.chunkCoordX, entity2.chunkCoordZ)) {
         if (!GuiUserReturnedUtil.canAcceptEntity(entity2)) {
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.REMOVE_ENTITY, "wdl.messages.removeEntity.allowingRemoveUserPref", entity2);
            return;
         }

         int value = GuiUserReturnedUtil.resolveIndex10(entity2);
         if (value < 0) {
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.REMOVE_ENTITY, "wdl.messages.removeEntity.allowingRemoveUnrecognizedDistance", entity2);
            return;
         }

         double distance = entity2.getDistance(WDLManager.entityPlayerSP.posX, entity2.posY, WDLManager.entityPlayerSP.posZ);
         if (distance > value) {
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.REMOVE_ENTITY, "wdl.messages.removeEntity.savingDistance", entity2, distance, value);
            entity2.chunkCoordX = MathHelper.floor_double(entity2.posX / (16.0));
            entity2.chunkCoordZ = MathHelper.floor_double(entity2.posZ / (16.0));
            WDLManager.hashMultimap.put(new ChunkCoordIntPair(entity2.chunkCoordX, entity2.chunkCoordZ), entity2);
            return;
         }

         WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.REMOVE_ENTITY, "wdl.messages.removeEntity.allowingRemoveDistance", entity2, distance, value);
      }
   }

   public static final void handleBlockPos(BlockPos pos5, Block block2, int value, int value2) {
      
      
      
      if (WDLManager.activeState3) {
         if (WdlPermissionsUtil.canAcceptIndex4(pos5.getX() << 4, pos5.getZ() << 4)) {
            if (block2 == Blocks.noteblock) {
               TileEntityNote tileEntityNote = new TileEntityNote();
               tileEntityNote.note = (byte)(value2 % 25);
               WDLManager.worldClient.setTileEntity(pos5, tileEntityNote);
               WDLManager.handleBlockPos(pos5, tileEntityNote);
               WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.BLOCK_EVENT, "wdl.messages.onBlockEvent.noteblock", pos5, value2, tileEntityNote);
            }
         }
      }
   }

   public static final void handleIndex(int value, MapData mapData) {
      
      
      if (WDLManager.activeState3) {
         if (WdlPermissionsUtil.isActive9()) {
            WDLManager.lookupMap2.put(value, mapData);
            WdlEntityTypeAnd.writeWDLManagerEnumChat(WdlMessageType.MAP_DATA_SAVED, "wdl.messages.onMapSaved", value);
         }
      }
   }

   public static final void updateState() {
      if (WDLManager.activeState3) {
         if (WDLManager.minecraft.objectMouseOver != null) {
            if (WDLManager.minecraft.objectMouseOver.typeOfHit == MovingObjectType.ENTITY) {
               WDLManager.entity = WDLManager.minecraft.objectMouseOver.entityHit;
            } else {
               WDLManager.entity = null;
               WDLManager.blockPos = WDLManager.minecraft.objectMouseOver.getBlockPos();
            }
         }
      }
   }
}
