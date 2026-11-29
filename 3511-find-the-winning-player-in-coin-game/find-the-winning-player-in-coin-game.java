class Solution {
    public String winningPlayer(int x, int y) {
        int count =-1;
        while(x>=0 && y>=0){
            x = x-1;
            y =y-4;
            count++;
        }
        if(count %2==0){
            return "Bob";
        }
        else{
            return "Alice";
        }
    }
}