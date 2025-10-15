package week_three.dfs_bfs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;

/**
 * 1. 그래프 탐색 기본 (DFS/BFS 출력해보기)
 *
 * 문제 설명:
 * N개의 정점과 M개의 간선이 있는 무방향 그래프가 주어진다.
 * 시작 정점 V에서 DFS와 BFS로 방문 순서를 출력하라.
 *
 * 입력
 * N = 4, M = 5, V = 1
 * 간선: 1-2, 1-3, 1-4, 2-4, 3-4
 *
 * 출력
 * DFS: 1 2 4 3
 * BFS: 1 2 3 4
 */
public class q2 {
    private ArrayList<Integer>[] graph;
    private boolean[] visited;
    private int N,M,V;

    public void setting(){
        this.N=4; this.M=5; this.V=1;

        graph = new ArrayList[N+1];
        for(int i=1;i<N;i++) {
            graph[i] = new ArrayList<>();
        }

        addEdge(1, 2);
        addEdge(1, 3);
        addEdge(1, 4);
        addEdge(2, 4);
        addEdge(3, 4);

        for(int i=1;i<=N;i++){
            Collections.sort(graph[i]);
        }

        this.visited = new boolean[N + 1];
        System.out.print("DFS: ");
        dfs(V);
        System.out.println();


    }

    private void addEdge(int a, int b){
        graph[a].add(b);
        graph[b].add(a);
    }

    private void dfs(int node){
        this.visited[node] =true;
        System.out.print(node+" ");
        for(int next: graph[node]) {
            if (!visited[next]) dfs(next);
        }
    }

    private void bfs(int start) {
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        visited[start] = true;

        while(!q.isEmpty()){
            int node = q.poll();
            System.out.print(node+' ');
            for(int next:graph[node]){
                if(!visited[next]) {
                    visited[next] = true;
                    q.offer(next);
                }
            }
        }
    }
}
