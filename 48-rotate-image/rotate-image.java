class Solution {
    public void rotate(int[][] arr) {
        for(int i =1;i<arr.length;i++){
            for(int j =i;j>=0;j--){
                int t = arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=t;
            }
        }
        for(int i =0;i<arr.length;i++){
            int l = 0;
            int r = arr[0].length-1;
            while(l<r){
                int t = arr[i][l];
                arr[i][l]=arr[i][r];
                arr[i][r]=t;
                l++;
                r--;
            }
        }
    }
}