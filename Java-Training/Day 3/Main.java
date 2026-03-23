public class Main {

    public static void main(String[] args) {

        Employee managerObj = new Manager("Siddharth", 101, 80000, 5);
        Employee developerObj = new Developer("Rahul", 102, 60000, "Java");

        System.out.println("=== Manager Information ===");
        managerObj.displayDetails();
        managerObj.calculateBonus();

        System.out.println("\n=== Developer Information ===");
        developerObj.displayDetails();
        developerObj.calculateBonus();
    }
}