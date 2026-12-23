public class BinarySearch {

    static int jumlahCompare = 0;
    static int jumlahExchange = 0;

    public static int binarySearch(int[] arr, int target) {
        jumlahCompare = 0;
        jumlahExchange = 0;

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            jumlahCompare++; // Membandingkan arr[mid] dengan target
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
                jumlahExchange++; // Memperbarui batas bawah (exchange/geser batas ke kanan)
            } else {
                high = mid - 1;
                jumlahExchange++; // Memperbarui batas atas (exchange/geser batas ke kiri)
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] data = {8, 10, 24, 32, 50, 75};
        int target = 50;

        int hasil = binarySearch(data, target);

        if (hasil != -1) {
            System.out.println("Data " + target + " ditemukan di indeks ke-" + hasil);
        } else {
            System.out.println("Data " + target + " tidak ditemukan");
        }
        System.out.println("Jumlah Compare  : " + jumlahCompare);
        System.out.println("Jumlah Exchange : " + jumlahExchange);
    }
}