package inheritance_homework;

public class Car {
    private int passengerCount;
    private char engineType;

    public Car(int passengerCount, char engineType) {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public final void setPassengerCount(int passengerCount) {
        if (passengerCount < 2) {
            throw new IllegalArgumentException("Passenger count must be at least 2.");
        }
        this.passengerCount = passengerCount;
    }

    public char getEngineType() {
        return engineType;
    }

    public final void setEngineType(char engineType) {
        boolean lowercase = engineType >= 'a' && engineType <= 'z';
        boolean uppercase = engineType >= 'A' && engineType <= 'Z';
        if (!lowercase && !uppercase) {
            throw new IllegalArgumentException("Engine type must be a letter from A-Z or a-z.");
        }
        this.engineType = engineType;
    }
}
