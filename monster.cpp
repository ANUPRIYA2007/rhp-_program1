import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][2];

        for(int i=0; i<n; i++){
            arr[i][0] = sc.nextInt();
            arr[i][1] = sc.nextInt();
        }

        long[] dp = new long[6001];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        dp[1] = 0;
        int maxlev = 1;
        for(int m=0; m<n-1; m++){
            int cml = arr[m][0];
            if(cml > maxlev) continue;
            for(int lev=maxlev; lev>=cml; lev--){
                long cm = dp[lev]+arr[m][1];
                dp[lev+1] = Math.min(dp[lev+1], cm);
            }
            maxlev++;
        }
        int need = arr[n-1][0];
        if(maxlev >= need){
            System.out.println(dp[need]+arr[n-1][1]);
        } else{
            System.out.println(-1);
        }
    }
}