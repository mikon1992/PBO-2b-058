public class Student<D> {

    private int studentID;
    private String name;
    private D department;
    private String address;

    public Student(int studentID, String name, D department, String address) {
        setStudentID(studentID);
        setName(name);
        setDepartment(department);
        setAddress(address);
    }

    public int getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public D getDepartment() {
        return department;
    }

    public String getAddress() {
        return address;
    }

    public void setStudentID(int studentID) {
        if (studentID <= 0) {
            throw new IllegalArgumentException("StudentID must be positive");
        }
        this.studentID = studentID;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        this.name = name.trim();
    }

    public void setDepartment(D department) {
        if (department == null) {
            throw new IllegalArgumentException("Department must not be null");
        }
        this.department = department;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{ID=" + studentID + ", name=" + name
                + ", department=" + department + ", address=" + address + "}";
    }
}
