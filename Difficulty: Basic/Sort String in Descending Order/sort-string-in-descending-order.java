// User function Template for Java
class Solution {
    String reverseSort(String s) {
        // code here
       char ch[]=s.toCharArray();
       Arrays.sort(ch);
       return new StringBuilder(new String(ch)).reverse().toString();
    }
}