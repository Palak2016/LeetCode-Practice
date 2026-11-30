class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int ans=0;
        int leftmax=0,rightmax=0;
        int left=0;
        int right=n-1;
        while(left<=right){
            leftmax=Math.max(leftmax, height[left]);
            rightmax=Math.max(rightmax,height[right]);
            if(leftmax<rightmax){
                ans+=(leftmax-height[left]);
                left++;
            }
            else{
                ans+=(rightmax-height[right]);
                right--;
            }
        }
        return ans;
    }
}