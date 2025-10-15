import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TrailRunningShoeService {
    private static List<TrailRunningShoe> trailRunningShoeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static TrailRunningShoe addInput() {
        TrailRunningShoe shoe = new TrailRunningShoe();

        System.out.println("Enter depth of the treads on the sole : ");
        Integer depth = scanner.nextInt();
        shoe.setOutsoleLugDepth(depth);
        scanner.nextLine();

        System.out.println("Does it have Gore Tax Lining? (true/false) ");
        Boolean gore = scanner.nextBoolean();
        shoe.setGoreTexLining(gore);
        scanner.nextLine();

        System.out.println("Does it have Rock Plate? (true/false) ");
        Boolean plate = scanner.nextBoolean();
        shoe.setRockPlatePresence(plate);
        scanner.nextLine();

        return shoe;
    }

    public static void save(TrailRunningShoe shoe) {
        TrailRunningShoe newShoe=addInput();
        trailRunningShoeList.add(newShoe);
        System.out.println("The Trail Running Shoe added successfully!\n");
    }

    public static void edit() {
        if (trailRunningShoeList.isEmpty()) {
            System.out.println("Trail Running Shoe List is Empty!");
        }
        System.out.println("Enter depth of the treads on the sole to edit: ");
        Integer trialShoe = scanner.nextInt();
        scanner.nextLine();

        TrailRunningShoe selectedShoe = null;

        for (TrailRunningShoe shoe : trailRunningShoeList) {
            if (shoe.getOutsoleLugDepth().equals(trialShoe)) {

                selectedShoe = shoe;
            }
        }
        if (selectedShoe != null) {
            System.out.println("Enter depth of the treads on the sole to edit: ");
            Integer depth = scanner.nextInt();
            selectedShoe.setOutsoleLugDepth(depth);
            scanner.nextLine();

            System.out.println("Does it have Gore Tax Lining? (true/false) ");
            Boolean gore = scanner.nextBoolean();
            selectedShoe.setGoreTexLining(gore);
            scanner.nextLine();

            System.out.println("Does it have Rock Plate? (true/false) ");
            Boolean plate = scanner.nextBoolean();
            selectedShoe.setRockPlatePresence(plate);
            scanner.nextLine();

            System.out.println("Trail Running Shoe updated successfully!");
        }
    }

    public static void remove() {
        if (trailRunningShoeList.isEmpty()) {
            System.out.println("Trail Running Shoe List is Empty!");

        }
        System.out.println("Enter depth of the treads on the sole to remove: ");
        Integer trialShoe = scanner.nextInt();
        scanner.nextLine();

        TrailRunningShoe toRemove = null;

        for (TrailRunningShoe shoe : trailRunningShoeList) {
            if (shoe.getOutsoleLugDepth().equals(trialShoe)) {
                toRemove = shoe;
            }
        }

        if (toRemove != null) {
            trailRunningShoeList.remove(toRemove);
            System.out.println("Trail Running Shoe removed successfully!");
        } else {
            System.out.println("Please Enter Valid depth");
        }
    }

    public static void displayTrailRunningShoe() {
        if (trailRunningShoeList.isEmpty()) {
            System.out.println("No Shoes available ");
        } else {
            System.out.println("------Display All Trail Running Shoes------");
            for (TrailRunningShoe shoe : trailRunningShoeList) {
                System.out.println("Shoe depth :" + shoe.getOutsoleLugDepth() + "\n" +
                        "Does it have Gore Tax Lining? " + shoe.getGoreTexLining() + "\n" +
                        "Does it have Rock Plate? " + shoe.getRockPlatePresence());
                System.out.println("==============================");
            }
        }
    }


}
