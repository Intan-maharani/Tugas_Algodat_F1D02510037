import java.util.Arrays;

public class SortingAlgorithms {

    static long compareCount = 0;
    static long exchangeCount = 0;

    static void resetCounts() {
        compareCount = 0;
        exchangeCount = 0;
    }

    // 1. BUBBLE SORT
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                compareCount++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    exchangeCount++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    // 2. QUICK SORT
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            compareCount++;
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                exchangeCount++;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        exchangeCount++;
        return i + 1;
    }

    // 3. SELECTION SORT
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                compareCount++;
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                int temp = arr[minIdx];
                arr[minIdx] = arr[i];
                arr[i] = temp;
                exchangeCount++;
            }
        }
    }

    // 4. INSERTION SORT
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0) {
                compareCount++;
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    exchangeCount++;
                    j = j - 1;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }
    }

    // 5. SHELL SORT
    public static void shellSort(int[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i += 1) {
                int temp = arr[i];
                int j = i;
                while (j >= gap) {
                    compareCount++;
                    if (arr[j - gap] > temp) {
                        arr[j] = arr[j - gap];
                        exchangeCount++;
                        j -= gap;
                    } else {
                        break;
                    }
                }
                arr[j] = temp;
            }
        }
    }

    // 6. MERGE SORT
    public static void mergeSort(int[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    private static void merge(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i)
            L[i] = arr[l + i];
        for (int j = 0; j < n2; ++j)
            R[j] = arr[m + 1 + j];

        int i = 0, j = 0;
        int k = l;
        while (i < n1 && j < n2) {
            compareCount++;
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            exchangeCount++;
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            exchangeCount++;
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            exchangeCount++;
            j++;
            k++;
        }
    }

    private static void tampilkanHasil(String nama, int[] arr) {
        System.out.printf("%-16s : %-28s | Compare: %2d | Exchange: %2d%n",
                nama, Arrays.toString(arr), compareCount, exchangeCount);
    }

    public static void main(String[] args) {
        int[] dataAsli = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("Data Awal: " + Arrays.toString(dataAsli) + "\n");

        int[] arr1 = dataAsli.clone();
        resetCounts();
        bubbleSort(arr1);
        tampilkanHasil("1. Bubble Sort", arr1);

        int[] arr2 = dataAsli.clone();
        resetCounts();
        quickSort(arr2, 0, arr2.length - 1);
        tampilkanHasil("2. Quick Sort", arr2);

        int[] arr3 = dataAsli.clone();
        resetCounts();
        selectionSort(arr3);
        tampilkanHasil("3. Selection Sort", arr3);

        int[] arr4 = dataAsli.clone();
        resetCounts();
        insertionSort(arr4);
        tampilkanHasil("4. Insertion Sort", arr4);

        int[] arr5 = dataAsli.clone();
        resetCounts();
        shellSort(arr5);
        tampilkanHasil("5. Shell Sort", arr5);

        int[] arr6 = dataAsli.clone();
        resetCounts();
        mergeSort(arr6, 0, arr6.length - 1);
        tampilkanHasil("6. Merge Sort", arr6);
    }
}