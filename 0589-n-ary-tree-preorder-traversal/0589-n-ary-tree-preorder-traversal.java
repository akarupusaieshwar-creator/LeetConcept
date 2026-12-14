class Solution {
    static List<Integer> ans ;
    public List<Integer> preorder(Node root) {
        ans = new ArrayList<>();
        fun(root);
        return ans;
    }

    public void fun(Node root) {
        if (root == null) return;
        ans.add(root.val);
        for (Node child : root.children) {
            fun(child);
        }
    }
}