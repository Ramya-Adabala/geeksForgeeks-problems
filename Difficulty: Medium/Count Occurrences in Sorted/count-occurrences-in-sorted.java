class Solution {
    int countFreq(int[] a, int target) {
        // code here
        int count=0;
       for(int i=0;i<a.length;i++){
           if(a[i]==target){
               count++;
           }
       }
       return count;
    }
}
