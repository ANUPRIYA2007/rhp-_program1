import java.util.*;
public class Main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int r=n;
    int c=n;
    int grid[][]=new int[r][c];
    for(int i=0;i<r;i++){
      for(int j=0;j<c;j++){
       grid[i][j]=sc.nextInt();
      }
    }
    
    int dr[]={-1,1,0,0};
    int dc[]={0,0,-1,1};
     boolean visit[][][] = new boolean[r][c][2];

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{0, 0, 1});
        visit[0][0][1] = true;
    
       
        while(!q.isEmpty()){
          int cur[]=q.poll();
          int R=cur[0];
          int C=cur[1];
          int steps = cur[2];
            if(R == r-1 && C == c-1) {
                System.out.println(steps);
                return;
            }
          for(int d=0;d<4;d++){
            int nr=R+dr[d];
            int nc=C+dc[d];
            if(nr >= 0 && nc >= 0 && nr < r && nc < c) {

   
             if (steps % 2 == 1 &&
                        grid[nr][nc] < grid[R][C] &&
                        !visit[nr][nc][0]) {

                        visit[nr][nc][0] = true;
                        q.add(new int[]{nr, nc, steps + 1});
                    }

                    else if (steps % 2 == 0 &&
                        grid[nr][nc] > grid[R][C] &&
                        !visit[nr][nc][1]) {

                        visit[nr][nc][1] = true;
                        q.add(new int[]{nr, nc, steps + 1});
                    }
              
              }
            }
            
          }
        
      
    System.out.println(-1);
    
  }
}