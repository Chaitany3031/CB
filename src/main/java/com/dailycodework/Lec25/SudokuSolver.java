package com.dailycodework.Lec25;

public class SudokuSolver {
    public static void main(String[] args) {
        int[][] grid = { { 3, 0, 6, 5, 0, 8, 4, 0, 0 },
                { 5, 2, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 8, 7, 0, 0, 0, 0, 3, 1 },
                { 0, 0, 3, 0, 1, 0, 0, 8, 0 },
                { 9, 0, 0, 8, 6, 3, 0, 0, 5 },
                { 0, 5, 0, 0, 9, 0, 6, 0, 0 },
                { 1, 3, 0, 0, 0, 0, 2, 5, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 7, 4 },
                { 0, 0, 5, 2, 0, 6, 3, 0, 0 } };
        Solve(grid,0,0);
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid.length;j++){
                System.out.print(grid[i][j]+" ");
            }
            System.out.println();
        }

    }
    //Recurrsion function
    public static boolean Solve(int[][]grid,int row,int col){
        //row change logic
        if(col==9){
            row++;
            col=0;
        }
        //conclude
        if(row==9){
            return true;
        }
        //Solve on valid indexes
        if(grid[row][col]!=0){
            return Solve(grid,row,col+1);
        }else{
            for(int i=1;i<=9;i++){
                if(itisposs(grid,row,col,i)){
                    grid[row][col]=i;
                    boolean ans = Solve(grid,row,col+1);
                    if(ans){
                        return true;
                    }
                    grid[row][col]=0;
                }
            }
        }
        return false;
    }

    public static boolean itisposs(int[][]grid,int row,int col,int val){
        //row
        for(int i=0;i<9;i++){
            if(grid[row][i]==val){
                return false;
            }
        }
        //col
        for(int i=0;i<9;i++){
            if(grid[i][col]==val){
                return false;
            }
        }
        //matrix
        int r = row-row%3;
        int c = col-col%3;
        for(int i=r;i<r+3;i++){
            for(int j=c;j<c+3;j++){
                if(grid[i][j]==val){
                    return false;
                }
            }
        }
        return true;
    }

}
