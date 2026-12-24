class Solution {
    public ArrayList<Integer> minAnd2ndMin(int[] arr) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();
        int fmin = Integer.MAX_VALUE;
        int smin = Integer.MAX_VALUE;
        for(int e : arr){
           if(e < fmin){
               smin = fmin;
               fmin = e;
           }
           else if(e > fmin && e < smin){
               smin = e;
           }
        }
        if(smin == Integer.MAX_VALUE){
            res.add(-1);
            return res;
        }else{
            res.add(fmin);
        res.add(smin);
        }
        return res;
    }
}
