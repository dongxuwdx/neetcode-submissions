class Solution {
    
    boolean ans = true;

    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        
        List<Integer> visited = new ArrayList<>();
        dfs(0, -1, visited, adj);
        
        return ans&&visited.size()==n;
    }

    private void dfs(int curr, int parent, List<Integer> visited, List<List<Integer>> adj){
        // if(visited.size()==n){
        //     return ;
        // }
        visited.add(curr);
        for(int neighbor : adj.get(curr)){
            if(neighbor!=parent&&visited.contains(neighbor)){
                // System.out.println(curr + " " + parent + " " + neighbor);
                ans = false;
                return ;
            }else if(visited.contains(neighbor)){
                continue;
            }
            else{
                dfs(neighbor, curr, visited, adj);
            }
        }
    }
}
