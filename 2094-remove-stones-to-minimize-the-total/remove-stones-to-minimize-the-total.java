class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int ele:piles){
            pq.add(ele);
        }
        while(k-->0){
            int max = pq.poll();
            pq.add(max-(int)Math.floor(max/2));
        }
        int sum = 0;
        for(int ele:pq){
            sum+=ele;
        }
        return sum;
    }
}