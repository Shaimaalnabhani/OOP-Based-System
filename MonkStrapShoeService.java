import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MonkStrapShoeService {

    private static List<MonkStrapShoe> monkStrapShoeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addMonkStrapShoe() {
        MonkStrapShoe shoe = new MonkStrapShoe();

        System.out.println("Enter Number of Straps (1 or 2): ");
        Integer straps = scanner.nextInt();
        shoe.setNumberOfStraps(straps);
        scanner.nextLine();

        System.out.println("Enter Buckle Material: ");
        String buckle = scanner.nextLine();
        shoe.setBuckleMaterial(buckle);

        System.out.println("Enter Leather Finish (Polished / Patina / Suede): ");
        String finish = scanner.nextLine();
        shoe.setLeatherFinish(finish);

        monkStrapShoeList.add(shoe);
        System.out.println("Monk Strap Shoe added successfully!\n");
    }

    public static void editMonkStrapShoe() {
        if (monkStrapShoeList.isEmpty()) {
            System.out.println("Monk Strap Shoe List is Empty!");
        }

        System.out.println("Enter Buckle Material to edit: ");
        String buckle = scanner.nextLine();

        boolean found = false;
        for (MonkStrapShoe shoe : monkStrapShoeList) {
            if (shoe.getBuckleMaterial().equalsIgnoreCase(buckle)) {
                found = true;

                System.out.println("Enter Number of Straps (1 or 2): ");
                Integer straps = scanner.nextInt();
                shoe.setNumberOfStraps(straps);
                scanner.nextLine();

                System.out.println("Enter Buckle Material: ");
                String newBuckle = scanner.nextLine();
                shoe.setBuckleMaterial(newBuckle);

                System.out.println("Enter Leather Finish (Polished / Patina / Suede): ");
                String finish = scanner.nextLine();
                shoe.setLeatherFinish(finish);

                System.out.println("Monk Strap Shoe updated successfully!");
            }
        }

        if (!found) {
            System.out.println("Please enter a valid Buckle Material.");
        }
    }

    public static void removeMonkStrapShoe() {
        System.out.println("Enter Buckle Material to remove: ");
        String buckle = scanner.nextLine();

        if (monkStrapShoeList.isEmpty()) {
            System.out.println("Monk Strap Shoe List is Empty!");
        }

        boolean found = false;
        MonkStrapShoe toRemove = null;

        for (MonkStrapShoe shoe : monkStrapShoeList) {
            if (shoe.getBuckleMaterial().equalsIgnoreCase(buckle)) {
                found = true;
                toRemove = shoe;
            }
        }

        if (found) {
            monkStrapShoeList.remove(toRemove);
            System.out.println("Monk Strap Shoe removed successfully!");
        } else {
            System.out.println("Please enter a valid Buckle Material.");
        }
    }

    public static void displayMonkStrapShoes() {
        if (monkStrapShoeList.isEmpty()) {
            System.out.println("No Monk Strap Shoes available");
        } else {
            System.out.println("------ Display All Monk Strap Shoes ------");
            for (MonkStrapShoe shoe : monkStrapShoeList) {
                System.out.println("Number of Straps: " + shoe.getNumberOfStraps());
                System.out.println("Buckle Material: " + shoe.getBuckleMaterial());
                System.out.println("Leather Finish: " + shoe.getLeatherFinish());
                System.out.println("=========================================");
            }
        }
    }
}
