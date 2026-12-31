package aftersite;

import aftersite.contents.AftersiteBlocks;
import aftersite.contents.AftersiteItems;
import aftersite.contents.AftersitePlanets;
import mindustry.mod.Mod;

public class AftersiteMod extends Mod {
    @Override
    public void loadContent() {
        AftersiteItems.load();
        AftersiteBlocks.load();
        AftersitePlanets.load();
    }
}
