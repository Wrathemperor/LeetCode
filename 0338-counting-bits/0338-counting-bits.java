class Solution {
    public int[] countBits(int n) {
        int [] ans=new int[n+1];
        for(int i=1;i<=n;i++){

            
           ans[i]=ans[i&(i-1)]+1;
        }       
        return ans;
    }

    private int ones(int n){
        if(n==0) return n;
        int c=0;
        while(n>0){
            int q=n%2;
            if(q==1)c++;
            n=n/2;
        }
        return c;
    }
}