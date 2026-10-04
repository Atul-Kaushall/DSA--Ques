class Solution {
    public int minRotations(String s) {
        int answ=0;
        int curren=0;

        for(char ch:s.toCharArray()){
            int target=ch-'0';
            int diff=Math.abs(curren-target);
            answ+=Math.min(diff,10-diff);
            curren=target;
            
        }
        return answ;
        
    }
}
