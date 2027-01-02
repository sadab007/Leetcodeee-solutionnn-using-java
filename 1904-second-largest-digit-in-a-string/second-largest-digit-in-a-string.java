class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int feq [] = new int [10];
        for(int i =0;i<n;i++){
            char ch = s.charAt(i);

            if(ch>='0' && ch<='9'){
                int d = (ch - '0');
                feq[d]++;
            }
        }
        int count =0;
        for(int i =9;i>=0;i--){
            if(feq[i]>0){
                count++;
            }
            if(count == 2){
                return i;
            }
        }
        return -1;
    }
}