class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        if (n == 0) return 0;
        int res = 0;
        int curr = nums[0];
        int i = 0;
        int streak = 0;
        while (i < n) {
            if (curr != nums[i]) {
                curr = nums[i];
                streak = 0;
            }

            while (i < n && curr == nums[i]) i++;

            curr++;
            streak++;
            res = Math.max(res, streak);
        }

        return res;
    }
}
