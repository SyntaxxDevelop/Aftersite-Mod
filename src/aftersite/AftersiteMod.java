package aftersite;

import aftersite.content.AftersiteBlocks;
import aftersite.content.AftersiteItems;
import aftersite.content.AftersitePlanets;
import mindustry.mod.Mod;

public class AftersiteMod extends Mod {
    @Override
    public void loadContent() {
        AftersiteItems.load();
        AftersiteBlocks.load();
        AftersitePlanets.load();
        AftersiteCore.load();
        AftersiteVignette.load();
    }
}
