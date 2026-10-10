class Solution {
    public int[] maxProductPair(int[] nums, int target) {
        Map<Integer,Integer>indx=new HashMap<>();
        for(int i=0;i<nums.length;i++) indx.put(nums[i],i);

        long best=Long.MIN_VALUE;
        int[] res={-1,-1};
        for(int j=0;j<nums.length;j++){ 
            long need=(long) target-nums[j];
            if(need<=nums[j] || need> Integer.MAX_VALUE) continue;
            Integer i=indx.get((int) need);
            if(i!=null && need*nums[j]>best){
        best=need*nums[j];
        res=new int[]{i,j};
        
    }
}
return res;
}
}
