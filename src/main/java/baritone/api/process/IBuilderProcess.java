package baritone.api.process;
import intent.zeroday.util.EnumFacingAxisApi;


import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3i;

public interface IBuilderProcess extends IBaritoneProcess {
   String e = "schematics";

   void resetState3();

   void handleString(String str, EnumFacingAxisApi enumFacingAxisApi, Vec3i vec3i);

   boolean canAcceptString(String str, File file, Vec3i vec3i2);

   default boolean canAcceptString2(String str, BlockPos pos) {
      
      
      File file2 = new File(new File(Minecraft.getMinecraft().mcDataDir, e), str);
      return this.canAcceptString(str, file2, pos);
   }

   void handleBlockPos(BlockPos pos2, BlockPos pos3);

   void resetState2();
}
