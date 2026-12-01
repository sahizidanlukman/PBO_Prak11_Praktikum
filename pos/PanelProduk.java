package pos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class PanelProduk extends JPanel {

    private final transient Map<String, Produk> dataProduk;
    private final List<String> daftarId;

    private JTable tabelProduk;
    private JTextField fieldQty;
    private JLabel labelDipilih;
    private JButton tombolTambah;

    public PanelProduk(Map<String, Produk> dataProduk) {
        this.dataProduk = dataProduk;
        this.daftarId = new ArrayList<>(dataProduk.keySet());
        daftarId.sort(Comparator.naturalOrder());

        buatKomponen();
        susunTampilan();
        pasangAksi();
    }

    private void buatKomponen() {
        String[] kolom = {"ID", "Nama Produk", "Harga (Rp)"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        for (String id : daftarId) {
            Produk p = dataProduk.get(id); 
            model.addRow(new Object[]{p.getId(), p.getNama(), p.getHarga()});
        }

        tabelProduk = new JTable(model);
        tabelProduk.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        fieldQty = new JTextField("1", 4);
        labelDipilih = new JLabel("Pilih produk dari tabel di kiri");
        tombolTambah = new JButton("Add to Cart");
    }

    private void susunTampilan() {
        JPanel barisQty = new JPanel(new FlowLayout(FlowLayout.LEFT));
        barisQty.add(new JLabel("Qty:"));
        barisQty.add(fieldQty);
        barisQty.add(tombolTambah);

        JPanel bawah = new JPanel(new GridLayout(2, 1));
        bawah.add(labelDipilih);
        bawah.add(barisQty);

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Produk"));
        add(new JScrollPane(tabelProduk), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
    }

    // Saat baris diklik, label berubah
    private void pasangAksi() {
        tabelProduk.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            Produk p = getProdukTerpilih();
            if (p != null) {
                labelDipilih.setText("Dipilih: " + p.getId() + " - " + p.getNama()
                        + " (" + Keranjang.rupiah(p.getHarga()) + ")");
            }
        });
    }

    // Mengembalikan produk yang sedang dipilih
    public Produk getProdukTerpilih() {
        int baris = tabelProduk.getSelectedRow();
        if (baris < 0) return null;
        return dataProduk.get(daftarId.get(baris));
    }

    // Mengembalikan qty yang diketik
    public int getQty() {
        try {
            int qty = Integer.parseInt(fieldQty.getText().trim());
            return qty > 0 ? qty : -1;
        } catch (NumberFormatException _) {
            return -1;
        }
    }

    public void setAksiTambah(ActionListener aksi) {
        tombolTambah.addActionListener(aksi);
    }
}