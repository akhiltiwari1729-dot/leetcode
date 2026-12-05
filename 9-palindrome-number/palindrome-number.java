class Solution {
    public boolean isPalindrome(int n) {
        if(n<0)  
         return false;
        int org=n;
        int rev=0;
        while(n!=0){
            int rem=n%10;
            rev=(rev*10)+rem;
            n=n/10;
        }
        if(org==rev)
        return true;
        return false;
    }
}