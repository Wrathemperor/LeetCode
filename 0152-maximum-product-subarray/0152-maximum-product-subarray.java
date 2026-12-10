class Solution {
    public int maxProduct(int[] nums) {
        int m1=nums[0],m2=nums[0],a=nums[0];
        for(int i=1;i<nums.length;i++){
       int curr=nums[i];
       if(curr<0){
        int t=m1;
        m1=m2;
        m2=t;
       }

       m1=Math.max(curr,m1*curr);
       m2=Math.min(curr,curr*m2);

       a=Math.max(a,m1);
        }
        return a;
}}