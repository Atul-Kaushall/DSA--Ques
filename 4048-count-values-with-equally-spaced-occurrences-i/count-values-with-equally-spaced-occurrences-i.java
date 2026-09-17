class Solution {
    public int countSpecialIntegers(int[] nums) {
        int ans=0;
        for(int x=1;x<=100;x++){
            int count=0;
            int a=-1,b=-1,c=-1;

            for(int i=0;i<nums.length;i++){
                if(nums[i]==x){
                    count++;
                    if(count==1) a=i;
                    else if(count ==2) b=i;
                    else if(count==3) c=i;
                }
            }
            if(count==3 && b-a==c-b){
                ans++;
            }
        }
        return ans;
    }
}
