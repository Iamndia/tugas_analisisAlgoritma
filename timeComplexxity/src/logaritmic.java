public class logaritmic {
    public static void main(String[] args) {
        //mengurutkan array
        int[] arr = {1,2,3,4,5,6,7,8,9,10,11,12,13};

        //menentukan elemen yang mau dicari
        int x = 7;

        //mengakses elemen awal
        int start = arr[0];
        System.out.println("Start : "+start);

        //mengakses elemen terakhir
        int end = arr[arr.length-1];
        System.out.println("End : "+end);

        //mencari nilai tengah
        int middle = (start+end) / 2;
        System.out.println("Nilai tengah : "+ middle);

        //melakukan proses pencarian elemen
        if (x == middle) {
            System.out.println("Elemen ditemukan");
        }
        else{
            System.out.println("Elemen tidak ditemukan");
        }

        if (x > arr[middle]) {
            
        }
    }
}
