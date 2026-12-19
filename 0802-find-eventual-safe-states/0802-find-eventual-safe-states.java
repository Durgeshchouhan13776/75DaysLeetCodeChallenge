class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int V = graph.length;
        int[] vis = new int[V];
        int[] pathVis = new int[V];
        int[] check = new int[V];

        for(int i=0; i<V; i++){
            if(vis[i]==0){
            dfs(i,graph,vis,pathVis,check);
            }
        }

        List<Integer> ans = new ArrayList<>();

        for(int i=0; i<V; i++){
            if(check[i]==1){
                ans.add(i);
            }
        }
        return ans;
    }

    public boolean dfs(int i, int[][] graph, int[] vis, int[] pathVis,int[] check){
        vis[i] = 1;
        pathVis[i] = 1;

        for(int neighbor:graph[i]){
            if(vis[neighbor]==0){
                if(dfs(neighbor,graph,vis,pathVis,check)){
                    return true;
                }
            }
            else if(pathVis[neighbor]==1){
                return true;
            }
        }
        check[i] = 1;
        pathVis[i] = 0;
        return false;
    }
}