class Solution {

    private boolean ans;
    private int n, m;
    private int[] dx = {0,-1,0,1};
    private int[] dy = {1,0,-1,0};
    private boolean[][] visited;

    public boolean exist(char[][] board, String word) {
        n = board.length;
        if(n==0){
            return false;
        }
        ans = false;
        int index = 0;
        m = board[0].length;
        visited = new boolean[n][m];
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(board[i][j]==word.charAt(index)){
                    dfs(i, j, 0, board, word);
                    if(ans) return true;
                }
            }
        }
        return ans;
    }

    private void dfs(int x, int y, int index, char[][] board, String word){

        if(ans) return ;

        if(index==word.length()-1){
            ans = true;
            return ;
        }

        visited[x][y] = true;

        for(int i = 0;i<4;i++){
            int xx = x + dx[i];
            int yy = y + dy[i];
            if(xx>=0&&xx<n
            &&yy>=0&&yy<m
            &&index+1<word.length()
            &&word.charAt(index+1)==board[xx][yy]
            &&!visited[xx][yy]){
                dfs(xx, yy, index + 1, board, word);
            }
        }

        visited[x][y] = false;
    }
}
