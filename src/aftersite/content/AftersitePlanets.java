package aftersite.content;

import arc.graphics.Color;
import arc.math.geom.Vec3;
import mindustry.content.Blocks;
import mindustry.content.Planets;
import mindustry.graphics.g3d.HexMesh;
import mindustry.maps.planet.SerpuloPlanetGenerator;
import mindustry.type.Planet;
import mindustry.type.Sector;

public class AftersitePlanets{
    public static Planet valris;

    public static void load(){
        valris = new Planet("valris", Planets.sun, 1f, 3){{
            localizedName = "Valris";
            alwaysUnlocked = true;
            accessible = true;
            ambientMusic = arc.struct.Seq.with(
            mindustry.Vars.tree.loadMusic("grey-painted-hell"));
            darkMusic = arc.struct.Seq.with(
            mindustry.Vars.tree.loadMusic("hypersteria"));
            defaultCore = Blocks.core-spawnitation;
            iconColor = Color.valueOf("9a9a9a");
            atmosphereColor = Color.valueOf("6e6e6e");
            meshLoader = () -> new HexMesh(this, 5);

            generator = new SerpuloPlanetGenerator(){
                @Override
                public boolean allowLanding(Sector sector){
                    return true;
                }

                @Override
                public void getColor(Vec3 position, Color out){
                    super.getColor(position, out);
                    float grey = (out.r + out.g + out.b) / 3f;
                    out.set(grey, grey, grey, 1f);
                }
            };
        }};
    }
}
