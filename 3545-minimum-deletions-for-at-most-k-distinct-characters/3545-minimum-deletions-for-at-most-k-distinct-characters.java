import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for (char c : s.toCharArray()) {
            if (freq[c - 'a'] == 0) {
                distinct++;
            }
            freq[c - 'a']++;
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);

        int deletions = 0;
        int start = 26 - distinct;
        int toRemove = distinct - k;

        for (int i = start; i < start + toRemove; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}