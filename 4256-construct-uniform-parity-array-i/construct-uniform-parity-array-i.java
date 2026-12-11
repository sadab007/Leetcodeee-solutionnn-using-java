class Solution {
    public boolean uniformArray(int[] nums1) {
        int even =0;
        int odd =0;
        int n = nums1.length;
        for(int i =0;i<nums1.length;i++){
            if(nums1[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        if(even>0 && odd>0){
            return true;
        }
        if(even ==n)return true;
        if(odd ==n)return true;
        return false;
    }
}