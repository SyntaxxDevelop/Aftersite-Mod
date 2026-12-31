package aftersite.content;

import arc.graphics.Color;
import mindustry.type.Item;

public class AftersiteItems {
    public static Item trueScrap, cinder, dross, anchatite;

    public static void load() {
        trueScrap = new Item("true-scrap", Color.valueOf("8e949e")) {{
            cost = 0.8f;
            hardness = 1;
        }};

        cinder = new Item("cinder", Color.valueOf("e06d3b")) {{
            cost = 1.0f;
            flammability = 0.45f;
            explosiveness = 0.15f;
            hardness = 2;
        }};

        dross = new Item("dross", Color.valueOf("665e58")) {{
            cost = 0.9f;
            hardness = 1;
        }};

        anchatite = new Item("anchatite", Color.valueOf("9a9eaa")) {{
            localizedName = "Anchatite";
            cost = 1.2f;
        }};
    }
}
