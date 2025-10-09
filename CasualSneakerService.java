import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CasualSneakerService {
    private static List<CasualSneaker> casualShoesList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addCasualSneakerShoe() {
        CasualSneaker shoe = new CasualSneaker();

        System.out.println("Enter Shoe Style: ");
        String style = scanner.nextLine();
        shoe.setStyle(style);

        System.out.println("Is The Shoe lightweight? (true/false):");
        Boolean weight = scanner.nextBoolean();
        shoe.setLightweight(weight);
        scanner.nextLine();

        casualShoesList.add(shoe);
        System.out.println("The Casual Sneaker  added successfully!\n");
    }

    public static void editCasualSneakerShoe() {
        if (casualShoesList.isEmpty()) {
            System.out.println("No Shoes available ");
        }

        System.out.println("Enter Sneaker Style to edit: ");
        String sneakerStyle = scanner.nextLine();

        boolean found = false;
        for (CasualSneaker shoe : casualShoesList) {
            if (shoe.getStyle().equalsIgnoreCase(sneakerStyle)) {
                found = true;

                System.out.println("Enter Casual Sneaker Style : ");
                String style = scanner.nextLine();
                shoe.setStyle(style);

                System.out.println("Is The Shoe lightweight? (true/false):");
                Boolean weight = scanner.nextBoolean();
                shoe.setLightweight(weight);
                scanner.nextLine();

                System.out.println("Causal Sneaker Shoe updated successfully!");
            }
        }
        if (!found) {
            System.out.println("Please Enter Valid Style");
        }
    }

    public static void removeCasualSneakerShoe() {
        System.out.println("Enter Sneaker Style to Remove: ");
        String sneakerStyle = scanner.nextLine();

        if (casualShoesList.isEmpty()) {
            System.out.println("Casual Sneaker List is Empty!");
        }

        boolean found = false;
        CasualSneaker toRemove = null;

        for (CasualSneaker shoe : casualShoesList) {
            if (shoe.getStyle().equalsIgnoreCase(sneakerStyle)) {
                found = true;
                toRemove = shoe;
            }
        }
        if (found) {
            casualShoesList.remove(toRemove);
            System.out.println("Casual Sneaker removed successfully!");
        } else {
            System.out.println("Please Enter Valid Style");
        }
    }

    public static void displayCasualSneakerShoe() {
        if (casualShoesList.isEmpty()) {
            System.out.println("No Shoes available ");
        } else {
            System.out.println("------Display All Casual Sneaker Shoes------");
            for (CasualSneaker shoe : casualShoesList) {
                System.out.println("Casual Sneaker Style :" + shoe.getStyle() + "\n" +
                        "Is The Shoe lightweight :" + shoe.isLightweight());
                System.out.println("==============================");
            }
        }
    }
}
