import java.util.*;

class Solution {
    public int countSpecialIntegers(int[] nums) {
        Set<Integer> special=new HashSet<>();
        Set<Integer>invalid=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            int x=nums[i];
            if(invalid.contains(x)) continue;
            if(!special.contains(x)) {
                special.add(x);
            
            }else{
            if(nums[i-1]!=x){
                special.remove(x);
                invalid.add(x);
            }
            }
        }
        return special.size();
    }
}
