class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalsum=0;
        for(int n : nums)
            totalsum+=n;
        int n=nums.length;
        int minidx=n+1;
        long mindiff=Long.MAX_VALUE;
        long leftsum=0;
        for(int i=0;i<n;i++){
            leftsum+=nums[i];
            long rightsum=totalsum-leftsum;
            long avg1=leftsum/(i+1);
            long avg2=0;
            if(n-i-1 == 0) avg2=rightsum;
            else avg2=rightsum/(n-i-1);
            long diff= Math.abs(avg1-avg2);
            if(diff<mindiff){
                mindiff=diff;
                minidx=i;
            }
            // else if(diff == maxdiff){

            // }
        }
        return minidx;
    }
}