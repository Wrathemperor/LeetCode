class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        if(n==0|| prices==null||n==1) return 0;

        int maxprof=0,minPrice=Integer.MAX_VALUE;
        for(int p:prices){
            minPrice=Math.min(minPrice,p);
            int prof=p-minPrice;

            maxprof=Math.max(prof,maxprof);
        }
        return maxprof;
    }
}