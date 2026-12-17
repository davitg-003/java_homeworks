package inheritance_homework;

public class Truck extends Car {
    private int capacity = 0;

    public Truck(int passengerCount, char engineType) {
        super(passengerCount, engineType);
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
