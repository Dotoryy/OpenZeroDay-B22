package intent.zeroday.module.impl.zerodays;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;

public final class Blink extends Module {
   private transient double targetY;
   private transient EntityOtherPlayerMP entityOtherPlayerMP;
   transient boolean onGround;
   private transient double targetZ;
   private transient List<Packet<?>> leavetheplayersinstancebehinduntildisableList;
   private transient double targetX;
   public static boolean activeState = false;

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      if (eventNetworkPacket.eventState != EventState.POST) {
         double amountD;
         int value = (amountD = this.targetX - ((-6900000.0))) == 0.0 ? 0 : (amountD < 0.0 ? -1 : 1);
         if (!((value) != 0)) {
            this.targetX = mc.thePlayer.posX;
            this.targetY = mc.thePlayer.posY;
            this.targetZ = mc.thePlayer.posZ;
            this.onGround = mc.thePlayer.onGround;
         }

         boolean matchesType = eventNetworkPacket.getPacket() instanceof C03PacketPlayer;
         if (matchesType) {
            boolean enabled;
            label32: {
               double deltaX;
               int value2 = (deltaX = mc.thePlayer.posX - mc.thePlayer.lastTickPosX) == 0.0 ? 0 : (deltaX < 0.0 ? -1 : 1);
               if (!((value2) != 0)) {
                  double deltaY;
                  int value3 = (deltaY = mc.thePlayer.posY - mc.thePlayer.lastTickPosY) == 0.0 ? 0 : (deltaY < 0.0 ? -1 : 1);
                  if (!((value3) != 0)) {
                     double deltaZ;
                     int value4 = (deltaZ = mc.thePlayer.posZ - mc.thePlayer.lastTickPosZ) == 0.0 ? 0 : (deltaZ < 0.0 ? -1 : 1);
                     if (!((value4) != 0)) {
                        enabled = false;
                        break label32;
                     }
                  }
               }

               enabled = true;
            }

            boolean enabled2 = enabled;
            boolean enabled3 = enabled2;
            if (!enabled3) {
               return;
            }

            this.leavetheplayersinstancebehinduntildisableList.add(eventNetworkPacket.getPacket());
            eventNetworkPacket.setPacket(new C04PacketPlayerPosition(this.targetX, this.targetY, this.targetZ, this.onGround));
            this.setDisplayName(String.valueOf(this.getName()) + " \u00a77" + this.leavetheplayersinstancebehinduntildisableList.size());
         }
      }
   }

   @Override
   public void onEnable() {
      
      
      
      activeState = true;
      if (mc.thePlayer != null) {
         this.targetX = mc.thePlayer.posX;
         this.targetY = mc.thePlayer.posY;
         this.targetZ = mc.thePlayer.posZ;
         this.onGround = mc.thePlayer.onGround;
         this.entityOtherPlayerMP = new EntityOtherPlayerMP(mc.theWorld, mc.thePlayer.getGameProfile());
         this.entityOtherPlayerMP.clonePlayer(mc.thePlayer, true);
         this.entityOtherPlayerMP.copyLocationAndAnglesFrom(mc.thePlayer);
         this.entityOtherPlayerMP.rotationYawHead = mc.thePlayer.rotationYawHead;
         mc.theWorld.addEntityToWorld(-69, this.entityOtherPlayerMP);
      }
   }

   @Override
   public void onDisable() {
      
      
      activeState = false;
      this.entityOtherPlayerMP = null;
      mc.theWorld.removeEntityFromWorld(-69);

      for (Packet packet : this.leavetheplayersinstancebehinduntildisableList) {
         mc.thePlayer.sendQueue.addToSendQueue(packet);
         this.resetState2();
      }

      this.leavetheplayersinstancebehinduntildisableList.clear();
      this.setDisplayName(this.getName());
      this.leavetheplayersinstancebehinduntildisableList.clear();
   }

   public Blink() {
      super("Blink", "Leave the players instance behind until disable.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.leavetheplayersinstancebehinduntildisableList = new ArrayList<>();
      this.targetX = (-6900000.0);
      this.targetY = (-6900000.0);
      this.targetZ = (-6900000.0);
      this.entityOtherPlayerMP = null;
      this.onGround = true;
      this.updateModuleStateTypeArray(Module$StateType.NCP);
      this.updateState13();
   }
}
