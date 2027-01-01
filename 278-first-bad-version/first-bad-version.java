/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
    int slow=0;
    int high=n;
    while(high>slow){
        int mid=slow+(high-slow)/2;
        if(isBadVersion(mid)){
            high=mid;
        }else{
            slow=mid+1;
        }
    }
    return slow;
    }
}