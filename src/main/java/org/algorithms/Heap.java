package org.algorithms;

/**
 * 堆排序与大顶堆/小顶堆实现
 */
public class Heap {

    private int[] heap;
    private int size;
    private int capacity;
    private boolean isMaxHeap;  // true为大顶堆，false为小顶堆

    public Heap(int capacity, boolean isMaxHeap) {
        this.capacity = capacity;
        this.heap = new int[capacity];
        this.size = 0;
        this.isMaxHeap = isMaxHeap;
    }

    // 从数组构建堆
    public Heap(int[] arr, boolean isMaxHeap) {
        this.heap = arr.clone();
        this.size = arr.length;
        this.capacity = arr.length;
        this.isMaxHeap = isMaxHeap;
        buildHeap();
    }

    // 建堆（从最后一个非叶子节点开始调整）
    private void buildHeap() {
        for (int i = (size / 2) - 1; i >= 0; i--) {
            heapifyDown(i);
        }
    }

    // 插入元素
    public void insert(int val) {
        if (size >= capacity) {
            throw new RuntimeException("Heap is full");
        }
        heap[size] = val;
        heapifyUp(size);
        size++;
    }

    // 获取堆顶元素
    public int peek() {
        if (size == 0) {
            throw new RuntimeException("Heap is empty");
        }
        return heap[0];
    }

    // 移除堆顶元素
    public int extract() {
        if (size == 0) {
            throw new RuntimeException("Heap is empty");
        }
        int result = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapifyDown(0);
        return result;
    }

    // 向上调整
    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (compare(heap[index], heap[parent])) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    // 向下调整
    private void heapifyDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int target = index;

            if (left < size && compare(heap[left], heap[target])) {
                target = left;
            }
            if (right < size && compare(heap[right], heap[target])) {
                target = right;
            }

            if (target != index) {
                swap(index, target);
                index = target;
            } else {
                break;
            }
        }
    }

    // 比较函数
    private boolean compare(int a, int b) {
        return isMaxHeap ? a > b : a < b;
    }

    // 交换
    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void printHeap() {
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i]);
            if (i < size - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    /**
     * 堆排序（静态方法）
     * 升序排序使用大顶堆
     */
    public static void heapSort(int[] arr) {
        int n = arr.length;

        // 构建大顶堆
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapSortHeapify(arr, n, i);
        }

        // 逐个取出堆顶元素
        for (int i = n - 1; i > 0; i--) {
            // 将堆顶元素与末尾交换
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // 重新调整堆
            heapSortHeapify(arr, i, 0);
        }
    }

    private static void heapSortHeapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            heapSortHeapify(arr, n, largest);
        }
    }

    /**
     * TopK问题：找出数组中最大的K个元素
     * 使用小顶堆，维护K个最大元素
     */
    public static int[] topK(int[] arr, int k) {
        Heap minHeap = new Heap(k, false);  // 小顶堆

        for (int num : arr) {
            if (minHeap.size() < k) {
                minHeap.insert(num);
            } else if (num > minHeap.peek()) {
                minHeap.extract();
                minHeap.insert(num);
            }
        }

        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = minHeap.extract();
        }
        return result;
    }

    public static void main(String[] args) {
        // 大顶堆测试
        System.out.println("=== 大顶堆 ===");
        Heap maxHeap = new Heap(10, true);
        maxHeap.insert(3);
        maxHeap.insert(1);
        maxHeap.insert(6);
        maxHeap.insert(5);
        maxHeap.insert(2);
        maxHeap.insert(4);

        System.out.print("堆: ");
        maxHeap.printHeap();
        System.out.println("堆顶: " + maxHeap.peek());

        System.out.print("依次取出: ");
        while (!maxHeap.isEmpty()) {
            System.out.print(maxHeap.extract() + " ");
        }
        System.out.println();

        // 小顶堆测试
        System.out.println("\n=== 小顶堆 ===");
        Heap minHeap = new Heap(new int[]{5, 3, 8, 1, 9, 2}, false);
        System.out.print("堆: ");
        minHeap.printHeap();
        System.out.print("依次取出: ");
        while (!minHeap.isEmpty()) {
            System.out.print(minHeap.extract() + " ");
        }
        System.out.println();

        // 堆排序
        System.out.println("\n=== 堆排序 ===");
        int[] arr = {12, 11, 13, 5, 6, 7};
        System.out.println("排序前: " + java.util.Arrays.toString(arr));
        heapSort(arr);
        System.out.println("排序后: " + java.util.Arrays.toString(arr));

        // TopK
        System.out.println("\n=== TopK问题 ===");
        int[] nums = {3, 2, 1, 5, 6, 4, 7, 8, 9, 10};
        System.out.println("数组: " + java.util.Arrays.toString(nums));
        System.out.println("最大的3个: " + java.util.Arrays.toString(topK(nums, 3)));
    }
}