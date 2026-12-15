class Solution {
    class Pair {
        int row, col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    public int[][] findFarmland(int[][] land) {
        List<List<Integer>> result = new ArrayList<>();

        int n = land.length;
        int m = land[0].length;

        boolean[][] visited = new boolean[n][m];

        int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                if(land[i][j]==1 && !visited[i][j]){

                    Queue<Pair> q = new LinkedList<>();
                    q.offer(new Pair(i,j));
                    visited[i][j]=true;

                    int minrow=Integer.MAX_VALUE;
                    int mincol=Integer.MAX_VALUE;
                    int maxrow=Integer.MIN_VALUE;
                    int maxcol=Integer.MIN_VALUE;

                    while(!q.isEmpty()){
                        Pair p=q.poll();

                        int r=p.row;
                        int c=p.col;

                        minrow=Math.min(minrow,r);
                        mincol=Math.min(mincol,c);
                        maxrow=Math.max(maxrow,r);
                        maxcol=Math.max(maxcol,c);

                        for(int[] d:directions){
                            int nr=r+d[0];
                            int nc=c+d[1];

                            if(nr>=0 && nr<n && nc>=0 && nc<m
                               && land[nr][nc]==1
                               && !visited[nr][nc]){

                                visited[nr][nc]=true;
                                q.offer(new Pair(nr,nc));
                            }
                        }
                    }

                    List<Integer> list=new ArrayList<>();
                    list.add(minrow);
                    list.add(mincol);
                    list.add(maxrow);
                    list.add(maxcol);

                    result.add(list);
                }
            }
        }

        int[][] res=new int[result.size()][];

        for(int i=0;i<result.size();i++){
            res[i]=new int[result.get(i).size()];

            for(int j=0;j<result.get(i).size();j++){
                res[i][j]=result.get(i).get(j);
            }
        }

        return res;
    }
}