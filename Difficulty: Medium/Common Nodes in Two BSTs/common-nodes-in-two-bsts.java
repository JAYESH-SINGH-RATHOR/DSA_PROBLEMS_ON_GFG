/* Structure of a Binary Search Tree node
class Node {
  public int data;
  public Node left;
  public Node right;

  public Node(int val) {
      data = val;
      left = right = null;
  }
};
*/

class Solution {
    public ArrayList<Integer> findCommon(Node r1, Node r2) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        Queue<Node> q = new LinkedList<>();
        if(r1 != null){
            q.add(r1);
            
        }
        while(!q.isEmpty()){
            Node curr = q.remove();
            set.add(curr.data);
            if(curr.left != null){
                q.add(curr.left);
            }if(curr.right != null){
                q.add(curr.right);
            }
        }
        
        if(r2 != null){
            q.add(r2);
        }
        while(!q.isEmpty()){
            Node curr = q.remove();
            if(set.contains(curr.data)){
                res.add(curr.data);
            }
            if(curr.left != null){
                q.add(curr.left);
            }if(curr.right != null){
                q.add(curr.right);
            }
        }
         Collections.sort(res);
        return res;
    }
}