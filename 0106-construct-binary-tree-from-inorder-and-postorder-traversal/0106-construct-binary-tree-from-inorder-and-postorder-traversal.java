class Solution {
    int index;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        index = postorder.length - 1;
        return build(inorder, postorder, 0, inorder.length - 1);
    }
    public TreeNode build(int[] inorder, int[] postorder, int start, int end) {
        if (start > end) {
            return null;
        }
        int value = postorder[index--];
        TreeNode root = new TreeNode(value);

        int rootIndex = start;
        for (int i = start; i <= end; i++) {
            if (inorder[i] == value) {
                rootIndex = i;
                break;
            }
        }

        root.right = build(inorder, postorder, rootIndex + 1, end);
        root.left = build(inorder, postorder, start, rootIndex - 1);
        return root;
    }
}