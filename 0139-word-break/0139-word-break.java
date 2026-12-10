class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        // int n=s.length();
        Set<String> dict=new HashSet<>(wordDict);
        int maxlen=0;
        for(String word:wordDict){
            maxlen=Math.max(maxlen,word.length());
        }
        int n=s.length();
        boolean[] dp=new boolean[n+1];
        dp[0]=true;
        for(int i=1;i<=n;i++){
            int start=Math.max(0,i-maxlen);
            for(int j=i-1;j>=start;j--){
                if(dp[j] && dict.contains(s.substring(j,i))){
                    dp[i]=true;
                    break;
                }
            }
        }
        return dp[n];
    }
}