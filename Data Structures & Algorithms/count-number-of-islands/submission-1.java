class Solution {

    int[] dx = {0,-1,0,1};
    int[] dy = {1,0,-1,0};

    class Point{
        int x;
        int y;
        Point(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    public int numIslands(char[][] grid) {
        int n = grid.length;
        if(n==0){
            return 0;
        }
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int ans = 0;
        Queue<Point> queue = new LinkedList<>();
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(!visited[i][j]&&grid[i][j]=='1'){
                    ans++;
                    visited[i][j] = true;
                    queue.add(new Point(i, j));
                    while(!queue.isEmpty()){
                        Point p = queue.poll();
                        for(int k = 0;k<4;k++){
                            int xx = p.x + dx[k];
                            int yy = p.y + dy[k];
                            if(xx>=0&&xx<n
                                &&yy>=0&&yy<m
                                &&!visited[xx][yy]
                                &&grid[xx][yy]=='1'){
                                visited[xx][yy] = true;
                                queue.add(new Point(xx, yy));
                            }
                        } 
                    }
                }
            }
        }
        return ans;
    }
}
