class Solution {
    public int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
        
//         int ans=0;
//         int count=0;
//         int count2=0;
//         for(int i=0;i<k;i++){
//             if(numOnes>k){
//                  ans= k;
//                  return ans;
//             }               
//             }
//         count = numOnes;
//             int val=  k-numOnes;
//             if(k>numOnes){
//             while(val<numZeros){
//                 count++;
//                 val++;
//                 ans=count-1;
//             }
//             }

//          if(k> numOnes+numZeros){
//             count2=k-numOnes+numZeros;
//             int val2= k-numOnes+numZeros;
//             while(val2<k){
//                 count2++;
//                 ans=count2;
//             }
//         }

        


//   return ans;

        int ans = numOnes;
        // int an=0;
        
        // if(k > ){
        //     int m = (k - numOnes+numZeros);
        //      ans = ans -m;
           
        // } 
        if(k <= numOnes){
            return k;
        }else if(k>numOnes && k<=numOnes+numZeros){
            return ans;
        }else if(k>numOnes+numZeros){
            int diff = k-(numOnes+numZeros);
            ans -= diff;
            return ans;
        }
        return -1;
    }
}