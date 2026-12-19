class Solution {
    public int firstElementKTime(int[] arr, int k) {
        // write code
    
        Map<Integer,Integer> obj=new LinkedHashMap<>();
        for(int n:arr){
            obj.put(n,obj.getOrDefault(n,0)+1);
        
            if(obj.get(n)==k)
            return n;
        }
        return -1;
    }
}