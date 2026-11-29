package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.render.Waypoints;
import intent.zeroday.module.impl.render.Waypoints$Vec3Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Vec3;

public final class WaypointsCommand extends Command {
   
   
   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "waypoints";
   }

   


   

   @Override
   public String getName() {
      return "waypoints";
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Manage waypoints";
   }

   

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      boolean enabled = textArr[0].equals("add");
      boolean condition;
      if (enabled) {
            Vec3 vec = Minecraft.getMinecraft().thePlayer.getPositionVector();
            condition = ((453) != 0);
            ZeroDayClient.computeObjectFromClass(Waypoints.class)
               .pingpointsofinterestforyouandyourteamList
               .add(new Waypoints$Vec3Entry(vec.xCoord, vec.yCoord, vec.zCoord, 0, Minecraft.getMinecraft().session.getUsername()));
            
            ZeroDayClient.updateString2("Added waypoint at your location");
         }

         condition = textArr[0].equals("clear");

      boolean enabled2 = (boolean)condition;
      boolean condition2;
      if (enabled2) {
            ZeroDayClient.computeObjectFromClass(Waypoints.class).pingpointsofinterestforyouandyourteamList.clear();
            condition2 = ((9634) != 0);
            
            ZeroDayClient.updateString2("Cleared waypoints");
         }

         condition2 = textArr[0].equals("help");

      if (condition2) {
         ZeroDayClient.updateString2(CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue() + "waypoints add | clear");
      }
   }
}
