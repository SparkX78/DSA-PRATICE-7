import java.util.*;
public class Longest_String_Chain {
    
    static int[][] dp = new int[1001][1001];
    public static int longestStrChain(String[] words) {
        int n = words.length;
        for(int[] rows : dp){
            Arrays.fill(rows, -1);
        }
        Arrays.sort(words, (a,b) -> a.length() - b.length());
        return LIS(words, 0, -1, n);
    }
    private static int LIS(String[] words, int curr, int prev, int n){
        if(curr >= n){
            return 0;
        }
        if(prev != -1 && dp[prev][curr] != -1){
            return dp[prev][curr];
        }
        int taken = 0;
        if(prev == -1 || isPred(words[prev], words[curr])){
            taken = 1 + LIS(words, curr+1, curr, n);
        }
        int skip = LIS(words, curr+1, prev, n);
        if(prev != -1){
            dp[prev][curr] = Math.max(taken, skip);
        }
        return Math.max(taken, skip);
    }
    private static boolean isPred(String prev, String curr){
        int m = prev.length();
        int n = curr.length();
        if(m >= n || n-m != 1){
            return false;
        }
        int i = 0;
        int j = 0;
        while(i < m && j < n){
            if(prev.charAt(i) == curr.charAt(j)){
                i++;
            }
            j++;
        }
        return i == m;
    }
    public static void main(String[] args){
        String[] words = {"a", "abc", "b", "abdc", "akbc", "bc"};
        System.out.println(longestStrChain(words));
    }
}

