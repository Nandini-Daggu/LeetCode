class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String n = "";
        for(int i = 0;i<words.length;i++){
            n+=words[i];
            if(s.equals(n))
                return true;
            if(n.length()>s.length()) return false;
        }
        return false;
    }
}