class Solution {
    public void helper(int[] nums, boolean[] used, List<Integer> ds, List<List<Integer>> res){
        if(ds.size()==nums.length){
            res.add(new ArrayList<>(ds));
            return ;
        }
        for(int i=0;i<nums.length;i++){
            if(used[i]) continue;
            ds.add(nums[i]);
            used[i]=true;
            helper(nums,used,ds,res);
            used[i]=false;
            ds.remove(ds.size()-1);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        boolean[] used=new boolean[nums.length];
        List<Integer> ds=new ArrayList<>();
        helper(nums,used,ds,res);
        return res;
    }
}