import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SkateShoeService {

    private static List<SkateShoe> skateShoeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static SkateShoe addInput() {
        SkateShoe shoe = new SkateShoe();

        System.out.println("Does it have a vulcanized sole? (true/false): ");
        Boolean sole = scanner.nextBoolean();
        shoe.setVulcanizedSole(sole);
        scanner.nextLine();

        System.out.println("Does it have reinforced stitching? (true/false): ");
        Boolean stitch = scanner.nextBoolean();
        shoe.setReinforcedStitching(stitch);
        scanner.nextLine();

        System.out.println("Does it have a padded tongue? (true/false): ");
        Boolean tongue = scanner.nextBoolean();
        shoe.setPaddedTongue(tongue);
        scanner.nextLine();

        return shoe;
    }

    public static void save(SkateShoe shoe) {
        SkateShoe newShoe=addInput();
        skateShoeList.add(newShoe);
        System.out.println("Skate Shoe added successfully!\n");
    }

    public static void edit() {
        if (skateShoeList.isEmpty()) {
            System.out.println("Skate Shoe List is Empty!");

        }
        System.out.println("Enter if it has a vulcanized sole (true/false) to edit: ");
        Boolean sole = scanner.nextBoolean();
        scanner.nextLine();
        SkateShoe selectedShoe = null;

        for (SkateShoe shoe : skateShoeList) {
            if (shoe.getVulcanizedSole().equals(sole)) {

                selectedShoe = shoe;
            }
        }
        if (selectedShoe != null) {

            System.out.println("Does it have a vulcanized sole? (true/false): ");
            Boolean newSole = scanner.nextBoolean();
            selectedShoe.setVulcanizedSole(newSole);
            scanner.nextLine();

            System.out.println("Does it have reinforced stitching? (true/false): ");
            Boolean stitch = scanner.nextBoolean();
            selectedShoe.setReinforcedStitching(stitch);
            scanner.nextLine();

            System.out.println("Does it have a padded tongue? (true/false): ");
            Boolean tongue = scanner.nextBoolean();
            selectedShoe.setPaddedTongue(tongue);
            scanner.nextLine();

            System.out.println("Skate Shoe updated successfully!");
        } else {
            System.out.println("Please enter valid sole type (true/false).");
        }
    }

    public static void remove() {
        if (skateShoeList.isEmpty()) {
            System.out.println("Skate Shoe List is Empty!");
        }

        System.out.println("Enter if it has a vulcanized sole (true/false) to remove: ");
        Boolean sole = scanner.nextBoolean();
        scanner.nextLine();

        SkateShoe toRemove = null;

        for (SkateShoe shoe : skateShoeList) {
            if (shoe.getVulcanizedSole().equals(sole)) {
                toRemove = shoe;
            }
        }

        if (toRemove != null) {
            skateShoeList.remove(toRemove);
            System.out.println("Skate Shoe removed successfully!");
        } else {
            System.out.println("Please enter valid sole type (true/false).");
        }
    }

    public static void displaySkateShoes() {
        if (skateShoeList.isEmpty()) {
            System.out.println("No Skate Shoes available.");
        } else {
            System.out.println("------ Display All Skate Shoes ------");
            for (SkateShoe shoe : skateShoeList) {
                System.out.println("Vulcanized Sole: " + shoe.getVulcanizedSole());
                System.out.println("Reinforced Stitching: " + shoe.getReinforcedStitching());
                System.out.println("Padded Tongue: " + shoe.getPaddedTongue());
                System.out.println("====================================");
            }
        }
    }
}
