class Solution {
    public boolean threeFibonacciSum(int n) {
        long a=1,b=1;
        while(2*a<=n){
            if(2*a==n) return true;
            long next=a+b;
            a=b;
            b=next;
        }
        return false;
        
        
    }
}
