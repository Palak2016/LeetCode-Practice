class Solution {
    public boolean isPalindrome(String s) {

        StringBuilder res=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(Character.isLetterOrDigit(ch)){
                res.append(Character.toLowerCase(ch));
            }
        }
        String forward=res.toString();
        String rev=res.reverse().toString();
        return forward.equals(rev);
    }
}