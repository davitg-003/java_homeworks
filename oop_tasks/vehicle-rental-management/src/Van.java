public class Van extends Vehicle {

    private double cargoCapacity;

    public Van(int id, String brand, String model, double pricePerDay, double cargoCapacity) {
        super(id, brand, model, pricePerDay);
        this.cargoCapacity = cargoCapacity;
    }

    public double getCargoCapacity() {
        return cargoCapacity;
    }

    public void setCargoCapacity(double cargoCapacity) {
        this.cargoCapacity = cargoCapacity;
    }

    @Override
    public String getVehicleDetails() {
        return getBrand() + " " + getModel() + ", status: " + getStatus()
                + ", cargo capacity: " + cargoCapacity;
    }

    @Override
    public double calculateRentalPrice(int days) {
        return getPricePerDay() * days * 1.15;
    }

    @Override
    public void rent() {
        setStatus(VehicleStatus.RENTED);
    }

    @Override
    public void returnVehicle() {
        setStatus(VehicleStatus.AVAILABLE);
    }
}

