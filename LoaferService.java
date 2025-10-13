import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LoaferService {

    private static List<Loafer> loaferShoeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addLoaferShoe() {
        Loafer shoe = new Loafer();

        System.out.println("Is it a Slip-On Design? (true/false): ");
        Boolean slipOn = scanner.nextBoolean();
        shoe.setSlipOnDesign(slipOn);
        scanner.nextLine();

        System.out.println("Enter Ornamentation (Penny / Tassel / Horsebit): ");
        String ornament = scanner.nextLine();
        shoe.setOrnamentation(ornament);

        System.out.println("Enter Construction Method (Goodyear Welt / Blake Stitch): ");
        String construction = scanner.nextLine();
        shoe.setConstructionMethod(construction);

        loaferShoeList.add(shoe);
        System.out.println("Loafer Shoe added successfully!\n");
    }

    public static void editLoaferShoe() {
        if (loaferShoeList.isEmpty()) {
            System.out.println("Loafer Shoe List is Empty!");
        }

        System.out.println("Enter Ornamentation to edit: ");
        String ornament = scanner.nextLine();

        boolean found = false;
        for (Loafer shoe : loaferShoeList) {
            if (shoe.getOrnamentation().equalsIgnoreCase(ornament)) {
                found = true;

                System.out.println("Is it a Slip-On Design? (true/false): ");
                Boolean slipOn = scanner.nextBoolean();
                shoe.setSlipOnDesign(slipOn);
                scanner.nextLine();

                System.out.println("Enter new Ornamentation (Penny / Tassel / Horsebit): ");
                String newOrnament = scanner.nextLine();
                shoe.setOrnamentation(newOrnament);

                System.out.println("Enter Construction Method (Goodyear Welt / Blake Stitch): ");
                String construction = scanner.nextLine();
                shoe.setConstructionMethod(construction);

                System.out.println("Loafer Shoe updated successfully!");
            }
        }

        if (!found) {
            System.out.println("Please enter a valid Ornamentation.");
        }
    }

    public static void removeLoaferShoe() {
        System.out.println("Enter Ornamentation to remove: ");
        String ornament = scanner.nextLine();

        if (loaferShoeList.isEmpty()) {
            System.out.println("Loafer Shoe List is Empty!");
        }

        boolean found = false;
        Loafer toRemove = null;

        for (Loafer shoe : loaferShoeList) {
            if (shoe.getOrnamentation().equalsIgnoreCase(ornament)) {
                found = true;
                toRemove = shoe;
            }
        }

        if (found) {
            loaferShoeList.remove(toRemove);
            System.out.println("Loafer Shoe removed successfully!");
        } else {
            System.out.println("Please enter a valid Ornamentation.");
        }
    }

    public static void displayLoaferShoes() {
        if (loaferShoeList.isEmpty()) {
            System.out.println("No Loafer Shoes available.");
        } else {
            System.out.println("------ Display All Loafer Shoes ------");
            for (Loafer shoe : loaferShoeList) {
                System.out.println("Slip-On Design: " + shoe.getSlipOnDesign());
                System.out.println("Ornamentation: " + shoe.getOrnamentation());
                System.out.println("Construction Method: " + shoe.getConstructionMethod());
                System.out.println("=====================================");
            }
        }
    }
}
