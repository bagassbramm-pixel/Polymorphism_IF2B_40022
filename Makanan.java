public class Makanan extends Produk {
    private String expired;

    public Makanan(String nama, double harga, int stok, String expired) {
        super(nama, harga, stok);
        this.expired = expired;
    }

    @Override
    public double hitungTotalHarga(int jumlah) {
        return super.hitungTotalHarga(jumlah) * 0.5;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Expired: " + expired);
    }

    @Override
    public double hitungtotalHarga(int jumlah) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'hitungtotalHarga'");
    }

}
