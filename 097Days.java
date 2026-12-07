
import java.util.Scanner;

public class Day97 {

    static void Hitung(int n) {

        if (n > 10) {
            return;
        }

        System.out.println(n);
        Hitung(n + 1);
    }

    public static void main(String[] args) {
        Scanner hi = new Scanner(System.in);

        System.out.print("Masukkan angka < 10 : ");
        int n = hi.nextInt();

        Hitung(n);
    }
}
