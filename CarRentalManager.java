import java.io.*;
import java.util.*;

public class CarRentalManager {
    private String fileName;
    private Car[] cars;
    private int carCount;

    public CarRentalManager(String fileName) {
        this.fileName = fileName;
        this.cars = new Car[1000];
        this.carCount = 0;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Car[] readCarsFromFile() {
        Car[] tempCars = new Car[1000];
        int count = 0;
        try {
            File f = new File(fileName);
            if (!f.exists()) {
                f.createNewFile();
            }
            Scanner sc = new Scanner(f);
            while (sc.hasNextLine()) {
                if (count >= 1000) break;
                String line = sc.nextLine().trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split("\\|");
                    if (parts.length == 5) {
                        String id = parts[0];
                        String brand = parts[1];
                        String model = parts[2];
                        double rate = 0.0;
                        try { rate = Double.parseDouble(parts[3]); } catch (NumberFormatException e) { rate = 0.0; }
                        boolean available = parts[4].equalsIgnoreCase("Y");
                        Car car = new Car(id, brand, model, rate, available);
                        tempCars[count++] = car;
                    }
                }
            }
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        Car[] cars = new Car[count];
        for (int i = 0; i < count; i++) {
            cars[i] = tempCars[i];
        }
        return cars;
    }

    public void writeCarsToFile(Car[] cars) {
        try {
            FileWriter fw = new FileWriter(fileName, false);
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter pw = new PrintWriter(bw);
            for (int i = 0; i < cars.length; i++) {
                if (cars[i] != null) {
                    Car c = cars[i];
                    pw.println(c.getId() + "|" + c.getBrand() + "|" + c.getModel() + "|" + c.getRatePerDay() + "|" + (c.isAvailable() ? "Y" : "N"));
                }
            }
            pw.close();
            bw.close();
            fw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadCars() {
        Car[] loadedCars = readCarsFromFile();
        this.cars = new Car[1000];
        this.carCount = 0;
        for (int i = 0; i < loadedCars.length; i++) {
            if (loadedCars[i] != null) {
                this.cars[this.carCount++] = loadedCars[i];
            }
        }
    }

    public void saveCars() {
        Car[] toSave = new Car[carCount];
        for (int i = 0; i < carCount; i++) {
            toSave[i] = cars[i];
        }
        writeCarsToFile(toSave);
    }

    public void addCar(String id, String brand, String model, double ratePerDay) {
        loadCars();

        for (int i = 0; i < carCount; i++) {
            if (cars[i].getId().equals(id)) {
                System.out.println("Car ID already exists");
                return;
            }
        }

        if (carCount < 1000) {
            Car newCar = new Car(id, brand, model, ratePerDay, true);
            cars[carCount++] = newCar;
            saveCars();
            System.out.println("Car added successfully");
        } else {
            System.out.println("Cannot add more cars");
        }
    }

    public void viewCars() {
        loadCars();
        if (carCount == 0) {
            System.out.println("No cars found");
        } else {
            System.out.println("All Cars:");
            for (int i = 0; i < carCount; i++) {
                System.out.println(cars[i]);
            }
        }
    }

    public void updateCar(String id, String newBrand, String newModel, double newRatePerDay) {
        loadCars();
        boolean found = false;

        for (int i = 0; i < carCount; i++) {
            if (cars[i].getId().equals(id)) {
                cars[i].setBrand(newBrand);
                cars[i].setModel(newModel);
                cars[i].setRatePerDay(newRatePerDay);
                found = true;
                break;
            }
        }

        if (found) {
            saveCars();
            System.out.println("Car updated successfully");
        } else {
            System.out.println("Car not found");
        }
    }

    public void deleteCar(String id) {
        loadCars();
        boolean found = false;

        for (int i = 0; i < carCount; i++) {
            if (cars[i].getId().equals(id)) {
                for (int j = i; j < carCount - 1; j++) {
                    cars[j] = cars[j + 1];
                }
                cars[carCount - 1] = null;
                carCount--;
                found = true;
                break;
            }
        }

        if (found) {
            saveCars();
            System.out.println("Car deleted successfully");
        } else {
            System.out.println("Car not found");
        }
    }

    public void rentCar(String id) {
        loadCars();
        for (int i = 0; i < carCount; i++) {
            if (cars[i].getId().equals(id)) {
                if (cars[i].isAvailable()) {
                    cars[i].setAvailable(false);
                    saveCars();
                    System.out.println("Car rented successfully");
                } else {
                    System.out.println("Car is already rented");
                }
                return;
            }
        }
        System.out.println("Car not found");
    }

    public void returnCar(String id) {
        loadCars();
        for (int i = 0; i < carCount; i++) {
            if (cars[i].getId().equals(id)) {
                if (!cars[i].isAvailable()) {
                    cars[i].setAvailable(true);
                    saveCars();
                    System.out.println("Car returned successfully");
                } else {
                    System.out.println("Car was not rented");
                }
                return;
            }
        }
        System.out.println("Car not found");
    }
}
