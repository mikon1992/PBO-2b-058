package id.ac.polban.employeeinheritance;

/**
 * Level 2: Employee extends Person
 */
public class Employee extends Person {

    private String employeeId;
    private String department;
    private String position;
    private double basicSalary;
    private double transportAllowance;
    private double mealAllowance;
    private int yearsOfService;

    public Employee() {
        super();

        this.employeeId = "";
        this.department = "";
        this.position = "";
        this.basicSalary = 0;
        this.transportAllowance = 0;
        this.mealAllowance = 0;
        this.yearsOfService = 0;
    }

    public Employee(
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
            int yearsOfService) {

        super(name, email, phoneNumber, address);

        this.employeeId = employeeId;
        this.department = department;
        this.position = position;
        this.basicSalary = basicSalary;
        this.transportAllowance = transportAllowance;
        this.mealAllowance = mealAllowance;
        this.yearsOfService = yearsOfService;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double getTransportAllowance() {
        return transportAllowance;
    }

    public void setTransportAllowance(double transportAllowance) {
        this.transportAllowance = transportAllowance;
    }

    public double getMealAllowance() {
        return mealAllowance;
    }

    public void setMealAllowance(double mealAllowance) {
        this.mealAllowance = mealAllowance;
    }

    public int getYearsOfService() {
        return yearsOfService;
    }

    public void setYearsOfService(int yearsOfService) {
        this.yearsOfService = yearsOfService;
    }

    public double calculateSalary() {
        return basicSalary + transportAllowance + mealAllowance;
    }

    // Method overloading
    public double calculateSalary(double overtimePay) {
        return calculateSalary() + overtimePay;
    }

    public double calculateSalary(double overtimePay, double bonus) {
        return calculateSalary() + overtimePay + bonus;
    }

    @Override
    public String getRole() {
        return "Employee";
    }

    public void displayEmployeeInfo() {
        System.out.println("========================================");
        System.out.println("EMPLOYEE INFORMATION");
        System.out.println("========================================");

        System.out.println("Nama             : " + getName());
        System.out.println("Employee ID      : " + employeeId);
        System.out.println("Email            : " + getEmail());
        System.out.println("Telepon          : " + getPhoneNumber());
        System.out.println("Departemen       : " + department);
        System.out.println("Jabatan          : " + position);
        System.out.println("Masa Kerja       : " + yearsOfService + " tahun");

        System.out.printf("Gaji Pokok       : Rp%,.0f%n", basicSalary);
        System.out.printf("Tunjangan Transport : Rp%,.0f%n", transportAllowance);
        System.out.printf("Tunjangan Makan  : Rp%,.0f%n", mealAllowance);
        System.out.printf("Total Gaji       : Rp%,.0f%n", calculateSalary());
    }
}
