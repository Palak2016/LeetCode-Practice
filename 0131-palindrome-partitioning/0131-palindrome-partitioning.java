class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res=new ArrayList<>();
        helper(s,0,new ArrayList<>(),res);
        return res;
    }
    public void helper(String s, int idx, List<String> curr, List<List<String>> res){
        if(idx==s.length()){
            res.add(new ArrayList<>(curr));
            return;
        }
        for(int i=idx;i<s.length();i++){
            String sub=s.substring(idx,i+1);
            if(ispalindrome(sub)){
                curr.add(sub);
                helper(s,i+1,curr,res);
                curr.remove(curr.size()-1);
            }
        }
    }
    public boolean ispalindrome(String s){
        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}