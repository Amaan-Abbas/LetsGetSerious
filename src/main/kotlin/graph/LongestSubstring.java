package graph;

import java.util.HashSet;
import java.util.Scanner;

public class LongestSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        int n = str.length();
        HashSet<Character> set = new HashSet<>();

        int left = 0, res = 0;
        for (int right = 0; right < n; right++) {
            if (set.contains(str.charAt(right))) {
                while (set.contains(str.charAt(right)))
                    set.remove(str.charAt(left++));
            }

            set.add(str.charAt(right));
            res = Math.max(res, right - left + 1);
        }

        System.out.println(res);
    }
}
