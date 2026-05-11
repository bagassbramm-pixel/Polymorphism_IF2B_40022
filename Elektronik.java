public class Elektronik extends Produk {
    private String garansi;
    private String merek;

    public Elektronik(String nama, double harga, int stok, String garansi, String merek) {
        super(nama, harga, stok);
        this.garansi = garansi;
        this.merek = merek;
    }

    @Override
    public double hitungTotalHarga(int jumlah) {
        return super.hitungTotalHarga(jumlah) * 0.85;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Garansi: " + garansi);
        System.out.println("Merek: " + merek);
    }

    @Override
    public double hitungtotalHarga(int jumlah) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'hitungtotalHarga'");
    }
}
