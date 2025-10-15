import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RacingFlatService {
    private static List<RacingFlat> racingFlatList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static RacingFlat addInput() {
        RacingFlat shoe = new RacingFlat();

        System.out.println("Enter Shoe Weight in gram: ");
        Double weight = scanner.nextDouble();
        shoe.setShoeWeight(weight);
        scanner.nextLine();

        System.out.println("Enter the type of Foam :");
        String foam = scanner.nextLine();
        shoe.setMidsoleFoamType(foam);


        System.out.println("Does it include a carbon plate? (true/false): ");
        Boolean plate = scanner.nextBoolean();
        shoe.setCarbonPlateIncluded(plate);
        scanner.nextLine();

        return shoe;
    }

    public static void save(RacingFlat shoe) {
        RacingFlat newShoe=addInput();
        racingFlatList.add(newShoe);
        System.out.println("The Race Flat Shoe added successfully!\n");
    }

    public static void edit() {
        if (racingFlatList.isEmpty()) {
            System.out.println("Race Flat Shoe List is Empty!");
        }
        System.out.println("Enter the type of Foam to edit:");
        String foam = scanner.nextLine();

        RacingFlat selectedShoe = null;
        for (RacingFlat shoe : racingFlatList) {
            if (shoe.getMidsoleFoamType().equalsIgnoreCase(foam)) {
                selectedShoe = shoe;
            }
        }
        if (selectedShoe != null) {

            System.out.println("Enter Shoe Weight in gram: ");
            Double weight = scanner.nextDouble();
            selectedShoe.setShoeWeight(weight);
            scanner.nextLine();

            System.out.println("Enter the type of Foam :");
            String fo = scanner.nextLine();
            selectedShoe.setMidsoleFoamType(fo);

            System.out.println("Does it include a carbon plate? (true/false): ");
            Boolean carbon = scanner.nextBoolean();
            selectedShoe.setCarbonPlateIncluded(carbon);
            scanner.nextLine();

            System.out.println("Race Flat Shoe updated successfully!");
        } else {
            System.out.println("Please Enter valid foam type ");
        }
    }

    public static void remove() {
        if (racingFlatList.isEmpty()) {
            System.out.println("Race Flat Shoe List is Empty!");

        }
        System.out.println("Enter the type of Foam  to remove:");
        String foam = scanner.nextLine();

        RacingFlat toRemove = null;
        for (RacingFlat shoe : racingFlatList) {
            if (shoe.getMidsoleFoamType().equalsIgnoreCase(foam)) {

                toRemove = shoe;
            }
        }
        if (toRemove != null) {
            racingFlatList.remove(toRemove);
            System.out.println("Race Flat Shoe removed successfully!");
        } else {
            System.out.println("Please Enter valid foam type ");
        }
    }

    public static void displayRacingFlatShoe() {
        if (racingFlatList.isEmpty()) {
            System.out.println("No Shoes available ");
        } else {
            System.out.println("------Display All Racing Flat Shoes------");
            for (RacingFlat shoe : racingFlatList) {
                System.out.println("Shoe Weight :" + shoe.getShoeWeight() + "\n" +
                        "Shoe Foam Type " + shoe.getMidsoleFoamType() + "\n" +
                        "Does it include a carbon plate " + shoe.getCarbonPlateIncluded());
                System.out.println("==============================");
            }
        }
    }
}
