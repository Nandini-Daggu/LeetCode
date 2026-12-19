class Solution {
    public boolean checkString(String s) {
        char[] ch = s.toCharArray();
        int count = 0;
        Arrays.sort(ch);
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i)==ch[i]) count++;
            else count = 0;
        }
        if(count==s.length()) return true;
        return false;
    }
}