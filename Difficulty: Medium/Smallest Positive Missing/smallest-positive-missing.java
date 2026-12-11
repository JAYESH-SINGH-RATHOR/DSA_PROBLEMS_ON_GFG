class Solution {
    public int missingNumber(int[] arr) {
        // code here
        int n = arr.length;
        Set<Integer> set = new HashSet<>();
        for(int e : arr){
            set.add(e);
        }
        for(int i = 1; i <= n; i++){
            if(!set.contains(i)){
                return i;
            }
        }
        return n + 1;
    }
}
