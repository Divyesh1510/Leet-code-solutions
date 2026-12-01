class Solution {
    public boolean canJump(int[] nums) {
        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {
            // If current index is beyond the farthest reachable point, we cannot proceed
            if (i > maxReach) {
                return false;
            }

            maxReach = Math.max(maxReach, i + nums[i]);

            // Early exit once the last index is reachable
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }

        return true;
    }
}