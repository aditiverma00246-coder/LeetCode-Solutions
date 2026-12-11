import java.util.HashSet;

class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int right = 0;
        int maxLength =0;

        while (right < s.length()) {

            char ch = s.charAt(right);

            // If character is not present, add it
            if (!set.contains(ch)) {
                set.add(ch);
                maxLength = Math.max(maxLength, right - left + 1);
                right++;
            } 
            // If duplicate is found, remove characters from the left
            else {
                set.remove(s.charAt(left));
                left++;
            }
        }

        return maxLength;
    }
}