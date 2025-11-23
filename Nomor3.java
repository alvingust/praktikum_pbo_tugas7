import java.util.Scanner;

public class Nomor3 {
    static int hasilAkhir(int bulan, int tanggal) {
        return bulan * 100 + tanggal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan bulan lahir (1-12): ");
        int bulan = sc.nextInt();
        System.out.print("Masukkan tanggal lahir: ");
        int tgl = sc.nextInt();
        System.out.println("Hasil akhir = " + hasilAkhir(bulan, tgl));
    }
}
