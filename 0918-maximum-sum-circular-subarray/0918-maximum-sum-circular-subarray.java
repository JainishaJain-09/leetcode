
class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n=nums.length;
        int sum=nums[0];
        int sum2=nums[0];
        int total=nums[0];
        int maxi=nums[0];
        int mini=nums[0];
        for(int i=1;i<n;i++){
            total+=nums[i];
            sum=Math.max(nums[i],sum+nums[i]);
            maxi=Math.max(maxi,sum);

            sum2=Math.min(nums[i],sum2+nums[i]);
            mini=Math.min(mini,sum2);

        }
        if(maxi<0) return maxi;
        return Math.max(maxi,total-mini);
    }
}
