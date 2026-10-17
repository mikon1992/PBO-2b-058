package id.ac.polban.employeeinheritance;

/**
 * Level 4: Director extends Manager
 */
public class Director extends Manager {

    private double directorAllowance;
    private double annualBonus;
    private double companyProfitShare;
    private String strategicArea;
    private int numberOfDepartments;

    public Director() {
        super();

        this.directorAllowance = 0;
        this.annualBonus = 0;
        this.companyProfitShare = 0;
        this.strategicArea = "";
        this.numberOfDepartments = 0;
    }

    public Director(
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
            String managementLevel,
            double directorAllowance,
            double annualBonus,
            double companyProfitShare,
            String strategicArea,
            int numberOfDepartments) {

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
                yearsOfService,
                numberOfSubordinates,
                managementAllowance,
                performanceBonus,
                managementLevel
        );

        this.directorAllowance = directorAllowance;
        this.annualBonus = annualBonus;
        this.companyProfitShare = companyProfitShare;
        this.strategicArea = strategicArea;
        this.numberOfDepartments = numberOfDepartments;
    }

    public double getDirectorAllowance() {
        return directorAllowance;
    }

    public void setDirectorAllowance(double directorAllowance) {
        this.directorAllowance = directorAllowance;
    }

    public double getAnnualBonus() {
        return annualBonus;
    }

    public void setAnnualBonus(double annualBonus) {
        this.annualBonus = annualBonus;
    }

    public double getCompanyProfitShare() {
        return companyProfitShare;
    }

    public void setCompanyProfitShare(double companyProfitShare) {
        this.companyProfitShare = companyProfitShare;
    }

    public String getStrategicArea() {
        return strategicArea;
    }

    public void setStrategicArea(String strategicArea) {
        this.strategicArea = strategicArea;
    }

    public int getNumberOfDepartments() {
        return numberOfDepartments;
    }

    public void setNumberOfDepartments(int numberOfDepartments) {
        this.numberOfDepartments = numberOfDepartments;
    }

    // Method overriding
    @Override
    public double calculateSalary() {
        return super.calculateSalary()
                + directorAllowance
                + annualBonus
                + companyProfitShare;
    }

    // Method overloading
    public double calculateSalary(double specialBonus) {
        return calculateSalary() + specialBonus;
    }

    public double calculateSalary(
            double specialBonus,
            double investmentBonus) {

        return calculateSalary()
                + specialBonus
                + investmentBonus;
    }

    @Override
    public String getRole() {
        return "Director";
    }

    public void makeStrategicDecision() {
        System.out.println(
                getName()
                        + " membuat keputusan strategis untuk bidang "
                        + strategicArea
        );
    }

    public void evaluateDepartments() {
        System.out.println(
                getName()
                        + " melakukan evaluasi terhadap "
                        + numberOfDepartments
                        + " departemen."
        );
    }

    public void approveBudget(double amount) {
        System.out.printf(
                "%s menyetujui budget sebesar Rp%,.0f%n",
                getName(),
                amount
        );
    }

    @Override
    public void displayEmployeeInfo() {
        super.displayEmployeeInfo();

        System.out.println("Strategic Area   : " + strategicArea);
        System.out.println("Jumlah Departemen: " + numberOfDepartments);

        System.out.printf(
                "Director Allowance : Rp%,.0f%n",
                directorAllowance
        );

        System.out.printf(
                "Annual Bonus       : Rp%,.0f%n",
                annualBonus
        );

        System.out.printf(
                "Profit Share       : Rp%,.0f%n",
                companyProfitShare
        );

        System.out.printf(
                "TOTAL GAJI DIRECTOR: Rp%,.0f%n",
                calculateSalary()
        );
    }
}
