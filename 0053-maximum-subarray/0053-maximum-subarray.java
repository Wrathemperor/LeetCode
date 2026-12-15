class Solution {
    public int maxSubArray(int[] nums) {
        int max=nums[0],k=nums[0];
        for(int n=1;n<nums.length;n++){
            k=Math.max(nums[n],nums[n]+k);
            max=Math.max(max,k);
        }
        return max;
    }
}