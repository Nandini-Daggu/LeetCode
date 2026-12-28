class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int low = -1;
        for(int i = 0;i<n;i++){
            if(lights[i]>0){
                low = Math.max(low,i+lights[i]);
            }
            else if(i<=low){
                lights[i] = -1;
            }
        }
        int left = n,count = 0,ans = 0;
        for(int i = n-1;i>=0;i--){
            if(lights[i]>0){
                left = Math.min(left,i-lights[i]);
            }
            if(lights[i]==0&&i<left){
                count++;
            }
            else{
                ans+=(count+2)/3;
                count = 0;
            }
        }
        return ans+(count+2)/3;
    }
}