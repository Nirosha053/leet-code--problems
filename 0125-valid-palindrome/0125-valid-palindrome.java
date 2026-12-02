class Solution {
    public boolean isPalindrome(String s) {
        char[] raw = s.toCharArray();
        char[] clean = new char[raw.length];
        int n = 0;

        // 1. Keep only alphanumeric characters and convert uppercase to lowercase manually
        for (int i = 0; i < raw.length; i++) {
            char ch = raw[i];
            if (ch >= 'A' && ch <= 'Z') {
                clean[n] = (char) (ch + ('a' - 'A'));
                n++;
            } else if ((ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
                clean[n] = ch;
                n++;
            }
        }

        // 2. Build the reversed array manually
        char[] reversed = new char[n];
        int j = 0;
        for (int i = n - 1; i >= 0; i--) {
            reversed[j] = clean[i];
            j++;
        }

        // 3. Compare element by element instead of Arrays.equals
        for (int i = 0; i < n; i++) {
            if (clean[i] != reversed[i]) {
                return false;
            }
        }

        return true;
    }
}