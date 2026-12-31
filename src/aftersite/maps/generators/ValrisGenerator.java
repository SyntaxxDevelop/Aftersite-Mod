package aftersite.maps.generators;

import arc.graphics.Color;
import arc.math.Mathf;
import arc.math.geom.Vec3;
import arc.util.noise.Simplex;
import mindustry.maps.generators.PlanetGenerator;
import mindustry.type.Sector;

public class ValrisGenerator extends PlanetGenerator {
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
    public void getColor(Vec3 position, Color out) {
        float h = getHeight(position);
        if (h < 0.35f) out.set(Color.valueOf("464a50"));
        else if (h < 0.65f) out.set(Color.valueOf("6b7078"));
        else out.set(Color.valueOf("949aa3"));
    }
}
