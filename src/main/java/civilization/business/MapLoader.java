package civilization.business;

import civilization.domain.map.Map;
import civilization.domain.map.MapInfo;
import civilization.domain.map.TerrainType;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class MapLoader {
    public List<MapInfo> loadMaps() {
        List<MapInfo> maps = new ArrayList<>();

        for (int i = 1; i <= 4; i++) {
            String resource = "/maps/map-" + i + ".json";
            try (InputStream input = getClass().getResourceAsStream(resource)) {
                if (input == null) {
                    throw new IllegalStateException("Mapbestand niet gevonden: " + resource);
                }

                JsonObject json = JsonParser.parseReader(
                        new InputStreamReader(input, StandardCharsets.UTF_8)
                ).getAsJsonObject();

                JsonArray rows = json.getAsJsonArray("terrain");
                int height = rows.size();
                int width = rows.get(0).getAsJsonArray().size();
                TerrainType[][] terrain = new TerrainType[width][height];

                for (int row = 0; row < height; row++) {
                    JsonArray cells = rows.get(row).getAsJsonArray();
                    if (cells.size() != width) {
                        throw new IllegalArgumentException("Ongeldige map: rijen hebben verschillende breedtes.");
                    }
                    for (int col = 0; col < width; col++) {
                        terrain[col][row] = TerrainType.valueOf(cells.get(col).getAsString());
                    }
                }

                Map map = new Map(terrain);
                maps.add(new MapInfo(
                        json.get("id").getAsString(),
                        json.get("name").getAsString(),
                        json.get("description").getAsString(),
                        map
                ));
            } catch (Exception exception) {
                throw new IllegalStateException("Kon map " + i + " niet laden.", exception);
            }
        }

        return maps;
    }
}
