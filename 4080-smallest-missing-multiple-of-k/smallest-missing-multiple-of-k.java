class Solution {
    public int missingMultiple(int[] nums, int k) {
        ArrayList<Integer>list = new ArrayList<>();
        for(int x : nums){
            list.add(x);
        }
        int ans =0;
        for(int i =k;;i+=k){
            if(!list.contains(i)){
                ans=i;
                break;
            }
        }
        return ans;
    }
}