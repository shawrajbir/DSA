import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // Earliest index in t where prefix s[0..i] can end
        int[] pref = new int[n];
        Arrays.fill(pref, -1);
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == m) {
                break;
            }
            pref[i] = j;
            j++;
        }

        // Already a subsequence with 0 replacements
        if (pref[n - 1] != -1) {
            return true;
        }

        // Latest index in t where suffix s[i..n-1] can start
        int[] suff = new int[n];
        Arrays.fill(suff, -1);
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                break;
            }
            suff[i] = j;
            j--;
        }

        // Check if replacing s[i] leaves at least 1 character slot in t between prefix and suffix
        for (int i = 0; i < n; i++) {
            if (i > 0 && pref[i - 1] == -1) {
                continue;
            }
            if (i < n - 1 && suff[i + 1] == -1) {
                continue;
            }

            int leftLimit = (i == 0) ? 0 : pref[i - 1] + 1;
            int rightLimit = (i == n - 1) ? m - 1 : suff[i + 1] - 1;

            if (leftLimit <= rightLimit) {
                return true;
            }
        }

        return false;
    }
}