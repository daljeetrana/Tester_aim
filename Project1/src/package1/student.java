package package1;

public class student {

    int age; // instance variable

    // Method inside the class (not inside main)
    public void display1() {
        System.out.println("You are Welcome");
    }

    // Main method (entry point)
    public static void main(String[] args) {
        System.out.println("Winner Winner");
        System.out.println("We Win together");

        // Create an object to call display1()
        student obj = new student();
        obj.display1();
    }
}
