class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points,(a,b)->Integer.compare(a[0],b[0]));
        int n = points.length;
        int count = 0;
        int curr = points[0][1];
        for(int i = 0;i<points.length;i++){
            int start = points[i][0];
            int end = points[i][1];
         if(start<=curr){
            curr = Math.min(curr,end);
         }
         else{
            count++;
            curr = end;
         }
        }
         return count+1;
    }
}