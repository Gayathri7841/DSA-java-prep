class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        if(map.size()==k) return 0;
       int n=map.size();
       int arr[]=new int[n];
       int index=0;
       for(int num:map.values()){
        arr[index++]=num;
       }
       Arrays.sort(arr);
       int diff=map.size()-k;
       int count=0;
       for(int i=0;i<diff;i++){
        count=count+arr[i];
       }
       
       
        return count;
    }
}