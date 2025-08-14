/*
WAP to check whether the array can be partitioned into sub-arrays with equal sum.
Note : You can use the method of prefix sum and suffix sum.
 */
import java.util.Scanner;

public class ArrayPartition {
//    static int [] makePrefixSumArray(int [] arr){
//        for(int i =1 ; i < arr.length ; i++){
//            arr[i] += arr[i-1];
//        }
//        return arr;
//    }
    static boolean sumEqualPartition(int [] arr){
        int totalSum = findArraySum(arr);
        int prefSum = 0 ;
        for(int i = 0 ; i < arr.length ; i++){
            prefSum += arr[i];
            int suffixSum = totalSum - prefSum;
            if(prefSum == suffixSum) {
                return true;
            }
        }
        return false;
    }
    static int findArraySum(int [] arr){
        int sum = 0;
        for(int i = 0 ; i < arr.length ; i++){
            sum += arr[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the size of the array : ");
        int n = sc.nextInt();
        int [] arr = new int [n];

        System.out.println("Enter the "+n+" elements : ");
        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }

//        int [] pref = makePrefixSumArray(arr);
        System.out.print("Equal Partition possible : "+sumEqualPartition(arr));
    }
}
