import java.util.Random;

public abstract class Map {
    protected int width;
    protected int height;
    protected Tile[][] tiles;
    protected Random rand = new Random();

    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.tiles = new Tile[height][width];

        // Fill map using factory method
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                tiles[r][c] = createTile();
            }
        }
    }

    // Factory Method
    protected abstract Tile createTile();

    // Display map as characters
    public void display() {
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                System.out.print(tiles[r][c].getCharacter() + " ");
            }
            System.out.println();
        }
    }
}
