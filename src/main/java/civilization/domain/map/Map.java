package civilization.domain.map;

public class Map {
    private Tile[][] tiles;
    private int width;
    private int height;

    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.tiles = new Tile[width][height];

        // Fallback map; normally maps are loaded from JSON.
        for (int col = 0; col < width; col++) {
            for (int row = 0; row < height; row++) {
                tiles[col][row] = new Tile(TerrainType.GRASSLAND, row, col);
            }
        }
    }

    public Map(TerrainType[][] terrain) {
        this.width = terrain.length;
        this.height = terrain[0].length;
        this.tiles = new Tile[width][height];

        for (int col = 0; col < width; col++) {
            for (int row = 0; row < height; row++) {
                tiles[col][row] = new Tile(terrain[col][row], row, col);
            }
        }
    }

    public int getHeight() { return height; }
    public int getWidth() { return width; }

    public Tile getTile(int row, int col) {
        if (col >= 0 && col < width && row >= 0 && row < height) {
            return tiles[col][row];
        }
        return null;
    }
}
