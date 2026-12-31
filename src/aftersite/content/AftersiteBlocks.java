package aftersite.content;

import arc.graphics.Color;
import mindustry.world.Block;
import mindustry.world.blocks.environment.OreBlock;
import mindustry.world.blocks.environment.Prop;

public class AftersiteBlocks {
    public static Block oreTrueScrap, oreCinder, oreDross;

    public static void load() {
        oreTrueScrap = new OreBlock("ore-true-scrap", AftersiteItems.trueScrap) {{
            oreDefault = true;
            oreThreshold = 0.82f;
            oreScale = 24f;
        }};

        oreCinder = new OreBlock("ore-cinder", AftersiteItems.cinder) {{
            oreDefault = true;
            oreThreshold = 0.86f;
            oreScale = 26f;
        }};

        oreDross = new OreBlock("ore-dross", AftersiteItems.dross) {{
            oreDefault = true;
            oreThreshold = 0.84f;
            oreScale = 25f;
        }};

        crystal("crystal-red", "ff4d4d");
        crystal("crystal-blue", "4d9dff");
        crystal("crystal-green", "4dff88");
    }

    static void crystal(String name, String color) {
        Prop p = new Prop(name);
        p.emitLight = true;
        p.lightRadius = 60f;
        p.lightColor = Color.valueOf(color).a(0.7f);
    }
}
