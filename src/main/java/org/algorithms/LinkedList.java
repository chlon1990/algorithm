package org.algorithms;

import java.util.*;

/**
 * 链表基础实现与算法
 */
public class LinkedList {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    private ListNode head;
    private int size;

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    // 头插法
    public void addFirst(int val) {
        ListNode newNode = new ListNode(val);
        newNode.next = head;
        head = newNode;
        size++;
    }

    // 尾插法
    public void addLast(int val) {
        ListNode newNode = new ListNode(val);
        if (head == null) {
            head = newNode;
        } else {
            ListNode curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = newNode;
        }
        size++;
    }

    // 删除指定值的节点
    public void remove(int val) {
        if (head == null) return;
        if (head.val == val) {
            head = head.next;
            size--;
            return;
        }
        ListNode curr = head;
        while (curr.next != null && curr.next.val != val) {
            curr = curr.next;
        }
        if (curr.next != null) {
            curr.next = curr.next.next;
            size--;
        }
    }

    // 打印链表
    public void printList() {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    /**
     * 反转链表（迭代）
     */
    public static ListNode reverse(ListNode head) {
        ListNode prev = null, curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    /**
     * 反转链表（递归）
     */
    public static ListNode reverseRecursive(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = reverseRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }

    /**
     * 检测链表是否有环（快慢指针）
     */
    public static boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) return false;

        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    /**
     * 找到环的入口节点
     */
    public static ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null) return null;

        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                // 找到相遇点，从头开始找入口
                ListNode p = head;
                while (p != slow) {
                    p = p.next;
                    slow = slow.next;
                }
                return p;
            }
        }
        return null;
    }

    /**
     * 找链表中点
     */
    public static ListNode findMiddle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    /**
     * 合并两个有序链表
     */
    public static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }
            curr = curr.next;
        }
        curr.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }

    /**
     * 删除倒数第n个节点
     */
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode fast = dummy, slow = dummy;
        // 快指针先走n步
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }
        // 同时移动
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }

    /**
     * 判断回文链表
     */
    public static boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;

        // 找中点
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 反转后半部分
        ListNode secondHalf = reverse(slow.next);
        ListNode firstHalf = head;

        // 比较
        while (secondHalf != null) {
            if (firstHalf.val != secondHalf.val) return false;
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }
        return true;
    }

    /**
     * 相交链表找交点
     */
    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode pA = headA, pB = headB;
        while (pA != pB) {
            pA = (pA == null) ? headB : pA.next;
            pB = (pB == null) ? headA : pB.next;
        }
        return pA;
    }

    /**
     * 链表排序（归并排序）
     */
    public static ListNode sortList(ListNode head) {
        if (head == null || head.next == null) return head;

        // 找中点并断开
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode mid = slow.next;
        slow.next = null;

        // 递归排序
        ListNode left = sortList(head);
        ListNode right = sortList(mid);

        // 合并
        return mergeTwoLists(left, right);
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);

        System.out.println("原始链表:");
        list.printList();

        // 反转测试
        System.out.println("\n反转链表:");
        ListNode reversed = reverse(list.head);
        printListNode(reversed);

        // 合并有序链表
        System.out.println("\n合并两个有序链表:");
        LinkedList l1 = new LinkedList();
        l1.addLast(1);
        l1.addLast(3);
        l1.addLast(5);
        LinkedList l2 = new LinkedList();
        l2.addLast(2);
        l2.addLast(4);
        l2.addLast(6);
        ListNode merged = mergeTwoLists(l1.head, l2.head);
        printListNode(merged);

        // 删除倒数第n个
        System.out.println("\n删除倒数第2个节点:");
        LinkedList list2 = new LinkedList();
        list2.addLast(1);
        list2.addLast(2);
        list2.addLast(3);
        list2.addLast(4);
        list2.addLast(5);
        ListNode afterRemove = removeNthFromEnd(list2.head, 2);
        printListNode(afterRemove);

        // 回文判断
        System.out.println("\n回文链表测试:");
        LinkedList palList = new LinkedList();
        palList.addLast(1);
        palList.addLast(2);
        palList.addLast(2);
        palList.addLast(1);
        System.out.println("是否回文: " + isPalindrome(palList.head));

        // 中点
        System.out.println("\n链表中点:");
        LinkedList list3 = new LinkedList();
        list3.addLast(1);
        list3.addLast(2);
        list3.addLast(3);
        list3.addLast(4);
        list3.addLast(5);
        System.out.println("中点值: " + findMiddle(list3.head).val);
    }

    private static void printListNode(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }
}