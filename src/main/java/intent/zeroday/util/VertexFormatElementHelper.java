package intent.zeroday.util;
import intent.zeroday.ui.component.GuiZeroBlockingHelper;
import intent.zeroday.ui.component.GuiZeroClientUtil;
import intent.zeroday.ui.component.GuiZeroEatingHelper;
import intent.zeroday.ui.component.GuiZeroFallHelper;
import intent.zeroday.ui.component.GuiZeroGroundHelper;
import intent.zeroday.ui.component.GuiZeroGroundUtil;
import intent.zeroday.ui.component.GuiZeroHelperHandler;
import intent.zeroday.ui.component.GuiZeroJumpUtil;
import intent.zeroday.ui.component.GuiZeroKeybindHelper;
import intent.zeroday.ui.component.GuiZeroMinecraftHelper;
import intent.zeroday.ui.component.GuiZeroMotionHelper;
import intent.zeroday.ui.component.GuiZeroMotionUtil;
import intent.zeroday.ui.component.GuiZeroMovingHelper;
import intent.zeroday.ui.component.GuiZeroSolidHelper;
import intent.zeroday.ui.component.GuiZeroSpeedHelper;
import intent.zeroday.ui.component.GuiZeroTimerHelper;
import intent.zeroday.ui.component.GuiZeroTouchingHelper;


import com.google.common.collect.Lists;
import com.google.common.io.Files;
import intent.zeroday.ZeroDayClient;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.FilenameUtils;

public final class VertexFormatElementHelper {
   public static final ShaderPackParserExt resolveShaderPackParserExt(String str) {
      
      if (str.equals("=")) {
         return ShaderPackParserExt.STATE_5;
      } else if (str.equals("<")) {
         return ShaderPackParserExt.STATE_4;
      } else if (str.equals(">")) {
         return ShaderPackParserExt.STATE_2;
      } else if (str.equals("<=")) {
         return ShaderPackParserExt.STATE_1;
      } else {
         return str.equals("=>") ? ShaderPackParserExt.STATE_3 : ShaderPackParserExt.STATE_5;
      }
   }

   public static final void updateState() {
      ThreadEntry threadEntry = new ThreadEntry();
      threadEntry.start();
   }

   public static final List resolveList(GuiZeroHelperHandler guiZeroHelperHandler) {
      
      ArrayList newArrayList = Lists.newArrayList();

      for (GuiZeroClientUtil guiZeroClientUtil : guiZeroHelperHandler.copyOnWriteArrayList) {
         String str = "Action:" + guiZeroClientUtil.getLabelText();
         if (guiZeroClientUtil instanceof VertexFormatElementExt) {
            VertexFormatElementExt vertexFormatElementExt = (VertexFormatElementExt)guiZeroClientUtil;
            str = str + ":" + vertexFormatElementExt.getDistance() + ":" + vertexFormatElementExt.getDistance2() + ":" + vertexFormatElementExt.getDistance3();
         }

         if (guiZeroClientUtil instanceof GuiZeroMotionHelper) {
            GuiZeroMotionHelper guiZeroMotionHelper = (GuiZeroMotionHelper)guiZeroClientUtil;
            str = str + ":" + guiZeroMotionHelper.getDistance3() + ":" + guiZeroMotionHelper.getDistance() + ":" + guiZeroMotionHelper.getDistance2();
         }

         if (guiZeroClientUtil instanceof GuiZeroKeybindHelper) {
            GuiZeroKeybindHelper guiZeroKeybindHelper = (GuiZeroKeybindHelper)guiZeroClientUtil;
            str = str + ":" + guiZeroKeybindHelper.getIndex() + ":" + guiZeroKeybindHelper.isActive();
         }

         if (guiZeroClientUtil instanceof GuiZeroSpeedHelper) {
            GuiZeroSpeedHelper guiZeroSpeedHelper = (GuiZeroSpeedHelper)guiZeroClientUtil;
            str = str + ":" + guiZeroSpeedHelper.getDistance();
         }

         if (guiZeroClientUtil instanceof GuiZeroJumpUtil) {
            GuiZeroJumpUtil guiZeroJumpUtil = (GuiZeroJumpUtil)guiZeroClientUtil;
         }

         if (guiZeroClientUtil instanceof EntityExt) {
            EntityExt entityExt = (EntityExt)guiZeroClientUtil;
            str = str + ":" + entityExt.getDistance() + ":" + entityExt.getDistance2();
         }

         if (guiZeroClientUtil instanceof GuiZeroGroundHelper) {
            GuiZeroGroundHelper guiZeroGroundHelper = (GuiZeroGroundHelper)guiZeroClientUtil;
            str = str + ":" + guiZeroGroundHelper.isActive();
         }

         if (guiZeroClientUtil instanceof GuiZeroTimerHelper) {
            GuiZeroTimerHelper guiZeroTimerHelper = (GuiZeroTimerHelper)guiZeroClientUtil;
            str = str + ":" + guiZeroTimerHelper.getDistance();
         }

         str = str + ":" + (guiZeroClientUtil.expanded ? "!" : "") + "Condition";
         int value = 0;

         for (GuiZeroMinecraftHelper guiZeroMinecraftHelper : guiZeroClientUtil.copyOnWriteArrayList) {
            if (value == 0) {
               str = str + ":";
            }

            str = str + (value > 0 ? "," : "") + guiZeroMinecraftHelper.tRUE;
            if (guiZeroMinecraftHelper instanceof GuiZeroMovingHelper) {
               GuiZeroMovingHelper guiZeroMovingHelper = (GuiZeroMovingHelper)guiZeroMinecraftHelper;
               str = str + "*" + guiZeroMovingHelper.isActive();
               value++;
            }

            if (guiZeroMinecraftHelper instanceof GuiZeroGroundUtil) {
               GuiZeroGroundUtil guiZeroGroundUtil = (GuiZeroGroundUtil)guiZeroMinecraftHelper;
               str = str + "*" + guiZeroGroundUtil.isActive();
               value++;
            }

            if (guiZeroMinecraftHelper instanceof GuiZeroFallHelper) {
               GuiZeroFallHelper guiZeroFallHelper = (GuiZeroFallHelper)guiZeroMinecraftHelper;
               str = str + "*" + guiZeroFallHelper.getDistance() + "*" + guiZeroFallHelper.shaderPackParserExt.nameText;
               value++;
            }

            if (guiZeroMinecraftHelper instanceof GuiZeroMotionUtil) {
               GuiZeroMotionUtil guiZeroMotionUtil = (GuiZeroMotionUtil)guiZeroMinecraftHelper;
               str = str + "*" + guiZeroMotionUtil.getDistance() + "*" + guiZeroMotionUtil.shaderPackParserExt.nameText;
               value++;
            }

            if (guiZeroMinecraftHelper instanceof GuiZeroTouchingHelper) {
               GuiZeroTouchingHelper guiZeroTouchingHelper = (GuiZeroTouchingHelper)guiZeroMinecraftHelper;
               str = str + "*" + guiZeroTouchingHelper.isActive();
               value++;
            }

            if (guiZeroMinecraftHelper instanceof GuiZeroSolidHelper) {
               GuiZeroSolidHelper guiZeroSolidHelper = (GuiZeroSolidHelper)guiZeroMinecraftHelper;
               str = str + "*" + guiZeroSolidHelper.isActive();
               value++;
            }
         }

         newArrayList.add(str);
      }

      return newArrayList;
   }

   public static final GuiZeroHelperHandler resolveGuiZeroHelperHandler(File file) {
      
      
      
      
      
      
      
      
      
      
      
      
      GuiZeroHelperHandler guiZeroHelperHandler2 = new GuiZeroHelperHandler(FilenameUtils.removeExtension(file.getName()), file.lastModified() / 1000L);

      for (String str : GuiFalseZeroDevelop.resolveList(file)) {
         GuiZeroGroundHelper guiZeroGroundHelper2 = null;
         if (str.startsWith("Action")) {
            if (str.split(":")[1].equals("Position")) {
               boolean enabled = false;
               ArrayList newArrayList = Lists.newArrayList();
               double amountD = Double.valueOf(str.split(":")[2]);
               double amountD2 = Double.valueOf(str.split(":")[3]);
               double amountD3 = Double.valueOf(str.split(":")[4]);
               if (str.split(":").length > 5) {
                  if (str.split(":")[5].equals("Condition")) {
                     enabled = false;
                  } else if (str.split(":")[5].equals("!Condition")) {
                     enabled = true;
                  }
               }

               if (str.split(":").length > 6) {
                  String str2 = str.split(":")[6];
                  String[] textArr;
                  int length = (textArr = str2.split(",")).length;

                  for (int idx = 0; idx < length; idx++) {
                     String str3 = textArr[idx];
                     String str4 = str3.split("\\*")[0];
                     String str5 = str3.split("\\*")[1];
                     handleList(newArrayList, str3, str4, str5);
                  }
               }

               if (newArrayList.isEmpty()) {
                  newArrayList.add(new GuiZeroMinecraftHelper());
               }

               VertexFormatElementExt vertexFormatElementExt2 = null;
               double amountD4 = amountD3;
               double amountD5 = amountD2;
               double amountD6 = amountD;
               VertexFormatElementExt vertexFormatElementExt3 = vertexFormatElementExt2;
               VertexFormatElementExt vertexFormatElementExt4 = vertexFormatElementExt2;
               VertexFormatElementExt vertexFormatElementExt5;
               double amountD7;
               double amountD8;
               double amountD9;
               if (enabled) {
                  vertexFormatElementExt2 = vertexFormatElementExt4;
                  vertexFormatElementExt5 = vertexFormatElementExt3;
                  amountD7 = amountD6;
                  amountD8 = amountD5;
                  amountD9 = amountD4;
               } else {
                  vertexFormatElementExt2 = vertexFormatElementExt4;
                  vertexFormatElementExt5 = vertexFormatElementExt3;
                  amountD7 = amountD6;
                  amountD8 = amountD5;
                  amountD9 = amountD4;
               }

               vertexFormatElementExt2 = new VertexFormatElementExt(amountD7, amountD8, amountD9, (GuiZeroMinecraftHelper[])(newArrayList.toArray(new GuiZeroMinecraftHelper[newArrayList.size()])));
               VertexFormatElementExt vertexFormatElementExt6 = vertexFormatElementExt2;
               vertexFormatElementExt6.setExpanded(enabled);
               guiZeroHelperHandler2.copyOnWriteArrayList.add(vertexFormatElementExt6);
            }

            if (str.split(":")[1].equals("Motion")) {
               boolean enabled2 = false;
               ArrayList newArrayList2 = Lists.newArrayList();
               double amountD10 = Double.valueOf(str.split(":")[2]);
               double amountD11 = Double.valueOf(str.split(":")[3]);
               double amountD12 = Double.valueOf(str.split(":")[4]);
               if (str.split(":").length > 5) {
                  if (str.split(":")[5].equals("Condition")) {
                     enabled2 = false;
                  } else if (str.split(":")[5].equals("!Condition")) {
                     enabled2 = true;
                  }
               }

               if (str.split(":").length > 6) {
                  String str6 = str.split(":")[6];
                  String[] textArr2;
                  int length2 = (textArr2 = str6.split(",")).length;

                  for (int idx2 = 0; idx2 < length2; idx2++) {
                     String str7 = textArr2[idx2];
                     String str8 = str7.split("\\*")[0];
                     String str9 = str7.split("\\*")[1];
                     handleList(newArrayList2, str7, str8, str9);
                  }
               }

               if (newArrayList2.isEmpty()) {
                  newArrayList2.add(new GuiZeroMinecraftHelper());
               }

               GuiZeroMotionHelper guiZeroMotionHelper2 = null;
               double amountD13 = amountD12;
               double amountD14 = amountD11;
               double amountD15 = amountD10;
               GuiZeroMotionHelper guiZeroMotionHelper3 = guiZeroMotionHelper2;
               GuiZeroMotionHelper guiZeroMotionHelper4 = guiZeroMotionHelper2;
               GuiZeroMotionHelper guiZeroMotionHelper5;
               double amountD16;
               double amountD17;
               double amountD18;
               if (enabled2) {
                  guiZeroMotionHelper2 = guiZeroMotionHelper4;
                  guiZeroMotionHelper5 = guiZeroMotionHelper3;
                  amountD16 = amountD15;
                  amountD17 = amountD14;
                  amountD18 = amountD13;
               } else {
                  guiZeroMotionHelper2 = guiZeroMotionHelper4;
                  guiZeroMotionHelper5 = guiZeroMotionHelper3;
                  amountD16 = amountD15;
                  amountD17 = amountD14;
                  amountD18 = amountD13;
               }

               guiZeroMotionHelper2 = new GuiZeroMotionHelper(amountD16, amountD17, amountD18, (GuiZeroMinecraftHelper[])(newArrayList2.toArray(new GuiZeroMinecraftHelper[newArrayList2.size()])));
               GuiZeroMotionHelper guiZeroMotionHelper6 = guiZeroMotionHelper2;
               guiZeroMotionHelper6.setExpanded(enabled2);
               guiZeroHelperHandler2.copyOnWriteArrayList.add(guiZeroMotionHelper6);
            }

            if (str.split(":")[1].equals("Keybind State")) {
               boolean enabled3 = false;
               ArrayList newArrayList3 = Lists.newArrayList();
               int value = Double.valueOf(str.split(":")[2]).intValue();
               boolean condition = Double.valueOf(str.split(":")[3]) != 0.0;
               if (str.split(":").length > 4) {
                  if (str.split(":")[4].equals("Condition")) {
                     enabled3 = false;
                  } else if (str.split(":")[4].equals("!Condition")) {
                     enabled3 = true;
                  }
               }

               if (str.split(":").length > 5) {
                  String str10 = str.split(":")[5];
                  String[] textArr3;
                  int length3 = (textArr3 = str10.split(",")).length;

                  for (int idx3 = 0; idx3 < length3; idx3++) {
                     String str11 = textArr3[idx3];
                     String str12 = str11.split("\\*")[0];
                     String str13 = str11.split("\\*")[1];
                     handleList(newArrayList3, str11, str12, str13);
                  }
               }

               if (newArrayList3.isEmpty()) {
                  newArrayList3.add(new GuiZeroMinecraftHelper());
               }

               GuiZeroKeybindHelper guiZeroKeybindHelper2 = null;
               boolean enabled4 = condition;
               int value2 = value;
               GuiZeroKeybindHelper guiZeroKeybindHelper3 = guiZeroKeybindHelper2;
               GuiZeroKeybindHelper guiZeroKeybindHelper4 = guiZeroKeybindHelper2;
               GuiZeroKeybindHelper guiZeroKeybindHelper5;
               int value3;
               boolean enabled5;
               if (enabled3) {
                  guiZeroKeybindHelper2 = guiZeroKeybindHelper4;
                  guiZeroKeybindHelper5 = guiZeroKeybindHelper3;
                  value3 = value2;
                  enabled5 = enabled4;
               } else {
                  guiZeroKeybindHelper2 = guiZeroKeybindHelper4;
                  guiZeroKeybindHelper5 = guiZeroKeybindHelper3;
                  value3 = value2;
                  enabled5 = enabled4;
               }

               guiZeroKeybindHelper2 = new GuiZeroKeybindHelper(value3, enabled5, (GuiZeroMinecraftHelper[])(newArrayList3.toArray(new GuiZeroMinecraftHelper[newArrayList3.size()])));
               GuiZeroKeybindHelper guiZeroKeybindHelper6 = guiZeroKeybindHelper2;
               guiZeroKeybindHelper6.setExpanded(enabled3);
               guiZeroHelperHandler2.copyOnWriteArrayList.add(guiZeroKeybindHelper6);
            }

            if (str.split(":")[1].equals("Speed")) {
               boolean enabled6 = false;
               ArrayList newArrayList4 = Lists.newArrayList();
               double amountD19 = Double.valueOf(str.split(":")[2]);
               if (str.split(":").length > 3) {
                  if (str.split(":")[3].equals("Condition")) {
                     enabled6 = false;
                  } else if (str.split(":")[3].equals("!Condition")) {
                     enabled6 = true;
                  }
               }

               if (str.split(":").length > 4) {
                  String str14 = str.split(":")[4];
                  String[] textArr4;
                  int length4 = (textArr4 = str14.split(",")).length;

                  for (int idx4 = 0; idx4 < length4; idx4++) {
                     String str15 = textArr4[idx4];
                     String str16 = str15.split("\\*")[0];
                     String str17 = str15.split("\\*")[1];
                     handleList(newArrayList4, str15, str16, str17);
                  }
               }

               if (newArrayList4.isEmpty()) {
                  newArrayList4.add(new GuiZeroMinecraftHelper());
               }

               GuiZeroSpeedHelper guiZeroSpeedHelper2 = null;
               double amountD20 = amountD19;
               GuiZeroSpeedHelper guiZeroSpeedHelper3 = guiZeroSpeedHelper2;
               GuiZeroSpeedHelper guiZeroSpeedHelper4 = guiZeroSpeedHelper2;
               GuiZeroSpeedHelper guiZeroSpeedHelper5;
               double amountD21;
               if (enabled6) {
                  guiZeroSpeedHelper2 = guiZeroSpeedHelper4;
                  guiZeroSpeedHelper5 = guiZeroSpeedHelper3;
                  amountD21 = amountD20;
               } else {
                  guiZeroSpeedHelper2 = guiZeroSpeedHelper4;
                  guiZeroSpeedHelper5 = guiZeroSpeedHelper3;
                  amountD21 = amountD20;
               }

               guiZeroSpeedHelper2 = new GuiZeroSpeedHelper(amountD21, (GuiZeroMinecraftHelper[])(newArrayList4.toArray(new GuiZeroMinecraftHelper[newArrayList4.size()])));
               GuiZeroSpeedHelper guiZeroSpeedHelper6 = guiZeroSpeedHelper2;
               guiZeroSpeedHelper6.setExpanded(enabled6);
               guiZeroHelperHandler2.copyOnWriteArrayList.add(guiZeroSpeedHelper6);
            }

            if (str.split(":")[1].equals("Jump")) {
               boolean enabled7 = false;
               ArrayList newArrayList5 = Lists.newArrayList();
               if (str.split(":").length > 2) {
                  if (str.split(":")[2].equals("Condition")) {
                     enabled7 = false;
                  } else if (str.split(":")[2].equals("!Condition")) {
                     enabled7 = true;
                  }
               }

               if (str.split(":").length > 3) {
                  String str18 = str.split(":")[3];
                  String[] textArr5;
                  int length5 = (textArr5 = str18.split(",")).length;

                  for (int idx5 = 0; idx5 < length5; idx5++) {
                     String str19 = textArr5[idx5];
                     String str20 = str19.split("\\*")[0];
                     handleList(newArrayList5, str19, str20, null);
                  }
               }

               if (newArrayList5.isEmpty()) {
                  newArrayList5.add(new GuiZeroMinecraftHelper());
               }

               GuiZeroJumpUtil guiZeroJumpUtil2;
               GuiZeroJumpUtil guiZeroJumpUtil3 = guiZeroJumpUtil2 = null;
               GuiZeroJumpUtil guiZeroJumpUtil4;
               GuiZeroJumpUtil guiZeroJumpUtil5;
               if (enabled7) {
                  guiZeroJumpUtil4 = guiZeroJumpUtil3;
                  guiZeroJumpUtil5 = guiZeroJumpUtil2;
               } else {
                  guiZeroJumpUtil4 = guiZeroJumpUtil3;
                  guiZeroJumpUtil5 = guiZeroJumpUtil2;
               }

               guiZeroJumpUtil4 = new GuiZeroJumpUtil((GuiZeroMinecraftHelper[])(newArrayList5.toArray(new GuiZeroMinecraftHelper[newArrayList5.size()])));
               GuiZeroJumpUtil guiZeroJumpUtil6 = guiZeroJumpUtil4;
               guiZeroJumpUtil6.setExpanded(enabled7);
               guiZeroHelperHandler2.copyOnWriteArrayList.add(guiZeroJumpUtil6);
            }

            if (str.split(":")[1].equals("Rotation")) {
               boolean enabled8 = false;
               ArrayList newArrayList6 = Lists.newArrayList();
               double amountD22 = Double.valueOf(str.split(":")[2]);
               double amountD23 = Double.valueOf(str.split(":")[3]);
               if (str.split(":").length > 4) {
                  if (str.split(":")[4].equals("Condition")) {
                     enabled8 = false;
                  } else if (str.split(":")[4].equals("!Condition")) {
                     enabled8 = true;
                  }
               }

               if (str.split(":").length > 5) {
                  String str21 = str.split(":")[5];
                  String[] textArr6;
                  int length6 = (textArr6 = str21.split(",")).length;

                  for (int idx6 = 0; idx6 < length6; idx6++) {
                     String str22 = textArr6[idx6];
                     String str23 = str22.split("\\*")[0];
                     String str24 = str22.split("\\*")[1];
                     handleList(newArrayList6, str22, str23, str24);
                  }
               }

               if (newArrayList6.isEmpty()) {
                  newArrayList6.add(new GuiZeroMinecraftHelper());
               }

               EntityExt entityExt2 = null;
               double amountD24 = amountD23;
               double amountD25 = amountD22;
               EntityExt entityExt3 = entityExt2;
               EntityExt entityExt4 = entityExt2;
               EntityExt entityExt5;
               double amountD26;
               double amountD27;
               if (enabled8) {
                  entityExt2 = entityExt4;
                  entityExt5 = entityExt3;
                  amountD26 = amountD25;
                  amountD27 = amountD24;
               } else {
                  entityExt2 = entityExt4;
                  entityExt5 = entityExt3;
                  amountD26 = amountD25;
                  amountD27 = amountD24;
               }

               entityExt2 = new EntityExt(amountD26, amountD27, (GuiZeroMinecraftHelper[])(newArrayList6.toArray(new GuiZeroMinecraftHelper[newArrayList6.size()])));
               EntityExt entityExt6 = entityExt2;
               entityExt6.setExpanded(enabled8);
               guiZeroHelperHandler2.copyOnWriteArrayList.add(entityExt6);
            }

            if (str.split(":")[1].equals("Ground State")) {
               boolean enabled9 = false;
               ArrayList newArrayList7 = Lists.newArrayList();
               boolean condition2 = Integer.valueOf(str.split(":")[2]) != 0;
               if (str.split(":").length > 3) {
                  if (str.split(":")[3].equals("Condition")) {
                     enabled9 = false;
                  } else if (str.split(":")[3].equals("!Condition")) {
                     enabled9 = true;
                  }
               }

               if (str.split(":").length > 4) {
                  String str25 = str.split(":")[4];
                  String[] textArr7;
                  int length7 = (textArr7 = str25.split(",")).length;

                  for (int idx7 = 0; idx7 < length7; idx7++) {
                     String str26 = textArr7[idx7];
                     String str27 = str26.split("\\*")[0];
                     String str28 = str26.split("\\*")[1];
                     handleList(newArrayList7, str26, str27, str28);
                  }
               }

               if (newArrayList7.isEmpty()) {
                  newArrayList7.add(new GuiZeroMinecraftHelper());
               }

               GuiZeroGroundHelper guiZeroGroundHelper3 = null;
               boolean enabled10 = condition2;
               GuiZeroGroundHelper guiZeroGroundHelper4 = guiZeroGroundHelper3;
               GuiZeroGroundHelper guiZeroGroundHelper5 = guiZeroGroundHelper3;
               GuiZeroGroundHelper guiZeroGroundHelper6;
               boolean enabled11;
               if (enabled9) {
                  guiZeroGroundHelper3 = guiZeroGroundHelper5;
                  guiZeroGroundHelper6 = guiZeroGroundHelper4;
                  enabled11 = enabled10;
               } else {
                  guiZeroGroundHelper3 = guiZeroGroundHelper5;
                  guiZeroGroundHelper6 = guiZeroGroundHelper4;
                  enabled11 = enabled10;
               }

               guiZeroGroundHelper3 = new GuiZeroGroundHelper(enabled11, (GuiZeroMinecraftHelper[])(newArrayList7.toArray(new GuiZeroMinecraftHelper[newArrayList7.size()])));
               GuiZeroGroundHelper guiZeroGroundHelper7 = guiZeroGroundHelper3;
               guiZeroGroundHelper7.setExpanded(enabled9);
               guiZeroHelperHandler2.copyOnWriteArrayList.add(guiZeroGroundHelper7);
               guiZeroGroundHelper2 = guiZeroGroundHelper7;
            }

            if (str.split(":")[1].equals("Timer Speed")) {
               boolean enabled12 = false;
               ArrayList newArrayList8 = Lists.newArrayList();
               double amountD28 = Double.valueOf(str.split(":")[2]);
               if (str.split(":").length > 3) {
                  if (str.split(":")[3].equals("Condition")) {
                     enabled12 = false;
                  } else if (str.split(":")[3].equals("!Condition")) {
                     enabled12 = true;
                  }
               }

               if (str.split(":").length > 4) {
                  String str29 = str.split(":")[4];
                  String[] textArr8;
                  int length8 = (textArr8 = str29.split(",")).length;

                  for (int idx8 = 0; idx8 < length8; idx8++) {
                     String str30 = textArr8[idx8];
                     String str31 = str30.split("\\*")[0];
                     String str32 = str30.split("\\*")[1];
                     handleList(newArrayList8, str30, str31, str32);
                  }
               }

               if (newArrayList8.isEmpty()) {
                  newArrayList8.add(new GuiZeroMinecraftHelper());
               }

               GuiZeroTimerHelper guiZeroTimerHelper2;
               GuiZeroTimerHelper guiZeroTimerHelper3;
               double amountD29;
               Object toArray;
               label308: {
                 guiZeroTimerHelper2 = null;
                  double amountD30 = amountD28;
                  GuiZeroTimerHelper guiZeroTimerHelper4 = guiZeroTimerHelper2;
                  GuiZeroTimerHelper guiZeroTimerHelper5 = guiZeroTimerHelper2;
                  if (enabled12) {
                     guiZeroTimerHelper2 = guiZeroTimerHelper5;
                     guiZeroTimerHelper3 = guiZeroTimerHelper4;
                     amountD29 = amountD30;
                     if (guiZeroGroundHelper2 != null) {
                        toArray = guiZeroGroundHelper2.copyOnWriteArrayList.toArray(new GuiZeroMinecraftHelper[guiZeroGroundHelper2.copyOnWriteArrayList.size()]);
                        break label308;
                     }
                  } else {
                     guiZeroTimerHelper2 = guiZeroTimerHelper5;
                     guiZeroTimerHelper3 = guiZeroTimerHelper4;
                     amountD29 = amountD30;
                  }

                  toArray = (GuiZeroMinecraftHelper[])(newArrayList8.toArray(new GuiZeroMinecraftHelper[newArrayList8.size()]));
               }

               guiZeroTimerHelper2 = new GuiZeroTimerHelper(amountD29, (GuiZeroMinecraftHelper[])toArray);
               GuiZeroTimerHelper guiZeroTimerHelper6 = guiZeroTimerHelper2;
               guiZeroTimerHelper6.setExpanded(enabled12);
               guiZeroHelperHandler2.copyOnWriteArrayList.add(guiZeroTimerHelper6);
            }
         }
      }

      return guiZeroHelperHandler2;
   }

   public static final void handleList(List list, String str, String str2, String str3) {
      
      
      
      
      
      
      
      
      
      
      if (str2.equals("Is Moving")) {
         list.add(new GuiZeroMovingHelper(Boolean.parseBoolean(str3)));
      }

      if (str2.equals("On Ground")) {
         list.add(new GuiZeroGroundUtil(Boolean.parseBoolean(str3)));
      }

      if (str2.equals("Fall Distance")) {
         list.add(new GuiZeroFallHelper(Double.parseDouble(str3), resolveShaderPackParserExt(str.split("\\*")[2])));
      }

      if (str2.equals("Motion Y")) {
         list.add(new GuiZeroMotionUtil(Double.parseDouble(str3), resolveShaderPackParserExt(str.split("\\*")[2])));
      }

      if (str2.equals("Touching Wall")) {
         list.add(new GuiZeroTouchingHelper(Boolean.parseBoolean(str3)));
      }

      if (str2.equals("Solid Block Below")) {
         list.add(new GuiZeroSolidHelper(Boolean.parseBoolean(str3)));
      }

      if (str2.equals("Blocking")) {
         list.add(new GuiZeroBlockingHelper(Boolean.parseBoolean(str3)));
      }

      if (str2.equals("Eating")) {
         list.add(new GuiZeroEatingHelper(Boolean.parseBoolean(str3)));
      }
   }

   public static final void initialize() {
      
      
      
      
      File[] fileArr = GuiFalseZeroDevelop.getFile().listFiles();
      File[] fileArr2 = fileArr;
      int length = fileArr.length;

      for (int idx = 0; idx < length; idx++) {
         File file2 = fileArr2[idx];
         if (!file2.getName().contains(".DS_Store") && Files.getFileExtension(file2.getName()).contains("txt")) {
            try {
               ZeroDayClient.guiZeroDevelopManager.entries2.add(resolveGuiZeroHelperHandler(file2));
            } catch (Exception ex) {
               ex.printStackTrace();
            }
         }

         if (Files.getFileExtension(file2.getName()).contains("class")) {
            try {
               ZeroDayClient.guiZeroDevelopManager.writeFile(file2);
            } catch (Exception | Error err) {
               err.printStackTrace();
            }
         }
      }
   }
}
