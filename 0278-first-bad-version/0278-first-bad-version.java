/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

    

////// binar search algo lgega 
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
      
   int lo=1;
   int hi=n;
   int ans=0;
       while(lo<=hi){
       int mid=lo+ (hi-lo)/2; //////  ye formula dyan rkho bhot imp hai number 
                            ////// overflow se bachaega ...
        if( isBadVersion(mid)){
            ans=mid;
            hi=mid-1;
        }
        else{
      lo= mid+1;
        }
       }      
   return ans ;
    }
}