class Solution {
    public int[] rearrangeArray(int[] nums) {
        TreeMap<Integer,Integer> counts=new TreeMap<>();
        for(int num:nums){
            counts.put(num,counts.getOrDefault(num,0)+1);
        }
        List<Integer> ansList=new ArrayList<>();
        while(!counts.isEmpty()){
            List<Integer> currentPass=new ArrayList<>(counts.keySet());
            ansList.addAll(currentPass);

            for(int key:currentPass){
                int newCountt=counts.get(key)-1;

                if(newCountt==0){
                    counts.remove(key);
                }else{
                    counts.put(key,newCountt);
                }
            }
        }
        int[] ans=new int[ansList.size()];
        for(int i=0;i<ansList.size();i++){
            ans[i]=ansList.get(i);
            
        }

        return ans;
        
    }
}
