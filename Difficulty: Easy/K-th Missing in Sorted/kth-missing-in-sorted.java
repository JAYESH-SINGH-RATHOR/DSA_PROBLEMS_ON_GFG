class Solution {
    int KthMissingElement(int arr[], int k) {
        // Code here
        int n = arr.length;
       for(int i = 1; i < arr.length; i++){
           if(arr[i - 1] == arr[i] ){
               continue;
           }
           int count = arr[i] - arr[i - 1] - 1;
           if( k <= count){
               return arr[i - 1] + k;
           }
           k -= count;
       }
       return -1;
    }
}
