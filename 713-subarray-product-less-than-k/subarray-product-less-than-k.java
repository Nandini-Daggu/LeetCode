class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k<=1) return 0;
        int low = 0,count = 0,prod = 1;
        for(int r = 0;r<nums.length;r++){
            prod*=nums[r];
            while(prod>=k){
                prod = prod/nums[low];
                low++;
            }
            count+=r-low+1;
        }
        return count;
    }
}