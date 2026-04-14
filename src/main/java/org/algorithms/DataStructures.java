package org.algorithms;

import java.util.*;

/**
 * 常用数据结构实现
 * 包含：栈、队列、优先队列、LRU缓存
 */
public class DataStructures {

    /**
     * 栈的实现
     */
    static class MyStack<T> {
        private java.util.LinkedList<T> data;

        public MyStack() {
            data = new java.util.LinkedList<>();
        }

        public void push(T item) {
            data.addFirst(item);
        }

        public T pop() {
            if (isEmpty()) throw new EmptyStackException();
            return data.removeFirst();
        }

        public T peek() {
            if (isEmpty()) throw new EmptyStackException();
            return data.getFirst();
        }

        public boolean isEmpty() {
            return data.isEmpty();
        }

        public int size() {
            return data.size();
        }
    }

    /**
     * 队列的实现
     */
    static class MyQueue<T> {
        private java.util.LinkedList<T> data;

        public MyQueue() {
            data = new java.util.LinkedList<>();
        }

        public void enqueue(T item) {
            data.addLast(item);
        }

        public T dequeue() {
            if (isEmpty()) throw new NoSuchElementException();
            return data.removeFirst();
        }

        public T peek() {
            if (isEmpty()) throw new NoSuchElementException();
            return data.getFirst();
        }

        public boolean isEmpty() {
            return data.isEmpty();
        }

        public int size() {
            return data.size();
        }
    }

    /**
     * 循环队列
     */
    static class CircularQueue<T> {
        private Object[] data;
        private int front;
        private int rear;
        private int capacity;

        public CircularQueue(int capacity) {
            this.capacity = capacity + 1;  // 多留一个空位区分满和空
            this.data = new Object[this.capacity];
            this.front = 0;
            this.rear = 0;
        }

        public boolean enqueue(T item) {
            if (isFull()) return false;
            data[rear] = item;
            rear = (rear + 1) % capacity;
            return true;
        }

        @SuppressWarnings("unchecked")
        public T dequeue() {
            if (isEmpty()) return null;
            T item = (T) data[front];
            front = (front + 1) % capacity;
            return item;
        }

        @SuppressWarnings("unchecked")
        public T peek() {
            if (isEmpty()) return null;
            return (T) data[front];
        }

        public boolean isEmpty() {
            return front == rear;
        }

        public boolean isFull() {
            return (rear + 1) % capacity == front;
        }

        public int size() {
            return (rear - front + capacity) % capacity;
        }
    }

    /**
     * 最小栈（O(1)获取最小值）
     */
    static class MinStack {
        private Stack<Integer> stack;
        private Stack<Integer> minStack;

        public MinStack() {
            stack = new Stack<>();
            minStack = new Stack<>();
        }

        public void push(int val) {
            stack.push(val);
            if (minStack.isEmpty() || val <= minStack.peek()) {
                minStack.push(val);
            }
        }

        public void pop() {
            if (stack.peek().equals(minStack.peek())) {
                minStack.pop();
            }
            stack.pop();
        }

        public int top() {
            return stack.peek();
        }

        public int getMin() {
            return minStack.peek();
        }
    }

    /**
     * LRU缓存
     */
    static class LRUCache<K, V> {
        private final int capacity;
        private final LinkedHashMap<K, V> cache;

        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.cache = new LinkedHashMap<K, V>(capacity, 0.75f, true) {
                @Override
                protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                    return size() > capacity;
                }
            };
        }

        public V get(K key) {
            return cache.getOrDefault(key, null);
        }

        public void put(K key, V value) {
            cache.put(key, value);
        }

        public void display() {
            System.out.println(cache);
        }
    }

    /**
     * 并查集
     */
    static class UnionFind {
        private int[] parent;
        private int[] rank;
        private int count;

        public UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            count = n;
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 1;
            }
        }

        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);  // 路径压缩
            }
            return parent[x];
        }

        public boolean union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX == rootY) return false;

            // 按秩合并
            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
            count--;
            return true;
        }

        public boolean connected(int x, int y) {
            return find(x) == find(y);
        }

        public int getCount() {
            return count;
        }
    }

    /**
     * Trie字典树
     */
    static class Trie {
        private static class TrieNode {
            TrieNode[] children = new TrieNode[26];
            boolean isEnd = false;
        }

        private TrieNode root;

        public Trie() {
            root = new TrieNode();
        }

        public void insert(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (node.children[idx] == null) {
                    node.children[idx] = new TrieNode();
                }
                node = node.children[idx];
            }
            node.isEnd = true;
        }

        public boolean search(String word) {
            TrieNode node = searchPrefix(word);
            return node != null && node.isEnd;
        }

        public boolean startsWith(String prefix) {
            return searchPrefix(prefix) != null;
        }

        private TrieNode searchPrefix(String prefix) {
            TrieNode node = root;
            for (char c : prefix.toCharArray()) {
                int idx = c - 'a';
                if (node.children[idx] == null) {
                    return null;
                }
                node = node.children[idx];
            }
            return node;
        }
    }

    public static void main(String[] args) {
        // 栈测试
        System.out.println("=== 栈测试 ===");
        MyStack<Integer> stack = new MyStack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("栈顶: " + stack.peek());
        System.out.println("弹出: " + stack.pop());

        // 队列测试
        System.out.println("\n=== 队列测试 ===");
        MyQueue<Integer> queue = new MyQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        System.out.println("队首: " + queue.peek());
        System.out.println("出队: " + queue.dequeue());

        // 最小栈测试
        System.out.println("\n=== 最小栈测试 ===");
        MinStack minStack = new MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println("最小值: " + minStack.getMin());
        minStack.pop();
        System.out.println("栈顶: " + minStack.top());
        System.out.println("最小值: " + minStack.getMin());

        // LRU缓存测试
        System.out.println("\n=== LRU缓存测试 ===");
        LRUCache<Integer, String> lru = new LRUCache<>(3);
        lru.put(1, "A");
        lru.put(2, "B");
        lru.put(3, "C");
        lru.get(1);  // 访问1
        lru.put(4, "D");  // 淘汰2
        lru.display();

        // 并查集测试
        System.out.println("\n=== 并查集测试 ===");
        UnionFind uf = new UnionFind(5);
        uf.union(0, 1);
        uf.union(2, 3);
        System.out.println("0和1相连: " + uf.connected(0, 1));
        System.out.println("0和2相连: " + uf.connected(0, 2));
        uf.union(1, 2);
        System.out.println("合并后0和2相连: " + uf.connected(0, 2));
        System.out.println("连通分量数: " + uf.getCount());

        // Trie测试
        System.out.println("\n=== Trie测试 ===");
        Trie trie = new Trie();
        trie.insert("apple");
        trie.insert("app");
        System.out.println("搜索apple: " + trie.search("apple"));
        System.out.println("搜索app: " + trie.search("app"));
        System.out.println("前缀app存在: " + trie.startsWith("app"));
        System.out.println("搜索application: " + trie.search("application"));
    }
}