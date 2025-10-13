import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HighTopSneakerService {

    private static List<HighTopSneaker> highTopSneakerList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addHighTopSneaker() {
        HighTopSneaker shoe = new HighTopSneaker();

        System.out.println("Enter Ankle Support Level (Low / Medium / High): ");
        String support = scanner.nextLine();
        shoe.setAnkleSupportLevel(support);

        System.out.println("Enter Lacing System (Simple / Cross / Complex): ");
        String lacing = scanner.nextLine();
        shoe.setLacingSystem(lacing);

        System.out.println("Enter Iconic Design Era (e.g., 1980s, 1990s, 2000s): ");
        String era = scanner.nextLine();
        shoe.setIconicDesignEra(era);

        highTopSneakerList.add(shoe);
        System.out.println("High-Top Sneaker added successfully!\n");
    }

    public static void editHighTopSneaker() {
        if (highTopSneakerList.isEmpty()) {
            System.out.println("High-Top Sneaker List is Empty!");
        }

        System.out.println("Enter Ankle Support Level (Low / Medium / High) to edit: ");
        String support = scanner.nextLine();

        boolean found = false;
        for (HighTopSneaker shoe : highTopSneakerList) {
            if (shoe.getAnkleSupportLevel().equalsIgnoreCase(support)) {
                found = true;

                System.out.println("Enter new Ankle Support Level (Low / Medium / High): ");
                String newSupport = scanner.nextLine();
                shoe.setAnkleSupportLevel(newSupport);

                System.out.println("Enter new Lacing System (Simple / Cross / Complex): ");
                String lacing = scanner.nextLine();
                shoe.setLacingSystem(lacing);

                System.out.println("Enter new Iconic Design Era (e.g., 1980s, 1990s, 2000s): ");
                String era = scanner.nextLine();
                shoe.setIconicDesignEra(era);

                System.out.println("High-Top Sneaker updated successfully!");
            }
        }

        if (!found) {
            System.out.println("Please enter a valid Ankle Support Level.");
        }
    }

    public static void removeHighTopSneaker() {
        System.out.println("Enter Ankle Support Level (Low / Medium / High) to remove: ");
        String support = scanner.nextLine();

        if (highTopSneakerList.isEmpty()) {
            System.out.println("High-Top Sneaker List is Empty!");
        }

        boolean found = false;
        HighTopSneaker toRemove = null;

        for (HighTopSneaker shoe : highTopSneakerList) {
            if (shoe.getAnkleSupportLevel().equalsIgnoreCase(support)) {
                found = true;
                toRemove = shoe;
            }
        }

        if (found) {
            highTopSneakerList.remove(toRemove);
            System.out.println("High-Top Sneaker removed successfully!");
        } else {
            System.out.println("Please enter a valid Ankle Support Level.");
        }
    }

    public static void displayHighTopSneakers() {
        if (highTopSneakerList.isEmpty()) {
            System.out.println("No High-Top Sneakers available.");
        } else {
            System.out.println("------ Display All High-Top Sneakers ------");
            for (HighTopSneaker shoe : highTopSneakerList) {
                System.out.println("Ankle Support Level: " + shoe.getAnkleSupportLevel());
                System.out.println("Lacing System: " + shoe.getLacingSystem());
                System.out.println("Iconic Design Era: " + shoe.getIconicDesignEra());
                System.out.println("==========================================");
            }
        }
    }
}
