import java.util.Arrays;
import java.util.Scanner;

public class ArrayProblems {
    static int [] smallestAndLargestElement(int [] arr){
        Arrays.sort(arr);
        int [] ans = {arr[0],arr[arr.length-1]};
        return ans;
    }
    static int countOfOccurence(int [] arr , int x){
        int count = 0;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == x)
                count++;
        }
        return count;
    }
    static int lastOccurence(int [] arr , int x){
        int lastIndex = -1;
        for(int i = 0 ; i < arr.length ; i++){
            lastIndex = i;
        }
        return lastIndex;
    }
    static boolean isSorted(int [] arr){
        boolean check = true ;
        for (int i = 1 ; i < arr.length ; i++){
            if(arr[i] < arr[i-1])
                check = false;
        }
        return check;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array : ");
        int n = sc.nextInt();

        int [] arr = new int[n];
        System.out.println("Enter "+n+" elements :");
        for(int i = 0 ; i < arr.length ; i++){
            arr[i] = sc.nextInt();
        }
//        System.out.println("Enter x :");
//        int x = sc.nextInt();

//      System.out.print("The count of "+x+" : "+countOfOccurence(arr , x));
//        System.out.print("The lst occurence of "+x+" : "+lastOccurence(arr , x));
//        System.out.print("Is the Array Sorted : "+isSorted(arr));
        int[] ans = smallestAndLargestElement(arr);
        System.out.println("Smallest Element : "+ans[0]);
        System.out.println("Largest Element : "+ans[1]);
    }
}
