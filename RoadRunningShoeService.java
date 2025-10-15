import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RoadRunningShoeService {

    private static List<RoadRunningShoe> roadRunningShoeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static RoadRunningShoe addInput() {
        RoadRunningShoe shoe = new RoadRunningShoe();

        System.out.println("Enter Cushioning Level: (Minimal / Moderate / Maximal): ");
        String depth = scanner.nextLine();
        shoe.setCushioningLevel(depth);

        System.out.println("Enter Heel to Toe Drop :");
        Double drop = scanner.nextDouble();
        shoe.setHeelToToeDrop(drop);
        scanner.nextLine();

        System.out.println("Enter Upper Material Breathability (High / Medium / Low) :  ");
        String breath = scanner.nextLine();
        shoe.setUpperMaterialBreathability(breath);

        return shoe;
    }

    public static void save(RoadRunningShoe shoe) {
        RoadRunningShoe newShoe=addInput();
        roadRunningShoeList.add(newShoe);
        System.out.println("The  Road Running Shoe added successfully!\n");
    }

    public static String editRoadRunningShoe() {
        if (roadRunningShoeList.isEmpty()) {
            System.out.println("Road Running Shoe List is Empty!");
            return null;
        }
        System.out.println("Enter Cushioning Level to edit: ");
        String depth = scanner.nextLine();
        return depth;
    }

    public static void edit() {
        if (roadRunningShoeList.isEmpty()) {
            System.out.println("Road Running Shoe List is Empty!");
        }
        System.out.println("Enter Cushioning Level to edit: ");
        String depth = scanner.nextLine();

        RoadRunningShoe selectedShoe=null;

        for (RoadRunningShoe shoe : roadRunningShoeList) {
            if (shoe.getCushioningLevel().equalsIgnoreCase(depth)) {
                selectedShoe = shoe;
            }
        }
         if (selectedShoe!=null){

                System.out.println("Enter Cushioning Level: (Minimal / Moderate / Maximal):");
                String level = scanner.nextLine();
                selectedShoe.setCushioningLevel(level);


                System.out.println("Enter Heel to Toe Drop :");
                Double drop = scanner.nextDouble();
                selectedShoe.setHeelToToeDrop(drop);
                scanner.nextLine();

                System.out.println("Enter Upper Material Breathability (High / Medium / Low) :  ");
                String breath = scanner.nextLine();
                selectedShoe.setUpperMaterialBreathability(breath);

                System.out.println("Road Running Shoe updated successfully!");
         }
         else {
            System.out.println("Please Enter Valid depth");
        }
    }

    public static void remove() {
        if (roadRunningShoeList.isEmpty()) {
            System.out.println("Road Running Shoe List is Empty!");
        }

        System.out.println("Enter Cushioning Level to remove: ");
        String depth = scanner.nextLine();


        RoadRunningShoe toRemove = null;

        for (RoadRunningShoe shoe : roadRunningShoeList) {
            if (shoe.getCushioningLevel().equalsIgnoreCase(depth)) {

                toRemove = shoe;
            }
        }
        if (toRemove!=null) {
            roadRunningShoeList.remove(toRemove);
            System.out.println("Road Running Shoe removed successfully!");
        } else {
            System.out.println("Please Enter Valid depth");
        }
    }

    public static void displayRoadRunningShoe() {
        if (roadRunningShoeList.isEmpty()) {
            System.out.println("No Shoes available ");
        } else {
            System.out.println("------Display All Road Running Shoes------");
            for (RoadRunningShoe shoe : roadRunningShoeList) {
                System.out.println("Cushioning Level :" + shoe.getCushioningLevel() + "\n" +
                        "Heel to Toe Drop " + shoe.getHeelToToeDrop() + "\n" +
                        "Upper Material Breathability " + shoe.getUpperMaterialBreathability());
                System.out.println("==============================");
            }
        }
    }
}

