class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int maxarea=0;
        int left=0;
        int right=n-1;
        while(left<right){
            int maxht=Math.min(height[left], height[right]);
            int width=right-left;
            maxarea=Math.max(maxarea , maxht*width);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxarea;
    }
}