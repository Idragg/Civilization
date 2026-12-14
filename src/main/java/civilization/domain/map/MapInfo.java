package civilization.domain.map;

public class MapInfo {
    private final String id;
    private final String name;
    private final String description;
    private final Map map;

    public MapInfo(String id, String name, String description, Map map) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.map = map;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Map getMap() { return map; }

    @Override
    public String toString() { return name; }
}
