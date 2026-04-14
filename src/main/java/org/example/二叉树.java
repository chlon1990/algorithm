package org.example;


import lombok.Data;

import java.util.*;

public class 二叉树 {
    public static void main(String[] args) {
        // 给定义一个二叉树的根节点 root,编程计算该树的最大深度（二叉树的最大深度是指从根节点到最远叶子节点的最长路径上的节点数）
        // 模拟一个二叉树
        Node root = generator();
        System.out.println(maxDeep(root));
        System.out.println("=============");
        System.out.println(totalNode(root));
        System.out.println("=============");
        System.out.println(getMaxDeepPath(getUniqueDeepPathDemo()));
        System.out.println(printByFrontOrder(root));
        System.out.println(printByMiddleOrder(root));
        System.out.println(printByBackendOrder(root));
        System.out.println(printByLevelOrder(root));
    }


    // 前序遍历  根 -> 左 -> 右
    public static List<Integer> printByFrontOrder(Node root){
        List<Integer> list = new ArrayList<>();
        if (root == null) {
            return list;
        }
        list.add(root.getData());
        list.addAll(printByFrontOrder(root.getLeft()));
        list.addAll(printByFrontOrder(root.getRight()));
        return list;
    }

    // 中序遍历 左 → 根 → 右
    public static List<Integer> printByMiddleOrder(Node root){
        List<Integer> list = new ArrayList<>();
        if (root == null) {
            return list;
        }
        list.addAll(printByMiddleOrder(root.getLeft()));
        list.add(root.getData());
        list.addAll(printByMiddleOrder(root.getRight()));
        return list;
    }
    // 后续遍历  左 → 右 → 根
    public static List<Integer> printByBackendOrder(Node root){
        List<Integer> list = new ArrayList<>();
        if (root == null) {
            return list;
        }
        list.addAll(printByBackendOrder(root.getLeft()));
        list.addAll(printByBackendOrder(root.getRight()));
        list.add(root.getData());
        return list;
    }
    // 层序遍历
    // 广度优先了，没有递归了
    public static List<List<Integer>>  printByLevelOrder(Node root){
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                Node node = queue.poll();  // 从队头取出
                level.add(node.getData());
                if (node.getLeft() != null) queue.offer(node.getLeft());  // 添加到队尾
                if (node.getRight() != null) queue.offer(node.getRight()); // 添加到队尾
            }
            result.add(level);
        }
        return result;
    }

    // 获取最大深度的路径
    public static List<Integer> getMaxDeepPath(Node root) {
        List<Integer> maxDeepPathList = new ArrayList<>();
        if (root == null) {
            return maxDeepPathList;
        }
        maxDeepPathList.add(root.getData());
        // 获取左树最大路径
        List<Integer> leftMaxDeepPath = getMaxDeepPath(root.getLeft());
        //获取右树最大路径
        List<Integer> rightMaxDeepPath = getMaxDeepPath(root.getRight());
        // root的最大深度就是 左或又测最大然后 把自己加进去
        if (leftMaxDeepPath.size() >  rightMaxDeepPath.size()) {
            // 说明左子树是路径的最大深度
            maxDeepPathList.addAll(leftMaxDeepPath);
        } else if (leftMaxDeepPath.size() <  rightMaxDeepPath.size()) {
            // 说明又子树是路径的最大深度
            maxDeepPathList.addAll(rightMaxDeepPath);
        }
        return maxDeepPathList;
    }


    // 计算节点个数
    public static int totalNode(Node root){
        if (root == null)
            return 0 ;
        // 计算左树个数
        int leftNodeNum = totalNode(root.getLeft());
        int rightNodeNum = totalNode(root.getRight());
        return leftNodeNum + rightNodeNum + 1;
    }

    // 计算最大深度
    public static int maxDeep(Node root) {
        if (root == null) {
            return 0;
        }
        int leftMaxDeep = maxDeep(root.getLeft());
        int rightMaxDeep = maxDeep(root.getRight());
        return Math.max(leftMaxDeep,rightMaxDeep) + 1;
    }

    public static Node generator(){
        /**
         *          1
         *      /      \
         *     2        3
         *   / \       /  \
         *  4  5      6    7
         *      \    /
         *       8  9
         */
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        Node node8 = new Node(8);
        Node node9 = new Node(9);
        node1.setLeft(node2);
        node1.setRight(node3);
        node2.setLeft(node4);
        node2.setRight(node5);
        node5.setRight(node8);
        node3.setLeft(node6);
        node3.setRight(node7);
        node6.setLeft(node9);
        return node1;
    }

    public static Node getUniqueDeepPathDemo(){
        /**
         *     1
         *    / \
         *   2   3
         *      / \
         *     5   6
         *    /
         *   7
         */
        Node root = new Node(1);
        root.setLeft(new Node(2));
        root.setRight(new Node(3));
        root.getRight().setLeft(new Node(5));
        root.getRight().setRight(new Node(6));
        root.getRight().getLeft().setLeft(new Node(7));
        return root;
    }
}

@Data
class Node {
    private Node left;
    private Node right;
    private Integer data;

    public Node (Integer data) {
        this.data = data;
    }
}
