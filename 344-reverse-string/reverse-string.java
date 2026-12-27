class Solution {
    public void reverseString(char[] s) {
        int n = s.length-1;
        for(int i = 0;i<s.length/2;i++){
            char curr = s[i];
            char end = s[n];
            s[i] = end;
            s[n] = curr;
            n--;
        }
    }
}