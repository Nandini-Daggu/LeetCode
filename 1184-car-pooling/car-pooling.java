class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] cha = new int[1001];
        for(int[] trip:trips){
            int pass = trip[0];
            int start = trip[1];
            int end = trip[2];
            cha[start]+=pass;
            cha[end]-=pass;
        }
        int curr = 0;
        for(int ele:cha){
            curr+=ele;
            if(curr>capacity){
                return false;
            }
        }
        return true;
    }
}