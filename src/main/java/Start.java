import java.util.Arrays;
import net.minecraft.client.main.Main;

public final class Start {
   
   
   
   

   

   public static final <T> T[] transformObjectArray(T[] tArr, T[] tArr2) {
      
      Object[] objArr = Arrays.copyOf(tArr, tArr.length + tArr2.length);
      
      System.arraycopy(tArr2, 0, objArr, tArr.length, tArr2.length);
      

      return (T[])objArr;
   }

   

   

   

   public static final void main(String[] textArr) {
      Updater.init();
      
      Main.main(
         transformObjectArray(new String[]{"--version", "mcp", "--accessToken", "0", "--assetsDir", "assets", "--assetIndex", "1.8", "--userProperties", "{}"}, textArr)
      );
      
      
   }
}
