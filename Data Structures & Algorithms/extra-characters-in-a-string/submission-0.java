public static class Node{
    Node[] next = new Node[26];
    boolean isWord;
}

class Trie {
    public final Node root = new Node();

    public void insert(String word){
        Node cur = root;
        for(char c : word.toCharArray()){
            int i = c - 'a';
            if(cur.next[i] == null) cur.next[i] = new Node();
            cur = cur.next[i];
        }
        cur.isWord = true;
    }
}


class Solution {

    Trie trie;
    int[] dp;

    public int minExtraChar(String s, String[] dictionary) {
        /*
        intuition:
        Build a Trie may be worth it, and dump the dictionary inside
        then do dfs on s, until a combination is found
        record the min extra characters left over
        
        at each letter, either take it and try to find it in the trie tree, or skip it as an extra
        
        */

        trie = new Trie();
        dp = new int[s.length() + 1];
        Arrays.fill(dp, -1);

        for(String d : dictionary) {
            if(s.equals(d)) return 0; // if dictionary already has it
            trie.insert(d);
        }

        return helper(s, 0);
    }


    private int helper(String s, int i){
        if(i >= s.length()) return 0;
        if (dp[i] != -1) return dp[i];
        
        int res = 1 + helper(s, i+1);
        Node cur = trie.root;
        
        for(int j = i; j < s.length(); j++){
            if(cur.next[s.charAt(j) - 'a'] == null) break;
            cur = cur.next[s.charAt(j) - 'a'];
            if(cur.isWord) res = Math.min(res, helper(s, j+1));
        }

        dp[i] = res;
        return res;
    }
}











