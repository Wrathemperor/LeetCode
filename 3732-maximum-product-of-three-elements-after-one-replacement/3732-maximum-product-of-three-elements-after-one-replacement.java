class Solution {
    public long maxProduct(int[] nums) {
        long f=0,s=0;
        for(long n:nums){
            long abs=Math.abs(n);
            if(abs>f){
                s=f;
                f=abs;
            }else if(abs>s){
                s=abs;
            }
        }
        return f*s*100000;
    }
}