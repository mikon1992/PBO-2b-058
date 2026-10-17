# Employee Inheritance 4 Level - Java

Project VS Code berbasis Maven untuk demonstrasi OOP Java.

## Hierarchy

```text
Person
   ↓ extends
Employee
   ↓ extends
Manager
   ↓ extends
Director
```

## Package

```java
package id.ac.polban.employeeinheritance;
```

## Konsep yang diimplementasikan

- Constructor
- Multiple constructor
- Inheritance 4 level
- `extends`
- `super()`
- `super(parameter)`
- `super.method()`
- Method overloading
- Method overriding
- Encapsulation
- Getter dan Setter
- Polymorphism
- Polymorphic array
- `instanceof`

## Menjalankan di VS Code

1. Extract ZIP.
2. Buka folder `EmployeeInheritanceVSCode` di VS Code.
3. Pastikan Java JDK 17 atau lebih baru terpasang.
4. Install Extension Pack for Java jika diperlukan.
5. Buka:
   `src/main/java/id/ac/polban/employeeinheritance/Main.java`
6. Klik **Run** pada method `main`.

## Menjalankan melalui terminal

Dari root project:

```bash
mvn clean compile
mvn exec:java
```

Jika Maven belum memiliki konfigurasi exec plugin, cara paling sederhana adalah menjalankan `Main.java` langsung dari VS Code.

Alternatif menggunakan `javac`:

```bash
javac -d target/classes src/main/java/id/ac/polban/employeeinheritance/*.java
java -cp target/classes id.ac.polban.employeeinheritance.Main
```
