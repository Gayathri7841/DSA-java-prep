class Solution {
    long sum[];
    long weighted[];
    int n;
    void build(int node,int start,int end,int nums[]){
        if(start==end){
            sum[node]=nums[start];
            weighted[node]=(long)(start+1)*nums[start];
            return ;
        }
        int mid=(start+end)/2;
        build(2*node,start,mid,nums);
        build(2*node+1,mid+1,end,nums);
        sum[node]=sum[2*node]+sum[2*node+1];
        weighted[node]=weighted[2*node]+weighted[2*node+1];
    }
    void update(int node,int start,int end,int idx,int val){
        if(start==end){
            sum[node]=val;
            weighted[node]=(long)(start+1)*val;
            return ;
        }
        int mid=(start+end)/2;
        if(idx<=mid) update(2*node,start,mid,idx,val);
        else update(2*node+1,mid+1,end,idx,val);
        sum[node]=sum[2*node]+sum[2*node+1];
        weighted[node]=weighted[node*2]+weighted[2*node+1];
    }
    long[] query(int node,int start,int end,int l,int r){
        if(start>r||end<l) return new long[]{0,0};
        if(start>=l&&end<=r) return new long[]{sum[node],weighted[node]};
        int mid=(start+end)/2;
        long left[]=query(2*node,start,mid,l,r);
        long right[]=query(2*node+1,mid+1,end,l,r);
        return new long[]{left[0]+right[0],
                         left[1]+right[1]};
    }
    public List<Long> rangeWeightedSum(int[] nums, int[][] queries) {
        n=nums.length;
        sum=new long[4*n];
        weighted=new long[4*n];
        build(1,0,n-1,nums);
        List<Long> ans=new ArrayList<>();
        for(int[] q:queries){
            if(q[0]==1){
                update(1,0,n-1,q[1],q[2]);
            }else{
                int l=q[1];
                int r=q[2];
                long res[]=query(1,0,n-1,l,r);
                long result=res[1]-(long)l*res[0];
                ans.add(result);
            }
        }
        return ans;
    }
}