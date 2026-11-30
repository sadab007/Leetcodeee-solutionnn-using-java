class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> ans = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;
        for(int x : nums){
            list.add(x);
        }
        for(int i=nums[0];i<=nums[n-1];i++){
            if(!list.contains(i)){
                ans.add(i);
            }
        }
        return ans;
    }
}