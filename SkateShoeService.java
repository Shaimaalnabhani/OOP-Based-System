import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SkateShoeService {

    private static List<SkateShoe> skateShoeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addSkateShoe() {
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

        skateShoeList.add(shoe);
        System.out.println("Skate Shoe added successfully!\n");
    }

    public static void editSkateShoe() {
        if (skateShoeList.isEmpty()) {
            System.out.println("Skate Shoe List is Empty!");
        }

        System.out.println("Enter if it has a vulcanized sole (true/false) to edit: ");
        Boolean sole = scanner.nextBoolean();
        scanner.nextLine();

        boolean found = false;
        for (SkateShoe shoe : skateShoeList) {
            if (shoe.getVulcanizedSole().equals(sole)) {
                found = true;

                System.out.println("Does it have a vulcanized sole? (true/false): ");
                Boolean newSole = scanner.nextBoolean();
                shoe.setVulcanizedSole(newSole);
                scanner.nextLine();

                System.out.println("Does it have reinforced stitching? (true/false): ");
                Boolean stitch = scanner.nextBoolean();
                shoe.setReinforcedStitching(stitch);
                scanner.nextLine();

                System.out.println("Does it have a padded tongue? (true/false): ");
                Boolean tongue = scanner.nextBoolean();
                shoe.setPaddedTongue(tongue);
                scanner.nextLine();

                System.out.println("Skate Shoe updated successfully!");
            }
        }

        if (!found) {
            System.out.println("Please enter valid sole type (true/false).");
        }
    }

    public static void removeSkateShoe() {
        System.out.println("Enter if it has a vulcanized sole (true/false) to remove: ");
        Boolean sole = scanner.nextBoolean();
        scanner.nextLine();

        if (skateShoeList.isEmpty()) {
            System.out.println("Skate Shoe List is Empty!");
        }

        boolean found = false;
        SkateShoe toRemove = null;

        for (SkateShoe shoe : skateShoeList) {
            if (shoe.getVulcanizedSole().equals(sole)) {
                found = true;
                toRemove = shoe;
            }
        }

        if (found) {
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
