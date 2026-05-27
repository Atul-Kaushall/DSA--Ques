class Solution {
    public int maxProduct(int n) {
        int fmax=n%10,smax=((n/10)%10);
        if(smax>fmax){
            int temp=smax;
                smax=fmax;
                fmax=temp;
        }
           n=n/100;
        while(n>0){
         if(n%10>fmax){
            smax=fmax;
            fmax=n%10;
         }
         else if(n%10<fmax && n%10>smax){
            smax=n%10;
         }
         else if(n%10==fmax) smax=fmax;
          n=n/10;
        }
        return fmax*smax;
    }
}

// class Solution {
//     public int maxProduct(int n) {
//         int max1 = -1; 
//         int max2 = -1; 

//         while (n > 0) {
//             int digit = n % 10; 
//             n = n / 10; 
//             if (digit > max1) {
//                 max2 = max1;
//                 max1 = digit;
//             } else if (digit > max2) {
//                 max2 = digit;
//             }
//         }

//         return max1 * max2; 
//     }
// }
