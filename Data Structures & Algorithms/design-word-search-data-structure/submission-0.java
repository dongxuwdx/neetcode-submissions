class WordDictionary {

    private Node root;

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node curr = root;
        for(int i = 0;i<word.length();i++){
            char ch = word.charAt(i);
            curr.ch = ch;
            if(curr.subNodes[ch - 'a']==null){
                curr.subNodes[ch - 'a'] = new Node();
            }
            curr = curr.subNodes[ch - 'a'];
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        Node curr = root;
        return dfs(word, 0, curr);
    }

    private boolean dfs(String word, int index, Node node){
        if(index==word.length()){
            return node.isEnd;
        }
        char ch = word.charAt(index);
        if(ch=='.'){
            for(Node subNode : node.subNodes){
                if(subNode!=null&&dfs(word, index + 1, subNode)){
                    return true;
                }
            }
            return false;
        }else{
            if(node.subNodes[ch - 'a']!=null){
                return dfs(word, index + 1, node.subNodes[ch - 'a']);
            }else{
                return false;
            }
        }
    }
}

class Node{
    char ch;
    boolean isEnd;
    Node[] subNodes = new Node[27];
}