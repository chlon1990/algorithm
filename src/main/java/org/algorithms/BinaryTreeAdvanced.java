package org.algorithms;

/**
 * 二叉树进阶算法
 * 包含：AVL树、红黑树概念、常见树问题
 */
public class BinaryTreeAdvanced {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    /**
     * 1. 验证二叉搜索树
     */
    public static boolean isValidBST(TreeNode root) {
        return isValidBST(root, null, null);
    }

    private static boolean isValidBST(TreeNode node, Integer min, Integer max) {
        if (node == null) return true;
        if ((min != null && node.val <= min) || (max != null && node.val >= max)) {
            return false;
        }
        return isValidBST(node.left, min, node.val) && isValidBST(node.right, node.val, max);
    }

    /**
     * 2. 二叉树的最近公共祖先
     */
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) return root;
        return left != null ? left : right;
    }

    /**
     * 3. 二叉树的最大路径和
     */
    private static int maxPathSum = Integer.MIN_VALUE;

    public static int maxPathSum(TreeNode root) {
        maxPathSum = Integer.MIN_VALUE;
        maxPathSumHelper(root);
        return maxPathSum;
    }

    private static int maxPathSumHelper(TreeNode node) {
        if (node == null) return 0;

        int left = Math.max(0, maxPathSumHelper(node.left));
        int right = Math.max(0, maxPathSumHelper(node.right));

        maxPathSum = Math.max(maxPathSum, node.val + left + right);

        return node.val + Math.max(left, right);
    }

    /**
     * 4. 二叉树展开为链表
     */
    public static void flatten(TreeNode root) {
        if (root == null) return;

        flatten(root.left);
        flatten(root.right);

        TreeNode left = root.left;
        TreeNode right = root.right;

        root.left = null;
        root.right = left;

        TreeNode curr = root;
        while (curr.right != null) {
            curr = curr.right;
        }
        curr.right = right;
    }

    /**
     * 5. 从前序和中序遍历构造二叉树
     */
    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        return buildTreeHelper(preorder, 0, preorder.length - 1,
                               inorder, 0, inorder.length - 1);
    }

    private static TreeNode buildTreeHelper(int[] preorder, int preStart, int preEnd,
                                            int[] inorder, int inStart, int inEnd) {
        if (preStart > preEnd || inStart > inEnd) return null;

        TreeNode root = new TreeNode(preorder[preStart]);

        int inRoot = 0;
        for (int i = inStart; i <= inEnd; i++) {
            if (inorder[i] == root.val) {
                inRoot = i;
                break;
            }
        }

        int leftSize = inRoot - inStart;

        root.left = buildTreeHelper(preorder, preStart + 1, preStart + leftSize,
                                    inorder, inStart, inRoot - 1);
        root.right = buildTreeHelper(preorder, preStart + leftSize + 1, preEnd,
                                     inorder, inRoot + 1, inEnd);

        return root;
    }

    /**
     * 6. 完全二叉树的节点个数
     */
    public static int countNodes(TreeNode root) {
        if (root == null) return 0;

        int leftHeight = getHeight(root.left);
        int rightHeight = getHeight(root.right);

        if (leftHeight == rightHeight) {
            return (1 << leftHeight) + countNodes(root.right);
        } else {
            return (1 << rightHeight) + countNodes(root.left);
        }
    }

    private static int getHeight(TreeNode node) {
        int height = 0;
        while (node != null) {
            height++;
            node = node.left;
        }
        return height;
    }

    /**
     * 7. 二叉树的右视图
     */
    public static java.util.List<Integer> rightSideView(TreeNode root) {
        java.util.List<Integer> result = new java.util.ArrayList<>();
        rightSideViewHelper(root, 0, result);
        return result;
    }

    private static void rightSideViewHelper(TreeNode node, int depth, java.util.List<Integer> result) {
        if (node == null) return;

        if (result.size() == depth) {
            result.add(node.val);
        }

        rightSideViewHelper(node.right, depth + 1, result);
        rightSideViewHelper(node.left, depth + 1, result);
    }

    /**
     * 8. 翻转二叉树
     */
    public static TreeNode invertTree(TreeNode root) {
        if (root == null) return null;

        TreeNode left = invertTree(root.left);
        TreeNode right = invertTree(root.right);

        root.left = right;
        root.right = left;

        return root;
    }

    /**
     * 9. 对称二叉树
     */
    public static boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        return isMirror(root.left, root.right);
    }

    private static boolean isMirror(TreeNode left, TreeNode right) {
        if (left == null && right == null) return true;
        if (left == null || right == null) return false;

        return left.val == right.val
            && isMirror(left.left, right.right)
            && isMirror(left.right, right.left);
    }

    /**
     * 10. 路径总和
     */
    public static boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;
        if (root.left == null && root.right == null) {
            return root.val == targetSum;
        }
        return hasPathSum(root.left, targetSum - root.val)
            || hasPathSum(root.right, targetSum - root.val);
    }

    // 打印树（中序遍历）
    public static void printTree(TreeNode root) {
        if (root == null) return;
        printTree(root.left);
        System.out.print(root.val + " ");
        printTree(root.right);
    }

    public static void main(String[] args) {
        // 构建测试树
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(8);

        System.out.println("=== 验证BST ===");
        System.out.println("是否为BST: " + isValidBST(root));

        System.out.println("\n=== 最大路径和 ===");
        System.out.println("最大路径和: " + maxPathSum(root));

        System.out.println("\n=== 右视图 ===");
        System.out.println("右视图: " + rightSideView(root));

        System.out.println("\n=== 节点数 ===");
        System.out.println("节点数: " + countNodes(root));

        System.out.println("\n=== 对称树判断 ===");
        System.out.println("是否对称: " + isSymmetric(root));

        System.out.println("\n=== 路径总和 ===");
        System.out.println("存在路径和=9: " + hasPathSum(root, 9));

        // 翻转树
        System.out.println("\n=== 翻转二叉树 ===");
        System.out.print("翻转前中序: ");
        printTree(root);
        invertTree(root);
        System.out.print("\n翻转后中序: ");
        printTree(root);
        System.out.println();
    }
}