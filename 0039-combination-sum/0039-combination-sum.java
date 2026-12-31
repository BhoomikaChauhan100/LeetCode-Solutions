class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
         List<List<Integer>> ans = new ArrayList<>();

        solve(0, candidates, target,
              new ArrayList<>(), ans);

        return ans;
    }

    void solve(int index, int[] arr, int target,
               List<Integer> ds,
               List<List<Integer>> ans) {

        if (target == 0) {
            ans.add(new ArrayList<>(ds));
            return;
        }

        if (index == arr.length || target < 0)
            return;

        // Take (same index allowed)
        ds.add(arr[index]);
        solve(index, arr, target - arr[index], ds, ans);

        ds.remove(ds.size() - 1);

        // Not take
        solve(index + 1, arr, target, ds, ans);
    }
}