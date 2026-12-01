package pos;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;

public class PanelKeranjang extends JPanel {

    private DefaultTableModel modelKeranjang;
    private JTable tabelKeranjang;
    private JLabel labelTotal;
    private JLabel labelPoin;
    private JButton tombolCheckout;
    private JButton tombolCetak;
    private JTextArea areaStruk;

    public PanelKeranjang() {
        buatKomponen();
        susunTampilan();
    }

    private void buatKomponen() {
        String[] kolom = {"ID", "Nama Produk", "Qty", "Harga", "Subtotal"};
        modelKeranjang = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelKeranjang = new JTable(modelKeranjang);

        labelTotal = new JLabel("Total: Rp0,00");
        labelTotal.setFont(labelTotal.getFont().deriveFont(Font.BOLD, 16f));
        labelPoin = new JLabel("Points: 0");

        tombolCheckout = new JButton("Checkout");
        tombolCetak = new JButton("Cetak");

        areaStruk = new JTextArea(10, 30);
        areaStruk.setEditable(false);
        areaStruk.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
    }

    private void susunTampilan() {
        JLabel labelStruk = new JLabel("Struk:");
        JScrollPane scrollStruk = new JScrollPane(areaStruk);

        // Komponen bagian bawah dibuat rata kiri
        labelTotal.setAlignmentX(Component.LEFT_ALIGNMENT);
        labelPoin.setAlignmentX(Component.LEFT_ALIGNMENT);
        tombolCheckout.setAlignmentX(Component.LEFT_ALIGNMENT);
        tombolCetak.setAlignmentX(Component.LEFT_ALIGNMENT);
        labelStruk.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollStruk.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel bawah = new JPanel();
        bawah.setLayout(new BoxLayout(bawah, BoxLayout.Y_AXIS));
        bawah.add(labelTotal);
        bawah.add(labelPoin);
        bawah.add(tombolCheckout);
        bawah.add(tombolCetak);
        bawah.add(labelStruk);
        bawah.add(scrollStruk);

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Keranjang"));
        add(new JScrollPane(tabelKeranjang), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
    }

    // Menggambar tabel, Total, dan Points dari isi Keranjang
    public void tampilkan(Keranjang keranjang) {
        modelKeranjang.setRowCount(0);
        for (Keranjang.Item item : keranjang.getDaftarItem()) {
            modelKeranjang.addRow(new Object[]{
                    item.getProduk().getId(),
                    item.getProduk().getNama(),
                    item.getQty(),
                    item.getProduk().getHarga(),
                    item.getSubtotal()
            });
        }
        labelTotal.setText("Total: " + Keranjang.rupiah(keranjang.hitungTotal()));
        labelPoin.setText("Points: " + keranjang.hitungPoin());
    }

    public void setStruk(String teks) {
        areaStruk.setText(teks);
    }

    public boolean strukKosong() {
        return areaStruk.getText().isEmpty();
    }

    public void cetakStruk() throws PrinterException {
        areaStruk.print();
    }

    public void setAksiCheckout(ActionListener aksi) {
        tombolCheckout.addActionListener(aksi);
    }

    public void setAksiCetak(ActionListener aksi) {
        tombolCetak.addActionListener(aksi);
    }
}