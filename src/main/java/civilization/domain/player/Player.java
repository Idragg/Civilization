package civilization.domain.player;

public class Player {
    private int gold;
    private String name;
    private ColorRGB rgb;

    public Player(String name) {
        rgb = new ColorRGB();
        this.name = name;
        gold = 0;
    }

    public int getGold() {
        return gold;
    }

    public String getName() {
        return name;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }

    public ColorRGB getRgb() {
        return rgb;
    }

    public void setRgb(ColorRGB rgb) {
        this.rgb = rgb;
    }
}
