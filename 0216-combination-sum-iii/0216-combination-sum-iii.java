class Solution {
    public void findAllCombination(int idx, int arr[], int target, List<List<Integer>> res, List<Integer> ds, int k, int count) {
        if(idx == arr.length) {
            if(target == 0 && count == k) {
                res.add(new ArrayList<>(ds));
            }
            return;
        }

        // include element condition
        if(arr[idx] <= target && count < k){
            ds.add(arr[idx]);
            
            findAllCombination(idx+1, arr, target - arr[idx], res, ds, k, count+1);
            ds.remove(ds.size() - 1);
        }

        // not include element condition
        findAllCombination(idx+1, arr, target, res, ds, k, count);
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();
        int arr[] = {1,2,3,4,5,6,7,8,9};
        findAllCombination(0, arr, n, res, new ArrayList<>(), k, 0);
        return res;
    }
}