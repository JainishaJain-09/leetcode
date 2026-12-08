class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int countleft=0;
        int countright=0;
        long total=0;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }
        long left=0;
        long mini=Integer.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            left+=nums[i];
            countleft++;
            long right=total-left;
            countright=n-countleft;
            long avg=0;
            if(countright==0){
                avg=left/countleft;
            }
            else{
                avg=Math.abs((left/countleft)-(right/countright));
            }
            if(avg<mini){
                mini=avg;
                ans=i;
            }
        }
        return ans;
    }
}