import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OxfordShoeService {

    private static List<OxfordShoe> oxfordShoeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static OxfordShoe addInput() {
        OxfordShoe shoe = new OxfordShoe();

        System.out.println("Does it have a Closed Lacing System? (true/false): ");
        Boolean closedLacing = scanner.nextBoolean();
        shoe.setClosedLacingSystem(closedLacing);
        scanner.nextLine();

        System.out.println("Enter Toe Cap Style (Plain / Cap-Toe / Wingtip): ");
        String toeCap = scanner.nextLine();
        shoe.setToeCapStyle(toeCap);

        System.out.println("Enter Sole Material (Leather / Rubber): ");
        String sole = scanner.nextLine();
        shoe.setSoleMaterial(sole);
        return shoe;
    }

    public static void save(OxfordShoe shoe) {
        OxfordShoe newShoe=addInput();
        oxfordShoeList.add(newShoe);
        System.out.println("Oxford Shoe added successfully!\n");
    }

    public static void edit() {
        if (oxfordShoeList.isEmpty()) {
            System.out.println("Oxford Shoe List is Empty!");
        }
        System.out.println("Enter Toe Cap Style to edit: ");
        String toeCap = scanner.nextLine();

        OxfordShoe selectedShoe = null;
        for (OxfordShoe shoe : oxfordShoeList) {
            if (shoe.getToeCapStyle().equalsIgnoreCase(toeCap)) {
                selectedShoe = shoe;

            }
        }
        if (selectedShoe != null) {
            System.out.println("Does it have a Closed Lacing System? (true/false): ");
            Boolean closedLacing = scanner.nextBoolean();
            selectedShoe.setClosedLacingSystem(closedLacing);
            scanner.nextLine();

            System.out.println("Enter new Toe Cap Style (Plain / Cap-Toe / Wingtip): ");
            String newToeCap = scanner.nextLine();
            selectedShoe.setToeCapStyle(newToeCap);

            System.out.println("Enter new Sole Material (Leather / Rubber): ");
            String sole = scanner.nextLine();
            selectedShoe.setSoleMaterial(sole);

            System.out.println("Oxford Shoe updated successfully!");
        } else {
            System.out.println("Please enter a valid Toe Cap Style.");
        }
    }

    public static void remove() {
        if (oxfordShoeList.isEmpty()) {
            System.out.println("Oxford Shoe List is Empty!");
        }
        System.out.println("Enter Toe Cap Style to remove: ");
        String toeCap = scanner.nextLine();
        OxfordShoe toRemove = null;

        for (OxfordShoe shoe : oxfordShoeList) {
            if (shoe.getToeCapStyle().equalsIgnoreCase(toeCap)) {
                toRemove = shoe;
            }
        }

        if (toRemove != null) {
            oxfordShoeList.remove(toRemove);
            System.out.println("Oxford Shoe removed successfully!");
        } else {
            System.out.println("Please enter a valid Toe Cap Style.");
        }
    }

    public static void displayOxfordShoes() {
        if (oxfordShoeList.isEmpty()) {
            System.out.println("No Oxford Shoes available.");
        } else {
            System.out.println("------ Display All Oxford Shoes ------");
            for (OxfordShoe shoe : oxfordShoeList) {
                System.out.println("Closed Lacing System: " + shoe.getClosedLacingSystem());
                System.out.println("Toe Cap Style: " + shoe.getToeCapStyle());
                System.out.println("Sole Material: " + shoe.getSoleMaterial());
                System.out.println("=====================================");
            }
        }
    }
}
