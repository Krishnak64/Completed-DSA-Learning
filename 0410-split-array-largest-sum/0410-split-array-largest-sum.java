class Solution {
    public int isPossible(int[] nums, int mid) {
        int count = 1, tempsum =0, n = nums.length;
        for(int i=0; i<n; i++) {
            if(tempsum + nums[i] <= mid) {
                tempsum += nums[i];
            }    
            else {
                count++;
                tempsum = nums[i];
            }    
        }
        return count;
    }
    public int splitArray(int[] nums, int k) {
        int l = 0,r=0, n = nums.length;

        for(int i=0; i<n; i++) {
            l = Math.max(l, nums[i]);
            r += nums[i];
        }

        int mid = 0, ans = 0;

        while(l <= r) {
            mid = (l + r) / 2;
            int count = isPossible(nums, mid); // return no of subarray possible if max sum is  mid
            if(count <= k){ 
                r = mid - 1;
                ans = mid;
            }    
            else {
                l = mid + 1;
            }
        }
        return ans;
    }
}