public class Developer extends Employee {

    private String techStack;

    public Developer(String name, int id, double salary, String techStack) {
        super(name, id, salary);
        this.techStack = techStack;
    }

    @Override
    public void calculateBonus() {
        double bonusAmount = getEmpSalary() * 0.10;
        System.out.println("Bonus for Developer: " + bonusAmount);
    }

    public void developFeature() {
        System.out.println("Developing using: " + techStack);
    }
}