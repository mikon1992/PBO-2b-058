import java.awt.*;
import java.awt.print.PrinterException;
import java.util.Locale;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PointOfSales extends JFrame {

    private static final Locale INDONESIA = Locale.forLanguageTag("id-ID");

    private final DefaultTableModel modelProduk = new DefaultTableModel(
            new Object[][] {
                {"P001", "Air Mineral 600ml", 3000},
                {"P002", "Kopi Sachet", 5000},
                {"P003", "Roti aoka", 8000},
                {"P004", "lays", 6000},
                {"P005", "nescafe", 12000}
            },
            new String[] {"ID", "Nama Produk", "Harga (Rp)"});

    private final DefaultTableModel modelKeranjang = new DefaultTableModel(
            new String[] {"ID", "Nama Produk", "Qty", "Harga", "Subtotal"}, 0);

    private final JTable tabelProduk = new JTable(modelProduk);
    private final JTable tabelKeranjang = new JTable(modelKeranjang);
    private final JLabel lblDipilih = new JLabel("Pilih produk dari tabel di kiri");
    private final JTextField txtQty = new JTextField("1", 4);
    private final JLabel lblTotal = new JLabel("Total: Rp0,00");
    private final JLabel lblPoints = new JLabel("Points: 0");
    private final JTextArea areaStruk = new JTextArea(8, 30);

    public PointOfSales() {
        super("POIN Off-Sales - Java Swing");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setJMenuBar(buatMenu());

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, buatPanelProduk(), buatPanelKeranjang());
        split.setResizeWeight(0.5);
        add(split);

        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    private JMenuBar buatMenu() {
        JMenuItem keluar = new JMenuItem("Keluar");
        keluar.addActionListener(e -> System.exit(0));
        JMenuItem tentang = new JMenuItem("Tentang");
        tentang.addActionListener(e -> JOptionPane.showMessageDialog(this, "POIN Off-Sales\nAplikasi kasir sederhana"));

        JMenu file = new JMenu("File");
        file.add(keluar);
        JMenu help = new JMenu("Help");
        help.add(tentang);

        JMenuBar bar = new JMenuBar();
        bar.add(file);
        bar.add(help);
        return bar;
    }

    private JPanel buatPanelProduk() {
        tabelProduk.setDefaultEditor(Object.class, null);
        tabelProduk.getSelectionModel().addListSelectionListener(e -> tampilkanPilihan());

        JButton btnAdd = new JButton("Add to Cart");
        btnAdd.addActionListener(e -> tambahKeKeranjang());

        JPanel baris = new JPanel(new FlowLayout(FlowLayout.LEFT));
        baris.add(new JLabel("Qty:"));
        baris.add(txtQty);
        baris.add(btnAdd);

        JPanel bawah = new JPanel(new BorderLayout());
        bawah.add(lblDipilih, BorderLayout.NORTH);
        bawah.add(baris, BorderLayout.CENTER);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Produk"));
        panel.add(new JScrollPane(tabelProduk), BorderLayout.CENTER);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buatPanelKeranjang() {
        tabelKeranjang.setDefaultEditor(Object.class, null);

        lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD, 16f));
        areaStruk.setEditable(false);
        areaStruk.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JButton btnCheckout = new JButton("Checkout");
        btnCheckout.addActionListener(e -> checkout());
        JButton btnCetak = new JButton("Cetak");
        btnCetak.addActionListener(e -> cetak());

        JComponent[] isi = {lblTotal, lblPoints, btnCheckout, btnCetak, new JLabel("Struk:"), new JScrollPane(areaStruk)};
        JPanel bawah = new JPanel();
        bawah.setLayout(new BoxLayout(bawah, BoxLayout.Y_AXIS));
        bawah.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        for (JComponent c : isi) {
            c.setAlignmentX(Component.LEFT_ALIGNMENT);
            bawah.add(c);
        }

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Keranjang"));
        panel.add(new JScrollPane(tabelKeranjang), BorderLayout.CENTER);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private void tampilkanPilihan() {
        int baris = tabelProduk.getSelectedRow();
        if (baris < 0) return;

        lblDipilih.setText("Dipilih: " + modelProduk.getValueAt(baris, 0)
                + " - " + modelProduk.getValueAt(baris, 1)
                + " (" + rupiah((int) modelProduk.getValueAt(baris, 2)) + ")");
    }

    private void tambahKeKeranjang() {
        int baris = tabelProduk.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih produk dulu.");
            return;
        }

        int qty;
        try {
            qty = Integer.parseInt(txtQty.getText().trim());
        } catch (NumberFormatException e) {
            qty = 0;
        }
        if (qty <= 0) {
            JOptionPane.showMessageDialog(this, "Qty harus berupa angka lebih dari 0.");
            return;
        }

        Object id = modelProduk.getValueAt(baris, 0);
        Object nama = modelProduk.getValueAt(baris, 1);
        int harga = (int) modelProduk.getValueAt(baris, 2);

        int ada = cariDiKeranjang(id);
        if (ada >= 0) {
            qty += (int) modelKeranjang.getValueAt(ada, 2);
            modelKeranjang.setValueAt(qty, ada, 2);
            modelKeranjang.setValueAt(qty * harga, ada, 4);
        } else {
            modelKeranjang.addRow(new Object[] {id, nama, qty, harga, qty * harga});
        }

        tampilkanTotal();
        txtQty.setText("1");
    }

    private int cariDiKeranjang(Object id) {
        for (int i = 0; i < modelKeranjang.getRowCount(); i++) {
            if (modelKeranjang.getValueAt(i, 0).equals(id)) return i;
        }
        return -1;
    }

    private int totalKeranjang() {
        int total = 0;
        for (int i = 0; i < modelKeranjang.getRowCount(); i++) {
            total += (int) modelKeranjang.getValueAt(i, 4);
        }
        return total;
    }

    private void tampilkanTotal() {
        int total = totalKeranjang();
        lblTotal.setText("Total: " + rupiah(total));
        lblPoints.setText("Points: " + total / 1000);
    }

    private void checkout() {
        if (modelKeranjang.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Keranjang masih kosong.");
            return;
        }

        int total = totalKeranjang();
        String sama = "=".repeat(39) + "\n";
        String strip = "-".repeat(39) + "\n";

        StringBuilder struk = new StringBuilder();
        struk.append("===== POIN OFF-SALES =====\n");
        struk.append("Toko: Demo Toko\n");
        struk.append(sama);
        struk.append(String.format("%-5s %-16s %3s %12s\n", "ID", "Nama", "Qty", "Subtotal"));
        struk.append(strip);
        for (int i = 0; i < modelKeranjang.getRowCount(); i++) {
            struk.append(String.format("%-5s %-16s %3d %12s\n",
                    modelKeranjang.getValueAt(i, 0),
                    modelKeranjang.getValueAt(i, 1),
                    modelKeranjang.getValueAt(i, 2),
                    rupiah((int) modelKeranjang.getValueAt(i, 4))));
        }
        struk.append(strip);
        struk.append(String.format("%-26s %12s\n", "TOTAL:", rupiah(total)));
        struk.append("POINTS DIDAPAT: " + total / 1000 + " (1 point per Rp 1000)\n");
        struk.append(sama);
        struk.append("Terima kasih! Silakan kunjungi kembali.\n");

        areaStruk.setText(struk.toString());
        modelKeranjang.setRowCount(0);
        tampilkanTotal();
    }

    private void cetak() {
        if (areaStruk.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Belum ada struk. Lakukan checkout dulu.");
            return;
        }
        try {
            areaStruk.print();
        } catch (PrinterException e) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak: " + e.getMessage());
        }
    }

    private String rupiah(int nilai) {
        return String.format(INDONESIA, "Rp%,.2f", (double) nilai);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PointOfSales().setVisible(true));
    }
}   