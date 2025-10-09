import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FormalShoeService {

    private static List<FormalShoe> formalShoesList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addFormalShoe() {
        FormalShoe shoe = new FormalShoe();

        System.out.println("Enter Shoe Material Type: ");
        String shoeMaterial = scanner.nextLine();
        shoe.setMaterial(shoeMaterial);

        System.out.println("Enter Shoe color :");
        String shoeColor = scanner.nextLine();
        shoe.setColor(shoeColor);

        formalShoesList.add(shoe);
        System.out.println("The  Formal Shoe added successfully!\n");
    }

    public static void editFormalShoe() {
        System.out.println("Enter Shoe color to edit: ");
        String shoeColor = scanner.nextLine();

        boolean found = false;
        for (FormalShoe shoe : formalShoesList) {
            if (shoe.getColor().equalsIgnoreCase(shoeColor)) {

                found = true;

                System.out.println("Enter Shoe Material Type: ");
                String materialType = scanner.nextLine();
                shoe.setMaterial(materialType);

                System.out.println("Enter Shoe color :");
                String color = scanner.nextLine();
                shoe.setColor(color);

                System.out.println("Formal Shoe updated successfully!");
            }
        }
        if (!found) {
            System.out.println("Please Enter Valid Color");
        }
    }

    public static void removeFormalShoe() {
        System.out.println("Enter Shoe color to Remove: ");
        String shoeColor = scanner.nextLine();

        if (formalShoesList.isEmpty()) {
            System.out.println("Formal Shoe List is Empty!");
        }

        boolean found = false;
        FormalShoe toRemove = null;

        for (FormalShoe shoe : formalShoesList) {
            if (shoe.getColor().equalsIgnoreCase(shoeColor)) {
                found = true;
                toRemove = shoe;
            }
        }
        if (found) {
            formalShoesList.remove(toRemove);
            System.out.println("Formal Shoe removed successfully!");
        } else {
            System.out.println("Please Enter Valid Color");
        }
    }

    public static void displayFormalShoe() {
        if (formalShoesList.isEmpty()) {
            System.out.println("No Shoes available ");
        } else {
            System.out.println("------Display All Formal Shoes------");
            for (FormalShoe shoe : formalShoesList) {
                System.out.println("Shoe Material Type :" + shoe.getMaterial() + "\n" +
                        "Shoe Color:" + shoe.getColor());
                System.out.println("==============================");
            }
        }
    }
}
