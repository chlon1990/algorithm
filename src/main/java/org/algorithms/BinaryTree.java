package org.algorithms;

/**
 * 二叉树基础实现
 * 包含：前序、中序、后序、层序遍历
 * 深度、节点数、叶子节点数计算
 */
public class BinaryTree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private TreeNode root;

    public BinaryTree() {
        this.root = null;
    }

    // 插入节点（BST方式）
    public void insert(int val) {
        root = insertRec(root, val);
    }

    private TreeNode insertRec(TreeNode node, int val) {
        if (node == null) {
            return new TreeNode(val);
        }
        if (val < node.val) {
            node.left = insertRec(node.left, val);
        } else if (val > node.val) {
            node.right = insertRec(node.right, val);
        }
        return node;
    }

    // 前序遍历：根 -> 左 -> 右
    public void preOrder() {
        preOrderRec(root);
        System.out.println();
    }

    private void preOrderRec(TreeNode node) {
        if (node == null) return;
        System.out.print(node.val + " ");
        preOrderRec(node.left);
        preOrderRec(node.right);
    }

    // 中序遍历：左 -> 根 -> 右
    public void inOrder() {
        inOrderRec(root);
        System.out.println();
    }

    private void inOrderRec(TreeNode node) {
        if (node == null) return;
        inOrderRec(node.left);
        System.out.print(node.val + " ");
        inOrderRec(node.right);
    }

    // 后序遍历：左 -> 右 -> 根
    public void postOrder() {
        postOrderRec(root);
        System.out.println();
    }

    private void postOrderRec(TreeNode node) {
        if (node == null) return;
        postOrderRec(node.left);
        postOrderRec(node.right);
        System.out.print(node.val + " ");
    }

    // 层序遍历（BFS）
    public void levelOrder() {
        if (root == null) return;
        java.util.Queue<TreeNode> queue = new java.util.LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            System.out.print(node.val + " ");
            if (node.left != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }
        System.out.println();
    }

    // 计算树的高度
    public int height() {
        return heightRec(root);
    }

    private int heightRec(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    // 计算节点总数
    public int countNodes() {
        return countNodesRec(root);
    }

    private int countNodesRec(TreeNode node) {
        if (node == null) return 0;
        return 1 + countNodesRec(node.left) + countNodesRec(node.right);
    }

    // 计算叶子节点数
    public int countLeaves() {
        return countLeavesRec(root);
    }

    private int countLeavesRec(TreeNode node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeavesRec(node.left) + countLeavesRec(node.right);
    }

    // 搜索节点
    public boolean search(int val) {
        return searchRec(root, val);
    }

    private boolean searchRec(TreeNode node, int val) {
        if (node == null) return false;
        if (node.val == val) return true;
        if (val < node.val) return searchRec(node.left, val);
        return searchRec(node.right, val);
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        // 构建树：       5
        //              /   \
        //             3     7
        //            / \   / \
        //           1   4 6   9
        tree.insert(5);
        tree.insert(3);
        tree.insert(7);
        tree.insert(1);
        tree.insert(4);
        tree.insert(6);
        tree.insert(9);

        System.out.println("前序遍历:");
        tree.preOrder();  // 5 3 1 4 7 6 9

        System.out.println("中序遍历:");
        tree.inOrder();   // 1 3 4 5 6 7 9

        System.out.println("后序遍历:");
        tree.postOrder(); // 1 4 3 6 9 7 5

        System.out.println("层序遍历:");
        tree.levelOrder(); // 5 3 7 1 4 6 9

        System.out.println("树的高度: " + tree.height());
        System.out.println("节点总数: " + tree.countNodes());
        System.out.println("叶子节点数: " + tree.countLeaves());
        System.out.println("搜索4: " + tree.search(4));
        System.out.println("搜索10: " + tree.search(10));
    }
}