import java.util.Arrays;
import java.util.List;

public class ListaDigimons {

    public static List<Digimon> baby = Arrays.asList(
        new Digimon("Botamon", "Baby", 5, 2, 2, 10, 0),
        new Digimon("Punimon", "Baby", 6, 2, 1, 9, 0)
    );

    public static List<Digimon> training = Arrays.asList(
        new Digimon("Koromon", "Training", 8, 3, 3, 15, 0),
        new Digimon("Tsunomon", "Training", 9, 3, 2, 14, 0)
    );

    public static List<Digimon> rookie = Arrays.asList(
        new Digimon("Agumon", "Rookie", 10, 3, 3, 30, 0),
        new Digimon("Gabumon", "Rookie", 12, 4, 4, 28, 1),
        new Digimon("Patamon", "Rookie", 8, 5, 2, 20, 0),
        new Digimon("Biyomon", "Rookie", 9, 4, 3, 25, 1),
        new Digimon("Elecmon", "Rookie", 11, 6, 3, 27, 2),
        new Digimon("Kunemon", "Rookie", 7, 3, 2, 18, 3),
        new Digimon("Penguinmon", "Rookie", 10, 5, 3, 22, 1),
        new Digimon("Betamon", "Rookie", 13, 2, 4, 35, 0),
        new Digimon("Monodramon", "Rookie", 14, 4, 5, 32, 1)
    );

    public static List<Digimon> champion = Arrays.asList(
        new Digimon("Greymon", "Champion", 30, 5, 6, 80, 0),
        new Digimon("Devimon", "Champion", 25, 6, 7, 60, 2),
        new Digimon("Birdramon", "Champion", 28, 7, 5, 55, 1),
        new Digimon("Kabuterimon", "Champion", 32, 4, 7, 85, 1),
        new Digimon("Kuwagamon", "Champion", 29, 6, 6, 70, 2),
        new Digimon("Seadramon", "Champion", 31, 5, 5, 90, 0)
    );

    public static List<Digimon> ultimate = Arrays.asList(
        new Digimon("MetalGreymon", "Ultimate", 60, 7, 9, 120, 0),
        new Digimon("SkullGreymon", "Ultimate", 55, 6, 10, 110, 3),
        new Digimon("Andromon", "Ultimate", 58, 8, 8, 100, 1),
        new Digimon("Etemon", "Ultimate", 50, 7, 7, 95, 2),
        new Digimon("Giromon", "Ultimate", 62, 6, 8, 105, 1),
        new Digimon("Mamemon", "Ultimate", 65, 5, 9, 130, 0),
        new Digimon("MegaSeadramon", "Ultimate", 63, 7, 8, 140, 0),
        new Digimon("MetalMamemon", "Ultimate", 70, 6, 10, 150, 0),
        new Digimon("Monzaemon", "Ultimate", 68, 4, 7, 160, 1),
        new Digimon("Piximon", "Ultimate", 55, 9, 7, 80, 0),
        new Digimon("Vademon", "Ultimate", 52, 8, 6, 75, 2)
    );
}
