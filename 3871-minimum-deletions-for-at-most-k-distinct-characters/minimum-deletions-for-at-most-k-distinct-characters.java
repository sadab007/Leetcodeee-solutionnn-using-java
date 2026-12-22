class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

for (int i = 0; i < s.length(); i++) {
    freq[s.charAt(i) - 'a']++;
}
Arrays.sort(freq);
if(freq.length-k<=0){
    return 0;
}
int ans =0;
for(int i =0;i<freq.length-k;i++){
    ans +=freq[i];
}
return ans;
    }
}