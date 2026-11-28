class Solution {
    public long sumAndMultiply(int n) {

        StringBuilder sb=new StringBuilder();
        long sum=0;
        while(n>0){
            int rem=n%10;
           if(rem!=0) {
            sum=sum+rem;
            sb.append(rem);
           }

            n=n/10;
        }
         if (sb.length() == 0) return 0;

       String s = sb.reverse().toString();
        long num=Long.parseLong(s);
return num*sum;
    }
}