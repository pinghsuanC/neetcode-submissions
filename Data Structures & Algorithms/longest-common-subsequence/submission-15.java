class Solution {
    Integer[][] tab;
    public int longestCommonSubsequence(String text1, String text2) {
        /*
        intuition:
        warm up after a long illness period :D
        let's see if i still remember 2D DP after a 2-week brain fry lol
        

        at one position i of text1 and position j of text2
        2 routes: delete or count in the sequence
        get the max(delete, count)
        If ith = jth -> +1, else +0
        and then tabulate
        */

        if(text1.length() == 0 || text2.length() == 0) return 0;
        tab = new Integer[text1.length()][text2.length()];


        return helper(text1, text2, 0, 0);
        
    }

    public int helper(String s1, String s2, int i, int j){
        if(i >= s1.length() || j >= s2.length()) return 0;
        if(tab[i][j] != null) return tab[i][j];

        if(s1.charAt(i) == s2.charAt(j)){
            tab[i][j] = Math.max(helper(s1, s2, i+1, j+1) + 1, helper(s1, s2, i+1, j));
            return tab[i][j];
        }

        tab[i][j] = Math.max(helper(s1, s2, i, j+1), helper(s1, s2, i+1, j));

        return tab[i][j];
        
    }
}
