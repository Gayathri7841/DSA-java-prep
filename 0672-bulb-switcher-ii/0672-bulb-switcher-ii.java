class Solution {
    int n;
    Set<String> res=new HashSet<>();
    Set<String> set=new HashSet<>();
    public int flipLights(int n, int presses) {
        this.n=Math.min(n,6);
        boolean arr[]=new boolean[this.n];
        Arrays.fill(arr,true);
        fn(arr,presses);
        return res.size();
    }
    private void fn(boolean arr[],int press){
        if(press==0){
            res.add(Arrays.toString(arr));
            return;
        }
        String key=Arrays.toString(arr)+","+press;
        if(set.contains(key))return;
        set.add(key);
        for(int button=1;button<=4;button++){
            boolean temp[]=arr.clone();
            if(button==1){
        for(int i=0;i<n;i++){
            temp[i]=!temp[i];
            
        }
        
            }else if(button==2){
    for(int i=0;i<n;i++){
        if(i%2==1) temp[i]=!temp[i];
    }
    
            }else if(button==3){
 for(int i=0;i<n;i++){
        if(i%2==0) temp[i]=!temp[i];
    }
    
            }else{
for (int i = 0; i < n; i++) {
                if (i % 3 == 0) temp[i] = !temp[i];
            }

            }
             fn(temp, press - 1);
        }
    }
}