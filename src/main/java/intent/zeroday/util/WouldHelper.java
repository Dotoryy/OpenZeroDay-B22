package intent.zeroday.util;
import baritone.api.utils.WaypointTag;

import java.util.stream.Collector;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.function.ToLongFunction;
import net.minecraft.util.BlockPos;
import java.io.DataInputStream;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.util.HashSet;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.LinkOption;
import java.util.Iterator;
import java.io.OutputStream;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public final class WouldHelper implements BlockPosApiUtil {
   private transient Map<WaypointTag, Set<BlockPosApi>> wouldSaveMap;
   private static long lastTimeMs;
   private transient Path path;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private synchronized void writeWaypointTag(WaypointTag waypointTag) {
      
      Path path2 = this.path.resolve(waypointTag.name().toLowerCase() + ".mp4");

      try {
         Throwable throwable = null;
         Throwable throwable2 = null;

         try {
            FileOutputStream fileOutputStream = new FileOutputStream(path2.toFile());

            try {
               BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);

               try {
                  DataOutputStream dataOutputStream = new DataOutputStream(bufferedOutputStream);

                  try {
                     dataOutputStream.writeLong(0x1C66747970L);
                     dataOutputStream.writeLong(this.wouldSaveMap.get(waypointTag).size());

                     for (BlockPosApi blockPosApi : this.wouldSaveMap.get(waypointTag)) {
                        dataOutputStream.writeUTF(blockPosApi.getNameText());
                        dataOutputStream.writeLong(blockPosApi.getLastTimeMs());
                        dataOutputStream.writeInt(blockPosApi.getBlockPos().getX());
                        dataOutputStream.writeInt(blockPosApi.getBlockPos().getY());
                        dataOutputStream.writeInt(blockPosApi.getBlockPos().getZ());
                     }
                  } finally {
                     try {
                        if (dataOutputStream != null) {
                           dataOutputStream.close();
                        }
                     } catch (RuntimeException runtimeException) { throw runtimeException; }
                  }
               } catch (Throwable err) {
                  throwable2 = err;
                  if (throwable == null) {
                     throwable = err;
                  } else {
                     try {
                        if (throwable != throwable2) {
                           throwable.addSuppressed(throwable2);
                        }
                     } catch (RuntimeException runtimeException2) { throw runtimeException2; }
                  }

                  try {
                     if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                     }
                  } catch (RuntimeException runtimeException3) { throw runtimeException3; }

                  throw throwable;
               }

               try {
                  if (bufferedOutputStream != null) {
                     bufferedOutputStream.close();
                  }
               } catch (RuntimeException runtimeException4) { throw runtimeException4; }
            } catch (Throwable err2) {
               throwable2 = err2;
               if (throwable == null) {
                  throwable = err2;
               } else {
                  try {
                     if (throwable != throwable2) {
                        throwable.addSuppressed(throwable2);
                     }
                  } catch (RuntimeException runtimeException5) { throw runtimeException5; }
               }

               try {
                  if (fileOutputStream != null) {
                     fileOutputStream.close();
                  }
               } catch (RuntimeException runtimeException6) { throw runtimeException6; }

               throw throwable;
            }

            try {
               if (fileOutputStream != null) {
                  fileOutputStream.close();
               }
            } catch (RuntimeException runtimeException7) { throw runtimeException7; }
         } catch (Throwable err3) {
            throwable2 = err3;
            if (throwable == null) {
               throwable = err3;
            } else {
               try {
                  if (throwable != throwable2) {
                     throwable.addSuppressed(throwable2);
                  }
               } catch (RuntimeException runtimeException8) { throw runtimeException8; }
            }

            if (throwable instanceof IOException) throw (IOException)throwable;
            throw $zdSneaky(throwable);
         }
      } catch (IOException ioException) {
         ioException.printStackTrace();
      }
   }

   public WouldHelper(Path path3) {
      
      
      this.path = path3;
      if (!Files.exists(path3)) {
         try {
            Files.createDirectories(path3);
         } catch (IOException ioException2) {
         }
      }

      System.out.println("Would save waypoints to " + path3);
      this.wouldSaveMap = new HashMap<>();
      this.updateState();
   }

   private void updateState() {
      
      
      WaypointTag[] waypointTagArray;
      int length = (waypointTagArray = WaypointTag.values()).length;

      for (int idx = 0; idx < length; idx++) {
         WaypointTag waypointTag = waypointTagArray[idx];
         this.writeWaypointTag2(waypointTag);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> RuntimeException $zdSneaky(Throwable t) throws E { throw (E)t; }

   private synchronized void writeWaypointTag2(final WaypointTag waypointTag) {
      
      
      this.wouldSaveMap.put(waypointTag, new HashSet<BlockPosApi>());
      final Path resolve = this.path.resolve(String.valueOf(waypointTag.name().toLowerCase()) + ".mp4");
      if (!Files.exists(resolve, new LinkOption[0])) {
         return;
      }
      try (final FileInputStream in = new FileInputStream(resolve.toFile());
           final BufferedInputStream in2 = new BufferedInputStream(in);
           final DataInputStream dataInputStream = new DataInputStream(in2)) {
         final long long1 = dataInputStream.readLong();
         if (long1 != 0x1C66747970L) {
            throw new IOException("Bad magic value " + long1);
         }
         long long2 = dataInputStream.readLong();
         while (long2-- > 0L) {
            this.wouldSaveMap.get(waypointTag).add((BlockPosApi)(new BlockPosApiHelper(dataInputStream.readUTF(), waypointTag, new BlockPos(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt()), dataInputStream.readLong())));
         }
      } catch (final IOException ex21) {
      }
   }

   @Override
   public void updateBlockPosApi(BlockPosApi blockPosApi2) {
      
      if (this.wouldSaveMap.get(blockPosApi2.getWaypointTag()).add(blockPosApi2)) {
         this.writeWaypointTag(blockPosApi2.getWaypointTag());
      }
   }

   @Override
   public BlockPosApi resolveBlockPosApi(WaypointTag waypointTag) {
      return this.wouldSaveMap.get(waypointTag).stream().min(Comparator.comparingLong((java.util.function.ToLongFunction<intent.zeroday.util.BlockPosApi>) WouldHelper::resolveTime)).orElse(null);
   }

   @Override
   public void updateBlockPosApi2(BlockPosApi blockPosApi3) {
      
      if (this.wouldSaveMap.get(blockPosApi3.getWaypointTag()).remove(blockPosApi3)) {
         this.writeWaypointTag(blockPosApi3.getWaypointTag());
      }
   }

   private static final long resolveTime(BlockPosApi blockPosApi4) {
      return -blockPosApi4.getLastTimeMs();
   }

   @Override
   public Set<BlockPosApi> getSet() {
      return this.wouldSaveMap.values().stream().flatMap(Collection::stream).collect(Collectors.toSet());
   }

   @Override
   public Set<BlockPosApi> resolveSet(WaypointTag waypointTag) {
      return Collections.unmodifiableSet(this.wouldSaveMap.get(waypointTag));
   }
}
