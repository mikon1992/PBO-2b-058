package id.ac.polban.employeeinheritance;

/**
 * Level 3: Manager extends Employee
 */
public class Manager extends Employee {

    private int numberOfSubordinates;
    private double managementAllowance;
    private double performanceBonus;
    private String managementLevel;

    public Manager() {
        super();

        this.numberOfSubordinates = 0;
        this.managementAllowance = 0;
        this.performanceBonus = 0;
        this.managementLevel = "Junior Manager";
    }

    public Manager(
            String name,
            String email,
            String phoneNumber,
            String address,
            String employeeId,
            String department,
            String position,
            double basicSalary,
            double transportAllowance,
            double mealAllowance,
            int yearsOfService,
            int numberOfSubordinates,
            double managementAllowance,
            double performanceBonus,
            String managementLevel) {

        super(
                name,
                email,
                phoneNumber,
                address,
                employeeId,
                department,
                position,
                basicSalary,
                transportAllowance,
                mealAllowance,
                yearsOfService
        );

        this.numberOfSubordinates = numberOfSubordinates;
        this.managementAllowance = managementAllowance;
        this.performanceBonus = performanceBonus;
        this.managementLevel = managementLevel;
    }

    public int getNumberOfSubordinates() {
        return numberOfSubordinates;
    }

    public void setNumberOfSubordinates(int numberOfSubordinates) {
        this.numberOfSubordinates = numberOfSubordinates;
    }

    public double getManagementAllowance() {
        return managementAllowance;
    }

    public void setManagementAllowance(double managementAllowance) {
        this.managementAllowance = managementAllowance;
    }

    public double getPerformanceBonus() {
        return performanceBonus;
    }

    public void setPerformanceBonus(double performanceBonus) {
        this.performanceBonus = performanceBonus;
    }

    public String getManagementLevel() {
        return managementLevel;
    }

    public void setManagementLevel(String managementLevel) {
        this.managementLevel = managementLevel;
    }

    // Method overriding
    @Override
    public double calculateSalary() {
        return super.calculateSalary()
                + managementAllowance
                + performanceBonus;
    }

    // Method overloading
    public double calculateSalary(double additionalBonus) {
        return calculateSalary() + additionalBonus;
    }

    public double calculateSalary(
            double additionalBonus,
            double specialAllowance) {

        return calculateSalary()
                + additionalBonus
                + specialAllowance;
    }

    @Override
    public String getRole() {
        return "Manager";
    }

    public void conductMeeting() {
        System.out.println(
                getName()
                        + " sedang memimpin meeting departemen "
                        + getDepartment()
        );
    }

    public void manageTeam() {
        System.out.println(
                getName()
                        + " mengelola "
                        + numberOfSubordinates
                        + " orang anggota tim."
        );
    }

    @Override
    public void displayEmployeeInfo() {
        super.displayEmployeeInfo();

        System.out.println("Level Manajemen  : " + managementLevel);
        System.out.println("Jumlah Bawahan   : " + numberOfSubordinates);

        System.out.printf(
                "Management Allowance : Rp%,.0f%n",
                managementAllowance
        );

        System.out.printf(
                "Performance Bonus : Rp%,.0f%n",
                performanceBonus
        );

        System.out.printf(
                "Total Gaji Manager : Rp%,.0f%n",
                calculateSalary()
        );
    }
}
