package aftersite.contents;

import arc.graphics.Color;
import arc.math.Mathf;
import arc.math.geom.Vec3;
import arc.util.Tmp;
import arc.util.noise.Simplex;
import mindustry.game.Team;
import mindustry.graphics.g3d.HexMesh;
import mindustry.graphics.g3d.MultiMesh;
import mindustry.graphics.g3d.SunMesh;
import mindustry.maps.generators.PlanetGenerator;
import mindustry.type.Planet;
import mindustry.type.Sector;
import mindustry.world.Tile;
import mindustry.world.Tiles;

import static mindustry.Vars.world;

public class AftersitePlanets {
    public static Planet valris;

    public static void load() {
        valris = new Planet("valris", mindustry.content.Planets.sun, 1f, 2) {{
            generator = new ValrisGenerator();
            meshLoader = () -> new HexMesh(this, 5);
            cloudMeshLoader = () -> new MultiMesh();

            accessible = true;
            alwaysUnlocked = true;
            allowLaunchToNumbered = false;
            allowSectorInvasion = false;
            allowWaveSimulation = true;
            clearSectorOnLose = true;
            enemyCoreSpawnReplace = true;
            allowCampaignRules = true;

            defaultEnv = mindustry.world.meta.Env.terrestrial | mindustry.world.meta.Env.underwater;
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

    public static class ValrisGenerator extends PlanetGenerator {
        @Override
        public int getSectorSize(Sector sector) {
            return 240;
        }

        @Override
        public float getHeight(Vec3 position) {
            float n = Simplex.noise3d(seed, 4, 0.55f, 1.4f, position.x, position.y, position.z);
            return Mathf.clamp(n * 0.6f + 0.5f, 0f, 1f);
        }

        @Override
        public Color getColor(Vec3 position) {
            float h = getHeight(position);
            if (h < 0.35f) return Color.valueOf("464a50");
            if (h < 0.65f) return Color.valueOf("6b7078");
            return Color.valueOf("949aa3");
        }

        @Override
        public void generate(Tiles tiles, Sector sec, int seed) {
            this.seed = seed;
            int w = tiles.width, h = tiles.height;

            for (int x = 0; x < w; x++) {
                for (int y = 0; y < h; y++) {
                    float elev = Simplex.noise2d(seed, 4, 0.5f, 1f / 32f, x, y);
                    float oreNoise = Simplex.noise2d(seed + 99, 3, 0.5f, 1f / 14f, x, y);

                    Tile tile = tiles.getn(x, y);
                    if (elev > 0.32f) {
                        tile.setFloor(mindustry.content.Blocks.stoneWall.asFloor());
                    } else if (elev < -0.25f) {
                        tile.setFloor(mindustry.content.Blocks.darksand.asFloor());
                    } else {
                        tile.setFloor(mindustry.content.Blocks.stone.asFloor());
                    }

                    if (tile.block() == mindustry.content.Blocks.air) {
                        if (oreNoise > 0.52f) {
                            tile.setOverlay(AftersiteBlocks.oreCinder);
                        } else if (oreNoise > 0.32f) {
                            tile.setOverlay(AftersiteBlocks.oreDross);
                        } else if (oreNoise > 0.12f) {
                            tile.setOverlay(AftersiteBlocks.oreTrueScrap);
                        }
                    }
                }
            }
        }

        @Override
        public void generateSector(Sector sector) {
            // Leave empty or wire custom sector schematics later
        }
    }
}
