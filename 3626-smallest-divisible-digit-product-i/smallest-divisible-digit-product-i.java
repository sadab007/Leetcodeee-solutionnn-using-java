class Solution {
    public int smallestNumber(int n, int t) {
        int ans =0;
        int p =1;
        while(n>0){
        int num = n;
             p =1;
            while(num>0){
                int d = num %10;
                 p *= d;
                 num /=10;
            }
            if(p%t==0){
                return n;
            }
            n++;
        }
        return n;
    }
}