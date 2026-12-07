class Solution {
    public int[] resultArray(int[] nums) {
        int n = nums.length;
        ArrayList<Integer>lt1 = new ArrayList<>();
        ArrayList<Integer>lt2 = new ArrayList<>();
        int []r = new int [n];
        lt1.add(nums[0]);
        lt2.add(nums[1]);
        for(int i =2;i<n;i++){
            if(lt1.get(lt1.size()-1)>lt2.get(lt2.size()-1)){
                lt1.add(nums[i]);
            }
            else{
                lt2.add(nums[i]);
            }
        }
        for(int i =0;i<lt1.size();i++){
            r[i]=lt1.get(i);
        }
        for(int i =0;i<lt2.size();i++){
            r[i+lt1.size()]=lt2.get(i);
        }
        return r;
    }
}