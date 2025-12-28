package reuse;
import java.util.LinkedList;
public class bfsDfs2 {
    static int[] dr = {0,0,1,-1};//오른쪽 왼쪽 아래 위
    static int[] dc = {1,-1,0,0};
    static LinkedList<int[]> q = new LinkedList<>();
    static boolean[][] arr;
    static boolean[][] visited;
    static int m,n;
    static int cnt =0;
    static void bfs(int[] rAndC){
        visited[rAndC[0]][rAndC[1]]=true;
        q.add(rAndC);
        while(!q.isEmpty()){
            int[] rc=q.poll();//pop
            int r = rc[0]; //행좌표
            int c = rc[1]; //열좌표
            for(int i=0;i<4;i++){//인접한 곳은 오른쪽 왼쪽 아래 위
                int nr= r + dr[i];//인접한 행좌표
                int nc= c + dc[i];//인접한 열좌표
                if (0>nr||nr>=m||nc<0||nc>=n){//행렬 범위 안에 있는지
                    continue;
                }
                if(!visited[nr][nc] && arr[nr][nc]){//배추가 있다면 연결
                    visited[nr][nc]= true;
                    q.add(new int[]{nr,nc});
                }
            }
        }
    }
    static void dfs(int[] rAndC){
        visited[rAndC[0]][rAndC[1]]=true;
        int r = rAndC[0];
        int c = rAndC[1];
        for(int i=0;i<4;i++){
            int nr= r + dr[i];
            int nc= c + dc[i];
            if (0>nr||nr>=m||nc<0||nc>=n){
                continue;
            }
            if(!visited[nr][nc] && arr[nr][nc]){
                dfs(new int[]{nr,nc});
            }
        }
    }
    static void dfsAll(){
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!visited[i][j] && arr[i][j]){
                    cnt++;
                    dfs(new int[]{i,j});
                }
            }
        }
    }
}
