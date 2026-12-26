package HWIquestions.Easy;

import java.util.*;

public class VaultRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] A = new int[N];
        for (int i = 0; i < N; i++) A[i] = sc.nextInt();

        long totalCost = 0;
        int target = A[0];

        for (int i = 1; i < N; i++) {
            int nextElement = A[i];
            if (nextElement >= target) {

                target = nextElement;
            } else {

                int cost = (target - nextElement + 10) % 10;
                totalCost += cost;
                target = (nextElement + cost) % 10;
            }
        }

        System.out.println(totalCost);
    }
}