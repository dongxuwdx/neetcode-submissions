class PrefixTree {

    private Node root;

    public PrefixTree() {
         root = new Node();
    }

    public void insert(String word) {
        Node curr = root;
        for(int i = 0;i<word.length();i++){
            char ch = word.charAt(i);
            curr.ch = ch;
            if(curr.subNode[ch - 'a'] == null){
                curr.subNode[ch - 'a'] = new Node();
            }
            curr = curr.subNode[ch - 'a'];
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        Node curr = root;
        for(int i = 0;i<word.length();i++){
            char ch = word.charAt(i);
            if(curr.subNode[ch - 'a'] == null){
                return false;
            }
            curr = curr.subNode[ch - 'a'];
        }
        return curr.isEnd;
    }

    public boolean startsWith(String prefix) {
        Node curr = root;
        for(int i = 0;i<prefix.length();i++){
            char ch = prefix.charAt(i);
            if(curr.subNode[ch - 'a'] == null){
                return false;
            }
            curr = curr.subNode[ch - 'a'];
        }
        return true;
    }
}

class Node{
    char ch;
    boolean isEnd;
    Node[] subNode = new Node[26];
}
