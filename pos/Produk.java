package pos;
import java.util.HashMap;
import java.util.Map;

public class Produk {

    private final String id;
    private final String nama;
    private final int harga;

    public Produk(String id, String nama, int harga) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    // Data disimpan dengan hashmap
    public static Map<String, Produk> ambilSemua() {
        Map<String, Produk> daftar = new HashMap<>();
        daftar.put("P001", new Produk("P001", "Air Mineral 600ml", 3000));
        daftar.put("P002", new Produk("P002", "Kopi Sachet", 5000));
        daftar.put("P003", new Produk("P003", "Roti isi", 8000));
        daftar.put("P004", new Produk("P004", "Snack Keripik", 6000));
        daftar.put("P005", new Produk("P005", "Minuman Botol", 12000));
        return daftar;
    }
}