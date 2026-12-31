package aftersite.content;

import mindustry.content.Items;
import mindustry.content.TechTree;
import mindustry.type.ItemStack;

public class AftersiteTechTree{
    public static void load(){
        AftersitePlanets.valris.techTree = TechTree.nodeRoot("valris", AftersiteCore.core, () -> {
            TechTree.node(AftersiteMachines.scrapDrill,
                ItemStack.with(AftersiteItems.trueScrap, 25), () -> {});
            TechTree.node(AftersiteMachines.scrapConveyor,
                ItemStack.with(AftersiteItems.trueScrap, 10), () -> {});
            TechTree.node(AftersiteMachines.scrapGattling,
                ItemStack.with(AftersiteItems.trueScrap, 35), () -> {});

            TechTree.nodeProduce(AftersiteItems.trueScrap, () -> {
                TechTree.node(AftersiteCrafting.anchatiteMelter, mindustry.type.ItemStack.with(
    AftersiteItems.trueScrap, 40, AftersiteItems.cinder, 20), () -> {
    TechTree.nodeProduce(AftersiteCrafting.anchatite, () -> {});
});
                TechTree.nodeProduce(Items.coal, () -> {});
                TechTree.nodeProduce(AftersiteItems.cinder, () -> {});
                TechTree.nodeProduce(AftersiteItems.dross, () -> {});
            });
        });
    }
}
