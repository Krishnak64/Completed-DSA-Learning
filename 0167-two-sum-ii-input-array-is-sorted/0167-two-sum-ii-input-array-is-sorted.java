class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int start = 0;
        int end = numbers.length - 1;
        int res[] = new int[2];

        while(start < end) {
            int sum = numbers[start] + numbers[end];

            if(sum > target) {
                end--;
            }

            if(sum < target) {
                start++;
            }

            if(sum == target) {
                int n1 = start + 1;
                int n2 = end + 1;
                res[0] = n1;
                res[1] = n2;
                return res;
            }
        }

        return res;
    }
}