class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n = nums.length;
        int res = 0;
        int prod = 1;
        int left = 0;

        if(k <= 1) {
            return 0;
        }

        for(int right=0; right < n; right++) {
            prod *= nums[right]; 

            while(prod >= k) {
                prod = prod / nums[left];
                left++;
            }
            res += right - left + 1;
        }
        return res;
    }
}