class Solution {
    int parent[] , size[];
    int n;
    
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        n=s.length();
        parent=new int[n];
        size=new int[n];
        for(int i=0;i<n;i++){
         parent[i]=i;
        }
        Arrays.fill(size,1);
        for(List<Integer> list : pairs){
            int u=list.get(0);
            int v=list.get(1);
            unionfind(u,v);
        }
        HashMap<Integer,List<Character>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int parent=getParent(i);
            if(map.containsKey(parent)){
             map.get(parent).add(ch);
            }else{
                List<Character> l=new ArrayList<>();
                l.add(ch);
                map.put(parent,l);
            }
        }
        StringBuilder res=new StringBuilder();
        for(List<Character> ll:map.values()){
            Collections.sort(ll);
           
        }
        HashMap<Integer, Integer> index = new HashMap<>();
        for (int i = 0; i < n; i++) {
    int root = getParent(i);
    int idx = index.getOrDefault(root, 0);

    res.append(map.get(root).get(idx));

    index.put(root, idx + 1);
}

        return res.toString();
    }
    private void unionfind(int u,int v){
        int paru=getParent(u);
        int parv=getParent(v);
        if(paru==parv) return;
        int s1=size[paru];
        int s2=size[parv];
if(s1>s2){
size[paru]+=size[parv];
parent[parv]=paru;
}else{
size[parv]+=size[paru];
parent[paru]=parv;
}
    }
    private int getParent(int n){
        if(n==parent[n] )return n;
        int p=getParent(parent[n]);
        parent[n]=p;
    return parent[n];
    }
}