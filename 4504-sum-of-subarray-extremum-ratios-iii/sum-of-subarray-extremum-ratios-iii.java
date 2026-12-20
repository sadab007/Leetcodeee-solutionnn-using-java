// class Solution {
//     public long extremumRatioSum(int[] nums) {
//         long ans =0;
//         for(int i=0;i<nums.length;i++){
//             long mn =nums[i];
//             long mx = nums[i];
//             for(int j=i;j<nums.length;j++){
//                 if(nums[j]>mx){
//                     mx =(long) nums[j];
//                 }
//                 if(nums[j]<mn){
//                     mn =(long) nums[j];
//                 }
//             long r =(long) Math.round(mn/mx);
//             ans +=r;
//             }
//         }
//         return ans;
//     }
// }
// it show tle


class Solution {
    public long extremumRatioSum(int[] nums) {
        int[] merodavine = nums;
        long ans = 0;
        long count = 1;
        for (int i = 1; i < merodavine.length; i++) {
            if (merodavine[i] == merodavine[i - 1]) {
                count++;
            } 
            else {
                ans += count * (count + 1) / 2;
                count = 1;
            }
        }
        ans += count * (count + 1) / 2;
        return ans;
    }
}