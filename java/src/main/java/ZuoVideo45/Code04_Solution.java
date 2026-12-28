package ZuoVideo45;

import java.util.*;

//leetcode链接:https://leetcode.cn/problems/word-search-ii/submissions/698656777/
public class Code04_Solution {
    public char[][] board;
    public List<String> findWords(char[][] board, String[] words) {
        build();
        for (String word : words) {
            insert(word);
        }
        this.board = board;
        Set<String> set = new HashSet<>();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                f(i,j,1,set);
            }
        }
        clear();
        return set.stream().toList();
    }
    public static int[][] dw = new int[][]{{1,0},{0,1},{-1,0},{0,-1}};
    public void f(int x, int y, int cur, Set<String> set) {
        if(x<0 || x>=board.length || y<0 || y>=board[0].length || board[x][y]==0){
            return;
        }
        int path = board[x][y]-'a';
        if(node[cur][path]==0) return;
        cur=node[cur][path];
        if(end[cur]!=null){
            set.add(end[cur]);
        }
        char c = board[x][y];
        board[x][y]=0;
        for(int i=0;i<dw.length;i++){
            int nx = x+dw[i][0];
            int ny = y+dw[i][1];
            f(nx,ny,cur,set);
        }
        board[x][y]=c;
    }

    public static int MAX_SIZE = 300000;
    public static int[][] node = new int[MAX_SIZE][26];
    public static String[] end = new String[MAX_SIZE];
    public static int cnt;
    public static void build(){
        cnt=1;
    }
    public static void insert(String word){
        int cur = 1;
        for(int i=0;i<word.length();i++){
            int path = word.charAt(i)-'a';
            if(node[cur][path]==0){
                node[cur][path]=++cnt;
            }
            cur = node[cur][path];
        }
        end[cur]=word;
    }
    public static void clear(){
        for(int i=1;i<=cnt;i++){
            Arrays.fill(node[i],0);
            end[i]=null;
        }
    }

}
