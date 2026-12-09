class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canMap = new boolean[128][128];
        
        // Any character can match itself without replacement
        for (int i = 0; i < 128; i++) {
            canMap[i][i] = true;
        }
        
        // Record all valid single-step replacements
        for (char[] map : mappings) {
            canMap[map[0]][map[1]] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        // Check every valid starting position in s
        for (int i = 0; i <= n - m; i++) {
            boolean isMatch = true;
            for (int j = 0; j < m; j++) {
                if (!canMap[sub.charAt(j)][s.charAt(i + j)]) {
                    isMatch = false;
                    break;
                }
            }
            if (isMatch) {
                return true;
            }
        }
        
        return false;
    }
}