package graph;

import java.io.IOException;
import java.util.Scanner;

public class NumbersOfIslands {
    static int[] dv = {0, 0, 1, -1};
    static int[] dh = {1, -1, 0, 0};
    static int n, m;

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        char[][] input = new char[n][m];

        int count = 0;
        boolean[][] vis = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (input[i][j] == '1' && !vis[i][j]) {
                    dfs(i, j, input, vis);
                    count++;
                }
            }
        }

        System.out.println(count);
    }

    public static void dfs(int i, int j, char[][] input, boolean[][] vis) {
        if (i < 0 || j < 0 || i >= n || j >= m || input[i][j] == '0')
            return;

        if (vis[i][j])
            return;

        vis[i][j] = true;

        for (int k = 0; k < 4; k++)
            dfs(i + dv[k], j + dh[k], input, vis);
    }
}
