public class Main {
    public static void main(String[] args) {
        Goods[] items = {
            new Food("Roti Tawar", 15000, 250),
            new Toy("Lego City", 200000, 6),
            new Book("Pemrograman Java", 100000, "Budi Santoso")
        };

        for (Goods g : items) {
            g.display();
            System.out.println("------------------------");
        }
    }
}
