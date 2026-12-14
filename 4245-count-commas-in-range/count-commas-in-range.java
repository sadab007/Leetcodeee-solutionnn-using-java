class Solution {
    public int countCommas(int n) {
        int count =0;
        int x = n;
        while(n>0){
            int d = n%10;
            count++;
            n = n/10;
        }
        int ans =0;
        if(count<3){
            return 0;
        }
        else{
            for(int i=1000;i<=x;i++){
                ans++;
            }
        }
        return ans;
    }
}