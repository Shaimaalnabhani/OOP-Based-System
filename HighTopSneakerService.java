import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HighTopSneakerService {

    private static List<HighTopSneaker> highTopSneakerList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static HighTopSneaker addInput() {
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
        return shoe;
    }

    public static void save(HighTopSneaker shoe) {
        HighTopSneaker newShoe=addInput();
        highTopSneakerList.add(newShoe);
        System.out.println("High-Top Sneaker added successfully!\n");
    }

    public static void edit() {
        if (highTopSneakerList.isEmpty()) {
            System.out.println("High-Top Sneaker List is Empty!");
        }
        System.out.println("Enter Ankle Support Level (Low / Medium / High) to edit: ");
        String support = scanner.nextLine();

        HighTopSneaker selectedShoe = null;

        for (HighTopSneaker shoe : highTopSneakerList) {
            if (shoe.getAnkleSupportLevel().equalsIgnoreCase(support)) {
                selectedShoe = shoe;
            }
        }
        if (selectedShoe != null) {
            System.out.println("Enter new Ankle Support Level (Low / Medium / High): ");
            String newSupport = scanner.nextLine();
            selectedShoe.setAnkleSupportLevel(newSupport);

            System.out.println("Enter new Lacing System (Simple / Cross / Complex): ");
            String lacing = scanner.nextLine();
            selectedShoe.setLacingSystem(lacing);

            System.out.println("Enter new Iconic Design Era (e.g., 1980s, 1990s, 2000s): ");
            String era = scanner.nextLine();
            selectedShoe.setIconicDesignEra(era);

            System.out.println("High-Top Sneaker updated successfully!");
        } else {
            System.out.println("Please enter a valid Ankle Support Level.");
        }
    }

    public static void remove() {
        if (highTopSneakerList.isEmpty()) {
            System.out.println("High-Top Sneaker List is Empty!");
            return;
        }
        System.out.println("Enter Ankle Support Level (Low / Medium / High) to remove: ");
        String support = scanner.nextLine();

        HighTopSneaker toRemove = null;

        for (HighTopSneaker shoe : highTopSneakerList) {
            if (shoe.getAnkleSupportLevel().equalsIgnoreCase(support)) {
                toRemove = shoe;
            }
        }

        if (toRemove != null) {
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
