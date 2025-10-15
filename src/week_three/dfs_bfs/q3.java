package week_three.dfs_bfs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * . 연결 요소(Connected Components) 개수 세기
 *
 * 문제 설명:
 * 그래프에 연결된 "덩어리"가 몇 개인지 구하라
 *
 * N = 6, M = 5
 * 간선: 1-2, 2-5, 5-1, 3-4, 4-6
 *
 * 연결 요소 개수 = 2
 *
 * 👉 DFS/BFS 둘 다 적용 가능. 방문 안 한 노드부터 탐색 시작하는 패턴을 익히는 문제.
 */
public class q3 {
    private int N,M,V;
    private ArrayList<Integer>[] graph;
    private boolean[] visited;

    private void initialize(){
        this.N=6; this.M = 5; this.V = 1;
        graph = new ArrayList[N+1];

        for(int i=1;i<N;i++){
            graph[i] = new ArrayList<>();
        }

        addEdge(1,2);
        addEdge(2,5);
        addEdge(5,1);
        addEdge(3,4);
        addEdge(4,6);

    }

    private void addEdge(int i, int j){
        graph[i].add(j);
        graph[j].add(i);
    }

    private int countConnectedComponents() {
        visited = new boolean[N+1];
        int count = 0;

        for(int i=1;i<=N;i++){
            if(!visited[i]) {
                bfs(i);
                dfs(i);
                count++;
            }
        }
        return count;
    }

    private void dfs(int node) {
        visited[node] = true;
        System.out.print(node+ " ");
        
        for(int next: graph[node]) {
            if(!visited[next]) dfs(next);
        }
    }

    private void runBFS(){
        this.initialize();
        int count = countConnectedComponents();
        System.out.println("연결 요솧 개수:"+count);
    }

    private void bfs(int start){
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited[start] = true;

        while(!queue.isEmpty()){
            int node = queue.poll();
            System.out.print(node+ " ");

            for(int next: graph[node]){
                if(!visited[next]){
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }
    }
}
