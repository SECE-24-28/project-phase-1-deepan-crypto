import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CarRentalManager manager = new CarRentalManager("cars.txt");

        while (true) {
            System.out.println("\n1. Add Car");
            System.out.println("2. View All Cars");
            System.out.println("3. Update Car");
            System.out.println("4. Delete Car");
            System.out.println("5. Rent Car");
            System.out.println("6. Return Car");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid input");
                continue;
            }

            if (choice == 1) {
                System.out.print("Enter car ID: ");
                String id = sc.nextLine().trim();
                System.out.print("Enter brand: ");
                String brand = sc.nextLine().trim();
                System.out.print("Enter model: ");
                String model = sc.nextLine().trim();
                System.out.print("Enter rate per day: ");
                double rate;
                try {
                    rate = Double.parseDouble(sc.nextLine().trim());
                } catch (Exception e) {
                    System.out.println("Invalid rate");
                    continue;
                }
                manager.addCar(id, brand, model, rate);

            } else if (choice == 2) {
                manager.viewCars();

            } else if (choice == 3) {
                System.out.print("Enter car ID to update: ");
                String idToUpdate = sc.nextLine().trim();
                System.out.print("Enter new brand: ");
                String newBrand = sc.nextLine().trim();
                System.out.print("Enter new model: ");
                String newModel = sc.nextLine().trim();
                System.out.print("Enter new rate per day: ");
                double newRate;
                try {
                    newRate = Double.parseDouble(sc.nextLine().trim());
                } catch (Exception e) {
                    System.out.println("Invalid rate");
                    continue;
                }
                manager.updateCar(idToUpdate, newBrand, newModel, newRate);

            } else if (choice == 4) {
                System.out.print("Enter car ID to delete: ");
                String idToDelete = sc.nextLine().trim();
                manager.deleteCar(idToDelete);

            } else if (choice == 5) {
                System.out.print("Enter car ID to rent: ");
                String idToRent = sc.nextLine().trim();
                manager.rentCar(idToRent);

            } else if (choice == 6) {
                System.out.print("Enter car ID to return: ");
                String idToReturn = sc.nextLine().trim();
                manager.returnCar(idToReturn);

            } else if (choice == 7) {
                System.out.println("Exit");
                break;

            } else {
                System.out.println("Invalid choice");
            }
        }

        
    }
}
