class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {

        ArrayList<Integer> res = new ArrayList<>();
        Stack<Integer> st = new Stack<>();

        for(int i = arr.length - 1; i >= 0; i--){

            int curr = arr[i];

            while(!st.isEmpty() && st.peek() <= curr){
                st.pop();
            }

            if(!st.isEmpty()){
                res.add(st.peek());
            }else{
                res.add(-1);
            }

            st.push(curr);
        }

        Collections.reverse(res);

        return res;
    }
}