import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TrailRunningShoeService {
    private static List<TrailRunningShoe> trailRunningShoeList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addRunningShoe() {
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


        trailRunningShoeList.add(shoe);
        System.out.println("The  Trail Running Shoe added successfully!\n");
    }

    public static void editTrailRunningShoe() {
        if (trailRunningShoeList.isEmpty()) {
            System.out.println("Trail Running Shoe List is Empty!");
        }

        System.out.println("Enter depth of the treads on the sole to edit: ");
        Integer trialShoe = scanner.nextInt();
        scanner.nextLine();

        boolean found = false;
        for (TrailRunningShoe shoe : trailRunningShoeList) {
            if (shoe.getOutsoleLugDepth().equals(trialShoe)) {

                found = true;

                System.out.println("Enter depth of the treads on the sole to edit: ");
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

                System.out.println("Trail Running Shoe updated successfully!");
            }
        }
        if (!found) {
            System.out.println("Please Enter Valid depth");
        }
    }

    public static void removeTrailRunningShoe() {
        System.out.println("Enter depth of the treads on the sole to remove: ");
        Integer trialShoe = scanner.nextInt();
        scanner.nextLine();

        if (trailRunningShoeList.isEmpty()) {
            System.out.println("Trail Running Shoe List is Empty!");
        }

        boolean found = false;
        TrailRunningShoe toRemove = null;

        for (TrailRunningShoe shoe : trailRunningShoeList) {
            if (shoe.getOutsoleLugDepth().equals(trialShoe)) {
                found = true;
                toRemove = shoe;
            }
        }


        if (found) {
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
                        "Does it have Gore Tax Lining? " + shoe.getGoreTexLining()+ "\n"+
                       "Does it have Rock Plate? "+shoe.getRockPlatePresence());
                System.out.println("==============================");
            }
        }
    }



}
