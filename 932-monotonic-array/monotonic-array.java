class Solution {
    public boolean isMonotonic(int[] nums) {
        int n = nums.length;
        int inc =1;
        int dec =1;
        for(int i =0;i<n-1;i++){
            if(nums[i]<=nums[i+1]){
                inc++;
            }
             if(nums[i]>=nums[i+1]){
                dec++;
            }
        }
        if(inc==n || dec==n){
            return true;
        }
        return false;
    }
}