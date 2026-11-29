package intent.zeroday.audio;

import java.io.ByteArrayInputStream;
import org.newdawn.slick.opengl.Texture;
import org.newdawn.slick.opengl.TextureLoader;

public final class GuiMusicTextureHelper {
   
   public transient Texture texture;
   public transient String labelText;
   public transient byte[] byteValArray;

   

   

   public Texture getTexture() {
      
      
      Texture texture2 = this.texture;
      if (this.texture == null && this.byteValArray != null) {
            try {
               ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.byteValArray);
               this.texture = TextureLoader.getTexture("PNG", byteArrayInputStream);
            } catch (Exception ex) {
            }
         }

         texture2 = this.texture;

      return texture2;
   }
}
