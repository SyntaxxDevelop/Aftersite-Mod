package aftersite.content;

import arc.graphics.Color;
import mindustry.content.Fx;
import mindustry.type.*;
import mindustry.world.Block;
import mindustry.world.blocks.production.GenericCrafter;
import mindustry.world.draw.*;

public class AftersiteCrafting{
    public static Item anchatite;
    public static Block anchatiteMelter;

    public static void load(){
        anchatite = new Item("anchatite", Color.valueOf("9a9eaa")){{
            localizedName = "Anchatite";
        }};

        anchatiteMelter = new GenericCrafter("anchatite-melter"){{
            requirements(Category.crafting, ItemStack.with(
                AftersiteItems.trueScrap, 50, AftersiteItems.cinder, 30));
            localizedName = "Anchatite Melter";
            size = 2;
            craftTime = 90f;
            consumeItems(ItemStack.with(
                AftersiteItems.cinder, 2, AftersiteItems.trueScrap, 2));
            outputItem = new ItemStack(anchatite, 1);
            craftEffect = Fx.smeltsmoke;
            drawer = new DrawMulti(new DrawDefault(),
                new DrawFlame(Color.valueOf("ffb254")));
        }};
    }
}
