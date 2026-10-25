class Solution {
    class Node{
        char ch;
        String word;
        Node[] subNodes = new Node[26];
    }
    
    private int[] dx = {0,-1,0,1};
    private int[] dy = {1,0,-1,0};
    private List<String> ans = new ArrayList<>();
    private Node root = new Node();

    public List<String> findWords(char[][] board, String[] words) {
        
        // build tires
        for(int i = 0;i<words.length;i++){
            insertTires(words[i]);
        }

        // dfs
        for(int i = 0;i<board.length;i++){
            for(int j = 0;j<board[0].length;j++){
                char ch = board[i][j];
                dfs(i, j, board, root);
            }
        }

        return ans;
    }

    private void dfs(
                    int x, 
                    int y, 
                    char[][] board, 
                    Node curr){
        char ch = board[x][y];
        if(ch=='#' || curr.subNodes[ch-'a']==null){
            return ;
        }

        curr = curr.subNodes[ch-'a'];

        if(curr.word!=null){
            ans.add(curr.word);
            curr.word = null;
        }
        
        board[x][y] = '#';
       
        for(int i = 0;i<4;i++){
            int xx = x + dx[i];
            int yy = y + dy[i];
            if(xx>=0&&xx<board.length
                &&yy>=0&&yy<board[0].length){
                    dfs(xx, yy, board, curr);
                }
        }

        board[x][y] = ch;
    }

    private void insertTires(String word){
        Node curr = root;
        for(int i = 0;i<word.length();i++){
            char ch = word.charAt(i);
            if(curr.subNodes[ch - 'a']==null){
                curr.subNodes[ch - 'a'] = new Node();
            }
            curr = curr.subNodes[ch - 'a'];
        }
        curr.word = word;
    }
}
