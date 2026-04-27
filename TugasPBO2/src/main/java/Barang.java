public class Barang {
    
    String namaBarang;
    int harga;
    int stok;

    Barang() {
        namaBarang = "Tidak ada";
        harga = 0;
        stok = 0;
    }

    Barang(String namaBarang, int harga, int stok) {
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.stok = stok;
    }

    void tampilData() {
        System.out.println("Nama Barang : " + namaBarang);
        System.out.println("Harga       : " + harga);
        System.out.println("Stok        : " + stok);
    }

    String statusStok() {
        if (stok > 10) {
            return "Stok Banyak";
        } else if (stok > 0) {
            return "Stok Sedikit";
        } else {
            return "Stok Habis";
        }
    }
}

