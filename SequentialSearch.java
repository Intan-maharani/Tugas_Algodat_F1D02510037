public class SequentialSearch {

    static int jumlahCompare = 0;
    static int jumlahExchange = 0;

    public static int sequentialSearch(int[] arr, int target) {
        jumlahCompare = 0;
        jumlahExchange = 0;

        int indexDitemukan = -1;

        for (int i = 0; i < arr.length; i++) {
            jumlahCompare++; // Membandingkan arr[i] dengan target
            if (arr[i] == target) {
                indexDitemukan = i;
                jumlahExchange++; // Memperbarui/menetapkan nilai hasil yang ditemukan
                return indexDitemukan;
            }
        }
        return indexDitemukan;
    }

    public static void main(String[] args) {
        int[] data = {24, 10, 75, 32, 8, 50};
        int target = 32;

        int hasil = sequentialSearch(data, target);

        if (hasil != -1) {
            System.out.println("Data " + target + " ditemukan di indeks ke-" + hasil);
        } else {
            System.out.println("Data " + target + " tidak ditemukan");
        }
        System.out.println("Jumlah Compare  : " + jumlahCompare);
        System.out.println("Jumlah Exchange : " + jumlahExchange);
    }
}