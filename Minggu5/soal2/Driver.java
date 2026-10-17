public class Driver {
    public static void main(String[] args) {
        Animal[] animals = {
            new Dog("helly", "Indonesia", 4),
            new Chicken("suwir", "Indonesia", 2),
            new Lion("alex", "madagascar", 4)
        };

        for (Animal a : animals) {
            System.out.println("Nama        : " + a.getNama());
            System.out.println("Asal        : " + a.getAsal());
            System.out.println("Jumlah kaki : " + a.getJumlahKaki());
            a.toShout();
            a.toEat();
            System.out.println("------------------------");
        }
    }
}
