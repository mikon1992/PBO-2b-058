import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Vector;

public class StudentDemo {

    public static void main(String[] args) {

        ArrayList<Student<String>> list = new ArrayList<Student<String>>();
        list.add(new Student<String>(1, "Dewi", "Computer Science", "Jl. Dago 10, Bandung"));
        list.add(new Student<String>(2, "Andi", "Mathematics", "Jl. Braga 5, Bandung"));
        list.add(new Student<String>(3, "Citra", "Physics", "Jl. Asia Afrika 21, Bandung"));
        list.add(new Student<String>(4, "Budi", "Computer Science", "Jl. Setiabudi 8, Bandung"));
        list.add(new Student<String>(5, "Eka", "Chemistry", "Jl. Riau 3, Bandung"));

        System.out.println("ArrayList BEFORE sorting:");
        for (Student<String> s : list) {
            System.out.println("  " + s);
        }

        Collections.sort(list, new Comparator<Student<String>>() {
            @Override
            public int compare(Student<String> a, Student<String> b) {
                return a.getName().compareToIgnoreCase(b.getName());
            }
        });

        System.out.println("\nArrayList AFTER sorting by name:");
        for (Student<String> s : list) {
            System.out.println("  " + s);
        }

        Vector<Student<?>> vector = new Vector<Student<?>>();
        vector.add(new Student<String>(11, "Fajar", "Computer Science", "Jl. Cihampelas 12"));
        vector.add(new Student<String>(12, "Gita", "Biology", "Jl. Lembong 7"));
        vector.add(new Student<Integer>(13, "Hadi", 1, "Jl. Pasteur 30"));
        vector.add(new Student<Integer>(14, "Indah", 2, "Jl. Merdeka 9"));
        vector.add(new Student<String>(15, "Joko", "Computer Science", "Jl. Buah Batu 44"));

        System.out.println("\nComputer Science students in the Vector:");
        for (Student<?> s : vector) {
            if (isComputerScience(s.getDepartment())) {
                System.out.println("  " + s);
            }
        }
    }

    private static boolean isComputerScience(Object dept) {
        if (dept instanceof String) {
            return ((String) dept).equalsIgnoreCase("Computer Science");
        }
        if (dept instanceof Integer) {
            return ((Integer) dept) == 1;
        }
        return false;
    }
}
