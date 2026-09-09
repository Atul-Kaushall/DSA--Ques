class Solution {
    private void solve(int[] nums, List<Integer> output, int i, List<List<Integer>> ans) {
        if (i >= nums.length) {
            ans.add(new ArrayList<>(output));
            return;
        }
        solve(nums, output, i + 1, ans);
        output.add(nums[i]);
        solve(nums, output, i + 1, ans);
        output.remove(output.size() - 1);
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        solve(nums, output, 0, ans);
        return ans;
    }
}
