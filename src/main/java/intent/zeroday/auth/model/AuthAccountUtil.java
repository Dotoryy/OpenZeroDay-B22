package intent.zeroday.auth.model;
import intent.zeroday.ui.component.GuiCustomHttpPipeline;
import intent.zeroday.util.HttpUtilsExtListener;


import com.google.gson.Gson;
import com.sun.net.httpserver.HttpServer;
import java.awt.Desktop;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public final class AuthAccountUtil {
   public static ExecutorService executorService = Executors.newSingleThreadExecutor();
   public static Gson gson = new Gson();
   private static String aEEohLbBbText = "Bzn8Q~YryydJsydgnnxHgJq.NM3Oo4.AEEohLbBb";
   private static HttpServer httpServer;
   private static String fbc7315B2bText = "9fbc7315-7200-4b2b-a655-bb38c865da17";
   private static int count;
   private static Consumer<String> consumer;

   public static final MojangAuthTokens resolveMojangAuthTokens(String refreshToken) {
      
      
      
      
      
      AccessTokenRefreshToken accessTokenRefreshToken = (AccessTokenRefreshToken)gson.fromJson(
         GuiCustomHttpPipeline.transformString3(
            "https://login.live.com/oauth20_token.srf",
            "client_id=9fbc7315-7200-4b2b-a655-bb38c865da17&client_secret=Bzn8Q~YryydJsydgnnxHgJq.NM3Oo4.AEEohLbBb&refresh_token="
               + refreshToken
               + "&grant_type=refresh_token&redirect_uri=http://localhost:"
               + 8247,
            false
         ),
         AccessTokenRefreshToken.class
      );
      

      AccessTokenRefreshToken accessTokenRefreshToken2 = accessTokenRefreshToken;
      if (accessTokenRefreshToken2 == null) {
         return new MojangAuthTokens();
      }

      String accessToken = accessTokenRefreshToken.accessToken;
      refreshToken = accessTokenRefreshToken.refreshToken;
      TokenDisplayClaimsData tokenDisplayClaimsData = (TokenDisplayClaimsData)gson.fromJson(
         GuiCustomHttpPipeline.transformString3(
            "https://user.auth.xboxlive.com/user/authenticate",
            "{\"Properties\":{\"AuthMethod\":\"RPS\",\"SiteName\":\"user.auth.xboxlive.com\",\"RpsTicket\":\"d="
               + accessToken
               + "\"},\"RelyingParty\":\"http://auth.xboxlive.com\",\"TokenType\":\"JWT\"}",
            true
         ),
         TokenDisplayClaimsData.class
      );
      TokenDisplayClaimsData tokenDisplayClaimsData2 = tokenDisplayClaimsData;
      if (tokenDisplayClaimsData2 == null) {
         return new MojangAuthTokens();
      }

      TokenDisplayClaimsData tokenDisplayClaimsData3 = (TokenDisplayClaimsData)gson.fromJson(
         GuiCustomHttpPipeline.transformString3(
            "https://xsts.auth.xboxlive.com/xsts/authorize",
            "{\"Properties\":{\"SandboxId\":\"RETAIL\",\"UserTokens\":[\""
               + tokenDisplayClaimsData.token
               + "\"]},\"RelyingParty\":\"rp://api.minecraftservices.com/\",\"TokenType\":\"JWT\"}",
            true
         ),
         TokenDisplayClaimsData.class
      );
      TokenDisplayClaimsData tokenDisplayClaimsData4 = tokenDisplayClaimsData3;
      if (tokenDisplayClaimsData4 == null) {
         return new MojangAuthTokens();
      }

      AccessTokenDataModel accessTokenDataModel = (AccessTokenDataModel)gson.fromJson(
         GuiCustomHttpPipeline.transformString3(
            "https://api.minecraftservices.com/authentication/login_with_xbox",
            "{\"identityToken\":\"XBL3.0 x="
               + UhsDataModel.resolveString(XuiDataModel.resolveUhsDataModelArray(tokenDisplayClaimsData.displayClaims)[0])
               + ";"
               + tokenDisplayClaimsData3.token
               + "\"}",
            true
         ),
         AccessTokenDataModel.class
      );
      AccessTokenDataModel accessTokenDataModel2 = accessTokenDataModel;
      if (accessTokenDataModel2 == null) {
         return new MojangAuthTokens();
      }

      ItemsDataModel itemsDataModel = (ItemsDataModel)gson.fromJson(
         GuiCustomHttpPipeline.transformString("https://api.minecraftservices.com/entitlements/mcstore", accessTokenDataModel.accessToken), ItemsDataModel.class
      );
      ItemsDataModel itemsDataModel2 = itemsDataModel;
      if (itemsDataModel2 != null) {
         ItemsDataModel itemsDataModel3 = itemsDataModel;
         if (ItemsDataModel.canAcceptItemsDataModel(itemsDataModel3)) {
            NameIdDataModel nameIdDataModel = (NameIdDataModel)gson.fromJson(
               GuiCustomHttpPipeline.transformString("https://api.minecraftservices.com/minecraft/profile", accessTokenDataModel.accessToken), NameIdDataModel.class
            );
            if (nameIdDataModel == null) {
               return new MojangAuthTokens();
            }

            return new MojangAuthTokens(accessTokenDataModel.accessToken, refreshToken, nameIdDataModel.id, nameIdDataModel.name);
         }
      }

      return new MojangAuthTokens();
   }

   private static final void syncStorage() {
      
      if (httpServer == null) {
         try {
            httpServer = HttpServer.create(new InetSocketAddress("localhost", 8247), 0);
            httpServer.createContext("/", new HttpUtilsExtListener(null));
            httpServer.setExecutor(executorService);
            httpServer.start();
         } catch (IOException ioException) {
            ioException.printStackTrace();
         }
      }
   }

   public static final Consumer getConsumer() {
      return consumer;
   }

   private static final void updateState() {
      if (httpServer != null) {
         httpServer.stop(0);
         httpServer = null;
         consumer = null;
      }
   }

   public static final void updateState2() {
      updateState();
   }

   public static final void writeString(String str) {
      try {
         Desktop.getDesktop().browse(new URI(str));
      } catch (IOException ioException2) {
         ioException2.printStackTrace();
      } catch (URISyntaxException uriSyntaxException) {
         uriSyntaxException.printStackTrace();
      }
   }

   public static final void updateConsumer(Consumer consumer2) {
      
      
      consumer = consumer2;
      syncStorage();
      writeString(
         "https://login.live.com/oauth20_authorize.srf?client_id=9fbc7315-7200-4b2b-a655-bb38c865da17&client_secret=Bzn8Q~YryydJsydgnnxHgJq.NM3Oo4.AEEohLbBb&response_type=code&redirect_uri=http://localhost:8247&scope=XboxLive.signin%20offline_access"
      );
   }
}
