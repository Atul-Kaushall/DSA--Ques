class Solution {
    static void solve(List<Integer> input ,List<Integer> output ,List<List<Integer>> ans){
        if(input.size()==0){
            ans.add(new ArrayList<>(output));
            return;
        }
        for(int i=0 ; i< input.size() ; i++){
            List<Integer> ip = new ArrayList<>(input);
            List<Integer> op = new ArrayList<>(output);
            op.add(input.get(i));
            ip.remove(i);
            solve(ip,op,ans);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> input = new ArrayList<>();
        for(int num : nums){
            input.add(num);
        }
        List<Integer> output = new ArrayList<>();
        solve(input , output , ans);
        return ans ;
    }
}
