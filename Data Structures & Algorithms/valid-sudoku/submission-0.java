class Solution {
    public boolean isValidSudoku(char[][] board) {
      for(int i=0;i<9;i++){
        HashSet<Character> row = new HashSet<>();
        for(int j=0;j<9;j++){
            char ch = board[j][i];
            if(ch != '.'){
                if(row.contains(ch)){
                    return false;
                }
                row.add(ch);
            }
        }
      }
      for(int i=0;i<9;i++){
        HashSet<Character> col = new HashSet<>();
        for(int j=0;j<9;j++){
            char ch = board[i][j];
            if(ch != '.'){
                if(col.contains(ch)){
                    return false;
                }
                col.add(ch);
            }
        }
      }
      for(int i=0;i<9;i+=3){
        for(int j=0;j<9;j+=3){
            HashSet<Character> grid = new HashSet<>();
            for(int r=i;r<=i+2;r++){
                for(int c=j;c<=j+2;c++){
                    char ch = board[r][c];
                    if(ch != '.'){
                        if(grid.contains(ch)){
                            return false;
                        }
                        grid.add(ch);
                    }
                }
            }
        }
      }
      return true;
    }
}
