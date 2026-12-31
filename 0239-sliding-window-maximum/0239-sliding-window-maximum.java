class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;

        Deque<Integer> dp = new ArrayDeque<>();
        List<Integer> ans = new ArrayList<>();

        for(int i=0; i<k; i++) {
            while(!dp.isEmpty() && nums[dp.peekLast()] <= nums[i]) {
                dp.pollLast();
            }
            dp.offerLast(i);
        }

        for(int i=k; i<n; i++) {
            ans.add(nums[dp.peekFirst()]);
            while(!dp.isEmpty() && nums[dp.peekLast()] <= nums[i]) {
                dp.pollLast();
            }
            dp.offerLast(i);
            while(!dp.isEmpty() && dp.peekFirst() <= i-k) {
                dp.pollFirst();
            }
        }
        ans.add(nums[dp.peekFirst()]);

        int m = ans.size();
        int hp[] = new int[m];

        for(int i=0; i<m; i++) {
            hp[i] = ans.get(i);
        }

        return hp;
    }
}