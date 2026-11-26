class Solution {
    public boolean containsDuplicate(int[] nums) {
        // int n=nums.length;
        HashSet<Integer> set=new HashSet<>();
        for(int n:nums){
            while(set.contains(n)){
                return true;
            }
            set.add(n);
        }
        return false;
    }
}