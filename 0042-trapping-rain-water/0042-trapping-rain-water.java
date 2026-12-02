class Solution {
    public int trap(int[] height) {
        int n=height.length;
     int right[]=new int[n];
     int left[]=new int[n];
     int maxi=Integer.MIN_VALUE;
     for(int i=0;i<n;i++){
maxi=Math.max(maxi,height[i]);
left[i]=maxi;
     }
     int maxi1=Integer.MIN_VALUE;
     for(int i=n-1;i>=0;i--){
maxi1=Math.max(maxi1,height[i]);
right[i]=maxi1;
     }

int count=0;
for(int i=0;i<n;i++){
    count=count+Math.min(left[i],right[i])-height[i];
}
return count;
    }
}