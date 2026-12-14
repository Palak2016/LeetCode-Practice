class Solution {
    public void helper(int[] nums, List<Integer> ds, List<List<Integer>> res, int idx){
        res.add(new ArrayList<>(ds));
        for(int i=idx;i<nums.length;i++){
            ds.add(nums[i]);
            helper(nums,ds,res,i+1);
            ds.remove(ds.size()-1);
        }
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        helper(nums,new ArrayList<>(),res,0);
        return res;
    }
}