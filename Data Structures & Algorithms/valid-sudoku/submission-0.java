class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer,Set<Character>> rows = new HashMap<>();
        HashMap<Integer,Set<Character>> cols = new HashMap<>();
        HashMap<String,Set<Character>> square = new HashMap<>();

        for(int row =0;row<board.length;row++){
            for(int col =0;col<board[0].length;col++){
                if(board[row][col]=='.'){
                    continue;
                }
                String pos = (row/3) +","+ (col/3);
                if(!rows.containsKey(row)){
                    rows.put(row,new HashSet<>());
                } 
                if(rows.get(row).contains(board[row][col])){
                    return false;
                }
                if(!cols.containsKey(col)){
                    cols.put(col,new HashSet<>());
                } 
                if(cols.get(col).contains(board[row][col])){
                    return false;
                }
                 if(!square.containsKey(pos)){
                    square.put(pos,new HashSet<>());
                } 
                if(square.get(pos).contains(board[row][col])){
                    return false;
                }
                rows.get(row).add(board[row][col]);
                cols.get(col).add(board[row][col]);
                square.get(pos).add(board[row][col]);
            }
        }
        return true; 
    }
}
