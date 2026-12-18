package topic15_twodimensionalarrays;

public class Example01_basicdeclarationoftwoDarray {
    public static void main(String[] args) {
        int [][] grid = new int [2][2] ;
        grid[0][0] =10;
        grid[0][1] =20;
        grid[1][0] =30;
        grid[1][1] =40;
        System.out.println(grid[1][1]);
    }
}
