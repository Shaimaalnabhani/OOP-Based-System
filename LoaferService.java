import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LoaferService {

    private static List<Loafer> loaferShoeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static Loafer addInput() {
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
        return shoe;
    }

    public static void save(Loafer shoe) {
        Loafer newShoe=addInput();
        loaferShoeList.add(newShoe);
        System.out.println("Loafer Shoe added successfully!\n");
    }

    public static void edit() {
        if (loaferShoeList.isEmpty()) {
            System.out.println("Loafer Shoe List is Empty!");
        }

        System.out.println("Enter Ornamentation to edit: ");
        String ornament = scanner.nextLine();

        Loafer selectedShoe = null;

        for (Loafer shoe : loaferShoeList) {
            if (shoe.getOrnamentation().equalsIgnoreCase(ornament)) {
                selectedShoe = shoe;
            }
        }
        if (selectedShoe != null) {
            System.out.println("Is it a Slip-On Design? (true/false): ");
            Boolean slipOn = scanner.nextBoolean();
            selectedShoe.setSlipOnDesign(slipOn);
            scanner.nextLine();

            System.out.println("Enter new Ornamentation (Penny / Tassel / Horsebit): ");
            String newOrnament = scanner.nextLine();
            selectedShoe.setOrnamentation(newOrnament);

            System.out.println("Enter Construction Method (Goodyear Welt / Blake Stitch): ");
            String construction = scanner.nextLine();
            selectedShoe.setConstructionMethod(construction);

            System.out.println("Loafer Shoe updated successfully!");
        } else {
            System.out.println("Please enter a valid Ornamentation.");
        }
    }

    public static void remove() {
        if (loaferShoeList.isEmpty()) {
            System.out.println("Loafer Shoe List is Empty!");
        }
        System.out.println("Enter Ornamentation to remove: ");
        String ornament = scanner.nextLine();

        Loafer toRemove = null;

        for (Loafer shoe : loaferShoeList) {
            if (shoe.getOrnamentation().equalsIgnoreCase(ornament)) {

                toRemove = shoe;
            }
        }

        if (toRemove != null) {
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
