import java.util.Scanner;

public class ShallowCopy {
    static void PrintArray(int[]arr){
        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println( );
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int [] arr = new int[5];
        arr[0] = 2;
        arr[1] = 3;
        arr[2] = 5;
        arr[3] = 8;
        arr[4] = 13;

        System.out.println("Original Array");
        PrintArray(arr);
        //trying to copy arr to arr_2
        int [] arr_2 = arr;
        System.out.println("Copied Array_2");
        PrintArray(arr_2);
        //Changing Values of Arr_2
        arr_2[0]=0;
        arr_2[1]=2;
        System.out.println("Original Array after Changing Values of Arr_2 ");
        PrintArray(arr);
        System.out.println("Arr_2 after changing values of Arr_2");
        PrintArray(arr_2);
    }
}
/*For copying the elements without changing the original elements,
   use the arr.clone() function. */