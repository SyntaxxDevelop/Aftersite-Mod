package aftersite.content;

import arc.graphics.Color;
import arc.math.geom.Vec3;
import mindustry.content.Planets;
import mindustry.game.Team;
import mindustry.graphics.g3d.HexMesh;
import mindustry.maps.generators.SerpuloPlanetGenerator;
import mindustry.type.Planet;
import mindustry.world.meta.Env;

public class AftersitePlanets {
    public static Planet valris;

    public static void load() {
        valris = new Planet("valris", Planets.sun, 1f, 2) {{
            generator = new ValrisGenerator();
            meshLoader = () -> new HexMesh(this, 5);

            accessible = true;
            alwaysUnlocked = true;
            allowLaunchToNumbered = false;
            allowSectorInvasion = false;
            allowWaveSimulation = true;
            clearSectorOnLose = true;
            enemyCoreSpawnReplace = true;
            allowCampaignRules = true;

            defaultEnv = Env.terrestrial | Env.underwater;
            atmosphereColor = Color.valueOf("7c828a");
            atmosphereRadIn = 0.02f;
            atmosphereRadOut = 0.25f;
            iconColor = Color.valueOf("6e737b");
            landCloudColor = Color.valueOf("8d939c");
            tidalLock = false;
            orbitRadius = 28f;
            orbitTime = 180f * 60f;
            rotateTime = 90f;
            sectorSeed = 40491;
            startSector = 0;

            ruleSetter = r -> {
                r.waveTeam = Team.crux;
                r.showSpawns = true;
            };
        }};
    }

    public static class ValrisGenerator extends SerpuloPlanetGenerator {
        @Override
        public Color getColor(Vec3 position) {
            float h = rawHeight(position);
            if (h < 0.35f) return Color.valueOf("464a50");
            if (h < 0.65f) return Color.valueOf("6b7078");
            return Color.valueOf("949aa3");
        }
    }
}
