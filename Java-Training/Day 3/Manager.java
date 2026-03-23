public class Manager extends Employee {

    private int teamCount;

    public Manager(String name, int id, double salary, int teamCount) {
        super(name, id, salary);
        this.teamCount = teamCount;
    }

    @Override
    public void calculateBonus() {
        double bonusAmount = getEmpSalary() * 0.20;
        System.out.println("Bonus for Manager: " + bonusAmount);
    }

    public void handleTeam() {
        System.out.println("Handling team of size: " + teamCount);
    }
}