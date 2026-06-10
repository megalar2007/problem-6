import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.next();
        String s2 = sc.next();

        int[][] dp = new int[s2.length() + 1][s1.length() + 1];

        for (int row = 1; row <= s2.length(); row++) {
            for (int col = 1; col <= s1.length(); col++) {

                if (s1.charAt(col - 1) == s2.charAt(row - 1)) {
                    dp[row][col] = dp[row - 1][col - 1] + 1;
                } else {
                    dp[row][col] = Math.max(dp[row - 1][col], dp[row][col - 1]);
                }
            }
        }

        System.out.println(dp[s2.length()][s1.length()]);
    }
}