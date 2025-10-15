import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LifestyleSneakerService {
    private static List<LifestyleSneaker> lifestyleSneakerList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static LifestyleSneaker addInput() {
        LifestyleSneaker shoe = new LifestyleSneaker();

        System.out.println("Enter Upper Material (e.g., Canvas, Leather, Suede): ");
        String material = scanner.nextLine();
        shoe.setUpperMaterial(material);

        System.out.println("Is this a brand collaboration? (true/false): ");
        Boolean collab = scanner.nextBoolean();
        shoe.setBrandCollaboration(collab);
        scanner.nextLine();

        System.out.println("Enter Colorway Name: ");
        String colorway = scanner.nextLine();
        shoe.setColorwayName(colorway);
        return shoe;
    }

    public static void save(LifestyleSneaker shoe) {
        LifestyleSneaker newShoe=addInput();
        lifestyleSneakerList.add(newShoe);
        System.out.println("Lifestyle Sneaker added successfully!\n");
    }

    public static void editLifestyleSneaker() {
        if (lifestyleSneakerList.isEmpty()) {
            System.out.println("Lifestyle Sneaker List is Empty!");

        }
        System.out.println("Enter Colorway Name to edit: ");
        String colorway = scanner.nextLine();

        LifestyleSneaker selectedShoe = null;

        for (LifestyleSneaker shoe : lifestyleSneakerList) {
            if (shoe.getColorwayName().equalsIgnoreCase(colorway)) {
                selectedShoe = shoe;
            }
        }
        if (selectedShoe != null) {
            System.out.println("Enter Upper Material (e.g., Canvas, Leather, Suede): ");
            String material = scanner.nextLine();
            selectedShoe.setUpperMaterial(material);

            System.out.println("Is this a brand collaboration? (true/false): ");
            Boolean collab = scanner.nextBoolean();
            selectedShoe.setBrandCollaboration(collab);
            scanner.nextLine();

            System.out.println("Enter Colorway Name: ");
            String newColorway = scanner.nextLine();
            selectedShoe.setColorwayName(newColorway);

            System.out.println("Lifestyle Sneaker updated successfully!");
        } else {
            System.out.println("Please enter a valid Colorway Name.");
        }
    }

    public static void remove() {
        if (lifestyleSneakerList.isEmpty()) {
            System.out.println("Lifestyle Sneaker List is Empty!");
        }
        System.out.println("Enter Colorway Name to remove: ");
        String colorway = scanner.nextLine();

        LifestyleSneaker toRemove = null;

        for (LifestyleSneaker shoe : lifestyleSneakerList) {
            if (shoe.getColorwayName().equalsIgnoreCase(colorway)) {

                toRemove = shoe;
            }
        }

        if (toRemove != null) {
            lifestyleSneakerList.remove(toRemove);
            System.out.println("Lifestyle Sneaker removed successfully!");
        } else {
            System.out.println("Please enter a valid Colorway Name.");
        }
    }

    public static void displayLifestyleSneakers() {
        if (lifestyleSneakerList.isEmpty()) {
            System.out.println("No Sneakers available.");
        } else {
            System.out.println("------ Display All Lifestyle Sneakers ------");
            for (LifestyleSneaker shoe : lifestyleSneakerList) {
                System.out.println("Upper Material: " + shoe.getUpperMaterial());
                System.out.println("Brand Collaboration: " + shoe.getBrandCollaboration());
                System.out.println("Colorway Name: " + shoe.getColorwayName());
                System.out.println("===========================================");
            }
        }
    }
}
