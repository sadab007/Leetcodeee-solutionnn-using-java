class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(t>0){
            boolean ans = false;
            if(x==100){
                return x;
            }

            if(x<70 && t>=fastRate ){
                x++;
                t -=fastRate;
                ans = true;
            }
            if(x>=70 && t>=slowRate){
                x++;
                t -=slowRate;
                ans = true;
            }
            if(ans == false){
                return x;
            }
        }
        return x;
    }
}