class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        int first=0;
        int second=0;
        for(int num:nums){
            int curr= Math.max(first+num, second);
            first=second;
            second=curr;
        }
        return second;
    }
}