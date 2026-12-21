class Solution {
    public boolean canFinish(int V, int[][] pre) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < V; i++){
            adj.add(new ArrayList<>());
        }

        int n = pre.length;

        for(int i = 0; i < n; i++){
            adj.get(pre[i][1]).add(pre[i][0]);
        }

        int[] indegree = new int[V];

        for(int i = 0; i < V; i++){
            for(int it : adj.get(i)){
                indegree[it]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < V; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }

        ArrayList<Integer> topo = new ArrayList<>();

        while(!q.isEmpty()){
            int node = q.poll();
            topo.add(node);

            for(int it : adj.get(node)){
                indegree[it]--;

                if(indegree[it] == 0){
                    q.add(it);
                }
            }
        }

        if(topo.size() == V) return true;

        return false;
    }
}