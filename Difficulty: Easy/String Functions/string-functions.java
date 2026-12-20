class Solution {
    public String trim(String s1) {
        return s1.trim();
    }

    public int exists(String s1, String s2) {
        return s1.indexOf(s2);
    }

    public String titleIt(String s1) {
        StringBuilder sb = new StringBuilder(s1.length());
        boolean newWord = true;
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (Character.isWhitespace(c)) {
                sb.append(c);
                newWord = true;
            } else if (newWord) {
                sb.append(Character.toUpperCase(c));
                newWord = false;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public String casesSwap(String s1) {
        StringBuilder sb = new StringBuilder(s1.length());
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (Character.isUpperCase(c)) {
                sb.append(Character.toLowerCase(c));
            } else if (Character.isLowerCase(c)) {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}