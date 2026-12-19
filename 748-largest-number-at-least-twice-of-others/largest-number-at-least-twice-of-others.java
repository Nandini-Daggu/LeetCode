class Solution {
    public int dominantIndex(int[] nums) {
        int max = Arrays.stream(nums).max().getAsInt();
        int num = max/2;
        int in = -1;
        for(int i = 0;i<nums.length;i++){
            if(nums[i]==max) in = i;
            else if (nums[i]>num) return -1;
        }
        return in;
    }
}