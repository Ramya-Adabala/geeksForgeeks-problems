class Solution {
    public static String concatenatedString(String s1, String s2) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s1.toCharArray()){
            if(!s2.contains(ch+"")){
                sb.append(ch);
            }}
        for(char ch:s2.toCharArray()){
            if(!s1.contains(ch+"")){
                sb.append(ch+"");
            }}
        return sb.length()>0? sb.toString():"-1";
    }}
