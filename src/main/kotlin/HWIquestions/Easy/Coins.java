package HWIquestions.Easy;

import java.util.*;

public class Coins {
    static final long MOD = 1_000_000_007;

    static long modPow(long base, long exp, long mod) {
        long result = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) result = (result * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        long[] A = new long[N];
        long[] B = new long[N];

        for (int i = 0; i < N; i++) A[i] = sc.nextLong();
        for (int i = 0; i < N; i++) B[i] = sc.nextLong();

        long ans = 0;
        for (int i = 0; i < N; i++) {
            long pow = modPow(2, B[i], MOD);
            long cost = (A[i] % MOD) * pow % MOD;
            ans = (ans + cost) % MOD;
        }

        System.out.println(ans);
    }
}