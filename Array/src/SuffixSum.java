import java.util.Scanner;

public class SuffixSum {
    static void printArray(int arr []){
        int n = arr.length ;
        for(int i = 0 ; i < n ; i++){
            System.out.print(arr[i]+"  ");
        }
    }
    static int[] makeSuffixArray(int [] arr){
        int n = arr.length;
        int [] suff = new int [n];
        int suffSum = 0;
        suff[n-1] = arr[n-1];

        for(int i = n-1 ; i >= 0 ; i--){
            suffSum += arr[i];
            suff[i] = suffSum;
        }
        return suff;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the size of the array : ");
        int n = sc.nextInt();
        int [] arr =new int [n];

        System.out.println("Enter the "+n+" elements : ");
        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }

        int [] suff = makeSuffixArray(arr);

        System.out.println("Original Array : ");
        printArray(arr);

        System.out.println();
        System.out.println("Suffix array of the original Array : ");
        printArray(suff);
    }
}
