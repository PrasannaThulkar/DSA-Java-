import java.util.Scanner;

public class PairSum {
    static int pairSum(int [] arr , int target){
        int n = arr.length;
        int ans = 0;
        for(int i = 0 ; i < n ; i++){//first number
            for(int j = i+1 ; j < n ; j++){//second number
                if(arr[i] + arr[j] == target){
                    System.out.print("("+arr[i]+","+arr[j]+")");
                    ans ++;
                }
            }
        }
        System.out.println(" ");
        return ans;
    }
    static int tripletSum(int [] arr , int target){
        int n = arr.length;
        int ans1 = 0;
        for(int i = 0 ; i < n ; i++){//first number
            for(int j = i+1 ; j < n ; j++){//second number
                for(int k = j+1 ; k < n ; k++){//third number
                    if(arr[i] + arr[j] + arr[k] == target){
                        System.out.print("("+arr[i]+","+arr[j]+","+arr[k]+")");
                        ans1 ++;
                    }
                }
            }
        }
        System.out.println("");
        return ans1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array : ");
        int n = sc.nextInt();
        int [] arr = new int [n];

        System.out.println("Enter "+n+" elements : ");
        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }
        while(true){

            System.out.println("***** M E N U ******");
            System.out.println("1. Pair Sum");
            System.out.println("2. Triplet Sum");
            System.out.println("3. Close");
            System.out.print("Enter your choice : ");
            int ch = sc.nextInt();
            switch(ch){
                case 1 :
                    System.out.print("Enter target sum : ");
                    int target = sc.nextInt();
                    System.out.println(pairSum(arr,target));
                    break;
                case 2 :
                    System.out.print("Enter target sum : ");
                    int target1 = sc.nextInt();
                    System.out.println(tripletSum(arr,target1));
                    break;
                case 3 :
                    System.exit(0);
                default:
                    System.out.println("Please enter a valid input !");
                    break;
            }
        }
    }
}
