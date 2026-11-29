package intent.zeroday.util;
import intent.zeroday.browser.CefSchemeHandlerHelper;
import intent.zeroday.browser.ICefResourceProvider;


import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.entity.Entity;
import org.cef.CefApp;
import org.cef.callback.CefSchemeRegistrar;
import org.cef.handler.CefAppHandlerAdapter;

public final class CouldHelper extends CefAppHandlerAdapter {
   private transient HashMap<String, ReflectClassState> lookupMap = new HashMap<>();

   public CouldHelper() {
      super(new String[0]);
   }

   public void handleString(
      String str, Class<? extends ICefResourceProvider> targetClass, boolean enabled, boolean enabled2, boolean enabled3, boolean enabled4, boolean enabled5, boolean enabled6, boolean enabled7
   ) {
      this.lookupMap.put(str, new ReflectClassState(targetClass, enabled, enabled2, enabled3, enabled4, enabled5, enabled6, enabled7, null));
   }

   @Override
   public void onContextInitialized() {
      CefApp cefApp = ((HttpUtilsExt)GuiClientCefBrowser.mcefHelper).getCefApp();

      for (Entry mapEntry : this.lookupMap.entrySet()) {
         cefApp.registerSchemeHandlerFactory((String)mapEntry.getKey(), "", new CefSchemeHandlerHelper(ReflectClassState.resolveClass((ReflectClassState)mapEntry.getValue()), null));
      }
   }

   public boolean canAcceptString(String str) {
      return this.lookupMap.containsKey(str);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void onRegisterCustomSchemes(CefSchemeRegistrar cefSchemeRegistrar) {
      
      
      Entity[] entityArr = null;
      int value = 0;
      Entity[] entityArr2 = entityArr;
      Iterator iter = this.lookupMap.entrySet().iterator();
      

      do {
         while (iter.hasNext()) {
            Entry mapEntry = (Entry)iter.next();
            ReflectClassState value2 = (ReflectClassState)mapEntry.getValue();
            if (cefSchemeRegistrar.addCustomScheme(
                  (String)mapEntry.getKey(),
                  ReflectClassState.canAcceptReflectClassState(value2),
                  ReflectClassState.canAcceptReflectClassState4(value2),
                  ReflectClassState.canAcceptReflectClassState2(value2),
                  ReflectClassState.canAcceptReflectClassState3(value2),
                  ReflectClassState.canAcceptReflectClassState5(value2),
                  ReflectClassState.canAcceptReflectClassState6(value2),
                  ReflectClassState.canAcceptReflectClassState7(value2)
               )) {
                  value++;
                  if (entityArr2 != null) {
                     MCEFUtil.handleString("Could not register scheme %s", mapEntry.getKey());
                  }
               } else {
                  MCEFUtil.handleString("Could not register scheme %s", mapEntry.getKey());
               }
         }

         MCEFUtil.processString3("%d schemes registered", value);
      } while (false);
   }
}
