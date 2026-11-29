package intent.zeroday.util;
import baritone.api.utils.ContainerMemoryStore;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.item.ItemStack;

public final class EchestsHelper {
   private transient List<ItemStack> echestStoringList;
   private transient Path path;
   private static Map<Path, EchestsHelper> lookupMap = new HashMap<>();

   private static final synchronized EchestsHelper resolveEchestsHelper(Path path2, UUID uuiD) {
      
      return lookupMap.computeIfAbsent(path2.resolve("echests").resolve(uuiD.toString()), EchestsHelper::new);
   }

   public static final EchestsHelper resolveEchestsHelper2(Path path3, UUID uuiD2) {
      
      
      return resolveEchestsHelper(path3, uuiD2);
   }

   public static final void handleEchestsHelper(EchestsHelper echestsHelper, List list) {
      echestsHelper.echestStoringList = list;
   }

   public static final List resolveList(EchestsHelper echestsHelper2) {
      return echestsHelper2.echestStoringList;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public synchronized void syncStorage() {
      
      
      System.out.println("Saving");
      
      EchestsHelper echestsHelper3 = this;
      if (this.echestStoringList != null) {
         try {
            this.path.getParent().toFile().mkdir();
            Files.write(this.path, ContainerMemoryStore.resolveByteArray(this.echestStoringList));
         } catch (IOException ioException) {
            ioException.printStackTrace();
            System.out.println("CANNOT save echest =( =(");
         }
      }
   }

   private EchestsHelper(Path path4) {
      
      this.path = path4;
      System.out.println("Echest storing in " + path4);

      try {
         this.echestStoringList = ContainerMemoryStore.resolveList2(Files.readAllBytes(path4));
      } catch (IOException ioException2) {
         ioException2.printStackTrace();
         System.out.println("CANNOT read echest =( =(");
         this.echestStoringList = null;
      }
   }
}
