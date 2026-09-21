package BackTracking;

public class SudokuSolver {
    public static void main(String[] args) {

    }

    static boolean solve(int[][] board){
        int n = board.length;
        int row = -1;
        int col = -1;

        boolean empLef = true;
        for(int i =0;i<n;i++){
            for(int j = 0;j<n;j++){
                if(board[i][j] == 0){
                    row = i;
                    col = j;
                    empLef = false;
                    break;
                }
            }

            if(empLef == false){
                break;
            }
        }

        if(empLef){
            return true;
        }


        for (int num = 1; num <= 9;num++){
            if(isSafe(board,row,col,num)){
                board[row][col] = num;
                if (solve(board)){
                    return true;
                }
                else {
                    board[row][col] = 0;
                }
            }
        }
        return false;
    }




    static boolean isSafe(int[][] board, int row, int col, int num){
        for(int i =0;i<board.length;i++){
            if(board[row][i] == num){
                return false;
            }
        }
        for(int[] nums :board){
            if(nums[col] == num){
                return false;
            }
        }

        int sqrt = (int)(Math.sqrt(board.length));
        int start = row - row % sqrt;
        int end = col - col %sqrt;

        for(int i = start; i <start+sqrt;i++){
            for(int c = end; c< end + sqrt;c++){
                if(board[i][c] == num){
                    return false;
                }
            }
        }
        return true;
    }
}
