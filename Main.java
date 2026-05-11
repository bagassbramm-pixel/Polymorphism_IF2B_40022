public class Main {

    public static void main(String[] args) {
        Produk p = new Elektronik("kulkas", 2000000, 10, "2 tahun", "Samsung");
        Produk p2 = new Makanan("Indomie", 5000, 100, "2030");
        Kasir k = new Kasir("jafar");

        p.tampilkanInfo();
        k.transaksi(p, 1);

        System.out.println();
        System.out.println();
        p2.tampilkanInfo();
        k.transaksi(p2, 10);
    }

}