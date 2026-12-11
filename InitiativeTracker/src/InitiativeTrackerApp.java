import java.util.random.*;
import java.util.Scanner;
import java.util.ArrayList;

public class InitiativeTrackerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Monster> monsters = new ArrayList<>();

        System.out.println("Initiative Tracker App");
        System.out.println("What die will be used for initiative?");
        System.out.println("1. d4" + "\n"
                            + "2. d6" + "\n"
                + "3. d8" + "\n"
                + "4. d10" + "\n"
                + "5. d12" + "\n"
                + "6. d20");
        String dieChoice = scanner.next();
        System.out.println("how many players are in the game?");
        int numPlayers = scanner.nextInt();
        System.out.println("How many monsters are in combat?");
        int numMonsters = scanner.nextInt();

        for (int i = 0; i < numMonsters; i++) {
            System.out.println("Enter the name of monster " + (i + 1) + ":");
            String name = scanner.next();
            System.out.println("Enter the initiative bonus for " + name + ":");
            int initiativeBonus = scanner.nextInt();
            monsters.add(new Monster(name, initiativeBonus));
            switch (dieChoice) {
                case "1":
                    // Handle d4
                    monsters.get(i).setInitiative(RandomGenerator.getDefault().nextInt(1, 5) + initiativeBonus);
                    break;
                case "2":
                    // Handle d6
                    monsters.get(i).setInitiative(RandomGenerator.getDefault().nextInt(1, 7) + initiativeBonus);
                    break;
                case "3":
                    // Handle d8
                    monsters.get(i).setInitiative(RandomGenerator.getDefault().nextInt(1, 9) + initiativeBonus);
                    break;
                case "4":
                    // Handle d10
                    monsters.get(i).setInitiative(RandomGenerator.getDefault().nextInt(1, 11) + initiativeBonus);
                    break;
                case "5":
                    // Handle d12
                    monsters.get(i).setInitiative(RandomGenerator.getDefault().nextInt(1, 13) + initiativeBonus);
                    break;
                case "6":
                    // Handle d20
                    monsters.get(i).setInitiative(RandomGenerator.getDefault().nextInt(1, 21) + initiativeBonus);
                    break;
                default:
                    System.out.println("Invalid die choice.");
                    break;
            }
        }
    }
}

                