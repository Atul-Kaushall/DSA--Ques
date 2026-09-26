class Solution {
    public boolean canTransform(int[] source, int[] target) {
        long ssum=0,tsum=0;
        for(int x:source){
            ssum+=x;
        }
        for(int x: target){
            tsum+=x;
        }
        return ssum==tsum;
        
    }
}
