import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RunningShoeService {
    private static List<RunningShoe> runningShoesList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addRunningShoe() {
        RunningShoe shoe = new RunningShoe();

        System.out.println("Enter Shoe Sole Type: ");
        String shoeSoleType = scanner.nextLine();
        shoe.setSoleType(shoeSoleType);

        System.out.println("Is the shoe water resistant: (true/false) ");
        Boolean waterResistant = scanner.nextBoolean();
        shoe.setWaterResistant(waterResistant);
        scanner.nextLine();

        runningShoesList.add(shoe);
        System.out.println("The  Running Shoe added successfully!\n");
    }

    public static void editRunningShoe() {
        if (runningShoesList.isEmpty()) {
            System.out.println("Running Shoe List is Empty!");
        }

        System.out.println("Enter Shoe Sole Type to edit: ");
        String shoeSoleType = scanner.nextLine();

        boolean found = false;
        for (RunningShoe shoe : runningShoesList) {
            if (shoe.getSoleType().equalsIgnoreCase(shoeSoleType)) {

                found = true;

                System.out.println("Enter Shoe Solo Type: ");
                String SoleType = scanner.nextLine();
                shoe.setSoleType(SoleType);

                System.out.println("Is the shoe water resistant? : (true/false) ");
                Boolean shoeWaterRes = scanner.nextBoolean();
                shoe.setWaterResistant(shoeWaterRes);
                scanner.nextLine();

                System.out.println("Running Shoe updated successfully!");
            }
        }
        if (!found) {
            System.out.println("Please Enter Valid Sole Type");
        }
    }

    public static void removeRunningShoe() {
        System.out.println("Enter Shoe Sole Type to Remove: ");
        String shoeType = scanner.nextLine();

        if (runningShoesList.isEmpty()) {
            System.out.println("Running Shoe List is Empty!");
        }

        boolean found = false;
        RunningShoe toRemove = null;

        for (RunningShoe shoe : runningShoesList) {
            if (shoe.getSoleType().equalsIgnoreCase(shoeType)) {
                found = true;
                toRemove = shoe;
            }
        }


        if (found) {
            runningShoesList.remove(toRemove);
            System.out.println("Running Shoe removed successfully!");
        } else {
            System.out.println("Please Enter Valid Sole Type");
        }
    }

    public static void displayRunningShoe() {
        if (runningShoesList.isEmpty()) {
            System.out.println("No Shoes available ");
        } else {
            System.out.println("------Display All Running Shoes------");
            for (RunningShoe shoe : runningShoesList) {
                System.out.println("Shoe Sole Type :" + shoe.getSoleType() + "\n" +
                        "Is Shoe Water Resistant  :" + shoe.isWaterResistant());
                System.out.println("==============================");
            }
        }
    }
}
