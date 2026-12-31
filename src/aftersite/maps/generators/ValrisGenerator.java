package aftersite.maps.generators;

import aftersite.content.AftersiteBlocks;
import arc.graphics.Color;
import arc.math.geom.Vec3;
import arc.util.noise.Simplex;
import mindustry.content.Blocks;
import mindustry.maps.generators.SerpuloPlanetGenerator;
import mindustry.world.Tile;

public class ValrisGenerator extends SerpuloPlanetGenerator {
    public ValrisGenerator() {
        super();
    }

    @Override
    public Color getColor(Vec3 position) {
        float h = rawHeight(position);
        if (h < 0.35f) return Color.valueOf("464a50");
        if (h < 0.65f) return Color.valueOf("6b7078");
        return Color.valueOf("949aa3");
    }

    @Override
    public void generate() {
        super.generate();

        if (tiles == null) return;

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Tile tile = tiles.getn(x, y);
                if (tile.block() != Blocks.air) continue;

                float oreNoise = Simplex.noise2d(seed + 99, 3, 0.5f, 1f / 14f, x, y);
                if (oreNoise > 0.55f) {
                    tile.setOverlay(AftersiteBlocks.oreCinder);
                } else if (oreNoise > 0.36f) {
                    tile.setOverlay(AftersiteBlocks.oreDross);
                } else if (oreNoise > 0.18f) {
                    tile.setOverlay(AftersiteBlocks.oreTrueScrap);
                }
            }
        }
    }
}
