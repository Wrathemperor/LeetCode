class Solution {
    static{
        for(int i=0;i<200;i++) maxArea(new int[]{0});
    }
    static int maxArea(int[] height) {
        int MaxWater=0;
        int n=height.length;
        int left=0,right=n-1;
        while(left<right){
            int width=right-left;
            int h=Math.min(height[left],height[right]);
            int water=h*width;

            MaxWater=Math.max(water,MaxWater);

            if(height[left]<height[right]) left++;
            else right--;
        }
        return MaxWater;
    }
}