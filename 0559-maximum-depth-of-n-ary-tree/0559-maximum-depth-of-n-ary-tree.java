/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public int maxDepth(Node root) {
        return d(root);
    }
    public int d(Node root){
        if(root == null) return 0;
        Queue<Node> q = new ArrayDeque<>();
        q.add(root);
        int dp = 0;
        while(!q.isEmpty()){
            int s = q.size();
            for(int j=0;j<s;j++){
                Node temp = q.poll();
                for(Node ch : temp.children){
                    q.add(ch);
                }
            }
            dp++;
        }
        return dp;
    }
}