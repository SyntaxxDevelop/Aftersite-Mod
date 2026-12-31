package aftersite.content;

import arc.graphics.g2d.*;
import arc.math.Mathf;
import mindustry.content.Fx;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.world.Block;
import mindustry.world.blocks.defense.turrets.ItemTurret;
import mindustry.world.blocks.distribution.Conveyor;
import mindustry.world.blocks.production.Drill;

public class AftersiteMachines{
    public static Block scrapDrill, scrapConveyor, scrapGattling;

    public static void load(){
        scrapDrill = new ScrapDrill("scrap-drill"){{
            requirements(Category.production, ItemStack.with(AftersiteItems.trueScrap, 35));
            localizedName = "Scrap Drill";
            tier = 2;
            drillTime = 600;
            size = 2;
        }};

        scrapConveyor = new Conveyor("scrap-conveyor"){{
            requirements(Category.distribution, ItemStack.with(AftersiteItems.trueScrap, 1));
            localizedName = "Scrap Conveyor";
            speed = 0.03f;
            displayedSpeed = 4.2f;
            health = 45;
        }};

        scrapGattling = new Gattling("scrap-gattling"){{
            requirements(Category.turret, ItemStack.with(AftersiteItems.trueScrap, 25));
            localizedName = "Scrap Gattling";
            ammo(AftersiteItems.trueScrap, new BasicBulletType(4f, 7f){{
                lifetime = 35f;
                ammoMultiplier = 4f;
            }});
            range = 140f;
            reload = 6f;
            inaccuracy = 6f;
            health = 250;
        }};
    }

    public static class ScrapDrill extends Drill{
        public ScrapDrill(String name){
            super(name);
        }

        public class ScrapDrillBuild extends DrillBuild{
            @Override
            public void offload(Item item){
                super.offload(item);
                if(Mathf.chance(0.1)){
                    super.offload(AftersiteItems.trueScrap);
                }
            }
        }
    }

    public static class Gattling extends ItemTurret{
        public Gattling(String name){
            super(name);
        }

        public class GattlingBuild extends ItemTurretBuild{
            float charge, firing, cooling;
            boolean aiming;

            @Override
            public void updateTile(){
                aiming = false;
                super.updateTile();

                if(cooling > 0){
                    cooling -= delta();
                    if(Mathf.chanceDelta(0.2)) Fx.smoke.at(x, y);
                }else if(firing > 0){
                    firing -= delta();
                    if(firing <= 0) cooling = 120f; // 2s overheat
                }else if(!aiming){
                    charge = 0;
                }
            }

            @Override
            public void updateShooting(){
                aiming = true;
                if(cooling > 0) return;

                if(firing <= 0){
                    charge += delta();
                    if(charge >= 60f){ // 1s charge
                        charge = 0;
                        firing = 180f; // 3s shooting
                    }
                    return;
                }
                super.updateShooting();
            }

            @Override
            public void draw(){
                super.draw();
                if(charge <= 0) return;
                Draw.z(Layer.effect);
                Draw.color(Pal.accent);
                Fill.circle(x, y, 3f * charge / 60f);
                Draw.reset();
            }
        }
    }
}
