import java.util.Scanner;

public class PrefixSum {

    static void printArray ( int [] arr ){
        int n = arr.length;

        for ( int i =0 ; i < n ; i++ ){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }

    static int [] makePrefixSumWithoutCreatingArray ( int [] arr ){
        int n = arr.length ;
//        int [] pref = new int [n];
//        pref[0] = arr[0];
        for ( int i = 1 ; i < n ; i++ ){
//            pref [i] = pref[i-1] + arr[i];
            arr [i]  = arr [i] + arr [ i - 1 ];
        }
//        return pref;
        return arr ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner ( System.in );

        System.out.println("Enter The Size Of Array :");
        int n = sc.nextInt();
        int [] arr = new int [n] ;

        System.out.println("Enter " +n+ " Elements :");
        for ( int i = 0 ; i < n ; i++ ){
            arr [i] = sc.nextInt();
        }

        System.out.println("Original Array :");
        printArray(arr);

        makePrefixSumWithoutCreatingArray(arr);
        System.out.println("Prefix Sum :");
        printArray(arr);



    }
}