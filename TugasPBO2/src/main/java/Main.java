public class Main {
    public static void main(String[] args) {

        Barang barang1 = new Barang();
        System.out.println("=== Barang 1 ===");
        barang1.tampilData();
        System.out.println("Status: " + barang1.statusStok());

        System.out.println();

        Barang barang2 = new Barang("Sabun", 5000, 15);
        System.out.println("=== Barang 2 ===");
        barang2.tampilData();
        System.out.println("Status: " + barang2.statusStok());
    }
}
