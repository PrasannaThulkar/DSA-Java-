import java.util.Scanner;

public class RotateArray {
    static int[] rotateCounterClockwise(int [] arr, int k ){
        int n = arr.length;
        k = k % n ;
        int [] ans = new int [n];
        int j = 0;
        //Later part of the array
        for(int i = n-k ; i < n ; i++){
            ans[j++] = arr[i];
        }
        //Initial part of the array
        for(int i = 0 ; i < n-k ; i++){
            ans[j++] = arr[i];
        }
        return ans;
    }
    static int[] rotateClockwise(int [] arr, int k){
        int n = arr.length;
        k = k % n;
        int ans [] = new int [n];
        int j = 0;

        for(int i = k ; i < n ; i++){
            ans[j++] = arr[i];
        }

        for(int i = 0 ; i < k ; i++){
            ans[j++] = arr[i];
        }
        return ans;
    }
    static void printArray(int [] arr){
        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array ");
        int n = sc.nextInt();
        int [] arr = new int [n];

        System.out.println("Enter "+n+" elements :");
        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }
        while (true) {
            System.out.println("***** | M E N U | *****");
            System.out.println("1. Counter-Clockwise Rotate");
            System.out.println("2. Clockwise Rotate");
            System.out.println("3. Exit");
            System.out.print("Enter your choice : ");
            int ch = sc.nextInt();
            switch(ch){
                case 1 :
                    System.out.print("Enter the times you want to rotate the array : ");
                    int x = sc.nextInt();
                    System.out.println("Original Array ");
                    printArray(arr);
                    int ans1 [] = rotateCounterClockwise(arr , x);
                    System.out.println("Array after Counter-Clockwise Rotation ");
                    printArray(ans1);
                    break;
                case 2 :
                    System.out.print("Enter the times you want to rotate the array : ");
                    int l = sc.nextInt();
                    System.out.println("Original Array ");
                    printArray(arr);
                    int ans2 [] = rotateClockwise(arr , l);
                    System.out.println("Array after Clockwise Rotation");
                    printArray(ans2);
                    break;
                case 3 :
                    System.exit(0);
                    break;
                default :
                    System.out.println("Please enter a Valid Input !");
                    break;
            }
        }
    }
}
