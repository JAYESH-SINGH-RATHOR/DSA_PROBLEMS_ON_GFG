class Solution {
    public void deleteMid(Stack<Integer> s) {
        // code here
        Stack<Integer>temp = new Stack<>();
        int mid = s.size() / 2;
        for(int i = 0; i < mid; i++){
            temp.push(s.pop());
        }
        s.pop(); // middle element
        while(!temp.isEmpty()){
            s.push(temp.pop());
        }
    }
}