package exercise3;

public class EmployeeTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[3];
        staff[0] = new Employee("Harry", 50000, 1, 1, 2000);
        staff[1] = new Employee("Carl", 60000, 1, 1, 1995);
        staff[2] = new Employee("Tony", 55000, 1, 1, 1998);
        Sortable.shell_sort(staff);
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }
    }
    
}
