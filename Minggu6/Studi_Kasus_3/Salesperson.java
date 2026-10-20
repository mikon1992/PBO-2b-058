public class Salesperson implements Comparable {
    private String firstName, lastName;
    private int totalSales;

    public Salesperson(String first, String last, int sales) {
        firstName = first;
        lastName = last;
        totalSales = sales;
    }

    public String toString() {
        return lastName + ", " + firstName + ": \t" + totalSales;
    }

    public boolean equals(Object other) {
        return lastName.equals(((Salesperson) other).getLastName())
                && firstName.equals(((Salesperson) other).getFirstName());
    }

    public int compareTo(Object other) {
        Salesperson that = (Salesperson) other;

        if (totalSales < that.totalSales)
            return -1;
        if (totalSales > that.totalSales)
            return 1;

        int result = lastName.compareTo(that.lastName);
        if (result != 0)
            return result;

        return firstName.compareTo(that.firstName);
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getSales() {
        return totalSales;
    }
}
