package homework.h15;

// 226. Invert Binary Tree
// https://leetcode.com/problems/invert-binary-tree/
public class T1 {
  static class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
      this.val = val;
      this.left = left;
      this.right = right;
    }
  }

  public TreeNode invertTree(TreeNode root) {
    if (root == null) {
      return null;
    }
    TreeNode left = invertTree(root.left);
    TreeNode right = invertTree(root.right);
    root.left = right;
    root.right = left;
    return root;
  }

  static String preorder(TreeNode node) {
    if (node == null) {
      return "null";
    }
    return node.val + "(" + preorder(node.left) + "," + preorder(node.right) + ")";
  }

  public static void main(String[] args) {
    T1 sol = new T1();
    TreeNode root =
        new TreeNode(
            4,
            new TreeNode(2, new TreeNode(1), new TreeNode(3)),
            new TreeNode(7, new TreeNode(6), new TreeNode(9)));
    System.out.println(preorder(sol.invertTree(root)));
    // 4(7(9(null,null),6(null,null)),2(3(null,null),1(null,null)))
  }
}
