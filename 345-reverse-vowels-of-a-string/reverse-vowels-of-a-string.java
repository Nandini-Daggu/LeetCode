class Solution {
    public String reverseVowels(String s) {
        StringBuilder sb = new StringBuilder(s);
        int lo = 0,h = s.length()-1;
        while(lo<h){
            char f = sb.charAt(lo);
            char l = sb.charAt(h);
            if(!V(f)) lo++;
            if(!V(l)) h--;
            if(V(f)&&V(l)){
                char temp = f;
                sb.setCharAt(lo,l);
                sb.setCharAt(h,temp);
                lo++;
                h--;
            }
        }
        return sb.toString();
    }
    public boolean V(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') 
            return true;
        return false;
    }
}