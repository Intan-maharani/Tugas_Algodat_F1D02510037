public class RecursiveBinarySearch {

    static int jumlahCompare = 0;
    static int jumlahExchange = 0;

    public static int recursiveBinarySearch(int[] arr, int target, int low, int high) {
        if (low > high) {
            return -1;
        }

        int mid = low + (high - low) / 2;

        jumlahCompare++; // Membandingkan arr[mid] dengan target
        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] < target) {
            jumlahExchange++; // Memperbarui/mengganti batas bawah untuk pemanggilan berikutnya
            return recursiveBinarySearch(arr, target, mid + 1, high);
        } else {
            jumlahExchange++; // Memperbarui/mengganti batas atas untuk pemanggilan berikutnya
            return recursiveBinarySearch(arr, target, low, mid - 1);
        }
    }

    public static void main(String[] args) {
        int[] data = {8, 10, 24, 32, 50, 75};
        int target = 10;

        jumlahCompare = 0;
        jumlahExchange = 0;

        int hasil = recursiveBinarySearch(data, target, 0, data.length - 1);

        if (hasil != -1) {
            System.out.println("Data " + target + " ditemukan di indeks ke-" + hasil);
        } else {
            System.out.println("Data " + target + " tidak ditemukan");
        }
        System.out.println("Jumlah Compare  : " + jumlahCompare);
        System.out.println("Jumlah Exchange : " + jumlahExchange);
    }
}