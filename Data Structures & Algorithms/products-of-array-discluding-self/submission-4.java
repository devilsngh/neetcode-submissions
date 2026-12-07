class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prodNonZero = 1;
        int zeroCount = 0;
        for (int num : nums) {
            if (num != 0) prodNonZero *= num;
            else zeroCount++;
        }

        int n = nums.length;
        int[] result = new int[n];
        if (zeroCount > 1) return result;

        for (int i = 0; i < n; i++) {
            if (zeroCount > 0) result[i] = (nums[i] == 0) ? prodNonZero : 0;
            else result[i] = prodNonZero / nums[i];
        }

        return result;
    }
}  
