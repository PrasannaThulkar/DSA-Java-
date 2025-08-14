import java.util.Scanner;

public class Main {
    static void print2DArray(int [] [] arr){
        for(int i = 0 ; i < arr.length ; i++){
            for(int j = 0 ; j < arr[i].length ; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    static void add(int [][]a,int r1,int c1,int [][]b,int r2,int c2){
        if(r1 != r2 && c1 != c2){
            System.out.println("Array addition is not possible");
            return;
        }
        int sum [] [] = new int [r1] [c1];

        for(int i = 0 ; i < r1 ; i ++){
            for(int j = 0 ; j < c1 ; j++){
                sum [i] [j] = a [i] [j] + b [i] [j];
            }
        }
        print2DArray(sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows and columns in Matrix 1 ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int [] [] a = new int [r1] [c1];

        System.out.println("Enter the values in the matrix : ");
        for(int i = 0 ; i < r1 ; i++){
            for(int j = 0 ; j < c1 ; j++){
                System.out.print("a ["+i+"] ["+j+"] = ");
                a [i] [j] = sc.nextInt();
                System.out.println();
            }
        }

        System.out.println("Enter the number of rows and columns in Matrix 1 ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        int [] [] b = new int [r2] [c2];

        System.out.println("Enter the values in the matrix : ");
        for(int i = 0 ; i < r2 ; i++){
            for(int j = 0 ; j < c2 ; j++){
                System.out.print("b ["+i+"] ["+j+"] = ");
                b [i] [j] = sc.nextInt();
                System.out.println();
            }
        }
        System.out.println("Matrix A is : ");
        print2DArray(a);

        System.out.println("Matrix B is : ");
        print2DArray(b);

        add( );
    }
}
