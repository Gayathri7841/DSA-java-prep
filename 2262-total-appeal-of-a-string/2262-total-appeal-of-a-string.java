class Solution {
    public long appealSum(String s) {
        int n=s.length();
       
      long sum=1;
      long prev=1;
      int last[]=new int[27];
      Arrays.fill(last,-1);

last[s.charAt(0) - 'a' + 1] = 0;
        for(int i=1;i<n;i++){
           
           char ch=s.charAt(i);
           int index=ch-'a'+1;
          prev=prev+i-last[index];
          sum=sum+prev;
           last[index]=i;
        }
       
        return sum;
    }
}