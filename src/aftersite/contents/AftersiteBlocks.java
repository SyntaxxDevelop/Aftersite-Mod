package aftersite.contents;

import mindustry.world.Block;
import mindustry.world.blocks.environment.OreBlock;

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
    }
}
