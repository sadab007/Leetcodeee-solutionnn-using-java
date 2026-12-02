class Solution {
    public int maximumLengthSubstring(String s) {
        int[] arr = new int[26];
        int left = 0;
        int max = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            arr[ch - 'a']++;
            while (arr[ch - 'a'] > 2) {
                char temp = s.charAt(left);
                arr[temp - 'a']--;
                left++;
            }

            int length = right - left + 1;
            if (length > max) {
                max = length;
            }
        }
        return max;
    }
}