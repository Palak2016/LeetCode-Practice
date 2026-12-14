class Solution {
    public void helper(int[] nums,int target, int idx, List<Integer> ds, List<List<Integer>> res){
        if(idx==nums.length){
            if(target==0){
            res.add(new ArrayList<>(ds));
            }
            return ;
        }
        if(nums[idx]<=target){
            ds.add(nums[idx]);
            helper(nums,target-nums[idx],idx,ds,res);
            ds.remove(ds.size()-1);
        }
        helper(nums,target,idx+1,ds,res);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res=new ArrayList<>();
        helper(candidates,target,0,new ArrayList<>(),res);
        return res;
    }
}