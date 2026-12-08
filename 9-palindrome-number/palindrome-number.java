class Solution {
    public boolean isPalindrome(int x) {
        int r = x;
            int rev =0;
            boolean ans = false;
        if(r>0){
        while(r>0){
            int sam = r%10;
            rev = rev*10 +sam;
            r = r/10; 
        }
        }
        else if (r==0){
            ans = true;
        }
        if(rev == x){
            ans = true;
        }
        return ans;
    }
}