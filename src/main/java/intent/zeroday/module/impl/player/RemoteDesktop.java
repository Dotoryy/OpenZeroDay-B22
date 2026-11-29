package intent.zeroday.module.impl.player;

import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.StringSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.RemoteDesktopUpdateImage;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletHandler;

public final class RemoteDesktop extends Module {
   public transient StringSetting dSetting;
   public static String nameText = "";
   public static boolean activeState = false;
   transient Server server;
   public static List<Runnable> entries = new CopyOnWriteArrayList<>();
   public transient TimerUtil hostsawebpageonyourLANtoviewandcontrolZeroDayTimerUtil;

   public RemoteDesktop() {
      super("RemoteDesktop", "Hosts a webpage on your LAN to view and control ZeroDay.", 0, -13638656, Category.PLAYER);
      
      
      
      
      this.hostsawebpageonyourLANtoviewandcontrolZeroDayTimerUtil = new TimerUtil();
      this.dSetting = new StringSetting("Port", "1337", "[^\\d]", this);
      this.active12 = true;
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;

      try {
         this.server.stop();
         System.out.println("Shut down ZeroDay Remote Desktop Server.");
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }

   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft) {
      
      boolean empty = entries.isEmpty();
      if (!empty) {
            for (Runnable runnable : entries) {
               runnable.run();
               entries.remove(runnable);
            }
         }

         empty = this.hostsawebpageonyourLANtoviewandcontrolZeroDayTimerUtil.hasTimeElapsed(150L, true);

      if (empty) {
         RemoteDesktopUpdateImage.getString2();
      }
   }

   private void updateState2() {
      try {
         this.server = new Server(Integer.valueOf(this.dSetting.getValue()));
         ServletHandler servletHandler = new ServletHandler();
         this.server.setHandler(servletHandler);
         servletHandler.addServletWithMapping(RemoteDesktopUpdateImage.class, "/");
         this.server.start();
         this.server.join();
      } catch (Exception ex2) {
         ex2.printStackTrace();
      }
   }

   @Override
   public void onEnable() {
      
      activeState = true;
      
      if (this.server != null && this.server.isRunning()) {
            return;
         }

         System.out.println("Starting ZeroDay Remote Desktop Server.");

      new Thread(this::updateState2).start();
   }
}
