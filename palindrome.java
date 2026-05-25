class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        int org=x;
        int n=0;
        while(x!=0){
            int rem=x%10;
             n=n*10+rem;
            x/=10;
        }
    return org==n;
        
    }
}