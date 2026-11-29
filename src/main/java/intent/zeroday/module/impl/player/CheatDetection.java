package intent.zeroday.module.impl.player;

import com.google.common.collect.Lists;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import intent.zeroday.util.CheatDetectionHelper;
import intent.zeroday.util.CheatDetectionModeType;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.util.CheatDetectionVELOCITYHelper;
import intent.zeroday.util.CheatDetectionEntityPlayer;
import intent.zeroday.util.module.KillAuraEntityUtil;
import intent.zeroday.ui.component.GuiZeroUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.StringEscapeUtils;

public final class CheatDetection extends Module {
   
   
   transient int count;
   transient int count2;
   transient int count3;
   transient int count4;
   public transient CheatDetectionEntityPlayer cheatDetectionEntityPlayer;
   
   public static boolean activeState;
   public transient BooleanSetting ignoreTeamSetting;
   public transient BooleanSetting ignoreFriendsSetting;
   public transient BooleanSetting autoReportSetting;
   transient int detectotherplayerswhohackField;

   @Override
   public void onEnable() {
      activeState = true;
      this.cheatDetectionEntityPlayer.entries.clear();
   }

   public void handleEntityPlayer(EntityPlayer player2, CheatDetectionModeType cheatDetectionModeType) {
      
      
      
      
      
      
      
      if (player2.ticksExisted >= 120) {
         if (!this.cheatDetectionEntityPlayer.canAcceptEntityPlayer(player2)) {
            this.cheatDetectionEntityPlayer.entries.add(new CheatDetectionVELOCITYHelper(player2, new CheatDetectionHelper(cheatDetectionModeType)));
         } else if (this.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(player2).canAcceptCheatDetectionModeType(cheatDetectionModeType)) {
            this.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(player2).resolveCheatDetectionHelper(cheatDetectionModeType).resetState();
         } else {
            this.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(player2).updateCheatDetectionModeType(cheatDetectionModeType);
         }

         if (this.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(player2).isActive() && !this.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(player2).active) {
            this.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(player2).active = true;
            if (this.autoReportSetting.isEnabled()
               && KillAuraCubecraftUtil.isActive5()
               && !this.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(player2).getString().isEmpty()) {
               ZeroDayClient.updateString("/wdr " + player2.getName() + " " + this.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(player2).getString());
            }

            ZeroDayClient.updateString3(
               "\u00a7b[VL] "
                  + this.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(player2).getString2()
                  + " \u00a77"
                  + player2.getName()
                  + " confirmed hacker."
            );
            
            
            GuiZeroCustomUtil.handleString(
               "ZeroDay Cheat Detection",
               player2.getName() + " caught for " + this.cheatDetectionEntityPlayer.resolveCheatDetectionVELOCITYHelper(player2).getString2(),
               2000L,
               GuiZeroModeType.INFO
            );
         }
      }
   }

   public CheatDetection() {
      super("CheatDetection", "Detect other players who hack.", 0, -13638656, Category.PLAYER);
      
      
      
      this.detectotherplayerswhohackField = 0;
      this.count2 = 0;
      this.count = 0;
      this.count3 = 0;
      this.count4 = 0;
      this.cheatDetectionEntityPlayer = new CheatDetectionEntityPlayer();
      this.autoReportSetting = new BooleanSetting("AutoReport", false, this);
      this.ignoreTeamSetting = new BooleanSetting("Ignore Team", true, this);
      this.ignoreFriendsSetting = new BooleanSetting("Ignore Friends", true, this);
      this.updateState13();
   }

   public void updateChatComponent(IChatComponent iChatComponent) {
      
      
      
      
      
      if (this.isEnabled()) {
         if (mc.thePlayer != null) {
            String escapeJava = StringEscapeUtils.escapeJava(iChatComponent.getUnformattedText());
            String str = escapeJava.contains("\\u00") ? escapeJava.replace(escapeJava.split(" ")[0], "") : escapeJava;
            String str2 = str.startsWith(" ") ? str.replaceFirst(" ", "") : str;
            EntityPlayer player3 = null;
            int value = 0;
            EntityPlayer player4 = null;
            TreeMap treeMap = new TreeMap();

            for (EntityPlayer player5 : GuiPlayerTabOverlay.fetchList()) {
               if (player5 != null) {
                  if (str2.startsWith(player5.getName())) {
                     player3 = player5;
                     break;
                  }

                  if (str2.contains(player5.getName())) {
                     player4 = player5;
                     treeMap.put(str2.indexOf(player5.getName()), player5);
                     value++;
                  }
               }
            }

            if (value == 1) {
               player3 = player4;
            } else if (treeMap.size() > 0) {
               ArrayList newArrayList = Lists.newArrayList();

               for (Integer integer : (java.lang.Iterable<java.lang.Integer>) (java.lang.Iterable<?>) (treeMap.keySet())) {
                  newArrayList.add(String.valueOf(integer));
               }

               player3 = (EntityPlayer)treeMap.get(Integer.valueOf(this.resolveString(treeMap, newArrayList)));
            }

            if (player3 != null) {
               if (player3.getName().contains(mc.thePlayer.getName())) {
                  return;
               }

               if (GuiZeroGuiZero.canAcceptString(player3.getName()) && this.ignoreFriendsSetting.isEnabled()) {
                  return;
               }

               if (!KillAuraEntityUtil.canAcceptEntity(player3) && this.ignoreTeamSetting.isEnabled()) {
                  return;
               }

               if (!iChatComponent.getFormattedText().toLowerCase().contains(mc.thePlayer.getName())
                  && !iChatComponent.getFormattedText().toLowerCase().contains("quit")
                  && !iChatComponent.getFormattedText().toLowerCase().contains("death")
                  && !iChatComponent.getFormattedText().toLowerCase().contains("killed")
                  && !iChatComponent.getFormattedText().toLowerCase().contains("died")
                  && !iChatComponent.getFormattedText().toLowerCase().contains("fell")
                  && !iChatComponent.getFormattedText().toLowerCase().contains("void")
                  && (player3.isSprinting() || player3.isSneaking() || player3.isUsingItem())) {
                  this.handleEntityPlayer(player3, CheatDetectionModeType.CHATSPAM);
               }
            }
         }
      }
   }

   public void handleEntity(Entity entity2, Entity entity3) {
      
      
      
      if (this.isEnabled()) {
         if (mc.thePlayer != null) {
            if (!GuiZeroGuiZero.canAcceptString(entity2.getName()) || !this.ignoreFriendsSetting.isEnabled()) {
               if (KillAuraEntityUtil.canAcceptEntity(entity2) || !this.ignoreTeamSetting.isEnabled()) {
                  if (entity2 != null && entity3 != null) {
                     if (!entity2.getName().equals(mc.thePlayer.getName())) {
                        if (entity2 instanceof EntityPlayer) {
                           EntityPlayer player6 = (EntityPlayer)entity2;
                           player6.cheatDetectionHelperUtil.updateState();
                           float amountF = (float)(player6.cheatDetectionHelperUtil.getLastTimeMs() == 0L ? 0L : 1000L / player6.cheatDetectionHelperUtil.getLastTimeMs());
                           int value = Integer.valueOf(((KillAura)ZeroDayClient.resolveModule("KillAura")).resolveString2(player6));
                           if (player6.cheatDetectionHelperUtil.lastTimeMs == player6.cheatDetectionHelperUtil.lastTimeMs2 && amountF != 0.0F) {
                              int value2 = 0;

                              for (Long longVal : player6.cheatDetectionHelperUtil.entries) {
                                 if (longVal == player6.cheatDetectionHelperUtil.lastTimeMs) {
                                    value2++;
                                 }
                              }

                              if (value2 > 3) {
                                 this.handleEntityPlayer(player6, CheatDetectionModeType.KILLAURA_A);
                              }
                           }

                           double amountD = GuiZeroUtil.transformDistance(
                              player6.getDistance(player6.lastTickPosX, player6.posY, player6.lastTickPosZ) * Math.cos(Math.toRadians(player6.rotationYaw)), 3
                           );
                           double amountD2 = GuiZeroUtil.transformDistance(
                              player6.getDistance(player6.lastTickPosX, player6.posY, player6.lastTickPosZ) * Math.sin(Math.toRadians(player6.rotationYaw)), 3
                           );
                           if (amountF >= 4.0F
                              && player6.getDistanceToEntity(entity3) > 4.0 + value * (0.005)
                              && Math.abs(amountD2) > 0.2
                              && Math.abs(amountD) > 0.2
                              && entity3.hurtResistantTime != 0) {
                              this.handleEntityPlayer(player6, CheatDetectionModeType.KILLAURA_C);
                           }

                           if (player6.getDistanceToEntity(entity3) > 5.0 + value * (0.005) && entity3.hurtResistantTime != 0) {
                              this.handleEntityPlayer(player6, CheatDetectionModeType.KILLAURA_B);
                           }

                           if (Math.abs(player6.rotationYaw - player6.prevRotationYaw) > 50.0F && player6.swingProgress != 0.0F && entity3.hurtResistantTime != 0) {
                              this.handleEntityPlayer(player6, CheatDetectionModeType.KILLAURA_HEURISTICS);
                           }

                           if (Math.abs(amountD2) > 0.25 && Math.abs(amountD) > 0.25 && amountF >= 3.0F && entity3.hurtResistantTime != 0) {
                              this.handleEntityPlayer(player6, CheatDetectionModeType.KILLAURA_C);
                           }

                           player6.cheatDetectionHelperUtil.resetState();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   


   

   public void updateEntityPlayer(EntityPlayer player7) {
      
      
      if (this.isEnabled()) {
         if (KillAura.entityLivingBase2 != null) {
            if (player7.getName().equals(KillAura.entityLivingBase2.getName())) {
               return;
            }

            if (mc.pointedEntity != null && mc.pointedEntity.getName().equals(player7.getName())) {
               return;
            }
         }

         EntityPlayer player8 = null;

         for (EntityPlayer player9 : mc.theWorld.playerEntities) {
            if (player9.entityPlayer == player7) {
               player8 = player9;
            }
         }

         if (player8 != null) {
            if (player8.ticksExisted >= 20) {
               if (this.resolveDistance(player8) == 0.0 && player8.intValue5 == 0 && player8.posY == (int)player8.posY) {
                  this.handleEntityPlayer(player7, CheatDetectionModeType.CRITICALS_A);
               }
            }
         }
      }
   }

   

   public void handleIndex(int value, Entity entity4) {
      if (this.isEnabled()) {
         if (mc.thePlayer != null) {
            if (entity4 != null) {
               if (!entity4.getName().equals(mc.thePlayer.getName())) {
                  if (entity4 instanceof EntityPlayer) {
                     ;
                  }
               }
            }
         }
      }
   }

   private String resolveString(Map<Integer, EntityPlayer> map, List<String> list) {
      String str = null;
      int value = Integer.MAX_VALUE;

      for (String str2 : list) {
         int value2 = Integer.valueOf(str2);
         if (value2 < value) {
            value = value2;
            str = str2;
         }
      }

      return str;
   }

   @Override
   public void updateState() {
      
      
      
      
      
      
      
      if (this.isEnabled()) {
         for (Object target : mc.theWorld.loadedEntityList) {
            if (target instanceof EntityPlayer) {
               EntityPlayer player10 = (EntityPlayer)target;
               if (!player10.getName().equals(mc.thePlayer.getName())) {
                  if (GuiZeroGuiZero.canAcceptString(player10.getName()) && this.ignoreFriendsSetting.isEnabled()) {
                     return;
                  }

                  if (!KillAuraEntityUtil.canAcceptEntity(player10) && this.ignoreTeamSetting.isEnabled()) {
                     return;
                  }

                  if (player10.getHeldItem() != null && player10.getHeldItem().getItem() != null && player10.getHeldItem().getItem() instanceof ItemEnderPearl) {
                     player10.intValue8 = 20;
                  } else {
                     if (player10.getHeldItem() != null && player10.getHeldItem().getItem() != null && player10.getHeldItem().getItem() instanceof ItemArmor) {
                        player10.intValue6 = 10;
                     }

                     if (player10.intValue6 > 0) {
                        player10.intValue6--;
                     }

                     if (player10.isInvisible()) {
                        return;
                     }

                     int value = Integer.valueOf(((KillAura)ZeroDayClient.resolveModule("KillAura")).resolveString2(player10));
                     if (player10.getDistance(player10.lastTickPosX, player10.posY, player10.lastTickPosZ) > 0.7
                        && !player10.onGround
                        && player10.hurtResistantTime == 0
                        && player10.intValue5 > 5
                        && (NoFall.resolveAngle(player10) == 0.0F || NoFall.resolveAngle(player10) > 2.0F)
                        && Math.round(player10.lastTickPosY) <= player10.posY
                        && !player10.isPotionActive(Potion.moveSpeed)) {
                        this.handleEntityPlayer(player10, CheatDetectionModeType.FLY_A);
                     }

                     if (player10.intValue5 > 20
                        && player10.posY >= player10.lastTickPosY
                        && (NoFall.resolveAngle(player10) == 0.0F || NoFall.resolveAngle(player10) > 2.0F)
                        && !mc.theWorld.checkBlockCollision(player10.boundingBox.expand(0.05, 0.1, 0.05))
                        && player10.hurtResistantTime == 0
                        && Math.round(player10.lastTickPosY) <= player10.posY) {
                        this.handleEntityPlayer(player10, CheatDetectionModeType.FLY_C);
                     }

                     if (player10.getDistance(player10.lastTickPosX, player10.posY, player10.lastTickPosZ) > 0.6 + value * (0.015)
                        && player10.onGround
                        && player10.hurtResistantTime == 0
                        && !player10.isPotionActive(Potion.moveSpeed)) {
                        this.handleEntityPlayer(player10, CheatDetectionModeType.SPEED);
                     }

                     if (player10.hurtTime == 9) {
                        player10.enabledFlag4 = true;
                     }

                     if (mc.theWorld.checkBlockCollision(player10.boundingBox.expand(0.05, 0.0, 0.05))) {
                        player10.enabledFlag4 = false;
                     }

                     if (player10.hurtResistantTime > 6 && player10.hurtResistantTime < 12 && player10.lastTickPosY != player10.posY) {
                        player10.enabledFlag4 = false;
                     }

                     if (player10.intValue8 > 0) {
                        player10.enabledFlag4 = false;
                        player10.intValue8--;
                     }

                     if (player10.hurtResistantTime > 6 && player10.hurtResistantTime < 12 && (player10.lastTickPosX != player10.posX || player10.posZ != player10.lastTickPosZ)) {
                        player10.enabledFlag4 = false;
                     }

                     if (player10.hurtResistantTime < (value > 300 ? 1 : 6) && player10.enabledFlag4) {
                        this.handleEntityPlayer(player10, CheatDetectionModeType.VELOCITY);
                        player10.enabledFlag4 = false;
                     }

                     if (player10.isUsingItem() && player10.isSprinting() && player10.enabledFlag5) {
                        if (player10.intValue7 > 2) {
                           this.handleEntityPlayer(player10, CheatDetectionModeType.NOSLOW);
                        }

                        player10.intValue7++;
                     } else {
                        player10.intValue7 = 0;
                     }

                     player10.enabledFlag5 = player10.isUsingItem() && player10.isSprinting();
                     if (player10.isSneaking() && player10.isSprinting()) {
                        this.handleEntityPlayer(player10, CheatDetectionModeType.SNEAK);
                     }

                     if (this.resolveDistance(player10) > 3.0 && player10.onGround && player10.hurtResistantTime == 0) {
                        this.handleEntityPlayer(player10, CheatDetectionModeType.NOFALL);
                     }

                     if (player10.hurtResistantTime == 0
                        && !player10.onGround
                        && GuiZeroUtil.transformDistance(player10.lastTickPosY, 3) == GuiZeroUtil.transformDistance(player10.posY, 3)
                        && player10.intValue5 > 10
                        && (NoFall.resolveAngle(player10) == 0.0F || NoFall.resolveAngle(player10) > 2.0F)
                        && Math.round(player10.lastTickPosY) <= player10.posY) {
                        this.handleEntityPlayer(player10, CheatDetectionModeType.FLY_B);
                     }

                     double amountD = GuiZeroUtil.transformDistance(
                        player10.getDistance(player10.lastTickPosX, player10.posY, player10.lastTickPosZ) * Math.cos(Math.toRadians(player10.rotationYaw)), 3
                     );
                     double amountD2 = GuiZeroUtil.transformDistance(
                        player10.getDistance(player10.lastTickPosX, player10.posY, player10.lastTickPosZ) * Math.sin(Math.toRadians(player10.rotationYaw)), 3
                     );
                     if (!(Math.abs(amountD2) > 0.4) && !(Math.abs(amountD) > 0.4)) {
                     }

                     if (GuiZeroUtil.transformDistance(GuiZeroUtil.transformDistance(player10.lastTickPosY, 3) - (int)player10.lastTickPosY, 3) == 0.094
                           && GuiZeroUtil.transformDistance(GuiZeroUtil.transformDistance(player10.posY, 3) - (int)player10.posY, 3) == 0.125
                        || GuiZeroUtil.transformDistance(GuiZeroUtil.transformDistance(player10.lastTickPosY, 3) - (int)player10.lastTickPosY, 3) == 0.125
                           && GuiZeroUtil.transformDistance(GuiZeroUtil.transformDistance(player10.posY, 3) - (int)player10.posY, 3) == 0.083) {
                        ZeroDayClient.updateString3("\u00a7b[VL] Criticals-B \u00a77" + player10.getName() + " added to hacker list. ");
                     }

                     if (mc.theWorld.checkBlockCollision(player10.boundingBox.expand(0.5, 0.5, 0.5))) {
                        player10.doubleValue4 = player10.posY;
                        player10.intValue5 = 0;
                     } else {
                        if (player10.posY > player10.doubleValue4) {
                           player10.doubleValue4 = player10.posY;
                        }

                        player10.intValue5++;
                     }
                  }
               }
            }
         }
      }
   }

   public double resolveDistance(EntityPlayer player11) {
      return player11.doubleValue4 > player11.posY ? player11.doubleValue4 - player11.posY : 0.0;
   }

   

   @Override
   public void onDisable() {
      activeState = false;
   }

   public void handleEntityOtherPlayerMP(EntityOtherPlayerMP entityOtherPlayerMP, int value, ItemStack stack) {
      
      
      
      
      if (this.isEnabled()) {
         if (!entityOtherPlayerMP.getName().equals(mc.thePlayer.getName())) {
            if (!GuiZeroGuiZero.canAcceptString(entityOtherPlayerMP.getName()) || !this.ignoreFriendsSetting.isEnabled()) {
               if (KillAuraEntityUtil.canAcceptEntity(entityOtherPlayerMP) || !this.ignoreTeamSetting.isEnabled()) {
                  if (!KillAuraCubecraftUtil.isActive5()) {
                     if (entityOtherPlayerMP.getHeldItem() == null || entityOtherPlayerMP.getHeldItem().getItem() == null || !(entityOtherPlayerMP.getHeldItem().getItem() instanceof ItemArmor)) {
                        if (!entityOtherPlayerMP.isInvisible()) {
                           if (entityOtherPlayerMP.intValue <= 0) {
                              if (!entityOtherPlayerMP.isSprinting() && !entityOtherPlayerMP.isUsingItem()) {
                                 entityOtherPlayerMP.isSneaking();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
