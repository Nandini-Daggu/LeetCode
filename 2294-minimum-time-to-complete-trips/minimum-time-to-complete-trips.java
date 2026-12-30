class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        int min = Integer.MAX_VALUE;
        for(int ele:time){
            min = Math.min(min,ele);
        }
        long left = 0,right = (long)min*totalTrips;
        while(left<right){
            long mid = left+(right-left)/2;
            long count = 0;
            for(int ele:time){
                count+=mid/ele;
                if(count>=totalTrips){
                    break;
                }
            }
            if(count>=totalTrips) right = mid;
            else left = mid+1;
        }
        return right;
    }
}