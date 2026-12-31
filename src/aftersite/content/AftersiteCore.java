package aftersite.content;

import arc.Events;
import arc.graphics.Color;
import arc.graphics.g2d.*;
import arc.math.Angles;
import arc.util.Time;
import mindustry.Vars;
import mindustry.entities.Effect;
import mindustry.entities.Units;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.game.EventType.UnitDestroyEvent;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.world.Block;
import mindustry.world.blocks.storage.CoreBlock;

public class AftersiteCore{
    public static UnitType spawnitation, echo;
    public static Block core;

    static final Color glow = Color.valueOf("7fd6ff");

    static final Effect pulse = new Effect(35f, 200f, e -> {
        Draw.color(glow);
        Lines.stroke(3f * e.fout());
        Lines.circle(e.x, e.y, 80f * e.finpow());
        Angles.randLenVectors(e.id, 12, 80f * e.finpow(), (x, y) ->
            Fill.square(e.x + x, e.y + y, 2.5f * e.fout(), 45f));
    });

    public static void load(){
        echo = new UnitType("echo"){
            {
                localizedName = "Echo";
                constructor = UnitEntity::create;
                flying = true;
                speed = 3f;
                health = 100f;
                hitSize = 8f;
                useUnitCap = false;
                drawCell = false;
                weapons.add(new Weapon(){{
                    x = 0f;
                    y = 0f;
                    mirror = false;
                    reload = 20f;
                    bullet = new BasicBulletType(3f, 12f){{
                        lifetime = 45f;
                    }};
                }});
            }

            @Override
            public void update(Unit unit){
                super.update(unit);
                // fades away after 10 seconds
                unit.health -= unit.maxHealth / 600f * Time.delta;
                if(unit.health <= 0f) unit.kill();
            }

            @Override
            public void draw(Unit unit){
                Draw.z(Layer.flyingUnit);
                Draw.color(glow, 0.6f);
                Fill.poly(unit.x, unit.y, 3, 6f, unit.rotation);
                Lines.stroke(1f);
                Lines.circle(unit.x, unit.y, 9f);
                Draw.reset();
            }
        };

        spawnitation = new UnitType("spawnitation"){
            {
                localizedName = "Spawnitation";
                constructor = UnitEntity::create;
                flying = true;
                speed = 3f;
                accel = 0.08f;
                drag = 0.05f;
                rotateSpeed = 15f;
                health = 180f;
                hitSize = 9f;
                mineTier = 1;
                mineSpeed = 6f;
                buildSpeed = 0.6f;
                itemCapacity = 40;
                drawCell = false;
                isEnemy = false;
                trailLength = 14;
                trailColor = glow;
                engineColor = glow;
            }

            // Life Pulse: every 4s, heal allies and hurt enemies
            @Override
            public void update(Unit unit){
                super.update(unit);
                if((Time.time + unit.id * 17) % 240f >= Time.delta) return;

                pulse.at(unit.x, unit.y);
                Units.nearby(unit.team, unit.x, unit.y, 80f, other -> {
                    if(other.damaged()) other.heal(25f);
                });
                Units.nearbyEnemies(unit.team, unit.x, unit.y, 80f, other -> {
                    if(other.within(unit, 80f)) other.damage(15f);
                });
            }

            @Override
            public void draw(Unit unit){
                super.draw(unit);
                Draw.z(Layer.effect);
                Draw.color(glow);
                for(int i = 0; i < 3; i++){
                    float a = Time.time * 3f + i * 120f;
                    Fill.poly(unit.x + Angles.trnsx(a, 12f),
                        unit.y + Angles.trnsy(a, 12f), 4, 2.5f, a);
                }
                Drawf.light(unit.x, unit.y, 60f, glow, 0.6f);
                Draw.reset();
            }
        };

        core = new CoreBlock("spawnitation-core"){{
            requirements(Category.effect, ItemStack.with(
                AftersiteItems.trueScrap, 1000, AftersiteItems.cinder, 500));
            localizedName = "Spawnitation";
            unitType = spawnitation;
            size = 3;
            landMusic = mindustry.Vars.tree.loadMusic("land-old");
            health = 1200;
            itemCapacity = 4000;
            unitCapModifier = 8;
            isFirstTier = true;
            alwaysUnlocked = true;
        }};

        // Echo Spawn: allies dying near the core come back as echoes
        Events.on(UnitDestroyEvent.class, ev -> {
            Unit dead = ev.unit;
            if(Vars.net.client() || dead.type == echo) return;
            boolean nearCore = dead.team.data().cores.contains(
                c -> c.block == core && c.within(dead, 240f));
            if(nearCore && dead.team.data().countType(echo) < 5){
                echo.spawn(dead.team, dead.x, dead.y);
            }
        });
    }
}
