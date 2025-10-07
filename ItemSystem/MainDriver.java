package ItemSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainDriver {

    public static List<Shoe> shoesList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);
    public static Integer mainMenuOption = 0;

    public static void main(String[] args) {
        while (mainMenuOption != 5) {

            showMainMenu();
            mainMenuOption = scanner.nextInt();
            scanner.nextLine();

            if (mainMenuOption == 1) {
                addItem();
            } else if (mainMenuOption == 2) {
                editItem();
            } else if (mainMenuOption == 3) {
                removeItem();
            } else if (mainMenuOption == 4) {
                displayShoes();
            } else if (mainMenuOption == 5) {
                System.out.println("Exiting");
            } else {
                System.out.println("Invalid choice , Try again");
            }
        }
    }

    public static void showMainMenu() {
        System.out.println("===== Item Management Menu =====");
        System.out.println("""
                1- Add a New Item
                2- Edit an Existing Item
                3- Remove an Item
                4- Display All Items
                5- Exit
                """);
        System.out.println("==============================");
        System.out.println("Please enter your choice:");
    }

    public static void addItem() {
        Shoe shoe = new Shoe();

        System.out.println("Enter Shoe ID: ");
        Integer shoeId = scanner.nextInt();
        shoe.setId(shoeId);
        scanner.nextLine();

        System.out.println("Enter Shoe Brand Name: ");
        String brandName = scanner.nextLine();
        shoe.setBrand(brandName);

        System.out.println("Enter Shoe Price: ");
        Double shoePrice = scanner.nextDouble();
        shoe.setPrice(shoePrice);
        scanner.nextLine();


        System.out.println("Enter Shoe Type: ");
        String shoeType = scanner.nextLine();
        shoe.setType(shoeType);

        System.out.println("Enter Shoe Size: ");
        Integer shoeSize = scanner.nextInt();
        shoe.setSize(shoeSize);
        scanner.nextLine();

        shoesList.add(shoe);
        System.out.println("The Shoe added successfully!\n");
    }

    public static void editItem() {
        System.out.println("Enter Shoe ID to edit: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (id <= 0) {
            System.out.println("Please Enter Valid id");
        }
        boolean found = false;
        for (Shoe shoe : shoesList) {
            if (shoe.getId() == id) {

                found = true;

                System.out.println("Enter Shoe Brand Name: ");
                String brandName = scanner.nextLine();
                shoe.setBrand(brandName);

                System.out.println("Enter Shoe Price: ");
                Double shoePrice = scanner.nextDouble();
                shoe.setPrice(shoePrice);
                scanner.nextLine();

                System.out.println("Enter Shoe Type: ");
                String shoeType = scanner.nextLine();
                shoe.setType(shoeType);

                System.out.println("Enter Shoe Size: ");
                Integer shoeSize = scanner.nextInt();
                shoe.setSize(shoeSize);
                scanner.nextLine();

                System.out.println("Shoe updated successfully!");
            }
        }
        if (!found) {
            System.out.println("Please Enter Valid id");
        }
    }

    public static void removeItem() {
        System.out.println("Enter  Shoe Id to Remove: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();

        if (id <= 0) {
            System.out.println("Please Enter Valid id");
        }

        boolean found = false;
        Shoe toRemove = null;

        for (Shoe shoe : shoesList) {
            if (shoe.getId() == id) {
                found = true;
                toRemove = shoe;
            }
        }
        if (found) {
            shoesList.remove(toRemove);
            System.out.println("Shoe removed successfully!");
        } else {
            System.out.println("Please Enter Valid id");
        }
    }

    public static void displayShoes() {
        if (shoesList.isEmpty()) {
            System.out.println("No Shoes  available ");
        } else {
            System.out.println("------Display All Shoes------");
            for (Shoe shoe : shoesList) {
                System.out.println("Shoe ID :" + shoe.getId() + "\n" +
                        "Shoe Brand :" + shoe.getBrand() + "\n" +
                        "Shoe Price :" + shoe.getPrice() + "\n" +
                        "Shoe Type :" + shoe.getType() + "\n" +
                        "Shoe Size :" + shoe.getSize());
                System.out.println("==============================");
            }
        }
    }
}
