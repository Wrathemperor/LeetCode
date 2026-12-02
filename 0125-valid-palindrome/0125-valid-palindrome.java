class Solution {
    public boolean isPalindrome(String s) {
        String st=s.replaceAll("[^a-zA-Z0-9]","");
        String stt=st.toLowerCase();
        int high=st.length()-1,low=0;
        while(low<high){
            if(stt.charAt(high)!=stt.charAt(low)) return false;
            low++;high--;
        }
        return true;
    }
}