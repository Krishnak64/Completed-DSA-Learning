class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int minLength = Integer.MAX_VALUE;
        int sum = 0;
        int left = 0;
        for(int right=0; right < n; right++) {
            sum += nums[right];

            while(sum >= target) {
                sum = sum - nums[left];
                minLength = Math.min(minLength, right - left + 1);;
                left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}