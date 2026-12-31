package aftersite.content;

import arc.Core;
import arc.Events;
import arc.graphics.Color;
import arc.graphics.Pixmap;
import arc.graphics.Texture;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.scene.Element;
import arc.scene.event.Touchable;
import mindustry.Vars;
import mindustry.game.EventType.ClientLoadEvent;

public class AftersiteVignette{
    static final float strength = 0.75f; // 0 = off, 1 = black corners

    public static void load(){
        Events.on(ClientLoadEvent.class, ev -> {
            int size = 128;
            Pixmap pix = new Pixmap(size, size);
            for(int x = 0; x < size; x++){
                for(int y = 0; y < size; y++){
                    float dist = Mathf.dst(x, y, size / 2f, size / 2f) / (size * 0.7f);
                    float a = Mathf.clamp((dist - 0.4f) / 0.6f) * strength;
                    pix.set(x, y, new Color(0f, 0f, 0f, a));
                }
            }
            Texture tex = new Texture(pix);
            tex.setFilter(Texture.TextureFilter.linear);
            TextureRegion region = new TextureRegion(tex);

            Element overlay = new Element(){
                @Override
                public void draw(){
                    if(!Vars.state.isGame()) return;
                    float w = Core.graphics.getWidth(), h = Core.graphics.getHeight();
                    Draw.color();
                    Draw.rect(region, w / 2f, h / 2f, w, h);
                }
            };
            overlay.touchable = Touchable.disabled;
            Vars.ui.hudGroup.addChildAt(0, overlay);
        });
    }
}
