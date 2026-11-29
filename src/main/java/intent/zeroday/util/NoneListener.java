package intent.zeroday.util;

import java.io.File;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.storage.IPlayerFileData;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;

public final class NoneListener implements ISaveHandler {
   

   @Override
   public void saveWorldInfo(WorldInfo worldInfo) {
   }

   @Override
   public void checkSessionLock() throws MinecraftException {
   }

   

   @Override
   public void flush() {
   }

   

   @Override
   public File getWorldDirectory() {
      return null;
   }

   @Override
   public void saveWorldInfoWithPlayer(WorldInfo worldInfo2, NBTTagCompound nbtTagCompound) {
   }

   @Override
   public IChunkLoader getChunkLoader(WorldProvider worldProvider) {
      return null;
   }

   @Override
   public WorldInfo loadWorldInfo() {
      return null;
   }

   @Override
   public String getWorldDirectoryName() {
      return "none";
   }

   @Override
   public File getMapFileFromName(String str) {
      return null;
   }

   @Override
   public IPlayerFileData getPlayerNBTManager() {
      return null;
   }
}
