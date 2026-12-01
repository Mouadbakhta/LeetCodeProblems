class Solution {
    public int longestPalindrome(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count character frequencies
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int result = 0;
        boolean hasOdd = false;

        // Calculate palindrome length
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

            int frequency = entry.getValue();

            if (frequency % 2 == 0) {
                result += frequency;
            } else {
                result += frequency - 1;
                hasOdd = true;
            }
        }

        if (hasOdd) {
            result++;
        }

        return result;
    }
}