class Solution {
    public String longestPalindrome(String s) {
        String res = s.substring(0,1);
        int n = s.length();
        if(n==0) return res;
        if(n == 1) return s;
        for(int i = 0;i<n;i++){
            for(int j = i+1;j<=n;j++){
                String sub = s.substring(i,j);
                if(sub.length()>res.length()&&pal(sub)) res = sub;
            }
        }
        return res;
    }
    public boolean pal(String s){
        int i = 0;
        int j = s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}