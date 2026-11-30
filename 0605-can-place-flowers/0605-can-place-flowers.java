class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        // int i=0;
        int n2=flowerbed.length;
        if(n2==0) return true;
        for(int i=0;i<n2;i++){
            if(n==0) return true;
            if(flowerbed[i]==0 && (i==0 || flowerbed[i-1]==0)&&(i==n2-1 ||flowerbed[i+1]==0)){
                flowerbed[i]=1;
                n--;
                // i++;

            }

        }
        return n==0;
    }
}