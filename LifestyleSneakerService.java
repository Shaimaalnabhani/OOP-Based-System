import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LifestyleSneakerService {
    private static List<LifestyleSneaker> lifestyleSneakerList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addLifestyleSneaker() {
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

        lifestyleSneakerList.add(shoe);
        System.out.println("Lifestyle Sneaker added successfully!\n");
    }

    public static void editLifestyleSneaker() {
        if (lifestyleSneakerList.isEmpty()) {
            System.out.println("Lifestyle Sneaker List is Empty!");
        }

        System.out.println("Enter Colorway Name to edit: ");
        String colorway = scanner.nextLine();

        boolean found = false;
        for (LifestyleSneaker shoe : lifestyleSneakerList) {
            if (shoe.getColorwayName().equalsIgnoreCase(colorway)) {
                found = true;

                System.out.println("Enter Upper Material (e.g., Canvas, Leather, Suede): ");
                String material = scanner.nextLine();
                shoe.setUpperMaterial(material);

                System.out.println("Is this a brand collaboration? (true/false): ");
                Boolean collab = scanner.nextBoolean();
                shoe.setBrandCollaboration(collab);
                scanner.nextLine();

                System.out.println("Enter Colorway Name: ");
                String newColorway = scanner.nextLine();
                shoe.setColorwayName(newColorway);

                System.out.println("Lifestyle Sneaker updated successfully!");
            }
        }

        if (!found) {
            System.out.println("Please enter a valid Colorway Name.");
        }
    }

    public static void removeLifestyleSneaker() {
        System.out.println("Enter Colorway Name to remove: ");
        String colorway = scanner.nextLine();

        if (lifestyleSneakerList.isEmpty()) {
            System.out.println("Lifestyle Sneaker List is Empty!");
        }

        boolean found = false;
        LifestyleSneaker toRemove = null;

        for (LifestyleSneaker shoe : lifestyleSneakerList) {
            if (shoe.getColorwayName().equalsIgnoreCase(colorway)) {
                found = true;
                toRemove = shoe;
            }
        }

        if (found) {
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
