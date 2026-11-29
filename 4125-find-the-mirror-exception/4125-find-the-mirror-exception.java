class Solution {
    public int findMirrorException(int[] nums) {
        int num=-1;
        Set<Integer> set=new HashSet<>();
        for(int n:nums) set.add(n);
        for(int n:set){
            int rev=0;
            int temp=n;
            while(temp>0){
                rev=rev*10+temp%10;
                temp=temp/10;
            }
            if(!set.contains(rev)){
                return n;
            }
        }
        return -1;
    }
}