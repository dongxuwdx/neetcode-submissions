class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];
        int[][] adj = new int[numCourses][numCourses];
        int n = prerequisites.length;
        if(n==0){
            return true;
        }
        int m = prerequisites[0].length;
        for(int i = 0;i<n;i++){
            adj[prerequisites[i][1]][prerequisites[i][0]] = 1;
            indegree[prerequisites[i][0]]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i<numCourses;i++){
            if(indegree[i]==0){
                // System.out.println(i);
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int course = q.poll();
            // System.out.println(course);
            for(int i = 0;i<numCourses;i++){
                if(adj[course][i]==1){
                    indegree[i]--;
                    // System.out.println(i + " " + indegree[i]);
                    if(indegree[i]==0){
                        q.add(i);
                    }
                }
            }
        }
        for(int i = 0;i<numCourses;i++){
            if(indegree[i]!=0){
                // System.out.println(i);
                return false;
            }
        }
        return true;
    }
}
