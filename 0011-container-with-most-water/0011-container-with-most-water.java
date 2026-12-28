class Solution {
    public int maxArea(int[] height) {
        // Two pointer approach
        int l=0;
        int n=height.length;
        int r=n-1;
        int ans = 0;

        while(l<r) {
            int heigh = Math.min(height[l], height[r]);
            int width = r-l;
            int maxWater = heigh*width;
            ans = Math.max(ans,maxWater);
            
            if(height[l] < height[r]){
                l++;
            } else {
                r--;
            }
        }
        return ans;
    }
}