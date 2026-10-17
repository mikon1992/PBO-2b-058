package id.ac.polban.employeeinheritance;

/**
 * Main class untuk menjalankan demonstrasi
 * inheritance 4 level:
 *
 * Person
 *    ↓
 * Employee
 *    ↓
 * Manager
 *    ↓
 * Director
 */
public class Main {

    public static void main(String[] args) {

        // =====================================================
        // LEVEL 1 - PERSON
        // =====================================================

        Person person = new Person(
                "Andi",
                "andi@gmail.com",
                "081234567890",
                "Bandung"
        );

        System.out.println("\n========================================");
        System.out.println("LEVEL 1 - PERSON");
        System.out.println("========================================");

        person.introduce();
        System.out.println("Role : " + person.getRole());


        // =====================================================
        // LEVEL 2 - EMPLOYEE
        // =====================================================

        Employee employee = new Employee(
                "Budi",
                "budi@company.com",
                "081111111111",
                "Bandung",
                "EMP001",
                "IT",
                "Software Engineer",
                10_000_000,
                1_000_000,
                750_000,
                3
        );

        System.out.println("\n========================================");
        System.out.println("LEVEL 2 - EMPLOYEE");
        System.out.println("========================================");

        employee.displayEmployeeInfo();

        System.out.println("Role : " + employee.getRole());

        System.out.printf(
                "Gaji + Overtime : Rp%,.0f%n",
                employee.calculateSalary(2_000_000)
        );

        System.out.printf(
                "Gaji + Overtime + Bonus : Rp%,.0f%n",
                employee.calculateSalary(
                        2_000_000,
                        3_000_000
                )
        );


        // =====================================================
        // LEVEL 3 - MANAGER
        // =====================================================

        Manager manager = new Manager(
                "Citra",
                "citra@company.com",
                "082222222222",
                "Jakarta",
                "MGR001",
                "Technology",
                "IT Manager",
                18_000_000,
                1_500_000,
                1_000_000,
                7,
                10,
                3_000_000,
                5_000_000,
                "Senior Manager"
        );

        System.out.println("\n========================================");
        System.out.println("LEVEL 3 - MANAGER");
        System.out.println("========================================");

        manager.displayEmployeeInfo();

        System.out.println("Role : " + manager.getRole());

        manager.conductMeeting();
        manager.manageTeam();

        System.out.printf(
                "Gaji + Additional Bonus : Rp%,.0f%n",
                manager.calculateSalary(4_000_000)
        );


        // =====================================================
        // LEVEL 4 - DIRECTOR
        // =====================================================

        Director director = new Director(
                "Dewi",
                "dewi@company.com",
                "083333333333",
                "Jakarta",
                "DIR001",
                "Corporate",
                "Technology Director",
                30_000_000,
                3_000_000,
                2_000_000,
                12,
                50,
                7_000_000,
                10_000_000,
                "Executive",
                10_000_000,
                15_000_000,
                20_000_000,
                "Digital Transformation",
                5
        );

        System.out.println("\n========================================");
        System.out.println("LEVEL 4 - DIRECTOR");
        System.out.println("========================================");

        director.displayEmployeeInfo();

        System.out.println("Role : " + director.getRole());

        director.conductMeeting();
        director.manageTeam();
        director.makeStrategicDecision();
        director.evaluateDepartments();
        director.approveBudget(500_000_000);


        // =====================================================
        // METHOD OVERLOADING
        // =====================================================

        System.out.println("\n========================================");
        System.out.println("METHOD OVERLOADING");
        System.out.println("========================================");

        System.out.printf(
                "Salary normal : Rp%,.0f%n",
                employee.calculateSalary()
        );

        System.out.printf(
                "Salary + overtime : Rp%,.0f%n",
                employee.calculateSalary(2_000_000)
        );

        System.out.printf(
                "Salary + overtime + bonus : Rp%,.0f%n",
                employee.calculateSalary(
                        2_000_000,
                        3_000_000
                )
        );


        // =====================================================
        // POLYMORPHISM
        // =====================================================

        System.out.println("\n========================================");
        System.out.println("POLYMORPHISM");
        System.out.println("========================================");

        Person p1 = employee;
        Person p2 = manager;
        Person p3 = director;

        System.out.println("p1 Role : " + p1.getRole());
        System.out.println("p2 Role : " + p2.getRole());
        System.out.println("p3 Role : " + p3.getRole());


        // =====================================================
        // POLYMORPHIC ARRAY
        // =====================================================

        System.out.println("\n========================================");
        System.out.println("POLYMORPHIC ARRAY");
        System.out.println("========================================");

        Person[] people = {
                person,
                employee,
                manager,
                director
        };

        for (Person p : people) {
            System.out.println("Nama : " + p.getName());
            System.out.println("Role : " + p.getRole());
            System.out.println("----------------------------------------");
        }


        // =====================================================
        // INSTANCEOF
        // =====================================================

        System.out.println("\n========================================");
        System.out.println("INSTANCEOF");
        System.out.println("========================================");

        if (director instanceof Director) {
            System.out.println("director adalah object Director");
        }

        if (director instanceof Manager) {
            System.out.println("director juga merupakan Manager");
        }

        if (director instanceof Employee) {
            System.out.println("director juga merupakan Employee");
        }

        if (director instanceof Person) {
            System.out.println("director juga merupakan Person");
        }
    }
}
