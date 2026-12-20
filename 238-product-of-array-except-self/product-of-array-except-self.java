class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod = 1;
        int countz =  0;
        for(int ele:nums){
            if(ele==0) countz++;
            else prod*=ele;
        }
        int[] arr = new int[nums.length];
        if(countz>1) return arr;
        for(int i = 0;i<nums.length;i++){
            if(countz==1) arr[i] = (nums[i]==0)?prod:0;
            else arr[i] = prod/nums[i];
        }
        return arr;
    }
}