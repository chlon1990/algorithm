package org.algorithms;

import java.util.*;

/**
 * 图的基础实现（邻接表）
 * 包含：BFS、DFS、拓扑排序、最短路径
 */
public class Graph {

    private int vertices;
    private List<List<Integer>> adjList;
    private boolean isDirected;

    public Graph(int vertices, boolean isDirected) {
        this.vertices = vertices;
        this.isDirected = isDirected;
        this.adjList = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    // 添加边
    public void addEdge(int from, int to) {
        adjList.get(from).add(to);
        if (!isDirected) {
            adjList.get(to).add(from);
        }
    }

    // BFS遍历
    public void bfs(int start) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new java.util.LinkedList<>();

        visited[start] = true;
        queue.offer(start);

        System.out.print("BFS from " + start + ": ");
        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");

            for (int neighbor : adjList.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        System.out.println();
    }

    // DFS遍历
    public void dfs(int start) {
        boolean[] visited = new boolean[vertices];
        System.out.print("DFS from " + start + ": ");
        dfsRec(start, visited);
        System.out.println();
    }

    private void dfsRec(int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : adjList.get(node)) {
            if (!visited[neighbor]) {
                dfsRec(neighbor, visited);
            }
        }
    }

    // 检测是否有环
    public boolean hasCycle() {
        if (isDirected) {
            boolean[] visited = new boolean[vertices];
            boolean[] recStack = new boolean[vertices];
            for (int i = 0; i < vertices; i++) {
                if (hasCycleDirected(i, visited, recStack)) {
                    return true;
                }
            }
            return false;
        } else {
            boolean[] visited = new boolean[vertices];
            for (int i = 0; i < vertices; i++) {
                if (!visited[i] && hasCycleUndirected(i, -1, visited)) {
                    return true;
                }
            }
            return false;
        }
    }

    private boolean hasCycleDirected(int node, boolean[] visited, boolean[] recStack) {
        if (recStack[node]) return true;
        if (visited[node]) return false;

        visited[node] = true;
        recStack[node] = true;

        for (int neighbor : adjList.get(node)) {
            if (hasCycleDirected(neighbor, visited, recStack)) {
                return true;
            }
        }
        recStack[node] = false;
        return false;
    }

    private boolean hasCycleUndirected(int node, int parent, boolean[] visited) {
        visited[node] = true;
        for (int neighbor : adjList.get(node)) {
            if (!visited[neighbor]) {
                if (hasCycleUndirected(neighbor, node, visited)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }

    // 拓扑排序（仅适用于有向无环图）
    public List<Integer> topologicalSort() {
        int[] inDegree = new int[vertices];
        for (int i = 0; i < vertices; i++) {
            for (int neighbor : adjList.get(i)) {
                inDegree[neighbor]++;
            }
        }

        Queue<Integer> queue = new java.util.LinkedList<>();
        for (int i = 0; i < vertices; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);

            for (int neighbor : adjList.get(node)) {
                if (--inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return result.size() == vertices ? result : null;
    }

    // 最短路径（无权图BFS）
    public int shortestPath(int start, int end) {
        if (start == end) return 0;

        boolean[] visited = new boolean[vertices];
        int[] distance = new int[vertices];
        Arrays.fill(distance, -1);

        Queue<Integer> queue = new java.util.LinkedList<>();
        visited[start] = true;
        distance[start] = 0;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int neighbor : adjList.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    distance[neighbor] = distance[node] + 1;
                    if (neighbor == end) {
                        return distance[neighbor];
                    }
                    queue.offer(neighbor);
                }
            }
        }
        return -1; // 无法到达
    }

    public static void main(String[] args) {
        // 无向图示例
        System.out.println("=== 无向图 ===");
        Graph undirectedGraph = new Graph(5, false);
        undirectedGraph.addEdge(0, 1);
        undirectedGraph.addEdge(0, 2);
        undirectedGraph.addEdge(1, 3);
        undirectedGraph.addEdge(2, 4);

        undirectedGraph.bfs(0);
        undirectedGraph.dfs(0);
        System.out.println("0到4最短路径: " + undirectedGraph.shortestPath(0, 4));
        System.out.println("是否有环: " + undirectedGraph.hasCycle());

        // 有向图示例
        System.out.println("\n=== 有向图 ===");
        Graph directedGraph = new Graph(6, true);
        directedGraph.addEdge(5, 0);
        directedGraph.addEdge(5, 2);
        directedGraph.addEdge(4, 0);
        directedGraph.addEdge(4, 1);
        directedGraph.addEdge(2, 3);
        directedGraph.addEdge(3, 1);

        System.out.println("拓扑排序: " + directedGraph.topologicalSort());
        System.out.println("是否有环: " + directedGraph.hasCycle());
    }
}