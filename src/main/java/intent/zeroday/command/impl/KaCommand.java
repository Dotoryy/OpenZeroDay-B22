package intent.zeroday.command.impl;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.Command;
import intent.zeroday.command.CommandManager;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.ui.component.GuiZeroUtil;

public final class KaCommand extends Command {
   
   
   

   

   

   @Override
   public void execute(String str, String[] textArr, String str2) throws Exception {
      
      
      
      boolean enabled = false;
      
      boolean enabled2 = textArr[0].equalsIgnoreCase("mode");
      boolean enabled3;
      if (enabled2) {
            if (textArr[1].equalsIgnoreCase("single")) {
               enabled = true;
               
               
               ((KillAura)ZeroDayClient.resolveModule("KillAura")).aACSetting.setMode("Single");
               
               
               ZeroDayClient.updateString2("KillAura Mode: Single");
               CommandManager.updateState2();
            }

            if (textArr[1].equalsIgnoreCase("switch")) {
               enabled = true;
               
               
               ((KillAura)ZeroDayClient.resolveModule("KillAura")).aACSetting.setMode("Switch");
               
               
               ZeroDayClient.updateString2("KillAura Mode: Switch");
               CommandManager.updateState2();
            }

            if (textArr[1].equalsIgnoreCase("tick")) {
               enabled = true;
               
               
               ((KillAura)ZeroDayClient.resolveModule("KillAura")).aACSetting.setMode("Tick");
               
               
               ZeroDayClient.updateString2("KillAura Mode: Tick");
               CommandManager.updateState2();
            }

            if (textArr[1].equalsIgnoreCase("aac")) {
               enabled = true;
               
               
               ((KillAura)ZeroDayClient.resolveModule("KillAura")).aACSetting.setMode("AAC");
               
               
               ZeroDayClient.updateString2("KillAura Mode: AAC");
               CommandManager.updateState2();
            }
         }

         enabled3 = textArr[0].equalsIgnoreCase("range");

      boolean enabled4 = enabled3;
      boolean enabled5;
      if (enabled4) {
            ((KillAura)ZeroDayClient.resolveModule("KillAura")).rangeSetting.setValue(Float.parseFloat(textArr[1]));
            enabled = true;
            ZeroDayClient.updateString2("KillAura Range: " + GuiZeroUtil.transformAngle(Float.parseFloat(textArr[1]), 1));
            CommandManager.updateState2();
         }

         enabled5 = textArr[0].equalsIgnoreCase("fov");

      boolean enabled6 = enabled5;
      boolean enabled7;
      if (enabled6) {
            ((KillAura)ZeroDayClient.resolveModule("KillAura")).fOVSetting.setValue(Integer.parseInt(textArr[1]));
            enabled = true;
            ZeroDayClient.updateString2("KillAura Fov: " + Integer.parseInt(textArr[1]));
            CommandManager.updateState2();
         }

         enabled7 = textArr[0].equalsIgnoreCase("ticksexisted");

      boolean enabled8 = enabled7;
      boolean enabled9;
      if (enabled8) {
            ((KillAura)ZeroDayClient.resolveModule("KillAura")).ticksExistedSetting.setValue(Integer.parseInt(textArr[1]));
            enabled = true;
            ZeroDayClient.updateString2("KillAura Ticksexisted: " + Integer.parseInt(textArr[1]));
            CommandManager.updateState2();
         }

         enabled9 = textArr[0].equalsIgnoreCase("invisibles");

      boolean enabled10 = enabled9;
      boolean enabled11;
      if (enabled10) {
            enabled = true;
            ((KillAura)ZeroDayClient.resolveModule("KillAura")).invisiblesSetting.toggle();
            ZeroDayClient.updateString2(
               "KillAura Invisibles: " + (((KillAura)ZeroDayClient.resolveModule("KillAura")).invisiblesSetting.isEnabled() ? "True" : "False")
            );
            CommandManager.updateState2();
         }

         enabled11 = textArr[0].equalsIgnoreCase("noswing");

      boolean enabled12 = enabled11;
      boolean enabled13;
      if (enabled12) {
            ((KillAura)ZeroDayClient.resolveModule("KillAura")).noSwingSetting.toggle();
            enabled = true;
            ZeroDayClient.updateString2(
               "KillAura NoSwing: " + (((KillAura)ZeroDayClient.resolveModule("KillAura")).noSwingSetting.isEnabled() ? "True" : "False")
            );
            CommandManager.updateState2();
         }

         enabled13 = textArr[0].equalsIgnoreCase("autoblock");

      boolean enabled14 = enabled13;
      boolean enabled15;
      if (enabled14) {
            ((KillAura)ZeroDayClient.resolveModule("KillAura")).autoBlockSetting.toggle();
            enabled = true;
            ZeroDayClient.updateString2(
               "KillAura AutoBlock: " + (((KillAura)ZeroDayClient.resolveModule("KillAura")).autoBlockSetting.isEnabled() ? "True" : "False")
            );
            CommandManager.updateState2();
         }

         enabled15 = textArr[0].equalsIgnoreCase("autodisable");

      boolean enabled16 = enabled15;
      boolean enabled17;
      if (enabled16) {
            enabled = true;
            ((KillAura)ZeroDayClient.resolveModule("KillAura")).autoDisableSetting.toggle();
            ZeroDayClient.updateString2(
               "KillAura AutoDisable: " + (((KillAura)ZeroDayClient.resolveModule("KillAura")).autoDisableSetting.isEnabled() ? "True" : "False")
            );
            CommandManager.updateState2();
         }

         enabled17 = textArr[0].equalsIgnoreCase("players");

      boolean enabled18 = enabled17;
      boolean enabled19;
      if (enabled18) {
            enabled = true;
            boolean enabled20 = ZeroDayClient.computeObjectFromClass(KillAura.class).neutralsSetting.canAcceptString2("Players");
            StringBuilder builder = new StringBuilder("KillAura Player: ");
            StringBuilder builder2;
            String str3;
            if (enabled20) {
               builder2 = builder;
               str3 = "True";
            } else {
               builder2 = builder;
               str3 = "False";
            }

            ZeroDayClient.updateString2(builder2.append(str3).toString());
            CommandManager.updateState2();
         }

         enabled19 = textArr[0].equalsIgnoreCase("monsters");

      boolean enabled21 = enabled19;
      boolean enabled22;
      if (enabled21) {
            enabled = true;
            boolean enabled23 = ZeroDayClient.computeObjectFromClass(KillAura.class).neutralsSetting.canAcceptString2("Monsters");
            StringBuilder builder3 = new StringBuilder("KillAura Monster: ");
            StringBuilder builder4;
            String str4;
            if (enabled23) {
               builder4 = builder3;
               str4 = "True";
            } else {
               builder4 = builder3;
               str4 = "False";
            }

            ZeroDayClient.updateString2(builder4.append(str4).toString());
            CommandManager.updateState2();
         }

         enabled22 = textArr[0].equalsIgnoreCase("animals");

      boolean enabled24 = enabled22;
      boolean enabled25;
      if (enabled24) {
            enabled = true;
            boolean enabled26 = ZeroDayClient.computeObjectFromClass(KillAura.class).neutralsSetting.canAcceptString2("Animals");
            StringBuilder builder5 = new StringBuilder("KillAura Animal: ");
            StringBuilder builder6;
            String str5;
            if (enabled26) {
               builder6 = builder5;
               str5 = "True";
            } else {
               builder6 = builder5;
               str5 = "False";
            }

            ZeroDayClient.updateString2(builder6.append(str5).toString());
            CommandManager.updateState2();
         }

         enabled25 = textArr[0].equalsIgnoreCase("corpses");

      boolean enabled27 = enabled25;
      boolean enabled28;
      if (enabled27) {
            enabled = true;
            ((KillAura)ZeroDayClient.resolveModule("KillAura")).deadSetting.toggle();
            ZeroDayClient.updateString2(
               "KillAura Corpses: " + (((KillAura)ZeroDayClient.resolveModule("KillAura")).deadSetting.isEnabled() ? "True" : "False")
            );
            CommandManager.updateState2();
         }

         enabled28 = textArr[0].equalsIgnoreCase("cracksize");

      boolean enabled29 = enabled28;
      boolean enabled30;
      if (enabled29) {
            enabled = false;
            
            
            ((KillAura)ZeroDayClient.resolveModule("KillAura")).cracksizeSetting.setValue(Float.parseFloat(textArr[1]));
            enabled = true;
            ZeroDayClient.updateString2("KillAura CrackSize: " + Float.parseFloat(textArr[1]));
            CommandManager.updateState2();
         }

         enabled30 = enabled;

      boolean enabled31 = enabled30;
      boolean enabled32;
      if (!enabled31) {
            ZeroDayClient.updateString2(
               "Usage: "
                  + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
                  + "ka <aps/range/randomization/nojumpattack/packetaim/cracksize/autoblock/autodisable/infinite/animal/player/monster/ticksexisted/noswing/fov/corpses> <value>"
            );
         }

         enabled32 = textArr[0].equalsIgnoreCase("help");

      if (enabled32) {
         ZeroDayClient.updateString2(
            "Usage: "
               + CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
               + "ka <aps/range/randomization/nojumpattack/packetaim/cracksize/autoblock/autodisable/infinite/animal/player/monster/ticksexisted/noswing/fov/corpses> <value>"
         );
      }
   }

   @Override
   public String getDescription(long timestampMs) {
      return "Change KillAura Settings";
   }

   @Override
   public String getName() {
      return "ka";
   }

   


   

   @Override
   public String getSyntax() {
      return CommandManager.helpCommandBlurHelper.prefixStringSetting.getValue()
         + "ka <aps/range/randomization/nojumpattack/packetaim/cracksize/autoblock/autodisable/infinite/animal/player/monster/ticksexisted/noswing/fov/corpses> <value>";
   }
}
