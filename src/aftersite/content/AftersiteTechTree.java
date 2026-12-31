package aftersite.content;

import mindustry.content.Items;
import mindustry.content.TechTree;

public class AftersiteTechTree{
    public static void load(){
        AftersitePlanets.valris.techTree = TechTree.nodeRoot("valris", AftersiteCore.core, () -> {
            TechTree.nodeProduce(AftersiteItems.trueScrap, () -> {
                TechTree.nodeProduce(Items.coal, () -> {});
                TechTree.nodeProduce(AftersiteItems.cinder, () -> {});
                TechTree.nodeProduce(AftersiteItems.dross, () -> {});
            });
        });
    }
}
