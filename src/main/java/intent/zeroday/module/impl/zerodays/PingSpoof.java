package intent.zeroday.module.impl.zerodays;

import intent.zeroday.event.EventState;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.module.SpeedUtil;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;

public final class PingSpoof extends Module {
   private transient List<Packet<?>> visiblyloweryourpingforcombatbiasList;
   private transient TimerUtil timerUtil;
   public static boolean activeState;
   public transient NumberSetting delaySecSetting;

   public PingSpoof() {
      super("PingSpoof", "Visibly lower your ping for combat bias.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.visiblyloweryourpingforcombatbiasList = new CopyOnWriteArrayList<>();
      this.timerUtil = new TimerUtil();
      this.delaySecSetting = new NumberSetting("Delay (sec)", 10.0, 1.0, 30.0, 1.0, this);
      this.updateModuleStateTypeArray(Module$StateType.NCP, Module$StateType.GWEN);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      
      EventNetworkPacket eventNetworkPacket2 = eventNetworkPacket;
         if (eventNetworkPacket2.eventState != EventState.POST) {
            boolean matchesType = eventNetworkPacket.getPacket() instanceof C00PacketKeepAlive;
            if (matchesType && mc.thePlayer.isEntityAlive()) {
               this.visiblyloweryourpingforcombatbiasList.add(eventNetworkPacket.getPacket());
               eventNetworkPacket.setCancelled(true);
               this.resetState2();
            }

            boolean reached = this.timerUtil.hasReached((float)((1000.0) * this.delaySecSetting.getValue()));
            if (reached) {
               if (!this.visiblyloweryourpingforcombatbiasList.isEmpty()) {
                  int value = 0;
                  double amountD = SpeedUtil.transformDistance(Math.random() * (10.0), 1.0);

                  for (Packet packet : this.visiblyloweryourpingforcombatbiasList) {
                     double amountD2;
                     int value2 = (amountD2 = value - amountD) == 0.0 ? 0 : (amountD2 < 0.0 ? -1 : 1);
                     if (value2 < 0) {
                        value++;
                        mc.getNetHandler().getNetworkManager().processPacket2(packet);
                        this.resetState2();
                        this.visiblyloweryourpingforcombatbiasList.remove(packet);
                     }
                  }
               }

               mc.getNetHandler().getNetworkManager().processPacket2(new C00PacketKeepAlive(10000));
               this.resetState2();
               this.timerUtil.reset();
            }
         }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
