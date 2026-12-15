class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        int start[]=new int[26];
        int end[]=new int[26];

        Arrays.fill(start,-1);
        Arrays.fill(end,-1);
       
        int n=s.length();

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int pos=ch-'a';
            if(start[pos]==-1){
                start[pos]=i;
                }
                end[pos]=i;
            }

            int m=queries.length;
            int res[]=new int[m];
            for(int i=0;i<m;i++){
                String str=queries[i];
                char st=str.charAt(0);
                char e=str.charAt(1);
                int spos=st-'a';
                int epos=e-'a';
                int left=0;
                int right=n-2;
                int ans=-1;
                while(left<=right){
                    int mid=left+(right-left)/2;
                    int leftCount=0;
                    int rightCount=0;
                    for(int k=spos;k<=epos;k++){
                        if(start[k]!=-1&&start[k]<=mid){
                            leftCount++;
                        }
                        if(end[k]>mid) rightCount++;
                    }
                   
                    
                    if(leftCount==rightCount){
                        ans=mid;
                        right=mid-1;
                    }else if(leftCount>rightCount){
                        right=mid-1;
                    }else{
                        left=mid+1;
                    }

                }
               res[i]=ans;
            }
return res;
    }
}