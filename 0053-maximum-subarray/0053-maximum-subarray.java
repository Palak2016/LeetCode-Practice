class Solution {
    public int maxSubArray(int[] nums) {
        // int n=nums.length;
        int currsum=0;
        int maxsum=Integer.MIN_VALUE;
        for(int n:nums){
            currsum+=n;
            maxsum=Math.max(currsum,maxsum);
            if(currsum<0){
                currsum=0;
            }
        }
        return maxsum;
    }
}