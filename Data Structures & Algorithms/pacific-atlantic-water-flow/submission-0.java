class Solution {

    class Node{
        int x;
        int y;
        Node(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];
        for(int j = 0;j<m;j++){
            bfs(0, j, heights, pacific);
        }
        for(int i = 0;i<n;i++){
            bfs(i, 0, heights, pacific);
        }
        for(int j = 0;j<m;j++){
            bfs(n-1, j, heights, atlantic);
        }
        for(int i = 0;i<n;i++){
            bfs(i, m-1, heights, atlantic);
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(pacific[i][j]&&atlantic[i][j]){
                    ans.add(Arrays.asList(i, j));
                }
            }
        }
        return ans;
    }

    int[] dx = {0,-1,0,1};
    int[] dy = {1,0,-1,0};

    private void bfs(int x, int y, int[][] heights, boolean[][] ocean){
        if (ocean[x][y]) return;
        Queue<Node> q = new LinkedList<>();
        int n = ocean.length;
        int m = ocean[0].length;
        boolean[][] visited = new boolean[n][m];
        visited[x][y] = true;
        ocean[x][y] = true;
        q.add(new Node(x, y));
        while(!q.isEmpty()){
            Node root = q.poll();
            for(int i = 0;i<4;i++){
                int xx = root.x + dx[i];
                int yy = root.y + dy[i];
                if(xx>=0&&xx<n
                    &&yy>=0&&yy<m
                    &&!visited[xx][yy]
                    &&!ocean[xx][yy]
                    &&heights[xx][yy]>=heights[root.x][root.y]){
                        ocean[xx][yy] = true;
                        visited[xx][yy] = true;
                        q.add(new Node(xx, yy));
                }
            }
        }
    }
}
