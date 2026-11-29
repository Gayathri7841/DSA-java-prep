class Solution {
    public int countValidStrings(int n, int k) {
        long MOD=1000000007;
        long a=pow(26,k,MOD);
        long b=pow(25,n-k,MOD);
        return (int)((a*b)%MOD);
    }
    private long pow(long a, long b,long MOD){
        long ans=1;
        while(b>0){
            if(b%2==1){
                ans=(ans*a)%MOD;
                
            }
            a=(a*a)%MOD;
            b/=2;
            
        }
        return ans;
    }
}