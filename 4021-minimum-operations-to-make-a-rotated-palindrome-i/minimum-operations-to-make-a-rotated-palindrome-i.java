class Solution {
    public int minOperations(String s) {
        int n=s.length();
        int answer=Integer.MAX_VALUE;
        for(int rotation=0; rotation<n;rotation++){
            int cost=rotation;
            for(int i=0;i<n/2;i++){
                char left=s.charAt((rotation+i)%n);
                char right=s.charAt((rotation+n-1-i)%n);
                int diff1=(right-left+26)%26;
                int diff2=(left-right+26)%26;
                cost+=Math.min(diff1,diff2);
            }
            answer =Math.min(answer,cost);
        }
        return answer;
    }
}
