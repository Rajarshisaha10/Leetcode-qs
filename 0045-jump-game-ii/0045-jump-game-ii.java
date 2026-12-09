
class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int idx = 0;
        int count = 0;
        int farthest = 0;
        int currentEnd = 0;

        while (currentEnd < n - 1) {
            farthest = currentEnd;

            for (int i = idx; i <= currentEnd; i++) {
                farthest = Math.max(farthest, i + nums[i]);
            }

            idx = currentEnd + 1;
            currentEnd = farthest;
            count++;
        }

        return count;
    }
}
