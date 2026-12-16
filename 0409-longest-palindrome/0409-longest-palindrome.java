import java.util.Arrays;

class Solution {
    public int longestPalindrome(String s) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        
        int length = 0;
        int i = 0;
        
        while (i < chars.length - 1) {
            if (chars[i] == chars[i + 1]) {
                length += 2;
                i += 2;
            } else {
                i++;
            }
        }
        
        if (length < s.length()) {
            length += 1;
        }
        
        return length;
    }
}
