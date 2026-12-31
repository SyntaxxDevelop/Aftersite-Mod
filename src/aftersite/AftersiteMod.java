package aftersite;

import aftersite.content.AftersiteBlocks;
import aftersite.content.AftersiteMachines;
import aftersite.content.AftersiteCrafting;
import aftersite.content.AftersitePower;
import aftersite.content.AftersiteItems;
import aftersite.content.AftersiteCore;
import aftersite.content.AftersitePlanets;
import aftersite.content.AftersiteTechTree;
import aftersite.content.AftersiteVignette;
import mindustry.mod.Mod;

public class AftersiteMod extends Mod {
    @Override
    public void loadContent() {
        AftersiteItems.load();
        AftersiteBlocks.load();
        AftersiteMachines.load();
        AftersiteCrafting.load();
        AftersitePower.load();
        AftersiteCore.load();
        AftersitePlanets.load();
        AftersiteVignette.load();
        AftersiteTechTree.load();
    }
}
