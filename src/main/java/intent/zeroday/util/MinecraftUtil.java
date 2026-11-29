package intent.zeroday.util;
import intent.zeroday.ui.component.GuiBackViaMCP;


import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import viamcp.ProtocolCollection;

public final class MinecraftUtil {
   private static int count;
   private static Minecraft minecraft = Minecraft.getMinecraft();

   private static final void handleEntityPlayer(EntityPlayer player2, Entity entity2) {
      
      
      minecraft.thePlayer.swingItem();
      minecraft.playerController.processEntityPlayer(player2, entity2);
   }

   public static final void handleEntityPlayer2(EntityPlayer player3, Entity entity3) {
      
      
      
      
      if (GuiBackViaMCP.getGuiBackViaMCP().getOffsetPx() <= ProtocolCollection.resolveProtocolVersion(47).getVersion()) {
         handleEntityPlayer(player3, entity3);
         return;
      }

      handleEntityPlayer3(player3, entity3);
   }

   private static final void handleEntityPlayer3(EntityPlayer player4, Entity entity4) {
      
      
      minecraft.playerController.processEntityPlayer(player4, entity4);
      minecraft.thePlayer.swingItem();
   }

   public static final void updateMovingObjectPosition(MovingObjectPosition movingObjectPosition) {
      
      MovingObjectPosition movingObjectPosition2 = movingObjectPosition;
      if (movingObjectPosition == null) {
            return;
         }

         movingObjectPosition2 = movingObjectPosition;

      if (movingObjectPosition2.typeOfHit != MovingObjectType.ENTITY) {
         minecraft.thePlayer.swingItem();
      }
   }
}
