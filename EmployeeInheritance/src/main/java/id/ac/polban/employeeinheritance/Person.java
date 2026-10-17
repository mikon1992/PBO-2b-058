package id.ac.polban.employeeinheritance;

/**
 * Level 1: Superclass
 */
public class Person {

    private String name;
    private String email;
    private String phoneNumber;
    private String address;

    public Person() {
        this.name = "";
        this.email = "";
        this.phoneNumber = "";
        this.address = "";
    }

    public Person(String name, String email, String phoneNumber, String address) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void introduce() {
        System.out.println("Nama       : " + name);
        System.out.println("Email      : " + email);
        System.out.println("No. Telepon: " + phoneNumber);
        System.out.println("Alamat     : " + address);
    }

    // Method overloading
    public void introduce(boolean showContact) {
        System.out.println("Nama : " + name);

        if (showContact) {
            System.out.println("Email   : " + email);
            System.out.println("Telepon : " + phoneNumber);
        }
    }

    public String getRole() {
        return "Person";
    }
}
