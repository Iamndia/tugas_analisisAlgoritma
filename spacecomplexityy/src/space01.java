import java.util.Scanner;

public class space01 {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        System.out.println("Waktu memulai : "+ start +" detik");

        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nilai n => ");
        int n = sc.nextInt();

        int sum = 0;
        for (int i = 1; i < n; i++) {
            sum += i;
        }
        System.out.println("Hasil sum => "+sum);

        long end = System.currentTimeMillis();
        System.out.println("Waktu selesai : "+ end +" detik");

        System.out.println("Lama waktu : "+ (end - start) + " detik");
    }
}
