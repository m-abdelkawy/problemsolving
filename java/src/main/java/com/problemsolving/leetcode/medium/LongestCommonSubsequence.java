package com.problemsolving.leetcode.medium;

import java.util.Arrays;

/**
 * 1143. Longest Common Subsequence
 * Link: https://leetcode.com/problems/longest-common-subsequence/
 *
 * @author Mohammed Abdelkawy
 * @version 1.0.0
 * @since 10.06.2022
 */
public class LongestCommonSubsequence {

    // class fields are for solution 3
    private char[] s1;
    private char[] s2;
    private int[][] memo;

    public static int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length() + 1;
        int n = text2.length() + 1;

        int[][] lcs = new int[m][n];

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (text1.charAt(i-1) == text2.charAt(j-1)) {
                    lcs[i][j] = lcs[i - 1][j - 1] + 1;
                } else {
                    lcs[i][j] = Math.max(lcs[i - 1][j], lcs[i][j - 1]);
                }
            }
        }

        return lcs[m - 1][n - 1];
    }

    // To retuen the subsequence itself
    public static String longestCommonSubsequence2(String text1, String text2) {
        int m = text1.length() + 1;
        int n = text2.length() + 1;

        int[][] lcs = new int[m][n];

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (text1.charAt(i-1) == text2.charAt(j-1)) {
                    lcs[i][j] = lcs[i - 1][j - 1] + 1;
                } else {
                    lcs[i][j] = Math.max(lcs[i - 1][j], lcs[i][j - 1]);
                }
            }
        }

        int i = m - 1, j = n - 1;
        StringBuilder sb = new StringBuilder();
        while (i > 0 && j > 0) {
            if(lcs[i][j] == lcs[i-1][j])
                i--;
            else if(lcs[i][j] == lcs[i][j-1])
                j--;
            else{
                sb.append(text1.charAt(i-1));
                i--;
                j--;
            }
        }

        return sb.reverse().toString();
    }

    // To retuen the subsequence itself
    public static String longestCommonSubsequence2_2(String text1, String text2) {
        int m = text1.length() + 1;
        int n = text2.length() + 1;

        int[][] lcs = new int[m][n];

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (text1.charAt(i-1) == text2.charAt(j-1)) {
                    lcs[i][j] = lcs[i - 1][j - 1] + 1;
                } else {
                    lcs[i][j] = Math.max(lcs[i - 1][j], lcs[i][j - 1]);
                }
            }
        }

        int i = m - 1, j = n - 1;
        StringBuilder sb = new StringBuilder();
        while (i > 0 && j > 0) {
           if(text1.charAt(i - 1) == text2.charAt(j - 1)){
               sb.append(text1.charAt(i-1));
               i--;
               j--;
           } else if(lcs[i-1][j] > lcs[i][j-1]){
               i--;
           } else{
               j--;
           }
        }

        return sb.reverse().toString();
    }

    public int longestCommonSubsequence3(String text1, String text2){
        s1 = text1.toCharArray();
        s2 = text2.toCharArray();
        memo = new int[s1.length][s2.length];

        for (int[] row: memo){
            Arrays.fill(row, -1);
        }

        return dfs(0, 0);
    }

    private int dfs(int i, int j){
        // base case: hit the end of 1 text
        if(i == s1.length || j == s2.length){
            return 0;
        }

        // Cache hit, if memo at (i, j) is not -1, means it was solved by another path
        if(memo[i][j] != -1){
            return memo[i][j];
        }

        // Transition to the grid
        if(s1[i] == s2[j]){
            memo[i][j] = 1 + dfs(i+1, j+1);
        } else{
            int skipFirst = dfs(i+1, j);
            int skipSecond = dfs(i, j+1);
            memo[i][j] = Math.max(skipFirst, skipSecond);
        }

        return memo[i][j];
    }

    public static void main(String[] args) {
        System.out.println(longestCommonSubsequence2("abcde", "ace"));
        System.out.println(longestCommonSubsequence2("abc", "abc"));
        System.out.println(longestCommonSubsequence2("abc", "def"));
    }
}
