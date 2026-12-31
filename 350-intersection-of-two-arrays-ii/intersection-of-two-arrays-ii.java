class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] freq = new int[1001];
        for(int ele:nums1){
            freq[ele]++;
        }
        int[] arr = new int[Math.min(nums1.length,nums2.length)];
        int count = 0;
        for(int ele:nums2){
            if(freq[ele]>0){
                arr[count++] = ele;
                freq[ele]--;
            }
        }
        int[] res = new int[count];
        for(int i = 0;i<count;i++){
            res[i] = arr[i];
        }
        return res;
    }
}