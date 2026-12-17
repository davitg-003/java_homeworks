package inheritance_homework;

public class InheritanceMain {
    public static void main(String[] args) {
        Child child = new Child();
        child.showParentMessage();
        child.showMessage();

        SubClass sub = new SubClass();
        // The superclass reference reads the field declared in SuperClass.
        SuperClass parentView = sub;
        System.out.println(parentView.message);
        System.out.println(sub.message);

        Truck truck = new Truck(3, 'D');
        System.out.printf("Truck passengers: %d%n", truck.getPassengerCount());
        System.out.printf("Truck engine type: %c%n", truck.getEngineType());
        System.out.printf("Default capacity: %d%n", truck.getCapacity());
        truck.setCapacity(5000);
        System.out.printf("Updated capacity: %d%n", truck.getCapacity());
    }
}
