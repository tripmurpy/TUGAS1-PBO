import java.util.Scanner;

public class soal {
    public static void main(String[] args) {
       
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah pesanan (tusuk): ");

        int jumlahPesanan = input.nextInt();       
        int harga= 950;
        int totalHarga = harga * jumlahPesanan;

        System.out.println("\nPesanan kamu : " + jumlahPesanan + " tusuk");
        System.out.println("Harga per tusuk : Rp " + harga);
        System.out.println("Total yang harus dibayar: Rp " + totalHarga);
        
     
        input.close();
    }
}