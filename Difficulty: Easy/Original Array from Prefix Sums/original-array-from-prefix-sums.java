class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        ArrayList<Integer>res = new ArrayList<>();
        int n = presum.length;
        res.add(presum[0]);
        for(int i = 1; i < n; i++){
            res.add(presum[i] - presum[i - 1]);
        }
        return res;
    }
}