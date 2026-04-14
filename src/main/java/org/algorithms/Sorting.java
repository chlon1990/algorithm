package org.algorithms;

/**
 * 经典排序算法集合
 * 包含：冒泡、选择、插入、希尔、归并、快速、堆排序、计数、基数
 */
public class Sorting {

    /**
     * 1. 冒泡排序 - O(n²)
     * 每轮将最大元素冒泡到末尾
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) break;  // 优化：无交换则已有序
        }
    }

    /**
     * 2. 选择排序 - O(n²)
     * 每轮选择最小元素放到前面
     */
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            swap(arr, i, minIdx);
        }
    }

    /**
     * 3. 插入排序 - O(n²)
     * 适用于小规模或基本有序的数据
     */
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    /**
     * 4. 希尔排序 - O(n^1.3 ~ n²)
     * 插入排序的改进版，间隔分组
     */
    public static void shellSort(int[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;
                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
        }
    }

    /**
     * 5. 归并排序 - O(n log n)
     * 分治思想，稳定排序
     */
    public static void mergeSort(int[] arr) {
        if (arr.length < 2) return;
        int[] temp = new int[arr.length];
        mergeSortHelper(arr, 0, arr.length - 1, temp);
    }

    private static void mergeSortHelper(int[] arr, int left, int right, int[] temp) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSortHelper(arr, left, mid, temp);
        mergeSortHelper(arr, mid + 1, right, temp);
        merge(arr, left, mid, right, temp);
    }

    private static void merge(int[] arr, int left, int mid, int right, int[] temp) {
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];
        for (int p = left; p <= right; p++) {
            arr[p] = temp[p];
        }
    }

    /**
     * 6. 快速排序 - O(n log n)
     * 分治思想，平均性能最好
     */
    public static void quickSort(int[] arr) {
        quickSortHelper(arr, 0, arr.length - 1);
    }

    private static void quickSortHelper(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIdx = partition(arr, low, high);
            quickSortHelper(arr, low, pivotIdx - 1);
            quickSortHelper(arr, pivotIdx + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                swap(arr, ++i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    /**
     * 7. 堆排序 - O(n log n)
     * 利用堆的性质进行排序
     */
    public static void heapSort(int[] arr) {
        int n = arr.length;

        // 构建最大堆
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // 逐个提取最大元素
        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);
            heapify(arr, i, 0);
        }
    }

    private static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) largest = left;
        if (right < n && arr[right] > arr[largest]) largest = right;

        if (largest != i) {
            swap(arr, i, largest);
            heapify(arr, n, largest);
        }
    }

    /**
     * 8. 计数排序 - O(n + k)
     * 适用于范围不大的整数
     */
    public static void countingSort(int[] arr) {
        if (arr.length == 0) return;

        int max = arr[0], min = arr[0];
        for (int num : arr) {
            max = Math.max(max, num);
            min = Math.min(min, num);
        }

        int[] count = new int[max - min + 1];
        for (int num : arr) {
            count[num - min]++;
        }

        int idx = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i]-- > 0) {
                arr[idx++] = i + min;
            }
        }
    }

    /**
     * 9. 基数排序 - O(d * (n + k))
     * 按位数排序，适用于整数
     */
    public static void radixSort(int[] arr) {
        if (arr.length == 0) return;

        int max = arr[0];
        for (int num : arr) {
            max = Math.max(max, num);
        }

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(arr, exp);
        }
    }

    private static void countingSortByDigit(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int num : arr) {
            count[(num / exp) % 10]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    // 交换数组元素
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // 打印数组
    private static void printArray(String name, int[] arr) {
        System.out.println(name + ": " + java.util.Arrays.toString(arr));
    }

    // 复制数组用于测试
    private static int[] copyArray(int[] original) {
        return original.clone();
    }

    public static void main(String[] args) {
        int[] original = {64, 34, 25, 12, 22, 11, 90, 25, 34};
        System.out.println("原始数组: " + java.util.Arrays.toString(original) + "\n");

        printArray("冒泡排序", copyAndSort(original, Sorting::bubbleSort));
        printArray("选择排序", copyAndSort(original, Sorting::selectionSort));
        printArray("插入排序", copyAndSort(original, Sorting::insertionSort));
        printArray("希尔排序", copyAndSort(original, Sorting::shellSort));
        printArray("归并排序", copyAndSort(original, Sorting::mergeSort));
        printArray("快速排序", copyAndSort(original, Sorting::quickSort));
        printArray("堆排序", copyAndSort(original, Sorting::heapSort));
        printArray("计数排序", copyAndSort(original, Sorting::countingSort));
        printArray("基数排序", copyAndSort(original, Sorting::radixSort));
    }

    private static int[] copyAndSort(int[] arr, java.util.function.Consumer<int[]> sortMethod) {
        int[] copy = copyArray(arr);
        sortMethod.accept(copy);
        return copy;
    }
}