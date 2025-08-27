public class constant {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};

        long start = System.currentTimeMillis();
        System.out.println("Waktu memulai : "+ start +" detik");

        int firstElemen = arr[0];
        System.out.println("Elemen pertama : "+firstElemen);

        long akhir = System.currentTimeMillis();
        System.out.println("Waktu akhir : "+akhir+" detik");

        System.out.println("Lama waktu : "+ (akhir - start) + " detik");
        int x = 10;
        System.out.println("Nilai variabel : "+ x);
    }
}
