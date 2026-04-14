package org.example;

import java.util.LinkedList;

public class MergeLinkArray {
    public static void main(String[] args) {
        LinkedList<Integer> link1 = new LinkedList<>();
        link1.add(1);
        link1.add(3);
        link1.add(5);
        LinkedList<Integer> link2 = new LinkedList<>();
        link2.add(2);
        link2.add(4);
        link2.add(7);

        LinkedList<Integer> link3 = new LinkedList<>();
        link3.add(6);
        link3.add(8);
        link3.add(9);
        LinkedList<LinkedList<Integer>> list = new LinkedList<>();
        list.add(link1);
        list.add(link2);
        list.add(link3);
        // 归并排序多个链表
        LinkedList<Integer> result = mergeKLists(list);
        System.out.println("归并排序后的结果: " + result);
        // 非递归版本的合并 K 个有序链表
        LinkedList<Integer> integers = mergeKListsIterative(list);
        System.out.println("归并排序后的结果: " + integers);

        // 自己的思路
        LinkedList<Integer> resultOwn = new LinkedList<>();
        for (int i = 0; i < list.size(); i++) {
            if (i == 0) {
                LinkedList<Integer> integers2 = list.get(i);
                LinkedList<Integer> integers1 = list.get(++i);

                resultOwn = mergeTwoLists(integers2, integers1);
            } else {
                resultOwn = mergeTwoLists(resultOwn, list.get(i));
                i++;
            }
        }
        System.out.println(resultOwn);
    }

    public static LinkedList<Integer> mergeKListsIterative(LinkedList<LinkedList<Integer>> lists) {
        if (lists == null || lists.isEmpty()) {
            return new LinkedList<>();
        }

        // 使用优先队列（最小堆）来存储每个链表的当前最小元素
        java.util.PriorityQueue<int[]> minHeap = new java.util.PriorityQueue<>((a, b) -> a[0] - b[0]);

        // 初始化堆，将每个链表的第一个元素加入堆中
        for (int i = 0; i < lists.size(); i++) {
            if (!lists.get(i).isEmpty()) {
                minHeap.offer(new int[]{lists.get(i).get(0), i, 0});
            }
        }

        LinkedList<Integer> result = new LinkedList<>();

        // 不断从堆中取出最小元素，并将该元素所在链表的下一个元素加入堆中
        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int value = current[0];
            int listIndex = current[1];
            int elementIndex = current[2];

            result.add(value);

            // 如果当前链表还有下一个元素，则将其加入堆中
            if (elementIndex + 1 < lists.get(listIndex).size()) {
                minHeap.offer(new int[]{
                        lists.get(listIndex).get(elementIndex + 1),
                        listIndex,
                        elementIndex + 1
                });
            }
        }

        return result;
    }

    // 合并 K 个有序链表
    public static LinkedList<Integer> mergeKLists(LinkedList<LinkedList<Integer>> lists) {
        if (lists == null || lists.isEmpty()) {
            return new LinkedList<>();
        }

        // 使用分治法递归合并
        return mergeKListsHelper(lists, 0, lists.size() - 1);
    }

    // 分治法辅助函数
    private static LinkedList<Integer> mergeKListsHelper(LinkedList<LinkedList<Integer>> lists, int start, int end) {
        if (start == end) {
            return lists.get(start);
        }

        int mid = start + (end - start) / 2;
        LinkedList<Integer> left = mergeKListsHelper(lists, start, mid);
        LinkedList<Integer> right = mergeKListsHelper(lists, mid + 1, end);

        return mergeTwoLists(left, right);
    }

    // 合并两个有序链表
    private static LinkedList<Integer> mergeTwoLists(LinkedList<Integer> list1, LinkedList<Integer> list2) {
        LinkedList<Integer> merged = new LinkedList<>();
        int i = 0, j = 0;

        while (i < list1.size() && j < list2.size()) {
            if (list1.get(i) <= list2.get(j)) {
                merged.add(list1.get(i));
                i++;
            } else {
                merged.add(list2.get(j));
                j++;
            }
        }

        // 添加剩余元素
        while (i < list1.size()) {
            merged.add(list1.get(i));
            i++;
        }

        while (j < list2.size()) {
            merged.add(list2.get(j));
            j++;
        }

        return merged;
    }

}



