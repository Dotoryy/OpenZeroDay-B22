package intent.zeroday.util;
import intent.zeroday.auth.model.AccessTokenRefreshToken;
import intent.zeroday.auth.model.AuthAccountUtil;
import intent.zeroday.ui.component.GuiCustomHttpPipeline;


import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;

public final class HttpUtilsExtListener implements HttpHandler {
   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void handle(HttpExchange httpExchange) throws IOException {
      label46: {
         
         
         
         HttpExchange httpExchange2 = httpExchange;
         if (!httpExchange.getRequestMethod().equals("GET")) {
               break label46;
            }

            httpExchange2 = httpExchange;

         List list = URLEncodedUtils.parse(httpExchange2.getRequestURI(), StandardCharsets.UTF_8.name());
         boolean enabled = false;
         Iterator iter = list.iterator();
         if ((!iter.hasNext())) {
            if (!enabled) {
               this.writeHttpExchange(httpExchange, "Cannot authenticate.");
               break label46;
            }
         } else {
            while (true) {
               NameValuePair nameValuePair = (NameValuePair)iter.next();
               if (nameValuePair.getName().equals("code")) {
                  this.updateString(nameValuePair.getValue());
                  enabled = true;
                  if ((!enabled)) {
                     this.writeHttpExchange(httpExchange, "Cannot authenticate.");
                     break label46;
                  }
                  break;
               }

               if (!iter.hasNext()) {
                  if (!enabled) {
                     this.writeHttpExchange(httpExchange, "Cannot authenticate.");
                     break label46;
                  }
                  break;
               }
            }
         }

         this.writeHttpExchange(httpExchange, "<html>You may now close this page.<script>close()</script></html>");
      }

      AuthAccountUtil.updateState2();
   }

   private void updateString(String str) {
      
      
      String transformString3 = GuiCustomHttpPipeline.transformString3(
         "https://login.live.com/oauth20_token.srf",
         "client_id=9fbc7315-7200-4b2b-a655-bb38c865da17&code="
            + str
            + "&client_secret="
            + "Bzn8Q~YryydJsydgnnxHgJq.NM3Oo4.AEEohLbBb"
            + "&grant_type=authorization_code&redirect_uri=http://localhost:"
            + 8247,
         false
      );
      AccessTokenRefreshToken accessTokenRefreshToken = (AccessTokenRefreshToken)AuthAccountUtil.gson.fromJson(transformString3, AccessTokenRefreshToken.class);
      if (accessTokenRefreshToken == null) {
         AuthAccountUtil.getConsumer().accept(null);
      } else {
         AuthAccountUtil.getConsumer().accept(accessTokenRefreshToken.refreshToken);
      }
   }

   private HttpUtilsExtListener() {
   }

   private void writeHttpExchange(HttpExchange httpExchange3, String str) throws IOException {
      
      OutputStream outputStream = httpExchange3.getResponseBody();
      httpExchange3.getResponseHeaders().add("Content-Type", "text/html; charset=utf-8");
      httpExchange3.sendResponseHeaders(200, str.length());
      outputStream.write(str.getBytes(StandardCharsets.UTF_8));
      outputStream.flush();
      outputStream.close();
   }

   public HttpUtilsExtListener(HttpUtilsExtListener httpUtilsExtListener) {
      this();
   }
}
