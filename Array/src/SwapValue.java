public class SwapValue {
    static void swapWithoutTemp(int a , int b){
        System.out.println("Original Values ");
        System.out.println("a : "+a);
        System.out.println("b : "+b);

        a = a + b ;
        b = a - b ;
        a = a - b ;

        System.out.println("Changed Values ");
        System.out.println("a : "+a);
        System.out.println("b : "+b);
    }

    static int [] reverseArray(int [] arr){
        int n = arr.length;
        int [] ans = new int [n];
        int j = 0;

        for(int i = n-1 ; i >= 0 ; i--){
            ans[j++] = arr[i];
        }
        return ans;
    }


    static void swapInArray(int [] arr , int i , int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static void reverseInArray(int [] arr){
        int i = 0 ; int j = arr.length-1;

        while(i < j){
            swapInArray(arr , i , j);
            i++;
            j--;
        }
    }

    static void printArray(int [] arr){
        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int a = 9 ;
        int b = 3;
        int [] arr = {1, 2, 3, 4, 5};
        //swapWithoutTemp(a,b);
        reverseInArray(arr);
        printArray(arr);
    }
}
