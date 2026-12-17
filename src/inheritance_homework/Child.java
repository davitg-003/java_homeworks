package inheritance_homework;

public class Child extends Parent {
    @Override
    public void showMessage() {
        System.out.println("Hello Child class");
    }

    public void showParentMessage() {
        super.showMessage();
    }
}
