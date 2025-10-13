import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RacingFlatService {
    private static List<RacingFlat> racingFlatList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addRacingFlatShoe() {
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

        racingFlatList.add(shoe);
        System.out.println("The Race Flat Shoe added successfully!\n");
    }

    public static void editRacingFlatShoe() {
        if (racingFlatList.isEmpty()) {
            System.out.println("Race Flat Shoe List is Empty!");
        }

        System.out.println("Enter the type of Foam to edit:");
        String foam = scanner.nextLine();


        boolean found = false;
        for (RacingFlat shoe : racingFlatList) {
            if (shoe.getMidsoleFoamType().equalsIgnoreCase(foam)) {

                found = true;

                System.out.println("Enter Shoe Weight in gram: ");
                Double weight = scanner.nextDouble();
                shoe.setShoeWeight(weight);
                scanner.nextLine();

                System.out.println("Enter the type of Foam :");
                String fo = scanner.nextLine();
                shoe.setMidsoleFoamType(fo);

                System.out.println("Does it include a carbon plate? (true/false): ");
                Boolean carbon = scanner.nextBoolean();
                shoe.setCarbonPlateIncluded(carbon);
                scanner.nextLine();


                System.out.println("Race Flat Shoe updated successfully!");
            }
        }
        if (!found) {
            System.out.println("Please Enter valid foam type ");
        }
    }

    public static void removeRacingFlatShoe() {
        System.out.println("Enter the type of Foam  to remove:");
        String foam = scanner.nextLine();


        if (racingFlatList.isEmpty()) {
            System.out.println("Race Flat Shoe List is Empty!");
        }

        boolean found = false;
        RacingFlat toRemove = null;

        for (RacingFlat shoe : racingFlatList) {
            if (shoe.getMidsoleFoamType().equalsIgnoreCase(foam)) {
                found = true;
                toRemove = shoe;
            }
        }


        if (found) {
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
