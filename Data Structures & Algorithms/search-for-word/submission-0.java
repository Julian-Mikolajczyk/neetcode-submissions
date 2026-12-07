class Solution {
  private static int ROWSS, COLSS;
  private static boolean visitedd[][];

  private static boolean exist(char[][] board, String word){
    ROWSS = board.length;
    COLSS = board[0].length;
    visitedd = new boolean[ROWSS][COLSS];

    for(int r = 0; r <ROWSS; r++){
      for(int c = 0; c<COLSS; c++){
        if(dfss(board, word, r, c,0 )) return true;
      }
    }
    return false;
  }

  private static boolean dfss(char[][] board, String word, int r, int c, int i) {
    if(i == word.length()) return true;
    
    if(r >= ROWSS || c >= COLSS || r < 0 || c < 0 || word.charAt(i) != board[r][c] || visitedd[r][c] ) return false;
    
    visitedd[r][c] = true;
    boolean dfss = dfss(board, word, r+1, c ,i+1) ||
        dfss(board, word, r-1, c ,i+1) ||
        dfss(board, word, r, c+1 ,i+1) ||
        dfss(board, word, r, c-1 ,i+1);
    visitedd[r][c] = false;
    
    return dfss;
  }
}
