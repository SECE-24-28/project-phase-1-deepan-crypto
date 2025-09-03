public class Car {
    private String id;
    private String brand;
    private String model;
    private double ratePerDay;
    private boolean available;

    public Car(String id, String brand, String model, double ratePerDay, boolean available) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.ratePerDay = ratePerDay;
        this.available = available;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getRatePerDay() {
        return ratePerDay;
    }

    public void setRatePerDay(double ratePerDay) {
        this.ratePerDay = ratePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return id + " - " + brand + " " + model + " - $" + ratePerDay + "/day - " + (available ? "Available" : "Rented");
    }
}
