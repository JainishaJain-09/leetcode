class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int n=nums.length;
        int sum=nums[0];
        int maxi=nums[0];
        int sum2=nums[0];
        int mini=nums[0];
        for(int i=1;i<n;i++){
            sum=Math.max(nums[i],sum+nums[i]);
            maxi=Math.max(maxi,sum);
            sum2=Math.min(nums[i],sum2+nums[i]);
            mini=Math.min(mini,sum2);
        }
        return Math.max(maxi,Math.abs(mini));

    }
}