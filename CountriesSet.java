import java.util.HashSet;

public class CountriesSet {

    public static void main(String[] args) {
        HashSet<String> countries = new HashSet<String>();

        System.out.println(countries.add("Indonesia"));
        System.out.println(countries.add("Japan"));
        System.out.println(countries.add("Brazil"));
        System.out.println(countries.add("Canada"));
        System.out.println(countries.add("Japan"));
        System.out.println(countries.add("Egypt"));

        System.out.println("Size: " + countries.size());
        System.out.println(countries);
    }
}
