class Solution {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        
        if (start > destination) {
            int temp = start;
            start = destination;
            destination = temp;
        }
        
        int totalSum = 0;
        int directSum = 0;
        
        for (int i = 0; i < distance.length; i++) {
            totalSum += distance[i];
            
            if (i >= start && i < destination) {
                directSum += distance[i];
            }
        }
        
        return Math.min(directSum, totalSum - directSum);
    }
}
