package pos;
import javax.swing.*;
import java.awt.*;
import java.awt.print.PrinterException;

public class PointOfSales extends JFrame {

    private final transient Keranjang keranjang = new Keranjang();
    private final PanelProduk panelProduk;
    private final PanelKeranjang panelKeranjang;

    public PointOfSales() {
        setTitle("POIN Off-Sales - Java Swing");
        setSize(1000, 700);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panelProduk = new PanelProduk(Produk.ambilSemua());
        panelKeranjang = new PanelKeranjang();

        buatMenu();
        susunTampilan();
        pasangAksi();
    }

    // Menu File dan Help
    private void buatMenu() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(new JMenu("File"));
        menuBar.add(new JMenu("Help"));
        setJMenuBar(menuBar);
    }

    // Menggabungkan panel kiri dan kanan dengan garis pembagi
    private void susunTampilan() {
        JSplitPane pembagi = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT, panelProduk, panelKeranjang);
        pembagi.setDividerLocation(480);
        add(pembagi, BorderLayout.CENTER);
    }

    private void pasangAksi() {
        panelProduk.setAksiTambah(e -> tambahKeKeranjang());
        panelKeranjang.setAksiCheckout(e -> checkout());
        panelKeranjang.setAksiCetak(e -> cetakStruk());
    }

    // Add to Cart
    private void tambahKeKeranjang() {
        Produk produk = panelProduk.getProdukTerpilih();
        if (produk == null) {
            JOptionPane.showMessageDialog(this, "Pilih produk dari tabel terlebih dahulu.");
            return;
        }

        int qty = panelProduk.getQty();
        if (qty < 0) {
            JOptionPane.showMessageDialog(this, "Qty harus berupa angka bulat lebih dari 0.");
            return;
        }

        keranjang.tambah(produk, qty);
        panelKeranjang.tampilkan(keranjang);
    }

    // Ketika checkout akan membuat struk lalu mengosongkan keranjang
    private void checkout() {
        if (keranjang.kosong()) {
            JOptionPane.showMessageDialog(this, "Keranjang masih kosong.");
            return;
        }

        panelKeranjang.setStruk(keranjang.buatStruk());
        keranjang.kosongkan();
        panelKeranjang.tampilkan(keranjang);
    }

    private void cetakStruk() {
        if (panelKeranjang.strukKosong()) {
            JOptionPane.showMessageDialog(this, "Belum ada struk untuk dicetak. Lakukan Checkout dulu.");
            return;
        }
        try {
            panelKeranjang.cetakStruk();
        } catch (PrinterException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak: " + ex.getMessage());
        }
    }

    public static void main() {
        SwingUtilities.invokeLater(() -> new PointOfSales().setVisible(true));
    }
}