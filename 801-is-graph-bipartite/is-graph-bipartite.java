class Solution {
    static boolean ans;
    public boolean isBipartite(int[][] graph) {
        ans = true;
        int n = graph.length;
        int[] vis = new int[n];
        Arrays.fill(vis, -1);
        vis[0] = 0; // 1 == red , 0 == blue
        for(int i = 0; i<n; i++){
            if(ans == false) return false;
            if(i==0 || vis[i] == -1){
                bfs(i, vis, graph);
            }
        }
        return ans;
    }
    public void bfs(int i, int[] vis, int[][] graph){
        int n = graph.length;
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        while(q.size() > 0){
            int front = q.remove();
            int color = vis[front];
            for(int ele : graph[front]){
                if(vis[ele] == -1){
                    vis[ele] = 1 - color;
                    q.add(ele);
                }
                else if(vis[ele] == vis[front]){
                    ans = false;
                    return;
                }
            }
        }
    }
}