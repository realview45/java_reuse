package reuse;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class bfsDfs {
    static int n;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) {
        boolean[] visited = new boolean[n+1];

        List<List<Integer>> list = new ArrayList<>();
        for(int i=0;i<=n;i++){
            list.add(new ArrayList<>());
        }
    }
    public static void dfs(List<List<Integer>> list, int here, boolean[] visited){
        visited[here]= true;
        sb.append(here + " ");
        for(int i : list.get(here)){
            if(!visited[i]){
                dfs(list,i,visited);
            }
        }
    }
    //문제에는 해당되지 않지만 dfs는 그래프의 전체탐색을 목적하므로 끊어진 부분에 대해서도
    //탐색하기위해 전체 정점에 대해서 가지 않은 곳을 dfs로 탐색한다.
    public static void dfsAll(List<List<Integer>> list, int n, boolean[] visited){
        for(int i=0;i<n;i++){
            if(!visited[i]) dfs(list, i, visited);
        }
    }
    public static void bfs(List<List<Integer>> list, int here, boolean[] visited){
        Queue<Integer> q = new LinkedList<>();
        q.add(here);
        visited[here]=true;
        while(!q.isEmpty()){
            int h = q.poll();
            sb.append(h+" ");
            for(int i : list.get(h)){
                if(!visited[i]){
                    visited[i]=true;
                    q.add(i);
                }
            }
        }
    }
}
