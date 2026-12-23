class Solution {
    public int[] frequencySort(int[] nums) {
        int[] freq = new int[201];
        for(int ele:nums){
            freq[ele+100]++;
        }
        Integer[] arr = new Integer[nums.length];
        for(int i = 0;i<nums.length;i++){
            arr[i] = nums[i];
        }
        Arrays.sort(arr,(a,b)->{
            int fA = freq[a+100];
            int fB = freq[b+100];
            if(fA!=fB) return fA-fB;
            return b-a;
        });
        for(int i = 0;i<nums.length;i++){
            nums[i] = arr[i];
        }
        return nums;
    }
}