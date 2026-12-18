// User function Template for Java

class Solution {
    String removeVowels(String s) {
        // code here
      StringBuilder sb=new StringBuilder();
      for(int i=0;i<s.length();i++){
          char ch=s.charAt(i);
if(ch!='A' &&ch!='E' &&ch!='I' &&ch!='O'&&ch!='U' &&ch!='a'&&ch!='e' &&ch!='i' &&ch!='o'&&ch!='u' )
      
          sb.append(ch);
      }
      return sb.toString();
    }
}