class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        int ans[] = new int [queries.length];
        Arrays.sort(nums);
        for(int i=0;i<queries.length;i++){
            int sum =0;
            int count =0;
            for(int j=0;j<nums.length;j++){
                if(nums[j]>queries[i]){
                    continue;
                }
                if(sum<=queries[i]){
                    sum +=nums[j];
                    if(sum>queries[i]){
                        break;
                    }
                    else{

                    count++;
                    }
                }
            }
            ans[i]=count;
        }
        return ans;
    }
}