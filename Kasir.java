public class Kasir {
    private String namaKasir;

    public Kasir(String namaKasir) {
        this.namaKasir = namaKasir;
    }

    public void transaksi(Produk produk, int jumlah) {
        double hargaAkhir = 0.0;

        if (jumlah > produk.getStok()) {
            System.out.println("out of stock");
        } else{
            hargaAkhir = produk.hitungTotalHarga(jumlah);
            produk.setStok(jumlah);
        }

        System.out.println("sinar jaya");
        System.out.println("Nama Kasir: " + namaKasir);
        System.out.println("jumlah beli: " + jumlah);
        System.out.println("jumlah harga: " + hargaAkhir);
        System.out.println("total Harga: " + hargaAkhir);
        System.out.println("sisa stok: " + produk.getStok());
    }
    
}
