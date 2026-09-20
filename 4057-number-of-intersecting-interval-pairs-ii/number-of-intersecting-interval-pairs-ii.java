class Solution {
    public long countIntersectingIntervals(int[][] intervals) {
        int n=intervals.length;
        int[] ends=new int[n];
        for(int i=0;i<n;i++){
            ends[i]=intervals[i][1];
            
        }
        Arrays.sort(ends);

        long notintersecting=0;
        for(int i=0;i<n;i++){
            int start=intervals[i][0];
            int low=0,high=n;
            while(low<high){
                int mid=(low+high)/2;
                if(ends[mid]<start) low=mid+1;
                else high =mid;
            }
            notintersecting+=low;
        }
        long total=(long) n*(n-1)/2;
        return total - notintersecting;
        
    }
}
