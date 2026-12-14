class Solution {
    public List<String> letterCombinations(String digits) {
        String[] map={
            "","","abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };
        List<String> res=new ArrayList<>();
        if(digits.length()==0) return res;
        helper(digits,0,"",res, map);
        return res;
    }
    public void helper(String digits, int idx,String curr, List<String> res, String[] map){
        if(digits.length()==idx){
            res.add(curr);
            return ;
        }
        String letter=map[digits.charAt(idx)-'0'];
        for(int i=0;i<letter.length();i++){
            helper(digits, idx+1, curr+letter.charAt(i),res,map);
        }
    }
}