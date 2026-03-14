public class Main { 
    public static void main(String[] args) {
        
        int hargaPerTusuk = 950;
        int jumlahPesanan = 115;
        
        
        int totalHarga = hargaPerTusuk * jumlahPesanan;
        
        
        System.out.println("--- Penjualan Sate ---");
        System.out.println("Harga per tusuk : Rp " + hargaPerTusuk);
        System.out.println("Jumlah pesanan  : " + jumlahPesanan + " tusuk");
        System.out.println("Total bayar     : Rp " + totalHarga);
    }
}