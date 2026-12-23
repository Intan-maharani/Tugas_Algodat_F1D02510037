import java.util.Arrays;

public class shorting {

    static long jumlahPerbandingan = 0;
    static long jumlahPertukaran = 0;

    static void resetHitungan() {
        jumlahPerbandingan = 0;
        jumlahPertukaran = 0;
    }

    // 1. BUBBLE SORT 
    public static void BUBBLE_SORT(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean adaPertukaran = false;
            for (int j = 0; j < n -1; j++) {
                jumlahPerbandingan++;
                if (arr[j] > arr[j + 1]) {
                    int sementara = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = sementara;
                    jumlahPertukaran++;
                    adaPertukaran = true;
                }
            }
            if (!adaPertukaran) break;
        }
    }

    // 2. QUICK SORT 
    public static void QUICK_SORT(int[] arr, int bawah, int atas) {
        if (bawah < atas) {
            int indeksPartisi = partisi(arr, bawah, atas);
            QUICK_SORT(arr, bawah, indeksPartisi - 1);
            QUICK_SORT(arr, indeksPartisi + 1, atas);
        }
    }

    private static int partisi(int[] arr, int bawah, int atas) {
        int poros = arr[atas];
        int i = (bawah - 1);
        for (int j = bawah; j < atas; j++) {
            jumlahPerbandingan++;
            if (arr[j] <= poros) {
                i++;
                int sementara = arr[i];
                arr[i] = arr[j];
                arr[j] = sementara;
                jumlahPertukaran++;
            }
        }
        int sementara = arr[i + 1];
        arr[i + 1] = arr[atas];
        arr[atas] = sementara;
        jumlahPertukaran++;
        return i + 1;
    }

    // 3. SELECTION SORT (PENGURUTAN SELEKSI)
    public static void SELECTION_SORT(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int indeksMin = i;
            for (int j = i + 1; j < n; j++) {
                jumlahPerbandingan++;
                if (arr[j] < arr[indeksMin]) {
                    indeksMin = j;
                }
            }
            if (indeksMin != i) {
                int sementara = arr[indeksMin];
                arr[indeksMin] = arr[i];
                arr[i] = sementara;
                jumlahPertukaran++;
            }
        }
    }

    // 4. INSERTION SORT 
    public static void INSERTION_SORT(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int kunci = arr[i];
            int j = i - 1;

            while (j >= 0) {
                jumlahPerbandingan++;
                if (arr[j] > kunci) {
                    arr[j + 1] = arr[j];
                    jumlahPertukaran++;
                    j = j - 1;
                } else {
                    break;
                }
            }
            arr[j + 1] = kunci;
        }
    }

    // 5. SHELL SORT 
    public static void SHELL_SORT(int[] arr) {
        int n = arr.length;
        for (int jarak = n / 2; jarak > 0; jarak /= 2) {
            for (int i = jarak; i < n; i += 1) {
                int sementara = arr[i];
                int j = i;
                while (j >= jarak) {
                    jumlahPerbandingan++;
                    if (arr[j - jarak] > sementara) {
                        arr[j] = arr[j - jarak];
                        jumlahPertukaran++;
                        j -= jarak;
                    } else {
                        break;
                    }
                }
                arr[j] = sementara;
            }
        }
    }

    // 6. MERGE SORT 
    public static void MERGE_SORT(int[] arr, int kiri, int kanan) {
        if (kiri < kanan) {
            int tengah = kiri + (kanan - kiri) / 2;
            MERGE_SORT(arr, kiri, tengah);
            MERGE_SORT(arr, tengah + 1, kanan);
            gabungkan(arr, kiri, tengah, kanan);
        }
    }

    private static void gabungkan(int[] arr, int kiri, int tengah, int kanan) {
        int ukuranKiri = tengah - kiri + 1;
        int ukuranKanan = kanan - tengah;

        int[] bagKiri = new int[ukuranKiri];
        int[] bagKanan = new int[ukuranKanan];

        for (int i = 0; i < ukuranKiri; ++i)
            bagKiri[i] = arr[kiri + i];
        for (int j = 0; j < ukuranKanan; ++j)
            bagKanan[j] = arr[tengah + 1 + j];

        int i = 0, j = 0;
        int k = kiri;
        while (i < ukuranKiri && j < ukuranKanan) {
            jumlahPerbandingan++;
            if (bagKiri[i] <= bagKanan[j]) {
                arr[k] = bagKiri[i];
                i++;
            } else {
                arr[k] = bagKanan[j];
                j++;
            }
            jumlahPertukaran++;
            k++;
        }

        while (i < ukuranKiri) {
            arr[k] = bagKiri[i];
            jumlahPertukaran++;
            i++;
            k++;
        }

        while (j < ukuranKanan) {
            arr[k] = bagKanan[j];
            jumlahPertukaran++;
            j++;
            k++;
        }
    }

    private static void tampilkanHasil(String namaAlgoritma, int[] arr) {
        System.out.printf("%-20s : %-28s | Perbandingan: %2d | Pertukaran: %2d%n",
                namaAlgoritma, Arrays.toString(arr), jumlahPerbandingan, jumlahPertukaran);
    }

    public static void main(String[] args) {
        int[] dataAwal = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("Data Awal: " + Arrays.toString(dataAwal) + "\n");

        int[] arr1 = dataAwal.clone();
        resetHitungan();
        BUBBLE_SORT(arr1);
        tampilkanHasil("1. Bubble Sort", arr1);

        int[] arr2 = dataAwal.clone();
        resetHitungan();
        QUICK_SORT(arr2, 0, arr2.length - 1);
        tampilkanHasil("2. Quick Sort", arr2);

        int[] arr3 = dataAwal.clone();
        resetHitungan();
        SELECTION_SORT(arr3);
        tampilkanHasil("3. Selection Sort", arr3);

        int[] arr4 = dataAwal.clone();
        resetHitungan();
        INSERTION_SORT(arr4);
        tampilkanHasil("4. Insertion Sort", arr4);

        int[] arr5 = dataAwal.clone();
        resetHitungan();
        SHELL_SORT(arr5);
        tampilkanHasil("5. Shell Sort", arr5);

        int[] arr6 = dataAwal.clone();
        resetHitungan();
        MERGE_SORT(arr6, 0, arr6.length - 1);
        tampilkanHasil("6. Merge Sort", arr6);
    }
}