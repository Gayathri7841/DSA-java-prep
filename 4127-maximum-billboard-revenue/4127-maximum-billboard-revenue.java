class Solution {
    int[] positions,revenue;
    int gap,boost,n;
    long prefix[],suffix[];
    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
      
      this.positions=positions;
    this.revenue=revenue;
    this.gap=gap;
    this.boost=boost;
     n=positions.length;
       prefix=new long[n];
      Arrays.fill(prefix,-1);
       suffix=new long[n];
      Arrays.fill(suffix,-1);
      prefixfn(n-1);
      suffixfn(0);
      long ans=prefix[n-1];
for(int i=0;i<n;i++){
    long curr=1L*revenue[i]*boost;
    int left=upperbound(positions[i]-2*gap);
    int right=lowerbound(positions[i]+2*gap);
    if(left!=-1){
        curr=curr+prefix[left];

    }
    if(right!=n){
curr=curr+suffix[right];
    }
    ans=Math.max(ans,curr);
}
  return ans;  

    }
    private long prefixfn(int i){
        if(i<0) return 0;
        if(prefix[i]!=-1) return prefix[i];
        int prevnormal=upperbound(positions[i]-gap);
        long skip=prefixfn(i-1);
        long take=revenue[i]+prefixfn(prevnormal);
        return prefix[i]=Math.max(skip,take);

    }
    private long suffixfn(int i){
        if(i>=n) return 0;
        if(suffix[i]!=-1) return suffix[i];
        long skip=suffixfn(i+1);
        int nextindex=lowerbound(positions[i]+gap);
        long take=revenue[i]+suffixfn(nextindex);
        return suffix[i]=Math.max(skip,take);
    }
private int lowerbound(int target){
    int l=0,r=n;
    while(l<r){
        int mid=l+(r-l)/2;
        if(positions[mid]>=target){
            r=mid;
        }else{
            l=mid+1;
        }
    }
    return l;
}
private int upperbound(int target){
    int l=0,r=n-1;
    int ans=-1;
    while(l<=r){
int mid=l+(r-l)/2;
if(positions[mid]<=target){
    ans=mid;
    l=mid+1;
}
else{
    r=mid-1;
}
    }
    return ans;
}
}