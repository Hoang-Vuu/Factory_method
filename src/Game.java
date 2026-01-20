import java.util.Scanner;

public class Game {

    // Factory method for maps
    public static Map createMap(String type, int width, int height) {
        if (type.equalsIgnoreCase("city")) {
            return new CityMap(width, height);
        } else {
            return new WildernessMap(width, height);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Choose map type (city / wilderness): ");
        String type = in.nextLine();

        Map map = createMap(type, 10, 6);  // Example map size

        System.out.println("\nGenerated Map:");
        map.display();
    }
}
