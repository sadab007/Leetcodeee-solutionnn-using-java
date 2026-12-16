class Solution {
    public int smallestIndex(int[] nums) {
        int n = nums.length;
        for(int i =0;i<n;i++){
            int d = nums[i];
            int sum =0;
            while(d>0){
                int x = d%10;
                sum = sum+x;
                d = d/10;
            }
            if(sum ==i){
                return i;
            }
        }
        return -1;
    }
}