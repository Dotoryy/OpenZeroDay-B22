package intent.zeroday.auth.model;
import com.altening.auth.service.ServiceSwitcher;
import com.mojang.authlib.Agent;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication;
import java.net.Proxy;
import openauth.microsoft.MicrosoftAuthResult;
import openauth.microsoft.MicrosoftAuthenticationException;
import openauth.microsoft.MicrosoftAuthenticator;
import openauth.microsoft.model.response.MinecraftProfile;

import com.altening.auth.service.AlteningServiceType;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.alt.AltAccountManager;
import net.minecraft.util.Session;

public final class GuiApiMojangUtil {
   public static final Session resolveSession(String str, String str2, boolean... booleanValArr) {
      
      
      
      String str3 = str;
      if (str3 != null) {
         String str4 = str;
         if (!str4.contains("@")) {
            String str5 = str2;
            if (str5 == null || str2.isEmpty()) {
               return new Session(str, "", "", "mojang");
            }
         }
      }

      try {
         ServiceSwitcher serviceSwitcher2;
         AlteningServiceType alteningServiceType;
         label42: {
            try {
               serviceSwitcher2 = ZeroDayClient.serviceSwitcher;
               if (str.contains("@alt.com")) {
                  alteningServiceType = AlteningServiceType.THEALTENING;
                  break label42;
               }
            } catch (RuntimeException runtimeException) { throw runtimeException; }

            alteningServiceType = AlteningServiceType.MOJANG;
         }

         serviceSwitcher2.gMZV3AYRhqbS(alteningServiceType);
      } catch (NoSuchFieldException | IllegalAccessException reflectiveOperationException) {
         reflectiveOperationException.printStackTrace();
      }

      YggdrasilAuthenticationService yggdrasilAuthenticationS = new YggdrasilAuthenticationService(Proxy.NO_PROXY, "");
      YggdrasilUserAuthentication yggdrasilUserAuthenticat = (YggdrasilUserAuthentication)yggdrasilAuthenticationS.createUserAuthentication(Agent.MINECRAFT);
      yggdrasilUserAuthenticat.setUsername(str);
      yggdrasilUserAuthenticat.setPassword(str2);
      if (booleanValArr.length > 0 && booleanValArr[0]) {
         MicrosoftAuthenticator microsoftAuthenticator = new MicrosoftAuthenticator();

         try {
            MicrosoftAuthResult microsoftAuthResult = microsoftAuthenticator.loginWithCredentials(str, str2);
            MinecraftProfile minecraftProfile = microsoftAuthResult.getProfile();
            return new Session(minecraftProfile.getName(), minecraftProfile.getId(), microsoftAuthResult.getAccessToken(), "microsoft");
         } catch (MicrosoftAuthenticationException microsoftAuthenticationException) {
            microsoftAuthenticationException.printStackTrace();
            return null;
         }
      } else {
         try {
            yggdrasilUserAuthenticat.logIn();
            return new Session(yggdrasilUserAuthenticat.getSelectedProfile().getName(), yggdrasilUserAuthenticat.getSelectedProfile().getId().toString(), yggdrasilUserAuthenticat.getAuthenticatedToken(), "mojang");
         } catch (AuthenticationException authenticationException) {
            authenticationException.printStackTrace();
            return null;
         }
      }
   }

   public static final Session resolveSession2(String str) {
      
      
      

      try {
         ZeroDayClient.serviceSwitcher.gMZV3AYRhqbS(AlteningServiceType.MOJANG);
      } catch (NoSuchFieldException | IllegalAccessException reflectiveOperationException2) {
         reflectiveOperationException2.printStackTrace();
      }

      MojangAuthTokens mojangAuthTokens = AuthAccountUtil.resolveMojangAuthTokens(str);
      if (mojangAuthTokens == null) {
         return null;
      }

      AltAccountManager altAccountManager2 = new AltAccountManager(mojangAuthTokens.nameText3, mojangAuthTokens.nameText4, "", "", false);
      GuiApiAltsUtil.altAccountManager = altAccountManager2;
      return new Session(mojangAuthTokens.nameText3, mojangAuthTokens.nameText4, mojangAuthTokens.nameText2, "microsoft");
   }
}
