import java.util.Scanner;

public class Nomor2 {
    static int keliling(int p, int l) {
        return 2 * (p + l);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l;
        System.out.print("Masukkan panjang : ");
        p = input.nextInt();
        System.out.print("Masukkan lebar   : ");
        l = input.nextInt();
        System.out.println("Keliling = " + keliling(p, l));
    }
}
