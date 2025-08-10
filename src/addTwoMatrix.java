import java.util.Scanner;

class Matrix{
    static void printMatrix(int [][] matrix){
        for(int i=0;i< matrix.length;i++){
            for(int j=0;j< matrix.length;j++){
                System.out.print(matrix[i][j] +" " );
            }
            System.out.println();
        }

    }
    static void sumOfMatrix(int [][]a,int r1,int c1, int[][]b,int r2, int c2){
        if(r1 != r2 || c1 != c2){
            System.out.println("Invalid input: order must be same for both matrix");
            return;
        }
        int [][]Sum=new int[r1][c1];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                Sum[i][j] = a[i][j]+b[i][j];
            }
        }
        System.out.println("The sum of given Matrix is ");
        printMatrix(Sum);

    }
}
public class addTwoMatrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println(" Enter Size of Row and column for matrix 1");
        int r1= sc.nextInt();
        int c1= sc.nextInt();
        int [][]a=new int[r1][c1];
        System.out.println("Enter Matrix Values");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
               a [i][j]= sc.nextInt();
            }
        }

        System.out.println("Enter the size of Row and Column for Matrix 2");
        int r2= sc.nextInt();
        int c2= sc.nextInt();
        int [][]b=new int[r2][c2];
        System.out.println("Enter Matrix Values");
        for(int i=0;i<r2;i++){
            for(int j=0;j<c2;j++){
                b [i][j]= sc.nextInt();
            }
        }
        Matrix.sumOfMatrix( a, r1, c1, b, r2,c2);
    }
}
