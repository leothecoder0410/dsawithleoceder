class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] prefix = new int[n + 1];
        int[] suffix = new int[n + 1];

        prefix[0] = 0;

        int j = 0;

        // Prefix matching
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j < m) {
                j++;
                prefix[i + 1] = j;
            } else {
                prefix[i + 1] = m + 1;
            }
        }

        suffix[n] = m;
        j = m - 1;

        // Suffix matching
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j >= 0) {
                suffix[i] = j;
                j--;
            } else {
                suffix[i] = -1;
            }
        }

        // Check replacement position
        for (int i = 0; i < n; i++) {
            if (prefix[i] < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}