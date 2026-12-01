/**
 * DRILL 2 - Inheritance, super, @Override   (target 25 menit) <-- PALING PENTING
 *
 * Target output:
 *   c3 -> Cylinder[super=Circle[r=3.0], h=10.0] | luas permukaan=245.04422698000386 | volume=282.7433388230814
 *   ref (Circle) -> 245.04422698000386
 *
 * Petunjuk:
 *  - Cylinder TIDAK boleh punya field radius. Ambil lewat getRadius().
 *  - getVolume() WAJIB pakai super.getArea() * height (luas ALAS, bukan luas permukaan).
 *
 * CATATAN: file ini BELUM bisa dikompilasi sebelum TODO 5 (extends Circle) ditulis.
 * Kalau muncul "cannot find symbol: method getArea()" atau "Cylinder cannot be converted
 * to Circle", artinya kamu belum menulis extends. Itu memang bagian dari soalnya.
 */
public class Drill2 {
    public static void main(String[] args) {
        Cylinder c3 = new Cylinder(3.0, 10.0);
        System.out.println("c3 -> " + c3 + " | luas permukaan=" + c3.getArea()
                + " | volume=" + c3.getVolume());

        Circle ref = c3;                                  // upcasting otomatis
        System.out.println("ref (Circle) -> " + ref.getArea());
    }
}

class Circle {
    private double radius;

    // TODO 1: isi body -> radius = 1.0;   (atau this(1.0); )
    public Circle() {this(1.0);}

    // TODO 2: isi body -> this.radius = radius;
    public Circle(double radius) {
        this.radius = radius;
    }


    public double getRadius() { return radius; }        // sudah jadi, jangan diubah

    // TODO 3: getArea() -> Math.PI * radius * radius
    public double getArea() { return Math.PI * radius * radius; }

    // TODO 4: @Override toString() -> "Circle[r=...]"
    @Override
    public String toString() { return "Circle[r=" + radius + "]"; }
}

class Cylinder extends Circle {          // TODO 5: tambahkan "extends Circle"
    private double height;
    // TODO 6: field private double height;
    // TODO 7: isi body -> super(radius) HARUS baris pertama, lalu this.height = height;
    //         (setelah TODO 5 selesai, super(radius) baru bisa ditulis)
    public Cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }


    // TODO 8: getHeight()
    public double getHeight() { return height; }

    @Override 
    public double getArea() {
        double radius = getRadius();
        double height = getHeight();
        return 2 * Math.PI * radius * height + 2 * Math.PI * radius * radius;
    }
    // TODO 9: @Override getArea() -> luas PERMUKAAN:
    //         2*PI*r*h + 2*PI*r*r     (pakai getRadius(), bukan radius)

    // TODO 10: getVolume() -> super.getArea() * height
    public double getVolume() { return super.getArea() * getHeight(); }

    // TODO 11: @Override toString() -> "Cylinder[super=" + super.toString() + ", h=...]"
    @Override
    public String toString() { return "Cylinder[super=" + super.toString() + ", h=" + getHeight() + "]"; }
}
