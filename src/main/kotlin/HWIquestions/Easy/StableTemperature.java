package HWIquestions.Easy;

import java.util.Arrays;
import java.util.Scanner;

public class StableTemperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] temperatures = new int[n];
        for (int i = 0; i < n; i++)
            temperatures[i] = sc.nextInt();

        int operations = 0;
        int currTemp = temperatures[0];

        for (int i = 1; i < n; i++) {
            if (Math.abs(temperatures[i - 1] - temperatures[i]) <= 1) {


            }
        }

        System.out.println(operations);
    }
}
