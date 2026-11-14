class Solution {
    public int countComponents(int n, int[][] edges) {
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
        
        boolean[] visited = new boolean[n];
        int ans = 0;
        for(int i = 0;i<n;i++){
            if(!visited[i]){
                dfs(i, visited, adj);
                ans++;
            }
        }
        return ans;
    }

    private void dfs(int curr, boolean[] visited, List<List<Integer>> adj){
        visited[curr] = true;
        for(int i : adj.get(curr)){
            if(!visited[i]){
                dfs(i, visited, adj);
            }else{
                continue;
            }
        }
    }
}
