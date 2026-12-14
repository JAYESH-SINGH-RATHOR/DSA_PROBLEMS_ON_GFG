/* Structure of a Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;
    public Node(int val) {
        data = val;
        left = right = null;
    }
}*/

class Solution {
    public List<Integer> reverseLevelOrder(Node root) {
        // code here
        List<Integer> res = new ArrayList<>();
        Queue<Node> q = new LinkedList<>();
        Stack<Integer> st = new Stack<>();
        q.add(root);
        while(!q.isEmpty()){
            Node curr = q.remove();
            st.push(curr.data);
            if(curr.right != null){
                q.add(curr.right);
            }
            if(curr.left != null){
                q.add(curr.left);
            }
        }
        while(!st.isEmpty()){
            res.add(st.pop());
        }
        return res;
    }
}