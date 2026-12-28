
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Existing bulb coverage
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Greedy traversal
        int ans = 0;
        int active = 0;

        for (int i = 0; i < n; i++) {

            active += diff[i];

            // Position is not illuminated
            if (active == 0) {

                ans++;

                // Install bulb as far right as possible
                int pos = Math.min(i + 1, n - 1);

                int right = Math.min(n - 1, pos + 1);

                active++;

                diff[right + 1]--;
            }
        }

        return ans;
    }
}
