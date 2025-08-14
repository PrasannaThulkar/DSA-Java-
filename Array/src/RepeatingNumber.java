//WAP in java to return the first value that is repeating the given array. if no value is being repeated , then return -1
import java.util.Scanner;

public class RepeatingNumber {
    static int firstRepeatingNumber(int [] arr){
        for(int i = 0 ; i < arr.length ; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return arr[i];
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int n = sc.nextInt();
        int [] arr = new int [n];

        System.out.println("Enter the "+n+" elements : ");
        for(int i = 0 ; i < arr.length ; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("The first repeating number in the given array is "+firstRepeatingNumber(arr));
    }
}
