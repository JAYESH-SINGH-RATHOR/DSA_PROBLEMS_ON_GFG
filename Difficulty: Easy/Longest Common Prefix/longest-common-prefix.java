class Solution {
    public String longestCommonPrefix(String arr[]) {
        // code here
        String res = arr[0];
        for(int i = 0; i < arr.length; i++){
            String curr = arr[i];
            int minlen = Math.min(curr.length() , res.length());
            String val = "";
            for(int j = 0; j < minlen; j++){
                if(curr.charAt(j) == res.charAt(j)){
                    val += curr.charAt(j);
                }else{
                    break;
                }
            }
            res = val;
        }
        return res;
    }
}