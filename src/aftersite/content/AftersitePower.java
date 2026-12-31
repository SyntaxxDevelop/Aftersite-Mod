package aftersite.content;

import arc.math.Mathf;
import mindustry.entities.Lightning;
import mindustry.entities.Units;
import mindustry.gen.Unit;
import mindustry.graphics.Pal;
import mindustry.type.*;
import mindustry.world.Block;
import mindustry.world.blocks.power.ConsumeGenerator;
import mindustry.world.blocks.power.PowerNode;

public class AftersitePower{
    public static Block dynamo, powerPole;

    public static void load(){
        dynamo = new Dynamo("anchatite-dynamo"){{
            requirements(Category.power, ItemStack.with(
                AftersiteItems.trueScrap, 60, AftersiteItems.anchatite, 20));
            localizedName = "Anchatite Dynamo";
            size = 2;
            powerProduction = 2f; // 120 power/s
            itemDuration = 180f;  // 1 Anchatite per 3s
            consumeItem(AftersiteItems.anchatite);
        }};

        powerPole = new PowerNode("power-pole"){{
    requirements(Category.power, ItemStack.with(AftersiteItems.trueScrap, 5));
    localizedName = "Power Pole";
    maxNodes = 3;
    laserRange = 15f;
}};

    public static class Dynamo extends ConsumeGenerator{
        public Dynamo(String name){
            super(name);
        }

        public class DynamoBuild extends ConsumeGeneratorBuild{
            float charge; // 0 to 1

            @Override
            public void updateTile(){
                super.updateTile();
                float change = productionEfficiency > 0 ? delta() / 1200f : -delta() / 300f;
                charge = Mathf.clamp(charge + change);

                if(charge >= 1f && Mathf.chanceDelta(0.05)){
                    Unit target = Units.closestEnemy(team, x, y, 80f, u -> true);
                    if(target != null){
                        Lightning.create(team, Pal.lancerLaser, 20f,
                            x, y, angleTo(target), 12);
                    }
                }
            }

            @Override
            public float getPowerProduction(){
                return super.getPowerProduction() * (1f + charge);
            }
        }
    }
}
