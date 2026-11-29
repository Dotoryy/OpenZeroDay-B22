package intent.zeroday.wdl.handler;
import intent.zeroday.util.CallableUtil;
import intent.zeroday.util.EntityHorseExt;
import intent.zeroday.util.PerformUtil;

import net.minecraft.world.World;
import java.util.concurrent.Callable;
import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;

import intent.zeroday.ui.screen.GuiWdlAbout;
import intent.zeroday.ui.screen.GuiReloadPermissions;
import intent.zeroday.ui.screen.GuiSendRequest;
import intent.zeroday.ui.screen.GuiServerName;
import intent.zeroday.wdl.WDLManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.resources.I18n;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemMap;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S24PacketBlockAction;
import net.minecraft.network.play.server.S34PacketMaps;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.profiler.Profiler;
import net.minecraft.util.BlockPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.storage.MapData;
import intent.zeroday.wdl.WDLModInfo;
import com.google.common.collect.ImmutableList;
import net.minecraft.inventory.Container;

public final class WdlOnBlockEvent {
   private static Profiler profiler;
   
   
   private static int count;
   private static int count2;
   

   public static final void handleNetHandlerPlayClient(NetHandlerPlayClient netHandlerPlayClient, S24PacketBlockAction s24PacketBlockAction) {
      
      
      
      
      
      

      try {
         if (!Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
            return;
         }

         if (!WDLManager.activeState3) {
            return;
         }

         profiler.startSection("wdl.onBlockEvent");
         BlockPos pos = s24PacketBlockAction.getBlockPosition();
         Block block2 = s24PacketBlockAction.getBlockType();
         int data1 = s24PacketBlockAction.getData1();
         int data2 = s24PacketBlockAction.getData2();
         profiler.startSection("Core");
         EntityHorseExt.handleBlockPos(pos, block2, data1, data2);
         profiler.endSection();

         for (WDLModInfo wdlModInfo : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(IWdlTileEntityCallback.class))) {
            profiler.startSection(wdlModInfo.nameText);
            ((IWdlTileEntityCallback)wdlModInfo.guiWdlApi).handleWorldClient(WDLManager.worldClient, pos, block2, data1, data2);
            profiler.endSection();
         }

         profiler.endSection();
      } catch (Throwable err) {
         WDLManager.handleThrowable(err, "WDL mod: exception in onNHPCHandleBlockAction event");
      }
   }

   public static final void updateWorldClient(WorldClient worldClient) {
        try {
            profiler.startSection("wdl");
            ImmutableList immutableList = ImmutableList.copyOf(worldClient.playerEntities);
            if (worldClient != WDLManager.worldClient) {
                profiler.startSection("onWorldLoad");
                if (WDLManager.activeState4) {
                    return;
                }
                EntityHorseExt.updateWorldClient((WorldClient)worldClient);
                profiler.endSection();
            } else {
                profiler.startSection("inventoryCheck");
                if (WDLManager.activeState3 && WDLManager.entityPlayerSP != null && WDLManager.entityPlayerSP.openContainer != WDLManager.container) {
                    if (WDLManager.entityPlayerSP.openContainer == WDLManager.entityPlayerSP.inventoryContainer) {
                        profiler.startSection("onItemGuiClosed");
                        profiler.startSection("Core");
                        boolean active = EntityHorseExt.isActive();
                        profiler.endSection();
                        Container container = WDLManager.entityPlayerSP.openContainer;
                        if (WDLManager.entity != null) {
                            Entity entity = WDLManager.entity;
                            for (Object modObj : WDLManagerClazzUtil.resolveList(IWdlBlockEventCallback.class)) {
                                WDLModInfo wDLModInfo = (WDLModInfo)modObj;
                                if (active) break;
                                profiler.startSection(wDLModInfo.nameText);
                                active = ((IWdlBlockEventCallback)wDLModInfo.guiWdlApi).canAcceptWorldClient(worldClient, entity, container);
                                profiler.endSection();
                            }
                            if (!active) {
                                Object[] objectArray = new Object[]{entity};
                                WdlEntityTypeAnd.writeWDLManagerEnumChat((WDLManagerEnumChat)WdlMessageType.GUI_CLOSED_WARNING, (String)"wdl.messages.onGuiClosedWarning.unhandledEntity", (Object[])objectArray);
                            }
                        } else {
                            BlockPos blockPos = WDLManager.blockPos;
                            for (Object modObj : WDLManagerClazzUtil.resolveList(IWdlBlockEventCallback.class)) {
                                WDLModInfo wDLModInfo = (WDLModInfo)modObj;
                                if (active) break;
                                profiler.startSection(wDLModInfo.nameText);
                                active = ((IWdlBlockEventCallback)wDLModInfo.guiWdlApi).canAcceptWorldClient2(worldClient, blockPos, container);
                                profiler.endSection();
                            }
                            if (!active) {
                                Object[] objectArray = new Object[]{blockPos, worldClient.getTileEntity(blockPos)};
                                WdlEntityTypeAnd.writeWDLManagerEnumChat((WDLManagerEnumChat)WdlMessageType.GUI_CLOSED_WARNING, (String)"wdl.messages.onGuiClosedWarning.unhandledTileEntity", (Object[])objectArray);
                            }
                        }
                        profiler.endSection();
                    } else {
                        profiler.startSection("onItemGuiOpened");
                        profiler.startSection("Core");
                        EntityHorseExt.updateState();
                        profiler.endSection();
                        profiler.endSection();
                    }
                    WDLManager.container = WDLManager.entityPlayerSP.openContainer;
                }
                profiler.endSection();
            }
            profiler.startSection("capes");
            PerformUtil.updateList(immutableList);
            profiler.endSection();
            profiler.endSection();
        }
        catch (Throwable throwable) {
            WDLManager.handleThrowable((Throwable)throwable, (String)"WDL mod: exception in onWorldClientTick event");
        }
    }

   public static final void handleGuiIngameMenu(GuiIngameMenu guiIngameMenu, List list) {
      
      
      int value = 0;

      for (Object target : list) {
         GuiButton guiButton = (GuiButton)target;
         if (guiButton.id == 5) {
            value = guiButton.yPosition + 24;
            break;
         }
      }

      for (Object target2 : list) {
         GuiButton guiButton2 = (GuiButton)target2;
         if (guiButton2.yPosition >= value) {
            guiButton2.yPosition += 0;
         }
      }

      GuiButton guiButton3 = new GuiButton(1464093811, guiIngameMenu.width / 2 - 100, value, 170, 20, null);
      GuiButton guiButton4 = new GuiButton(1464093807, guiIngameMenu.width / 2 + 71, value, 29, 20, I18n.format("wdl.gui.ingameMenu.settings"));
      if (WDLManager.minecraft.isIntegratedServerRunning()) {
         guiButton3.displayString = I18n.format("wdl.gui.ingameMenu.downloadStatus.singlePlayer");
         guiButton3.enabled = false;
      } else if (!WdlPermissionsUtil.isActive2()) {
         if (WdlPermissionsUtil.isActive7()) {
            guiButton3.displayString = I18n.format("wdl.gui.ingameMenu.downloadStatus.request");
         } else {
            guiButton3.displayString = I18n.format("wdl.gui.ingameMenu.downloadStatus.disabled");
            guiButton3.enabled = false;
         }
      } else if (WDLManager.activeState) {
         guiButton3.displayString = I18n.format("wdl.gui.ingameMenu.downloadStatus.saving");
         guiButton3.enabled = false;
         guiButton4.enabled = false;
      } else if (WDLManager.activeState3) {
         guiButton3.displayString = I18n.format("wdl.gui.ingameMenu.downloadStatus.stop");
      } else {
         guiButton3.displayString = I18n.format("wdl.gui.ingameMenu.downloadStatus.start");
      }

      list.add(guiButton3);
      list.add(guiButton4);
   }

   public static final void handleGuiIngameMenu2(GuiIngameMenu guiIngameMenu2, GuiButton guiButton5) {
      
      
      
      
      if (guiButton5.enabled) {
         if (guiButton5.id == 1464093811) {
            if (WDLManager.minecraft.isIntegratedServerRunning()) {
               return;
            }

            if (WDLManager.activeState3) {
               WDLManager.updateState3();
            } else {
               if (!WdlPermissionsUtil.isActive2()) {
                  if (WdlPermissionsUtil.isActive7()) {
                     WDLManager.minecraft.displayGuiScreen(new GuiReloadPermissions(guiIngameMenu2));
                  } else {
                     guiButton5.enabled = false;
                  }

                  return;
               }

               if (WdlPermissionsUtil.isActive3() && !WdlPermissionsUtil.isActive11()) {
                  WDLManager.minecraft.displayGuiScreen(new GuiSendRequest(guiIngameMenu2));
               } else {
                  WDLManager.syncStorage();
               }
            }
         } else if (guiButton5.id == 1464093807) {
            if (WDLManager.minecraft.isIntegratedServerRunning()) {
               WDLManager.minecraft.displayGuiScreen(new GuiWdlAbout(guiIngameMenu2));
            } else {
               WDLManager.minecraft.displayGuiScreen(new GuiServerName(guiIngameMenu2));
            }
         } else if (guiButton5.id == 1) {
            WDLManager.updateState3();
         }
      }
   }

   static {
      profiler = Minecraft.getMinecraft().mcProfiler;
   }




   public static final void handleWorldClient(WorldClient world2, int value, int value2, boolean enabled) {
      
      
      
      
      
      

      try {
         if (!WDLManager.activeState3) {
            return;
         }

         profiler.startSection("wdl");
         if (!enabled) {
            profiler.startSection("onChunkNoLongerNeeded");
            Chunk chunk2 = world2.getChunkFromChunkCoords(value, value2);
            profiler.startSection("Core");
            EntityHorseExt.updateChunk(chunk2);
            profiler.endSection();
            profiler.endSection();
         }

         profiler.endSection();
      } catch (Throwable err2) {
         WDLManager.handleThrowable(err2, "WDL mod: exception in onWorldDoPreChunk event");
      }
   }

   

   public static final void handleWorldClient2(WorldClient world3, int value) {
      
      
      
      
      

      try {
         if (!WDLManager.activeState3) {
            return;
         }

         profiler.startSection("wdl.onRemoveEntityFromWorld");
         Entity entity2 = world3.getEntityByID(value);
         profiler.startSection("Core");
         EntityHorseExt.updateEntity(entity2);
         profiler.endSection();
         profiler.endSection();
      } catch (Throwable err3) {
         WDLManager.handleThrowable(err3, "WDL mod: exception in onWorldRemoveEntityFromWorld event");
      }
   }

   public static final void handleNetHandlerPlayClient2(NetHandlerPlayClient netHandlerPlayClient2, S02PacketChat s02PacketChat) {
      
      
      
      
      
      
      

      try {
         if (!Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
            return;
         }

         if (!WDLManager.activeState3) {
            return;
         }

         profiler.startSection("wdl.onChatMessage");
         String unformattedText = s02PacketChat.getChatComponent().getUnformattedText();
         profiler.startSection("Core");
         EntityHorseExt.updateString(unformattedText);
         profiler.endSection();

         for (WDLModInfo wdlModInfo2 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(IWdlContainerCallback.class))) {
            profiler.startSection(wdlModInfo2.nameText);
            ((IWdlContainerCallback)wdlModInfo2.guiWdlApi).handleWorldClient(WDLManager.worldClient, unformattedText);
            profiler.endSection();
         }

         profiler.endSection();
      } catch (Throwable err4) {
         WDLManager.handleThrowable(err4, "WDL mod: exception in onNHPCHandleChat event");
      }
   }

   public static final void updateCrashReport(CrashReport crashReport) {
      
      
      
      crashReport.makeCategory("World Downloader Mod").addCrashSectionCallable("Info", new CallableUtil());
   }

   

   public static final void handleNetHandlerPlayClient3(NetHandlerPlayClient netHandlerPlayClient3, S3FPacketCustomPayload s3FPacketCustomPayload) {
      
      
      
      
      
      

      try {
         if (!Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
            return;
         }

         if (!s3FPacketCustomPayload.getBufferData().isReadable()) {
            return;
         }

         String channelName = s3FPacketCustomPayload.getChannelName();
         byte[] byteValArr = s3FPacketCustomPayload.getBufferData().array();
         profiler.startSection("wdl.onPluginMessage");
         profiler.startSection("Core");
         EntityHorseExt.handleString(channelName, byteValArr);
         profiler.endSection();

         for (WDLModInfo wdlModInfo3 : (java.lang.Iterable<intent.zeroday.wdl.WDLModInfo>) (java.lang.Iterable<?>) (WDLManagerClazzUtil.resolveList(IWdlBlockClickCallback.class))) {
            profiler.startSection(wdlModInfo3.nameText);
            ((IWdlBlockClickCallback)wdlModInfo3.guiWdlApi).handleWorldClient(WDLManager.worldClient, channelName, byteValArr);
            profiler.endSection();
         }

         profiler.endSection();
      } catch (Throwable err5) {
         WDLManager.handleThrowable(err5, "WDL mod: exception in onNHPCHandleCustomPayload event");
      }
   }

   public static final void handleNetHandlerPlayClient4(NetHandlerPlayClient netHandlerPlayClient4, S34PacketMaps s34PacketMaps) {
      
      
      
      
      
      

      try {
         if (!Minecraft.getMinecraft().isCallingFromMinecraftThread()) {
            return;
         }

         if (!WDLManager.activeState3) {
            return;
         }

         profiler.startSection("wdl.onMapDataLoaded");
         int mapId = s34PacketMaps.getMapId();
         MapData mapData = ItemMap.loadMapData(s34PacketMaps.getMapId(), WDLManager.worldClient);
         profiler.startSection("Core");
         EntityHorseExt.handleIndex(mapId, mapData);
         profiler.endSection();
         profiler.endSection();
      } catch (Throwable err6) {
         WDLManager.handleThrowable(err6, "WDL mod: exception in onNHPCHandleMaps event");
      }
   }
}
