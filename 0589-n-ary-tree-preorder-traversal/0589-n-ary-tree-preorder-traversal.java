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
    public List<Integer> preorder(Node root) {
        ArrayList<Integer> list = new ArrayList<>();
        if(root == null) return list;
        Stack<Node> st = new Stack<>();
        st.add(root);
        while(!st.isEmpty()){
            int n = st.size();
            
                Node temp = st.pop();
                // if(!list.contains(temp.val)) {
                    list.add(temp.val);
                // }
                for(int j=temp.children.size()-1;j>=0;j--) {
                    st.add(temp.children.get(j));
                }
            
        }
        return list;
    }
}