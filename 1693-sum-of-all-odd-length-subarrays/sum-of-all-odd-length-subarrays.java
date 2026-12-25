class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int n = arr.length;
        int sum =0;
        for(int i=0;i<arr.length;i++){
        int l = i+1;
        int r = n-i;
        int count =(l*r+1)/2;
        sum +=  arr[i]*count;  
        }
        return sum;
    }
}