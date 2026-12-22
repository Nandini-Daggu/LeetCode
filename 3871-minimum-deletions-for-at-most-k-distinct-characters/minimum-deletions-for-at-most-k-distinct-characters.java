class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        for(int i = 25;i>=26-k;i--){
            freq[i] = 0;
        }
        int count = 0;
        for(int i = 0;i<26;i++){
            if(freq[i]!=0){
                count+=freq[i];
            }
        }
        return count;
    }
}