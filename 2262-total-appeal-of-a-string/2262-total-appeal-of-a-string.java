class Solution {
    public long appealSum(String s) {
        int n=s.length();
        long count=0;
        long dp[]=new long[n];
      int last[]=new int[27];
      Arrays.fill(last,-1);
dp[0]=1;
last[s.charAt(0) - 'a' + 1] = 0;
        for(int i=1;i<n;i++){
           
           char ch=s.charAt(i);
           int index=ch-'a'+1;
          
          dp[i]=dp[i-1]+i-last[index];
           last[index]=i;
        }
        for(int i=0;i<n;i++){
            count=count+dp[i];
        }
        return count;
    }
}