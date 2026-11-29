package intent.zeroday.util;
import intent.zeroday.ui.component.GuiConfigException;


import java.util.ArrayList;
import net.minecraft.entity.Entity;

public final class OptionHelperUtil {
   
   private transient String nameText;
   
   

   public String getNameText() {
      return this.nameText;
   }

   public HttpPipelineExtClient[] getHttpPipelineExtClientArray() throws GuiConfigException {
      
      
      
      HttpUtilExt httpUtilExt = this.getHttpUtilExt();
      httpUtilExt.resolveHttpUtilExt("api_option", "trends");
      return this.resolveHttpPipelineExtClientArray(httpUtilExt.getStringArray());
   }

   public OptionHelperUtil(String nameText) {
      this.nameText = nameText;
   }

   

   public ResultsHelper resolveResultsHelper(String str, String str2) throws GuiConfigException {
      
      
      return new ResultsHelper(this, str, str2);
   }

   

   public OptionHelper getOptionHelper() {
      return new OptionHelper(this);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   protected HttpPipelineExtClient[] resolveHttpPipelineExtClientArray(String[] textArr) throws GuiConfigException {
      
      
      ArrayList list = new ArrayList();
      Entity[] entityArr = null;
      ArrayList list2 = new ArrayList();
      String[] textArr2 = textArr;
      int length = textArr.length;
      Entity[] entityArr2 = entityArr;
      int value = 0;
      if ((value >= length)) {
         return (intent.zeroday.util.HttpPipelineExtClient[]) (list.toArray(new HttpPipelineExtClient[list.size()]));
      }

      do {
         String str = textArr2[value];
         String str2 = str;
         String str3;
         if (str2 == null) {
               value++;
               continue;
            }

            str3 = str;

         boolean enabled = str3.equals("<paste>");
         boolean enabled2;
         if (enabled) {
               value++;
               continue;
            }

            enabled2 = str.equals("</paste>");

         boolean enabled3 = enabled2;
         if (enabled3) {
               list.add(new HttpPipelineExtClient(this, list2));
               list2 = new ArrayList();
               value++;
            } else {
               boolean enabled4 = str.startsWith("<paste_");
               if (entityArr2 == null) {
                  if (enabled4) {
                     list2.add(str);
                  }
               }

               value++;
            }
      } while (value < length);

      return (intent.zeroday.util.HttpPipelineExtClient[]) (list.toArray(new HttpPipelineExtClient[list.size()]));
   }

   

   protected HttpUtilExt getHttpUtilExt() {
      return new HttpUtilExt(this);
   }
}
