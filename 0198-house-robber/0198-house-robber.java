class Solution {
    public int rob(int[] nums) {
        if(nums==null || nums.length==0) return 0;
        if(nums.length==1) return nums[0];
        int n=nums.length;
        int [] dp=new int[n];
        Arrays.fill(dp,-1);
        return helper(nums,0,n,dp);
    }

    private int helper(int arr[],int i,int n,int[]dp){
        if(i>=n)return 0;
        if(dp[i]!=-1){
            return dp[i];
        }

        int rob=arr[i]+helper(arr,i+2,n,dp);
        int norob=helper(arr,i+1,n,dp);

        return dp[i]=Math.max(rob,norob);
    }
}