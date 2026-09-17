class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int totalTime=0;
        int currentFloor=0;
        for(int requestFloor : requests){
            totalTime+=Math.abs(currentFloor - requestFloor);
            currentFloor = requestFloor;
        }
        return totalTime;
    }
}
