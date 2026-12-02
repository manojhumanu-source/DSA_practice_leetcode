class Solution {
    public int mySqrt(int x) {
        if(x<2) return x;
        int li=1,hi=x/2,ans=0;
        while(li<=hi){
            int mid=li+(hi-li)/2;
            if(mid !=0 && mid<=x/mid){
                ans=mid;
                li=mid+1;
            }else{
                hi=mid-1;
            }
        }
        return ans;
        
    }
}