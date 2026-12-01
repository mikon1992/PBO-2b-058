import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.print.PrinterException;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public final class PointOfSales {

    private static final Locale INDONESIA = Locale.forLanguageTag("id-ID");

    private static final int RUPIAH_PER_POINT = 1000;

    private static final int PRODUK_ID = 0;
    private static final int PRODUK_NAMA = 1;
    private static final int PRODUK_HARGA = 2;
    private static final int KERANJANG_ID = 0;
    private static final int KERANJANG_NAMA = 1;
    private static final int KERANJANG_QTY = 2;
    private static final int KERANJANG_SUBTOTAL = 4;

    private static final int LEBAR_STRUK = 41;
    private static final String FORMAT_HEADER = "%-5s %-18s %3s %12s";
    private static final String FORMAT_BARIS = "%-5s %-18s %3d %12s";
    private static final String FORMAT_TOTAL = "%-28s %12s";

    private final JFrame frame = new JFrame("POIN Off-Sales - Java Swing");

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
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setJMenuBar(buatMenu());

        JSplitPane split = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT, buatPanelProduk(), buatPanelKeranjang());
        split.setResizeWeight(0.5);
        frame.add(split);

        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
    }

    public void tampilkan() {
        frame.setVisible(true);
    }

    private JMenuBar buatMenu() {
        JMenuItem keluar = new JMenuItem("Keluar");
        keluar.addActionListener(e -> frame.dispose());
        JMenuItem tentang = new JMenuItem("Tentang");
        tentang.addActionListener(e -> tampilkanPesan("POIN Off-Sales\nAplikasi kasir sederhana"));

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

        JComponent[] isi = {
            lblTotal, lblPoints, btnCheckout, btnCetak,
            new JLabel("Struk:"), new JScrollPane(areaStruk)
        };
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
        if (baris < 0) {
            return;
        }

        int harga = (int) modelProduk.getValueAt(baris, PRODUK_HARGA);
        lblDipilih.setText("Dipilih: " + modelProduk.getValueAt(baris, PRODUK_ID)
                + " - " + modelProduk.getValueAt(baris, PRODUK_NAMA)
                + " (" + rupiah(harga) + ")");
    }

    private void tambahKeKeranjang() {
        int baris = tabelProduk.getSelectedRow();
        if (baris < 0) {
            tampilkanPesan("Pilih produk dulu.");
            return;
        }

        int qty = bacaQty();
        if (qty <= 0) {
            tampilkanPesan("Qty harus berupa angka lebih dari 0.");
            return;
        }

        Object id = modelProduk.getValueAt(baris, PRODUK_ID);
        Object nama = modelProduk.getValueAt(baris, PRODUK_NAMA);
        int harga = (int) modelProduk.getValueAt(baris, PRODUK_HARGA);

        int ada = cariDiKeranjang(id);
        if (ada >= 0) {
            int qtyBaru = qty + (int) modelKeranjang.getValueAt(ada, KERANJANG_QTY);
            modelKeranjang.setValueAt(qtyBaru, ada, KERANJANG_QTY);
            modelKeranjang.setValueAt(qtyBaru * harga, ada, KERANJANG_SUBTOTAL);
        } else {
            modelKeranjang.addRow(new Object[] {id, nama, qty, harga, qty * harga});
        }

        tampilkanTotal();
        txtQty.setText("1");
    }

    private int bacaQty() {
        try {
            return Integer.parseInt(txtQty.getText().trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private int cariDiKeranjang(Object id) {
        for (int i = 0; i < modelKeranjang.getRowCount(); i++) {
            if (modelKeranjang.getValueAt(i, KERANJANG_ID).equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private int totalKeranjang() {
        int total = 0;
        for (int i = 0; i < modelKeranjang.getRowCount(); i++) {
            total += (int) modelKeranjang.getValueAt(i, KERANJANG_SUBTOTAL);
        }
        return total;
    }

    private void tampilkanTotal() {
        int total = totalKeranjang();
        lblTotal.setText("Total: " + rupiah(total));
        lblPoints.setText("Points: " + hitungPoint(total));
    }

    private void checkout() {
        if (modelKeranjang.getRowCount() == 0) {
            tampilkanPesan("Keranjang masih kosong.");
            return;
        }

        areaStruk.setText(buatStruk(totalKeranjang()));
        modelKeranjang.setRowCount(0);
        tampilkanTotal();
    }

    private String buatStruk(int total) {
        String sama = "=".repeat(LEBAR_STRUK);
        String strip = "-".repeat(LEBAR_STRUK);

        StringBuilder struk = new StringBuilder();
        tambahBaris(struk, "===== POIN OFF-SALES =====");
        tambahBaris(struk, "Toko: Demo Toko");
        tambahBaris(struk, sama);
        tambahBaris(struk, String.format(INDONESIA, FORMAT_HEADER, "ID", "Nama", "Qty", "Subtotal"));
        tambahBaris(struk, strip);
        for (int i = 0; i < modelKeranjang.getRowCount(); i++) {
            tambahBaris(struk, String.format(INDONESIA, FORMAT_BARIS,
                    modelKeranjang.getValueAt(i, KERANJANG_ID),
                    modelKeranjang.getValueAt(i, KERANJANG_NAMA),
                    modelKeranjang.getValueAt(i, KERANJANG_QTY),
                    rupiah((int) modelKeranjang.getValueAt(i, KERANJANG_SUBTOTAL))));
        }
        tambahBaris(struk, strip);
        tambahBaris(struk, String.format(INDONESIA, FORMAT_TOTAL, "TOTAL:", rupiah(total)));
        tambahBaris(struk, "POINTS DIDAPAT: " + hitungPoint(total)
                + " (1 point per Rp " + RUPIAH_PER_POINT + ")");
        tambahBaris(struk, sama);
        tambahBaris(struk, "Terima kasih! Silakan kunjungi kembali.");
        return struk.toString();
    }

    private void cetak() {
        if (areaStruk.getText().isBlank()) {
            tampilkanPesan("Belum ada struk. Lakukan checkout dulu.");
            return;
        }
        try {
            areaStruk.print();
        } catch (PrinterException e) {
            tampilkanPesan("Gagal mencetak: " + e.getMessage());
        }
    }

    private void tampilkanPesan(String pesan) {
        JOptionPane.showMessageDialog(frame, pesan);
    }

    private static void tambahBaris(StringBuilder sb, String teks) {
        sb.append(teks).append('\n');
    }

    private static int hitungPoint(int total) {
        return total / RUPIAH_PER_POINT;
    }

    private static String rupiah(int nilai) {
        return String.format(INDONESIA, "Rp%,.2f", (double) nilai);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PointOfSales().tampilkan());
    }
}
