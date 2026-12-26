class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean toggle[]=new boolean[101];
        for(int num:bulbs){
            toggle[num]=!toggle[num];

        }
        List<Integer> list=new ArrayList<>();
        for(int i=1;i<101;i++){
            if(toggle[i]){
list.add(i);
            }
        }
        return list;
    }
}