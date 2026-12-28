class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Record illumination ranges using a difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Precompute prefix sums to know which positions are already lit
        int[] lit = new int[n];
        int runningSum = 0;
        for (int i = 0; i < n; i++) {
            runningSum += diff[i];
            lit[i] = runningSum;
        }

        // Step 3: Greedily cover each unlit position
        int addedBulbs = 0;
        int i = 0;
        while (i < n) {
            if (lit[i] > 0) {
                i++;
            } else {
                // Place a bulb at i + 1 (covers i, i + 1, i + 2)
                addedBulbs++;
                i += 3;
            }
        }

        return addedBulbs;
    }
}