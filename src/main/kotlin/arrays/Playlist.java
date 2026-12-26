package arrays;

import java.io.BufferedReader;
import java.util.HashMap;
import java.util.StringTokenizer;
import java.io.IOException;
import java.io.InputStreamReader;

public class Playlist {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
         int n = Integer.parseInt(br.readLine());

         StringTokenizer st = new StringTokenizer(br.readLine());
         int[] arr = new int[n];
         for (int i = 0; i < n; i++)
             arr[i] = Integer.parseInt(st.nextToken());

         HashMap<Integer, Integer> map = new HashMap<>();

         int i = 0;
         int maxLen = Integer.MIN_VALUE;

         for (int j = 0; j < n; j++) {
             map.put(arr[j], map.getOrDefault(arr[j], 0) + 1);

             while (map.get(arr[j]) > 1) {
                 map.put(arr[i], map.get(arr[i]) - 1);
                 i++;
             }

             maxLen = Math.max(maxLen, j - i + 1);
         }

        System.out.println(maxLen);
    }
}
