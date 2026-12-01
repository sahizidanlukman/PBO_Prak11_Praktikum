package pos;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Keranjang {

    // nested class untuk menyimpan produk dan qty di keranjang
    public static class Item {
        private final Produk produk;
        private int qty;

        public Item(Produk produk, int qty) {
            this.produk = produk;
            this.qty = qty;
        }

        public Produk getProduk() {
            return produk;
        }

        public int getQty() {
            return qty;
        }

        public int getSubtotal() {
            return produk.getHarga() * qty;
        }
    }

    private final List<Item> daftarItem = new ArrayList<>();
    public void tambah(Produk produk, int qty) {
        for (Item item : daftarItem) {
            if (item.produk.getId().equals(produk.getId())) {
                item.qty += qty;
                return;
            }
        }
        daftarItem.add(new Item(produk, qty));
    }

    public List<Item> getDaftarItem() {
        return daftarItem;
    }

    // menghitung total harga
    public int hitungTotal() {
        int total = 0;
        for (Item item : daftarItem) {
            total += item.getSubtotal();
        }
        return total;
    }

    // Perhitungan poin
    public int hitungPoin() {
        return hitungTotal() / 1000;
    }

    public boolean kosong() {
        return daftarItem.isEmpty();
    }

    public void kosongkan() {
        daftarItem.clear();
    }

    // Menyusun teks struk
    public String buatStruk() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== POIN OFF-SALES =====\n");
        sb.append("Toko: Demo Toko\n");
        sb.append("================================\n");
        sb.append(String.format("%-5s %-16s %3s  %s%n", "ID", "Nama", "Qty", "Subtotal"));   
        sb.append("--------------------------------\n");

        for (Item item : daftarItem) {
            sb.append(String.format("%-5s %-16s %3d  %s%n",                                  
                    item.getProduk().getId(),
                    item.getProduk().getNama(),
                    item.getQty(),
                    rupiah(item.getSubtotal())));
        }

        sb.append("--------------------------------\n");
        sb.append("TOTAL: " + rupiah(hitungTotal()) + "\n");
        sb.append("POINTS DIDAPAT: " + hitungPoin() + " (1 point per Rp 1000)\n");
        sb.append("================================\n");
        sb.append("Terima kasih! Silakan kunjungi kembali.\n");
        return sb.toString();
    }

    // Membuat format angka menjadi rupiah
    public static String rupiah(int angka) {
        NumberFormat nf = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"));
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);
        return "Rp" + nf.format(angka);
    }
}