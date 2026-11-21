class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length;
        int maxidx=0;
        for(int i=0;i<n-1;i++){
            if(i>maxidx){
                return false;
            }
            maxidx=Math.max(maxidx,i+nums[i]);
            if(maxidx>=n-1){
                return true;
            }
        }
        return maxidx>=n-1;
    }
}