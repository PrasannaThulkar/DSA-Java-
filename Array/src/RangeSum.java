/*Given an array of size n elements. Answer q queries where you need to find the sum of values in the range l to r
  Note : The values of 1 to r follow 1-based indexing.
 */
import java.util.Scanner;

public class RangeSum {
    static int [] makePrefixSumArray(int [] arr){
        for(int i =1 ; i < arr.length ; i++){
            arr[i] += arr[i-1];
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the size of the array : ");
        int n = sc.nextInt();
        int [] arr = new int [n+1];

        System.out.println("Enter "+n+" elements : ");
        for(int i = 1 ; i <= n ; i++){
            arr[i] = sc.nextInt();
        }
        int [] prefSum = makePrefixSumArray(arr);

        System.out.print("Enter number of the queries : ");
        int q = sc.nextInt();

        while(q-- > 0){
            System.out.print("Enter starting range : ");
            int l = sc.nextInt();
            System.out.print("Enter the ending range : ");
            int r = sc.nextInt();

            if(l <= r) {
                int sum = prefSum[r] - prefSum[l - 1];
                System.out.println("Sum between the " + l + " and " + r + " value is : " + sum);
            }
            else{
                System.out.println("Invalid Range !");
                System.out.println("***** Please provide the range again : *****");
                ++q;
            }
        }
    }
}
