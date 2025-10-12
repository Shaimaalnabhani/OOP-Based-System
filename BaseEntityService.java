import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BaseEntityService {

    private static List<BaseEntity> baseEntityList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addBaseEntity() {
        BaseEntity entity = new BaseEntity();

        System.out.println("Enter id : ");
        int id = scanner.nextInt();
        entity.setId(id);
        scanner.nextLine();

        System.out.println("Enter Created date : ");
        String createdDate = scanner.nextLine();
        entity.setCreatedDate(createdDate);

        System.out.println("Enter Updated date : ");
        String updatedDate = scanner.nextLine();
        entity.setUpdatedDate(updatedDate);

        baseEntityList.add(entity);
        System.out.println("The  Base Entity added successfully!\n");
    }

    public static void editBaseEntity() {
        System.out.println("Enter id of entity to edit: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean found = false;
        for (BaseEntity entity : baseEntityList) {
            if (entity.getId() == id) {

                found = true;

                System.out.println("Enter new Created date : ");
                String createdDate = scanner.nextLine();
                entity.setCreatedDate(createdDate);


                System.out.println("Enter new Updated date : ");
                String updatedDate = scanner.nextLine();
                entity.setUpdatedDate(updatedDate);

                System.out.println("The  Base Entity updated successfully!");
            }
        }
        if (!found) {
            System.out.println("Entity is not founded");
        }
    }

    public static void removeBaseEntity() {
        System.out.println("Enter id of entity to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (baseEntityList.isEmpty()) {
            System.out.println("Base Entity List is Empty!");
        }

        boolean found = false;
        BaseEntity toRemove = null;

        for (BaseEntity entity : baseEntityList) {
            if (entity.getId() == id) {
                found = true;
                toRemove = entity;
            }
        }
        if (found) {
            baseEntityList.remove(toRemove);
            System.out.println("Entity removed successfully!");
        } else {
            System.out.println("Please Enter Valid id");
        }
    }

    public static void showBaseEntity() {
        if (baseEntityList.isEmpty()) {
            System.out.println("No Entity available ");
        } else {
            System.out.println("------Display All Entities------");
            for (BaseEntity entity : baseEntityList) {
                System.out.println("Entity id :" + entity.getId() + "\n" +
                        "Entity created date:" + entity.getCreatedDate() + "\n" +
                        "Entity updated date:" + entity.getUpdatedDate());
                System.out.println("==============================");
            }
        }
    }
}
