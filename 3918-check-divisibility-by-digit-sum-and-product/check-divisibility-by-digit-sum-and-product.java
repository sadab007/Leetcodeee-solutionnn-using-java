class Solution {
    public boolean checkDivisibility(int n) {
        int x = n ;
        int sum =0;
        int p =1;
        while(x>0){
            int d = x%10;
            sum +=d;
            p*=d;
            x/=10;
        }
        if(n%(sum+p)==0){
            return true;
        }
        return false;
    }
}