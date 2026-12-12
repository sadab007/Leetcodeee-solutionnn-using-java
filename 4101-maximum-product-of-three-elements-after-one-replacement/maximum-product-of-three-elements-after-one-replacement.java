class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int count =0;
        long max = Integer.MIN_VALUE;
        long smax = Integer.MIN_VALUE;
        for(int i =0;i<n;i++){
            if(nums[i]==0){
                count++;
            }
            if(Math.abs(nums[i])>max){
                smax = max;
                max = Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i])>smax){
                smax = Math.abs(nums[i]);
            }
        }
        if(count>n/2){
            return 0;
        }
        return max*smax*100000;
    }
}