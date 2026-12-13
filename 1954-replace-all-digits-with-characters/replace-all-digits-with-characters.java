class Solution {
    public String replaceDigits(String s) {
        String res = "";
        int n = s.length();
        int i = 0;
        while(n-->0){
            if(i%2!=0){
                char shift = (char)(s.charAt(i-1)+s.charAt(i)-'0');
                res+=shift;
            }
            else{
                res+=s.charAt(i);
            }
            i++;
        }
        return res;
    }
}