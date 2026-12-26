package graph;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class ShortestPathBinaryMatrix {
    static int[] dv = {1, 1, 0, -1, -1, -1, 0, 1};
    static int[] dh = {0, 1, 1, 1, 0, -1, -1, -1};
    static int n, m;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        int[][] mat = new int[n][m];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                mat[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        boolean[][] vis = new boolean[n][m];

//        int ans = bfs(0, 0, vis, mat);
//        System.out.println(ans);
    }

//    public static int bfs(int x, int y, boolean[][] vis, int[][] mat) {
//
//    }
}
