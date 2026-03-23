public abstract class Employee {

    private String empName;
    private int empId;
    private double empSalary;

    // Constructor
    public Employee(String empName, int empId, double empSalary) {
        this.empName = empName;
        this.empId = empId;
        this.empSalary = empSalary;
    }

    // Getters
    public String getEmpName() {
        return empName;
    }

    public int getEmpId() {
        return empId;
    }

    public double getEmpSalary() {
        return empSalary;
    }

    // Abstract method
    public abstract void calculateBonus();

    // Renamed method
    public void displayDetails() {
        System.out.println("Employee Name: " + empName);
        System.out.println("Employee ID: " + empId);
        System.out.println("Salary: " + empSalary);
    }
}