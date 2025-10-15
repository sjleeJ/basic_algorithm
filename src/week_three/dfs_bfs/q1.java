package week_three.dfs_bfs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * 기본 구현
 */
public class q1 {
    private boolean[] visited;
    private ArrayList<Integer>[] graph;

    public void setting() {
        int n = 4; //정점 갯수
        int m = 5; //간선 갯수

        graph = new ArrayList[n+1];
        for(int i=1;i<=n;i++){
            graph[i] = new ArrayList<>();
        }
        addEdge(1, 2);
        addEdge(1, 3);
        addEdge(1, 4);
        addEdge(2, 4);
        addEdge(3, 4);

        visited = new boolean[n+1];
        System.out.print("DFS: ");
        dfs(1);
        System.out.println();

        visited = new boolean[n+1];
        System.out.print("BFS: ");
        bfs(1);
        System.out.println();
    }

    private void addEdge(int u, int v){
        graph[u].add(v);
        graph[v].add(u);
    }

    private void dfs(int node){
        visited[node] = true;
        System.out.print(node + " ");

        for(int next: graph[node]){
            if(!visited[next]) dfs(next);
        }
    }

    private void bfs(int start){
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.add(start);

        while(!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");

            for(int next:graph[node]){
                if(!visited[next]) {
                    visited[next] = true;
                    queue.add(next);
                }
            }
        }
    }
}
